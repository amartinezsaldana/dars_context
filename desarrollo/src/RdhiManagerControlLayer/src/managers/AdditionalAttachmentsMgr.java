package managers;

import hibernateBeans.SentRequestsBean;
import hibernateDaos.SentRequestsDAO;
import hibernateRspWithControlBeans.AdditionalAttachmentsBean;
import hibernateRspWithControlBeans.ResponsesBean;
import hibernateRspWithControlDaos.AdditionalAttachmentsDAO;
import hibernateRspWithControlDaos.ResponsesDAO;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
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

import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.OmvConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomAdditionalAttachmentDAO;
import customDaos.CustomSentRequestsDAO;
import customDaos.WithControl.CustomResponsesDAO;
import dao.BDproxyRDHI_RSP;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.local.LocalFileUtilities;

public class AdditionalAttachmentsMgr extends AbstractMgr {
	
	/**
	 * Método para recuperar la lista de ficheros adjuntos de la petición seleccionada en el Grid.
	 * @param sentRequestPKId
	 * @return
	 * @throws RdhiManagerException
	 */
	public JSONArray getAttachMentListBySentRequestPKId(int sentRequestPKId) throws RdhiManagerException{
		
		CustomResponsesDAO customResponseDAO = new CustomResponsesDAO();
		//Ya que vamos a recuperar los adjuntos de las respuestas, los dao que tenemos que utilizar son los rspDAOs
		AdditionalAttachmentsDAO attachmentDAO = new AdditionalAttachmentsDAO();
		customDaos.WithControl.CustomAdditionalAttachmentDAO customAttachmentDAO = new customDaos.WithControl.CustomAdditionalAttachmentDAO();

		Vector beansResponses = new Vector();
		Vector beansAttachment = new Vector();
		JSONArray jsonArray = new JSONArray();
		
		try{
			customResponseDAO.setSENT_REQUEST_PK_ID(sentRequestPKId);
			String queryResponses = customResponseDAO.getResponseIdFromRequestPKId();
			
			beansResponses = customResponseDAO.getVectorBeans(queryResponses, 0);
			//Procesamos la lista de responses obtenidas para recuperar lso responses_id
			List<Object> responsesList = Arrays.asList(beansResponses.toArray());			
			Iterator<Object> responseIterator = responsesList.iterator();
			//Por cada responseId recuperaremos los attachment asociados y los añadiremos a una lista
			while(responseIterator.hasNext()){
				ResponsesBean response = (ResponsesBean) responseIterator.next();
				
				//Por cada respuesta buscamos todos los adjuntos existentes y los agregamos a la lista
				customAttachmentDAO.setRESPONSE_ID(response.getRESPONSE_ID());
				String queryAttachMent = customAttachmentDAO.getAttachmentIdFromResponseId();
				beansAttachment = attachmentDAO.getVectorBeans(queryAttachMent, 0);
				
				List<Object> attachmenttList = Arrays.asList(beansAttachment.toArray());			
				Iterator<Object> attachmentIterator = attachmenttList.iterator();
				
				while(attachmentIterator.hasNext()){
					AdditionalAttachmentsBean attachBean = (AdditionalAttachmentsBean) attachmentIterator.next();
					jsonArray.add(attachBean.getADDITIONAL_ATTACHMENT_ID());
				}
			}
			
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return jsonArray;
	}
	

	/**
	 * Método que obtiene los ficheros adjuntos de BBDD y los comprime en un zip con una jerarquia de carpetas,
	 * el cúal añadimos a la response para que el navegador active la descarga.
	 * @param request
	 * @param response
	 * @throws RdhiManagerException
	 * @throws SQLException 
	 */
	public void downloadAddittionalAttachmentsFromResponses(HttpServletRequest request, HttpServletResponse response) throws RdhiManagerException, SQLException{
				
		/*Array compuesto de un array de objetos que contendra en la posicion 0 el String que formará el directorio 
		  de la carpeta y en la posicion 1 el fichero adjunto a generar en el zip */
		ArrayList<ArrayList<Object>> filesPairList= new ArrayList<ArrayList<Object>>();
		ResponsesDAO respDAO = new ResponsesDAO();
		AdditionalAttachmentsDAO additionalAttDAO = new AdditionalAttachmentsDAO();
		Connection connection = null;
		try{	
			String attachmentsIdList =  Utiles.getParameter(request, "attachmentsIdList");
			JSONArray jArray = (JSONArray) JSONSerializer.toJSON(attachmentsIdList);
			String requestNumber = Utiles.getParameter(request, "requestNumber");
			
			Iterator<Integer> attachmentsIdIterator = jArray.iterator();
			BDproxyRDHI_RSP RSP = new BDproxyRDHI_RSP();
			connection = RSP.getConnection(0);
			
			//Variable contador para las rutas de las carpetas de los adjuntos dentro del fichero zip generado.
			int adjCont = 0;
			
			while(attachmentsIdIterator.hasNext()){
				ArrayList<Object> pairList = new ArrayList<Object>();
				int attachmentId =  (Integer) attachmentsIdIterator.next();
				Utiles.log.infoLog("Obtenemos el AdditionalAttachment id "+attachmentId + " de la peticion "+ requestNumber);

				// Si nos encontramos con que no tiene ningun fichero adjunto
				// indicaremos al usuario este suceso.
				if (attachmentId != 0) {
					additionalAttDAO.setADDITIONAL_ATTACHMENT_ID(attachmentId);
					additionalAttDAO.select(connection, 0);
					
					if(additionalAttDAO.getRESPONSE_ID()!=0){		
						
						respDAO.setRESPONSE_ID(additionalAttDAO.getRESPONSE_ID());
						respDAO.select(connection,0);
						
						//Utilizaremos el nombre del fichero de la respuesta para generar una carpeta según corresponda.
						//String dirName = FilenameUtils.getBaseName(respDAO.getRESPONSE_FILENAME());					
						String dirName = FilenameUtils.getBaseName(respDAO.getRESPONSE_FILENAME());
						/**incrementamos el contador*/
						adjCont++;
						/*Para evitar error en caso de que haya más de un fichero adjunto recibido con el mismo nombre, organizaremos los adjuntos
						en carpetas tal que Adjunto_1,Adjunto_2....*/
						dirName += "/Adjunto_"+adjCont;
						pairList.add(dirName);
						
						Utiles.log.infoLog("Recuperamos el fichero de la ruta especificada");
						File attachFile = new File(additionalAttDAO.getADDITIONAL_ATTACHMENT_PATH()+"/"+additionalAttDAO.getADDITIONAL_ATTACHMENT_FILENAME());
						pairList.add(attachFile);
						
					}
					filesPairList.add(pairList);
				}
			}	
				byte[] zip = new byte[2048];
				FileUtilities fileUtil = new FileUtilities();
				if (filesPairList != null && filesPairList.size() > 1) {

					// Crearemos un zip con un ZipOutputStream.
					Utiles.log.infoLog("Generamos el fichero ZIP con el fichero de Informacion Adicional");
					zip = convertirFicheroToZip(filesPairList);
					Utiles.log.infoLog("Generamos el fichero ZIP correctamente, enviando la respuesta al usuario...");

					writeFileOnResponse(response, requestNumber, zip);
					
				}else if (filesPairList != null && filesPairList.size() == 1){
					ArrayList<Object> data = filesPairList.get(0);
					File file = (File) data.get(1);
					String fileName = FilenameUtils.getName(file.getPath());
					if(fileName.contains(OmvConstants.ZIP_EXTENSION)){
						zip = fileUtil.getFileContentByPath(FilenameUtils.getFullPath(file.getPath()) ,FilenameUtils.getName(file.getPath()));
					}else{
						zip = convertirFicheroToZip(filesPairList);
					}
										
					writeFileOnResponse(response, requestNumber, zip);
				}
				
			
		}catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Comprime el fichero dado con todos sus ficheros
	 */
	private byte[] convertirFicheroToZip(ArrayList<ArrayList<Object>> filesPairList)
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
			for (ArrayList<Object> data : filesPairList){

				try {
					//Nombre del fichero de la respuesta
					String dir = (String) data.get(0);
					//Fichero adjunto recuperado de BBDD
					File file = (File) data.get(1);


					fis = new FileInputStream(file);
					bis = new BufferedInputStream(fis);

					zos.putNextEntry(new ZipEntry(dir+"/"+ file.getName()));

					int bytesRead;
					while ((bytesRead = bis.read(bytes)) != -1) {
						zos.write(bytes, 0, bytesRead);
					}

				}catch(IOException e) {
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
	
	/**
	 * Método para escribir un fichero en la response para la descarga del mismo.
	 * @param response
	 * @param requestNumber
	 * @param file
	 * @throws Exception
	 */
	private void writeFileOnResponse(HttpServletResponse response,String requestNumber, byte[] file) throws RdhiManagerException{
		
		// Devuelve la respuesta al usuario / navegador. El tipo
		// de contenido es el de "application/zip".
		// Se le pone como adjunto para que el navegador muestre
		// una ventana emergente para que el usuario lo almacene
		// donde desee.
		try{
			ServletOutputStream sos = response.getOutputStream();
			response.setContentType("application/zip");
			response.addHeader("Content-Disposition",
					"attachment; filename=" + requestNumber+ ".zip");

			sos.write(file);
			sos.flush();
			sos.close();
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo utilizado para poder extraer la ruta al fichero de un ADDITIONAL_ATTACHMENT
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public File getAdditionalAttachmentPathByRequestNumber(String req_num) throws RdhiManagerException {
		try {
			
			CustomSentRequestsDAO csrd = new CustomSentRequestsDAO();
			SentRequestsDAO srd = new SentRequestsDAO();
			SentRequestsBean srb = new SentRequestsBean();
			
			customDaos.CustomAdditionalAttachmentDAO cAAttD = new customDaos.CustomAdditionalAttachmentDAO();
			hibernateDaos.AdditionalAttachmentsDAO aAttD = new hibernateDaos.AdditionalAttachmentsDAO();
			hibernateBeans.AdditionalAttachmentsBean aAttB = new hibernateBeans.AdditionalAttachmentsBean();
			
			String query = csrd.getSelectFromRequestNumber(req_num);
			srb = (SentRequestsBean) srd.getBeanObject(query, 0);
			
						
			if(srb.getADDITIONAL_ATTACHMENT_ID()!=0){
				query = cAAttD.getSelectById(srb.getADDITIONAL_ATTACHMENT_ID());

				aAttB = (hibernateBeans.AdditionalAttachmentsBean) aAttD.getBeanObject(query, 0);
				
				if(aAttB.getADDITIONAL_ATTACHMENT_PATH() != null && aAttB.getADDITIONAL_ATTACHMENT_FILENAME() != null){		
					
					Utiles.log.infoLog("Recuperamos el fichero de la ruta especificada");
					return new File(aAttB.getADDITIONAL_ATTACHMENT_PATH()+""+aAttB.getADDITIONAL_ATTACHMENT_FILENAME());
				}
			}
			return null;
		}catch(Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo utilizado para poder actualizar la ruta al fichero de un ADDITIONAL_ATTACHMENT
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public void updateAdditionalAttachmentPathByRequestNumber(String req_num,String filePath) throws RdhiManagerException {
		try {
			
			CustomSentRequestsDAO csrd = new CustomSentRequestsDAO();
			SentRequestsDAO srd = new SentRequestsDAO();
			SentRequestsBean srb = new SentRequestsBean();
			
			String query = csrd.getSelectFromRequestNumber(req_num);
			srb = (SentRequestsBean) srd.getBeanObject(query, 0);
			hibernateDaos.AdditionalAttachmentsDAO aAttD = new hibernateDaos.AdditionalAttachmentsDAO();			

			aAttD.setADDITIONAL_ATTACHMENT_ID(srb.getADDITIONAL_ATTACHMENT_ID());
			aAttD.select(null, 0);
			
			aAttD.setADDITIONAL_ATTACHMENT_PATH(filePath);
			aAttD.update(null, 0);
			
		}catch(Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	public void downloadAdditionalAttachmentFile (HttpServletRequest request, HttpServletResponse response) throws RdhiManagerException {
		
		CustomAdditionalAttachmentDAO customAdditionalAttach = new CustomAdditionalAttachmentDAO();
		hibernateBeans.AdditionalAttachmentsBean beans = null;
		ServletOutputStream sos = null;
		try{	
			int additionalAttachmentId =  Utiles.getParameterInt(request, "additionalAttachmentId");

			Utiles.log.infoLog("Obtenemos el id del adjunto para descargar desde la aplicación: "+additionalAttachmentId + " de la peticion ");

			//Validamos que hayamos recuperado el id.
			if (additionalAttachmentId != 0) {
				String query = customAdditionalAttach.getSelectById(additionalAttachmentId);
				beans = (hibernateBeans.AdditionalAttachmentsBean) customAdditionalAttach.getBeanObject(query, 0);
			}
			
			byte[] fileContent = LocalFileUtilities.getFileContentByLocalPath(beans.getADDITIONAL_ATTACHMENT_PATH(), beans.getADDITIONAL_ATTACHMENT_FILENAME());
			String responseContentType = "";
			String extension = FilenameUtils.getExtension(beans.getADDITIONAL_ATTACHMENT_FILENAME()).toLowerCase();
	
			Utiles.log.infoLog("Comprobamos la extensión del fichero a descargar");
			if (Constants.MIMETYPES_PDF.equals(extension)) {
				responseContentType = "application/pdf";
			} else if (Constants.MIMETYPES_JPG.equals(extension)) {
				responseContentType = "image/jpeg";
			} else if (Constants.MIMETYPES_JPEG.equals(extension)) {
				responseContentType = "image/jpeg";
			} else if (Constants.MIMETYPES_PNG.equals(extension)) {
				responseContentType = "image/png";
			} else if (Constants.MIMETYPES_TXT.equals(extension)) {
				responseContentType = "text/plain";
			} else if (Constants.MIMETYPES_XLS.equals(extension)) {
				responseContentType = "application/excel";
			} else if (Constants.MIMETYPES_XLSX.equals(extension)) {
				responseContentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
			} else if (Constants.MIMETYPES_DOC.equals(extension)) {
				responseContentType = "application/msword";
			} else if (Constants.MIMETYPES_DOCX.equals(extension)) {
				responseContentType = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
			} else {
				//El octet-stream sirve para descargar archivos de forma generica.
				responseContentType = "application/octet-stream";
			}

			// Devuelve la respuesta al usuario / navegador. El tipo
			// de contenido es el de "application/zip".
			// Se le pone como adjunto para que el navegador muestre
			// una ventana emergente para que el usuario lo almacene
			// donde desee.
			
			sos = response.getOutputStream();
			response.setContentType(responseContentType);
			response.addHeader("Content-Disposition",
					"attachment; filename= " + beans.getADDITIONAL_ATTACHMENT_FILENAME());

			sos.write(fileContent);
			sos.flush();
		}
		catch (Exception e) 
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
	 * Método para borrar los adjuntos pasados en la request tanto del sistema de ficheros como de BBDD.
	 * @param request
	 * @throws RdhiManagerException
	 * @throws IOException 
	 */
	public void deleteAdditionalAttachmentFiles (int attachmntId) throws RdhiManagerException, IOException {
		try{
			FileUtilities fileUtil = new FileUtilities();
			
			if(attachmntId !=0){
				hibernateDaos.AdditionalAttachmentsDAO aAttDao = new hibernateDaos.AdditionalAttachmentsDAO();
				aAttDao.setADDITIONAL_ATTACHMENT_ID(attachmntId);
				aAttDao.select(null,0);
				fileUtil.deleteLocalFile(aAttDao.getADDITIONAL_ATTACHMENT_PATH(), aAttDao.getADDITIONAL_ATTACHMENT_FILENAME());
				aAttDao.delete(null, 0);
			}
			
		}catch(RdhiDAOException daoEx){
			errorLog("Excepcion "+daoEx.getClass().getName()+" en clase "+getManagerName()+": "+daoEx.getMessage(),daoEx);
			throw new RdhiManagerException(daoEx.getMessage());
		} catch (IOException ioEx) {
			errorLog("Excepcion "+ioEx.getClass().getName()+" en clase "+getManagerName()+": "+ioEx.getMessage(),ioEx);
			throw new IOException(ioEx.getMessage());
		} catch (Exception ex) {
			errorLog("Excepcion "+ex.getClass().getName()+" en clase "+getManagerName()+": "+ex.getMessage(),ex);
			throw new RdhiManagerException(ex.getMessage());
		}
	}
	
	/**
	 * Método para actualizar la ruta de un fichero de Informacion Adicional.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public int updateAdditionalAttachmentPath(String additionalAttachment, int id) throws RdhiManagerException {
        
	    infoLog("Vamos a actualizar la ruta del Additional Attachment " + id);

	    try 
	    {
	        CustomAdditionalAttachmentDAO customAdditionalAttachmentDAO = new CustomAdditionalAttachmentDAO();
	        int count = customAdditionalAttachmentDAO.updateAdditionalAttachmentPath(additionalAttachment, id);
	        
	        return count;
	        
	    } 
	    catch (Exception e) 
	    {
	        Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	        throw new RdhiManagerException(e.getMessage());
	    }
	} 
}
