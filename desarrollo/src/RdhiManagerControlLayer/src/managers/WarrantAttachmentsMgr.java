package managers;

import hibernateBeans.SentRequestsBean;
import hibernateBeans.WarrantAttachmentsBean;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantAttachmentsDAO;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.Blob;
import java.util.HashMap;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomWarrantAttachmentsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.local.LocalFileUtilities;

/**
 * 
 * Manager encargado de operaciones sobre la tabla WARRANTS_ATTACHMENTS
 *
 */
public class WarrantAttachmentsMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encarga de insertar un nuevo registro de warrant attachment en la tabla WARRANT_ATTACHMENTS
	 * 
	 * @param String fileContentHex64, String fileName
	 * @return
	 * @throws RdhiManagerException 
	 */
	public int insertWarrantAttachment(String fileContentHex64, String fileName) throws RdhiManagerException {
		
		int warrantAttachmentId = 0;

		try 
		{  	
			//Insertamos el Warrant Attachment en BD
			CustomWarrantAttachmentsDAO customWarrantAttachmentsDAO = new CustomWarrantAttachmentsDAO();
			warrantAttachmentId = customWarrantAttachmentsDAO.insertWarrantAttachments(fileContentHex64,fileName);				
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return warrantAttachmentId;
	}
	
	public byte[] readFilefromDatabase(Blob filecontent) throws RdhiManagerException {
		
		byte[] fileContentByteArray = null;

		try 
		{  	
			int blobLength = (int) filecontent.length();
			
			//Decodificamos el contenido ya que en la BBDD viene almacenado como Base64.
			//Lo decodificamos porque posteriormente el JAXB al hacer el marshal lo codifica automaticamente a Base64,
			// y por ello es necesario tenerlo en este punto sin codificar
			fileContentByteArray = Base64.decodeBase64(filecontent.getBytes(1, blobLength));
					
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return fileContentByteArray;
	}
	/**
	 * Metodo utilizado para poder extraer la ruta al fichero de un WARRANT_ATTACHMENT
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String getWarrantAttachmentPathByServletRequest(HttpServletRequest req) throws RdhiManagerException {
		try {
			CustomWarrantAttachmentsDAO customWarrantAttachmentsDAO = new CustomWarrantAttachmentsDAO();
			String warrant_id = Utiles.getParameter(req, "warrant_id");
			if(warrant_id == null || "".equals(warrant_id)) {
				throw new Exception("El campo de Archivo del Mandamiento debe contener el nombre de un mandamiento");
			}
			int WARRANT_ATTACHMENT_ID = (Integer.parseInt(warrant_id));
			
			customWarrantAttachmentsDAO.setWARRANT_ATTACHMENT_ID(WARRANT_ATTACHMENT_ID);
			customWarrantAttachmentsDAO.select(null, 0);
			
			if(customWarrantAttachmentsDAO.getWARRANT_ATTACHMENT_PATH() != null 
					&& customWarrantAttachmentsDAO.getWARRANT_FILENAME() != null){		
				
				Utiles.log.infoLog("Recuperamos el fichero de la ruta especificada");
				return customWarrantAttachmentsDAO.getWARRANT_ATTACHMENT_PATH()+""+customWarrantAttachmentsDAO.getWARRANT_FILENAME();
			}
			return null;
		}catch(Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo utilizado para poder extraer la ruta al fichero de un WARRANT_ATTACHMENT
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public File getWarrantAttachmentPathByRequestNumber(String req_num) throws RdhiManagerException {
		try {
			
			CustomSentRequestsDAO csrd = new CustomSentRequestsDAO();
			SentRequestsDAO srd = new SentRequestsDAO();
			SentRequestsBean srb = new SentRequestsBean();
			
			CustomWarrantAttachmentsDAO cWAttD = new CustomWarrantAttachmentsDAO();
			WarrantAttachmentsDAO wAttD = new WarrantAttachmentsDAO();
			WarrantAttachmentsBean wAttB = new WarrantAttachmentsBean();
			
			String query = csrd.getSelectFromRequestNumber(req_num);
			srb = (SentRequestsBean) srd.getBeanObject(query, 0);
			
						
			if(srb.getWARRANT_ATTACHMENT_ID()!=0){
				query = cWAttD.getSelectById(srb.getWARRANT_ATTACHMENT_ID());

				wAttB = (WarrantAttachmentsBean) wAttD.getBeanObject(query, 0);
				
				if(wAttB.getWARRANT_ATTACHMENT_PATH() != null && wAttB.getWARRANT_FILENAME() != null){		
					
					Utiles.log.infoLog("Recuperamos el fichero de la ruta especificada");
					return new File(wAttB.getWARRANT_ATTACHMENT_PATH()+""+wAttB.getWARRANT_FILENAME());
				}
			}
			return null;
			
		}catch(Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo utilizado para poder actualizar la ruta al fichero de un WARRANT_ATTACHMENT
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public void updateWarrantAttachmentPathByRequestNumber(String req_num,String filePath) throws RdhiManagerException {
		try {
			
			CustomSentRequestsDAO csrd = new CustomSentRequestsDAO();
			SentRequestsDAO srd = new SentRequestsDAO();
			SentRequestsBean srb = new SentRequestsBean();
			
			String query = csrd.getSelectFromRequestNumber(req_num);
			srb = (SentRequestsBean) srd.getBeanObject(query, 0);
			
			WarrantAttachmentsDAO warrantAttachmentsDAO = new CustomWarrantAttachmentsDAO();			

			warrantAttachmentsDAO.setWARRANT_ATTACHMENT_ID(srb.getWARRANT_ATTACHMENT_ID());
			warrantAttachmentsDAO.select(null, 0);
			
			warrantAttachmentsDAO.setWARRANT_ATTACHMENT_PATH(filePath);
			warrantAttachmentsDAO.update(null, 0);
			
		}catch(Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Metodo que descarga un Archivo de Mandamiento.
	 * @param request
	 * @param response
	 * @throws RdhiManagerException
	 */
	public void downloadWarrantAttachmentFile(HttpServletRequest request, HttpServletResponse response) throws RdhiManagerException {
		ServletOutputStream outputStream = null;
		try {
			String ruta = getWarrantAttachmentPathByServletRequest(request);
			if(ruta == null || "".equals(ruta)) {
				throw new Exception("No se ha podido obtener la ruta del Archivo del Mandamiento en el sistema de ficheros");
			}
			File warrantAttachment = new File(ruta);
			
			String extension = FilenameUtils.getExtension(warrantAttachment.getName());
			String fileBaseName = FilenameUtils.getBaseName(warrantAttachment.getName());
			
			byte[] pdfContentByteArray = FileUtils.readFileToByteArray(warrantAttachment);
			
			response.setContentLength(pdfContentByteArray.length);
			
			infoLog("Devolviendo Archivo del Mandamiento");

			//Devolvemos el contenido del PDF por pantalla.
			outputStream = response.getOutputStream();
			response.addHeader("Content-Disposition","attachment; filename= " + fileBaseName + "." + extension);
			response.setContentType("application/pdf");

			outputStream.write(pdfContentByteArray, 0, pdfContentByteArray.length);
			outputStream.flush();
			
		}catch(Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			if(outputStream != null) {
				try {
					outputStream.close();
				} catch (IOException e) {
					errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
	}
	
	/**
	 * Método para recuperar el contenido de un PDF del mandamiento de la ruta pasada por parámetro e incluirlo 
	 * en la response para que sea mostrado en el panel interpretado por el navegador. 
	 * @param request
	 * @param response
	 * @return
	 * @throws RdhiManagerException
	 */
	public byte[] getWarrantAttData(HttpServletRequest request, HttpServletResponse response) throws RdhiManagerException{

		try {
			String ruta = Utiles.getParameter(request, "ruta_PDF");
			FileUtilities fileUtil = new FileUtilities();
			
			String name = FilenameUtils.getName(ruta);
			String path = FilenameUtils.getFullPathNoEndSeparator(ruta);
			byte[] pdfContentByteArray = fileUtil.getFileContentByPath(path, name);
			
			infoLog("Devolviendo el contenido del Mandamiento como secuencia de caracteres");
			return pdfContentByteArray;
			
		}catch(Exception er){
			errorLog("Excepcion "+er.getClass().getName()+" en clase "+getManagerName()+": "+er.getMessage(),er);
			throw new RdhiManagerException(er.getMessage());
		}

		
	}

	/**
	 * Método que comprueba si existe el archivo del mandamiento que intentamos mostrar.
	 * @param request
	 * @param response
	 * @return
	 * @throws RdhiManagerException
	 */
	public String checkIfWarrantFileExist(HttpServletRequest request, HttpServletResponse response) throws RdhiManagerException{

		String rutaMandamiento = null;
		try {
			String ruta = getWarrantAttachmentPathByServletRequest(request);
			if(ruta == null || "".equals(ruta)) {
				throw new Exception("No se ha podido obtener la ruta del Archivo del Mandamiento en el sistema de ficheros");
			}

			File warrantAttachment = new File(ruta);

			byte[] pdfContentByteArray = FileUtils.readFileToByteArray(warrantAttachment);
			if(pdfContentByteArray.length>0){
				rutaMandamiento = ruta;
			}
			
			/*Codifiamos la ruta del mandamiento al pasarla como parametro para evitar errores con caracteres especiales 
			 * al recuperarlo para cargar el contenido.*/
			rutaMandamiento = URLEncoder.encode(rutaMandamiento, "UTF-8");
			
		}catch(Exception er){
			errorLog("Excepcion "+er.getClass().getName()+" en clase "+getManagerName()+": "+er.getMessage(),er);
			throw new RdhiManagerException(er.getMessage());
		}
		return rutaMandamiento;
	}	
	
	/**
	 * Método para actualizar la ruta de un mandamiento.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public int updateWarrantAttachmentPath(String warraAttachmentPath, int id) throws RdhiManagerException {
        
	    infoLog("Vamos a actualizar la ruta del Warrant Attachment " + id);

	    try 
	    {
	        CustomWarrantAttachmentsDAO customWarrantAttachmentsDAO = new CustomWarrantAttachmentsDAO();
	        int count = customWarrantAttachmentsDAO.updateWarrantAttachmentPath(warraAttachmentPath, id);
	        
	        return count;
	        
	    } 
	    catch (Exception e) 
	    {
	        Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	        throw new RdhiManagerException(e.getMessage());
	    }
	}
}