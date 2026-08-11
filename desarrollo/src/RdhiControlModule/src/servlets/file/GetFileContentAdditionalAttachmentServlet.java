package servlets.file;

import files.FileUtilities;
import files.PathItem;
import hibernateDaos.AdditionalAttachmentsDAO;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.AdditionalAttachmentsMgr;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;

import utilities.ObjectSerializer;
import utilities.constants.PathConstants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;


/**
 * Servlet implementation class GetFileContentAdditionalAttachmentServlet
 */

public class GetFileContentAdditionalAttachmentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		byte[] fileinBytes = null;
	
		FileUtilities fileUtil = new FileUtilities();
		PathItem pathItems = new PathItem();
		HashMap<String, byte[]> hMapFile = new HashMap<String, byte[]>();
		String fileName = null,attachmentPath,month,day;
		
		try{

//			 Creamos un nuevo DiskFileItemFactory, que gestiona la configuracion relacionada con la subida del fichero
			DiskFileItemFactory factory = new DiskFileItemFactory();
			
//			Creamos la clase para cargar el fichero
			ServletFileUpload upload = new ServletFileUpload(factory);
			/* ticket: 0002378: Problema con la codificación de adjuntos y pdf de mandamiento al incluir carácteres especiales en el nombre.*/
			upload.setHeaderEncoding("UTF-8");
//			 Obtenemos todos los items que vienen en la ServletRequest
			List<FileItem> items = upload.parseRequest(req);
			
			//Definimos un additionalAttachmentDAO para realizar el insert en BBDD
			AdditionalAttachmentsDAO additionalAttachmentsDAO = new AdditionalAttachmentsDAO();
			
//			 Iteramos todos los items y nos quedamos con el nombre del fichero y el fichero en bytes
			Iterator<FileItem> iter = items.iterator();
			while (iter.hasNext()) {
				
			    FileItem item = iter.next();
			    
			    fileName = FilenameUtils.getName(item.getName());    
	    	    fileinBytes = IOUtils.toByteArray(item.getInputStream());
	    	    hMapFile.put(fileName, fileinBytes);
			}
			
// ESTE METODO SOLO SIRVE CON TOMCAT 7 -- SERVLET 3.0
//			for (Part part : req.getParts()) {
//				
//				fileName = UtilesServlet.extractFileName(part);
//				
//				BASE64Decoder decoder = new BASE64Decoder();
//				BASE64Encoder encoder = new BASE64Encoder();
//
//				byte[] fileinBytes = UtilesServlet.readFile(part.getInputStream());
//			  
//				//Transformamos el contenido del file al formato base64Binary
//				fileContentHex64 = Base64.encodeBase64String(fileinBytes);
//			  
////				//Decodificamos el contenido del file del formato base64Binary a un array de bytes		  
////				byte[] fileVuelta = Base64.decodeBase64(fileContentHex64);
////			  
////				OutputStream outBrowser = null;					  
////				FileOutputStream outFile = new FileOutputStream("C:/157.file");
////			  
////				//Guardamos el archivo file en la ruta
////				outFile.write(fileVuelta);
////				outFile.flush();
////				outFile.close();
//			  
//				//Hacemos que en el navegador se nos pida si queremos abrir o guardar el fichero
////				res.setContentType("application/file");
////				res.addHeader("Content-Disposition", "attachment; filename=" + fileFileName);
////				res.getOutputStream().write(fileVuelta);
////				res.getOutputStream().flush();
////				res.getOutputStream().close();
//			         			     		
//			}
			
			Calendar a = Calendar.getInstance();
			
			/*Construimos el aNo*/
			pathItems.setYear(Integer.toString(a.get(Calendar.YEAR)));
			
			/* Construimos el mes del Adjunto */
			String monthString = Integer.toString(a.get(Calendar.MONTH)+1);
			if (monthString.length() == 1){
				month = StringUtils.leftPad(monthString, 2, "0");
			} else {
				month = monthString;
			}
			pathItems.setMonth(month);
			
			/* Construimos el dia del Adjunto */
			String diaString = Integer.toString(a.get(Calendar.DAY_OF_MONTH));
			if (diaString.length() == 1){
				day = StringUtils.leftPad(diaString, 2, "0");
			} else {
				day = diaString;
			}
			pathItems.setDay(day);
			
			additionalAttachmentsDAO.setADDITIONAL_ATTACHMENT_FILENAME(fileName);
			int additionalAttachmentId = additionalAttachmentsDAO.insert(null, 0);
			
			pathItems.setId(String.valueOf(additionalAttachmentId));
			
			attachmentPath = fileUtil.writeFilesToPathByPathType(PathConstants.PT_HIA_ENV_ADJUNTOS_DEFECTO, hMapFile, pathItems);
			
			additionalAttachmentsDAO.setADDITIONAL_ATTACHMENT_PATH(attachmentPath);
	
			//Actualizamos la BBDD con la el ADDITIONAL_ATTACHMENT_PATH
			AdditionalAttachmentsMgr additionalAttachmentsMgr = new AdditionalAttachmentsMgr();
			additionalAttachmentsMgr.updateAdditionalAttachmentPath(attachmentPath, additionalAttachmentId);
			
			Parametro paramAdditionalAttachmentId = new Parametro("additionalAttachmentId", additionalAttachmentId);
			ret.addParametro(paramAdditionalAttachmentId);
			
			Parametro paramAdditionalAttachmentFileName = new Parametro("additionalAttachmentFileName", fileName);
			ret.addParametro(paramAdditionalAttachmentFileName);
		
			ret.setSuccess(true);
			
		}catch (Exception e){
			
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al cargar Additional Attachment");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al cargar Additional Attachment -- "+ e.getMessage(),e);
			
		}
		
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}