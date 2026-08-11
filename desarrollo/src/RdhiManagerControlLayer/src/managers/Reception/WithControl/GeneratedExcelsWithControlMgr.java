package managers.Reception.WithControl;

import hibernateRspWithControlBeans.GeneratedExcelsBean;
import hibernateRspWithControlBeans.ResponsesBean;
import hibernateRspWithControlDaos.GeneratedExcelsDAO;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;
import net.sf.json.JSONSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import customDaos.WithControl.CustomGeneratedExcelsDAO;
import customDaos.WithControl.CustomResponsesDAO;
import dao.BDproxyRDHI_RSP;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;

public class GeneratedExcelsWithControlMgr extends AbstractMgr{
	
	/**
	 * Método que inserta un nuevo registro en la tabla GENERATED_EXCELS, este registro contiene la ruta en la que almacenams el excel 
	 * en lugar del contenido del mismo como campo BLOB.
	 * 
	 * @param excelName
	 * @param requestNumber
	 * @param excelByteArray
	 * @param xmlFileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertGeneratedExcel(String excelName, String requestNumber, byte[] excelByteArray, String xmlFileName) throws RdhiManagerException{
		
		int generatedExcelId =0 ;
		int responseId = 0;
		ResponsesWithControlMgr responsesWithControlMgr = new ResponsesWithControlMgr();
		FileUtilities fileUtil = new FileUtilities();
		HashMap<String, byte[]> hMapFile = new HashMap<String, byte[]>();
		String excelPath;
		
		try{
			//Formamos el nombre del fichero excel						
			String outputExcelName = excelName+"."+Constants.EXCEL_EXTENSION;
			hMapFile.put(outputExcelName, excelByteArray);
			PathItem pathItems = new PathItem();
			pathItems.loadHiAPathItembyReqNum(requestNumber);
			
			//Recuperamos el string DATE del nombre del fichero
			String pathDate = excelName.split("_")[5];
			pathItems.setDate(pathDate);
			
			excelPath = fileUtil.writeFilesToPathByPathType(PathConstants.PT_HIA_REC_PROCESADOS, hMapFile, pathItems);

			GeneratedExcelsDAO genExcelDao = new GeneratedExcelsDAO();
			genExcelDao.setGENERATED_EXCEL_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			responseId = responsesWithControlMgr.getResponseIdByResponseFilename(xmlFileName);
			genExcelDao.setRESPONSE_ID(responseId);
			
			genExcelDao.setGENERATED_EXCEL_NAME(outputExcelName);
			genExcelDao.setGENERATED_EXCEL_PATH(excelPath);			
			
			genExcelDao.insert(null, 0);
			
		}catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return generatedExcelId;		
	}
	
	
	/**
	 * Método para recuperar la lista de los ids de ficheros excel de las respuestas de petición seleccionada en el Grid.
	 * @param sentRequestPKId
	 * @return
	 * @throws RdhiManagerException
	 */
	public JSONArray getExcelListBySentRequestPKId(int sentRequestPKId) throws RdhiManagerException{
		
		CustomResponsesDAO customResponseDAO = new CustomResponsesDAO();
		CustomGeneratedExcelsDAO generatedExcelsDAO = new CustomGeneratedExcelsDAO();
		Vector beansResponses = new Vector();
		Vector beansExcel = new Vector();
		JSONArray jsonArray = new JSONArray();
		
		try{
			customResponseDAO.setSENT_REQUEST_PK_ID(sentRequestPKId);
			String queryResponses = customResponseDAO.getResponseIdFromRequestPKId();
			
			beansResponses = customResponseDAO.getVectorBeans(queryResponses, 0);
			List<Object> responsesList = Arrays.asList(beansResponses.toArray());			
			Iterator<Object> responseIterator = responsesList.iterator();
			//Por cada responseId recuperaremos su fichero excel asociado.
			while(responseIterator.hasNext()){
				ResponsesBean response = (ResponsesBean) responseIterator.next();
				
				//Por cada respuesta buscamos todos los adjuntos existentes y los agregamos a la lista
				generatedExcelsDAO.setRESPONSE_ID(response.getRESPONSE_ID());
				String queryExcel = generatedExcelsDAO.getExcelIdsFromResponseId();
				beansExcel = generatedExcelsDAO.getVectorBeans(queryExcel, 0);
				//Comprobamos si hemos recuperado registros
				if(!beansExcel.isEmpty()){
					GeneratedExcelsBean genExcelBean = (GeneratedExcelsBean) beansExcel.get(0);
					//Añadimos el id del excel a la lista.
					jsonArray.add(genExcelBean.getGENERATED_EXCEL_ID());
				}
			}
			
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return jsonArray;
	}
	
	
	/**
	 * Método que obtiene los ficheros excel generados a partir de la respuesta y los comprime en un zip ,
	 * el cual añadimos a la response para que el navegador active la descarga.
	 * @param request
	 * @param response
	 * @throws RdhiManagerException
	 */
	public void downloadExcelFilesFromResponses(HttpServletRequest request, HttpServletResponse response) throws RdhiManagerException{
				
		
		ArrayList<File> fileList= new ArrayList<File>();
		CustomGeneratedExcelsDAO generatedExcelsDAO = new CustomGeneratedExcelsDAO();
		ServletOutputStream sos = null;

		try{	
			String excelIdList =  Utiles.getParameter(request, "excelIdList");
			JSONArray jArray = (JSONArray) JSONSerializer.toJSON(excelIdList);
			String requestNumber = Utiles.getParameter(request, "requestNumber");
			
			Iterator<Integer> excelsIdIterator = jArray.iterator();
			Connection connection = null;
			BDproxyRDHI_RSP RSP = new BDproxyRDHI_RSP();
			connection = RSP.getConnection(0);
			
			while(excelsIdIterator.hasNext()){
				int excelId =  (Integer) excelsIdIterator.next();
				Utiles.log.infoLog("Obtenemos el excel id: "+excelId + " de la peticion "+ requestNumber);

				//Validamos que hayamos recuperado el id.
				if (excelId != 0) {
					generatedExcelsDAO.setGENERATED_EXCEL_ID(excelId);
					generatedExcelsDAO.select(connection, 0);
					
					if(generatedExcelsDAO.getRESPONSE_ID()!=0){		
						
						Utiles.log.infoLog("Leemos el fichero excel de la ruta recuperada de BBDD para añadirlo a la lista de descargas");
						
						//Añadimos el fichero a la lista que procesaremos posteriormente para generar el fichero .zip
						File excelFile = new File(generatedExcelsDAO.getGENERATED_EXCEL_PATH()+"/"+ generatedExcelsDAO.getGENERATED_EXCEL_NAME());
						fileList.add(excelFile);
					}
				}
			}	
			if (fileList.size() > 0) {

				// Crearemos un zip con un ZipOutputStream.
				Utiles.log.infoLog("Generamos el fichero ZIP con los ficheros excels");
				byte[] zip = convertirFicheroToZip(fileList);
				Utiles.log.infoLog("Generamos el fichero ZIP correctamente, enviando la respuesta al usuario...");

				// Devuelve la respuesta al usuario / navegador. El tipo
				// de contenido es el de "application/zip".
				// Se le pone como adjunto para que el navegador muestre
				// una ventana emergente para que el usuario lo almacene
				// donde desee.
				
				sos = response.getOutputStream();
				response.setContentType("application/zip");
				response.addHeader("Content-Disposition",
						"attachment; filename=" + requestNumber+ "_excel.zip");

				sos.write(zip);
				sos.flush();
			}			
			
		}catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			if(sos != null) {
				try {
					sos.close();
				} catch (IOException e) {
					errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
	}		
	/**
	 * Comprime el fichero dado con todos sus ficheros
	 */
	private byte[] convertirFicheroToZip(ArrayList<File> files)
			throws IOException {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		ZipOutputStream zos = null;
		FileInputStream fis = null;
		BufferedInputStream bis = null;
		try {
			zos = new ZipOutputStream(baos);
			byte bytes[] = new byte[2048];
			// Mejor nivel de compresion posible.
			zos.setLevel(9);
			for (File file : files) {
				try{
					fis = new FileInputStream(file);
					bis = new BufferedInputStream(fis);
		
					zos.putNextEntry(new ZipEntry(file.getName()));
		
					int bytesRead;
					while ((bytesRead = bis.read(bytes)) != -1) {
						zos.write(bytes, 0, bytesRead);
					}
				}catch(IOException e ){
					throw e;
				}finally {
					zos.closeEntry();
					if(bis != null) {
						bis.close();
					}
					if(fis != null) {
						fis.close();
					}
				}
			}
			zos.flush();
			baos.flush();
		}catch(IOException e) {
			throw e;
		}finally {
			baos.close();
			if(zos != null) {
				zos.close();
			}
		}
		return baos.toByteArray();
	}
	

}