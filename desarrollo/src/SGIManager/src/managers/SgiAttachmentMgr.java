package managers;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import files.PathItem;
import files.SgiFileUtilities;
import files.local.LocalFileUtilities;
import hibernateBeans.IncAttachmentsBean;
import hibernateDAOs.IncAttachmentTypesDAO;
import hibernateDAOs.IncAttachmentsDAO;
import hibernateDAOs.IncidencesDAO;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

import customBeans.CustomIncBean;
import customDAOs.CustomIncAttachmentDAO;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.PathConstants;
import utilities.constants.SgiConstants;
import utilities.manager.AbstractMgr;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Clase que contiene los metodos para la gestion de los ajduntos de las incidencias.
 * En esta clase los metodos devuelven excepciones de tipo Exception, menos la comprobacion del tipo de fichero, para diferenciar
 * que clase de error estamos tratando.
 * @author DARS
 *
 */
public class SgiAttachmentMgr extends AbstractMgr {

	/***********************/
	/****UPLOAD ATTACH******/
	/***********************/

	@SuppressWarnings("finally")
	public Respuesta uploadFile(HttpServletRequest req, Respuesta response) throws Exception{

		try{
			String fileName = null;
			byte[] fileinBytes = null;
			SgiFileUtilities fileUtil = new SgiFileUtilities();
			PathItem pathItems = new PathItem();
			HashMap<String, byte[]> hMapFile = new HashMap<String, byte[]>();
			String attachPath= null;

			//Creamos un nuevo DiskFileItemFactory, que gestiona la configuracion relacionada con la subida del fichero
			DiskFileItemFactory factory = new DiskFileItemFactory();

			//Creamos la clase para cargar el fichero
			ServletFileUpload upload = new ServletFileUpload(factory);
			/* ticket: 0002378: Problema con la codificación de adjuntos al incluir carácteres especiales en el nombre.*/
			upload.setHeaderEncoding("UTF-8");
			//Obtenemos todos los items que vienen en la ServletRequest
			List<FileItem> items = upload.parseRequest(req);

			//Iteramos todos los items y nos quedamos con el nombre del fichero y el fichero en bytes
			Iterator<FileItem> iter = items.iterator();
			while (iter.hasNext()) {

				FileItem item = iter.next();
				//Comprobamos que el Adjunto tenga un formato soportado
				checkFileExtension(FilenameUtils.getExtension(item.getName()), response);
				//Comprobamos la longitud del fichero
				fileName = FilenameUtils.getName(item.getName());
				fileinBytes = IOUtils.toByteArray(item.getInputStream());

				hMapFile.put(fileName, fileinBytes);

			}

			/*Parte de código para sustituir los valos de la ruta en MAYUSCULA por los datos correspondientes*/
			Calendar calend = Calendar.getInstance();

			//Definicion de los pathitems
			pathItems.setDate(Utiles.formatDateToMil(calend.getTime()));
			attachPath = fileUtil.writeFilesToPathByPathType(PathConstants.PT_SGI_ADJUNTOS_DEFECTO, hMapFile, pathItems);

			//Insertamos el adjunto en BBDD.
			//Por defecto el attachType sera 1, ya que hasta que nose complete la accion el adjunto no estará relacionado con la incidencia
			//Una vez se cree la incidencia se modificaran el ususario y el codGrupo al mover los ficheros con los datos del usuario/grupo que crea la incidencia.
			int id = insertAttachment(fileName, attachPath, 1, "N/A", "N/A");

			//Añadimos el item insertado en BBDD como parametro para añadirlo al grid de adjuntos de la incidencia.
			IncAttachmentsBean attachBean = getAttachmentData(id);
			String jsonStr = ObjectSerializer.BeanToJSON(attachBean);
			Parametro param = new Parametro("bean", jsonStr);
			response.addParametro(param);
			response.setSuccess(true);

		}catch(RdhiManagerException e){
			//Controlamos la excepcion de extension de fichero no válida
			response.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			response.addParametro(param);
			errorLog("Error controlado en clase "+this.getManagerName()+" al subir el adjunto de la incidencia -- "+ e.getMessage(), e);
		}
		catch(Exception e){
			response.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al añadir el adjunto de la incidencia: ");
			response.addParametro(param);
			throw new Exception(e.getMessage());
		}finally{
			return response;
		}

	}

	/***********************/
	/******LOAD DATA********/
	/***********************/

	/**
	 * Método para recuperar los datos de un adjunto.
	 * @param id
	 * @return
	 * @throws Exception
	 */
	public IncAttachmentsBean getAttachmentData (int id) throws Exception{

		IncAttachmentsBean attachBean = new IncAttachmentsBean();
		try{
			IncAttachmentsDAO attachDao = new IncAttachmentsDAO();

			attachDao.setATTACH_PK_ID(id);
			attachBean = (IncAttachmentsBean) attachDao.SelectData(attachBean);

		}catch(RdhiDAOException e){
			throw new Exception(e.getMessage());
		}catch(Exception e){
			throw new Exception(e.getMessage());
		}

		return attachBean;
	}

	/**
	 * Método para insertar el adjunto en BBDD.
	 * @param fileName
	 * @param attachPath
	 * @return
	 * @throws Exception
	 */
	public int insertAttachment(String fileName, String attachPath, int attachType, String user, String codGrupo)throws Exception{

		int attachId = 0;
		IncAttachmentsDAO attachDao = new IncAttachmentsDAO();
		try{
			attachDao.setATTACH_FILE_NAME(fileName);
			attachDao.setATTACH_PATH(attachPath);
			attachDao.setATTACH_TYPE_ID(attachType);
			attachDao.setATTACH_USER_CODE(user);
			attachDao.setATTACH_COD_GRUPO(codGrupo);

			attachId = attachDao.InsertData();

		}catch(RdhiDAOException e){
			throw new Exception(e.getMessage());
		}catch(Exception e){
			throw new Exception(e.getMessage());
		}

		return attachId;
	}

	/***********************/
	/****** DELETE *********/
	/***********************/
	public void destroyAttachmentFromSystem(HttpServletRequest req)throws RdhiManagerException{
		int attachPkId = 0;
		try{
			attachPkId = Utiles.getParameterInt(req, "attach_pk_id");

			deleteAttachmentFile(attachPkId);
			deleteAttachment(attachPkId);

		}catch(RdhiManagerException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Metodo para borrar un adjunto de una incidencia de la ruta
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void deleteAttachmentFile(int attachPkId)throws RdhiManagerException{

		try{
			IncAttachmentsDAO attachDao = new IncAttachmentsDAO();
			IncAttachmentsBean attachBean = new IncAttachmentsBean();
			SgiFileUtilities fileUtil = new SgiFileUtilities();
			
			attachDao.setATTACH_PK_ID(attachPkId);
			attachBean = (IncAttachmentsBean) attachDao.SelectData(attachBean);
			/*Borramos el fichero*/
			infoLog("Borrando adjunto de la incidencia " + attachBean.getATTACH_FILE_NAME());

			fileUtil.deleteLocalFile(attachBean.getATTACH_PATH(), attachBean.getATTACH_FILE_NAME());
			/*Borramos el directorio padre que contenia el fichero*/
			File fileDir = new File(attachBean.getATTACH_PATH()+ attachBean.getATTACH_FILE_NAME());
			fileUtil.deleteEmptyDirectory(fileDir.getParentFile());

		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}


	/**
	 * Método para borrar un adjunto de la BBDD
	 * @param id
	 * @throws Exception
	 */
	public void deleteAttachment(int pkId) throws Exception{
		try{
			infoLog("Borrando adjunto de la incidencia de base de datos");
			IncAttachmentsDAO attachDao = new IncAttachmentsDAO();
			attachDao.setATTACH_PK_ID(pkId);
			attachDao.deleteData();

		}catch(RdhiDAOException e){
			throw new Exception(e.getMessage());
		}catch(Exception e){
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Metodo para comparar si la extension del fichero es válida y en caso de no serlo devuelve una excepcion.
	 * @param extension
	 * @throws Exception
	 */
	private static void checkFileExtension(String extension, Respuesta response) throws RdhiManagerException,Exception{

		String[] array = Utiles.readConfig(Constants.EXTENSION_LIST_PROPERTY, "DwmsConfig").split(","); 
		List<String> listaExtensionesSoportadas = Arrays.asList(array);

		if(!listaExtensionesSoportadas.contains(extension)){
			throw new RdhiManagerException("El Archivo adjunto debe tener formato .pdf, .txt o .rtf");
		}
	}


	/*DESCARGA DE FICHEROS DE LA INCIDENCIA*/
	public void downloadAdditionalAttachmentFile (HttpServletRequest request, HttpServletResponse response) throws RdhiManagerException {

		ServletOutputStream sos = null;
		int attachPkId = 0;
		try{	
			attachPkId =  Utiles.getParameterInt(request, "attach_pk_id", 0);
			Utiles.log.infoLog("Recuperamos el adjunto con el id: "+attachPkId);
			//Rcuperamos los datos del adjunto.
			IncAttachmentsBean attachBean = getAttachmentData(attachPkId);

			String fileName = attachBean.getATTACH_FILE_NAME();
			byte[] fileContent = LocalFileUtilities.getFileContentByLocalPath(attachBean.getATTACH_PATH(), fileName);
			String responseContentType = "";
			String extension = FilenameUtils.getExtension(fileName);
			//String fileBaseName = FilenameUtils.getBaseName(fileName);

			if (Constants.MIMETYPES_PDF.equals(extension)) {
				responseContentType = "application/pdf";
			}
			//			else if (Constants.MIMETYPES_JPG.equals(extension)) {
			//				responseContentType = "image/jpeg";
			//			}
			//			else if (Constants.MIMETYPES_JPEG.equals(extension)) {
			//				responseContentType = "image/jpeg";
			//			} 
			//			else if (Constants.MIMETYPES_PNG.equals(extension)) {
			//				responseContentType = "image/png";
			//			} 
			else if (Constants.MIMETYPES_TXT.equals(extension)) {
				responseContentType = "text/plain";
			} 
			//			else if (Constants.MIMETYPES_XLS.equals(extension)) {
			//				responseContentType = "application/excel";
			//			} 
			//			else if (Constants.MIMETYPES_XLSX.equals(extension)) {
			//				responseContentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
			//			}
			else if (Constants.MIMETYPES_DOC.equals(extension) || Constants.RTS_EXTENSION.equals(extension)) {
				responseContentType = "application/msword";
			} else if (Constants.MIMETYPES_DOCX.equals(extension)) {
				responseContentType = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
			} 
			//			else {
			//				extension = "zip";
			//				responseContentType = "application/zip";
			//			}
			else {
				//El octet-stream sirve para descargar archivos de forma generica.
				responseContentType = "application/octet-stream";
			}
			response.setContentLength(fileContent.length);

			// Devuelve la respuesta al usuario / navegador. El tipo
			// Se le pone como adjunto para que el navegador muestre
			// una ventana emergente para que el usuario lo almacene
			// donde desee.
			sos = response.getOutputStream();
			response.setContentType(responseContentType);
//			response.addHeader("Content-Disposition",
//					"attachment; filename= " + fileBaseName + "." + extension);
			response.addHeader("Content-Disposition",
					"attachment; filename= " + fileName);

			sos.write(fileContent, 0, fileContent.length);
			sos.flush();
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+"Error al descargar el adjunto con id: "+attachPkId,e);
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
	 * Metodo para recuperar todos los tipos de adjuntos con la fecha más reicente de una determinada incidencia.
	 * Esta carga es necesaria para la carga inicial de los datos del formulario.
	 * @param incId
	 * @return
	 * @throws RdhiManagerException
	 */
	public CustomIncBean loadIncAttachIds(CustomIncBean custBean)throws RdhiManagerException{

		try{
			CustomIncAttachmentDAO custAttachDaoReject = new CustomIncAttachmentDAO();

			//Mapeamos los bindParam en el DAO
			custAttachDaoReject.setINC_ID(custBean.getINC_PK_ID());
			//Recuperamos los datos del adjunto de rechazo
			custAttachDaoReject.setATTACH_TYPE_ID(SgiConstants.INC_ATTACH_TYPE_REJECT);
			custAttachDaoReject = (CustomIncAttachmentDAO) custAttachDaoReject.selectObjectFromDAO(custAttachDaoReject.getQueryAttachmentByType(), custAttachDaoReject);
			/*Seteamos los datos aunque vengan vacios, no supondra un problema ya que tendran valor 0 y "" respectivamente y en 
			 * formulario no deberian verse estos valores*/
			custBean.setINC_REJECT_ATTACH_ID(custAttachDaoReject.getATTACH_PK_ID());
			custBean.setINC_REJECT_FILE(custAttachDaoReject.getATTACH_FILE_NAME());

			//Recuperamos los datos del adjunto de cierre
			CustomIncAttachmentDAO custAttachDaoClose = new CustomIncAttachmentDAO();
			custAttachDaoClose.setINC_ID(custBean.getINC_PK_ID());
			custAttachDaoClose.setATTACH_TYPE_ID(SgiConstants.INC_ATTACH_TYPE_CLOSE);
			custAttachDaoClose = (CustomIncAttachmentDAO) custAttachDaoClose.selectObjectFromDAO(custAttachDaoClose.getQueryAttachmentByType(), custAttachDaoClose);
			/*Seteamos los datos aunque vengan vacios, no supondra un problema ya que tendran valor 0 y "" respectivamente y en 
			 * formulario no deberian verse estos valores*/
			custBean.setINC_CLOSE_ATTACH_ID(custAttachDaoClose.getATTACH_PK_ID());
			custBean.setINC_CLOSE_FILE(custAttachDaoClose.getATTACH_FILE_NAME());

		}catch(Exception e){
			errorLog("-- Error al cargar los datos de los adjuntos en la carga de visualización de la incidencia.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		return custBean;
	}


	/**********************/
	/****PROCESAMIENTO*****/
	/**********************/

	/**
	 * Metodo para procesar los adjuntos añadidos a una nueva incidencia
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void processIncAttach(HttpServletRequest req) throws RdhiManagerException{

		try{
			IncidencesDAO incDao = new IncidencesDAO();
			//Movemos el fichero
			Calendar calend = Calendar.getInstance();
			String date = Utiles.formatDateToMil(calend.getTime());
			
			//Recuperamos los parametros de la request
			int attachPkId = Utiles.getParameterInt(req, "attach_pk_id", 0);
			int attachTypeId = Utiles.getParameterInt(req, "attach_type_id", 0);
			int incPkId = Utiles.getParameterInt(req, "inc_pk_id", 0);
			String userCode = Utiles.getParameter(req, "user_code");
			String codGrupo = Utiles.getParameter(req, "user_group");
			
			//Recuperamos los datos de la incidencia
			incDao.setINC_PK_ID(incPkId);
			incDao = (IncidencesDAO) incDao.SelectData(incDao);
			String incRefNumber = incDao.getREFERENCE_NUMBER();
			
			String newPath = moveAttach(attachTypeId, incRefNumber, attachPkId, date);
			//Si el fichero se ha movido correctamente, actualizamos los campos de la BBDD
			updateAttachAfterMove(attachPkId, newPath,userCode, codGrupo, attachTypeId, incPkId);
			
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Funcion para mover un adjunto de una incidencia
	 * @param attachTypeId
	 * @param incRefNumber
	 * @param attachPkId
	 * @param date
	 * @return
	 * @throws Exception
	 */
	public String moveAttach(int attachTypeId, String incRefNumber,int attachPkId, String date) throws Exception{
		
		try{
			String newPath = "";
			Vector<File> vFile = new Vector<File>();
			IncAttachmentTypesDAO attachTypeDao = new IncAttachmentTypesDAO();
			SgiFileUtilities fileUtil = new SgiFileUtilities();
			PathItem pathItems = new PathItem();
			
			//Cargamos los datos del adjunto
			IncAttachmentsDAO attachDao = new IncAttachmentsDAO();	
			attachDao.setATTACH_PK_ID(attachPkId);
			attachDao = (IncAttachmentsDAO) attachDao.SelectData(attachDao);
			
			//Recuperamos el fichero
			File file = fileUtil.getFileByPath(attachDao.getATTACH_PATH()+attachDao.getATTACH_FILE_NAME());
			vFile.add(file);
			
			//Recuperamos el tipo de adjunto.
			attachTypeDao.setATTACH_TYPE_PK_ID(attachTypeId);
			attachTypeDao = (IncAttachmentTypesDAO) attachTypeDao.SelectData(attachTypeDao);
			
			//Definicion de los pathitems
			pathItems.setDate(date);
			pathItems.setAttachType(attachTypeDao.getATTACH_TYPE_SHOW());
			pathItems.setRefNumber(incRefNumber);
			
			newPath = fileUtil.moveFilesToPathByPathType(PathConstants.PT_SGI_ADJUNTOS_INCIDENCIA, vFile, pathItems);
			
			return newPath;
			
		}catch(Exception e){

			errorLog("-- Error al mover el fichero adjunto de la incidencia.", e);
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Funcion para actualizar los datos del adjunto de una incidencia despues de mover el fichero correspondiente
	 * @param attachPkId
	 * @param attachPath
	 * @param userCode
	 * @param codGrupo
	 * @param attachType
	 * @param incPkId
	 * @throws Exception
	 */
	public void updateAttachAfterMove(int attachPkId, String attachPath, String userCode, String codGrupo, int attachType, int incPkId) throws Exception{
		try{
			IncAttachmentsDAO attachDao = new IncAttachmentsDAO();

			//Cargamos los datos del adjunto
			attachDao.setATTACH_PK_ID(attachPkId);
			attachDao = (IncAttachmentsDAO) attachDao.SelectData(attachDao);
			
			attachDao.setATTACH_PATH(attachPath);
			attachDao.setATTACH_USER_CODE(userCode);
			attachDao.setATTACH_COD_GRUPO(codGrupo);
			attachDao.setATTACH_TYPE_ID(attachType);
			attachDao.setINC_ID(incPkId);
			
			//Actualizamos los datos del adjunto en la BBDD
			attachDao.updateData();
			
		}catch(Exception e){
			errorLog("-- Error al cargar actualizar los datos del adjunto en BBDD.", e);
			throw new Exception(e.getMessage());
		}
	}
	
	/*******CARGA DEL GRID DE ADJUNTOS DE LA INCIDENCIA**********/
	/**
	 * Metodo para cargar el grid de adjuntos correspondientes a una incidencia.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadGridAttachments(HttpServletRequest req)throws RdhiManagerException{
		String beanJson = "";
		try{
			int incId = Utiles.getParameterInt(req, "inc_pk_id", 0);
			if(incId!= 0){
				ArrayList<?> beans = new ArrayList<Object>();
				IncAttachmentsBean attachBean = new IncAttachmentsBean();
				//IncAttachmentsDAO attachDao = new IncAttachmentsDAO();
				CustomIncAttachmentDAO custAttachDao = new CustomIncAttachmentDAO();

				custAttachDao.setHashMapValue("INC_ID", incId);
				custAttachDao.setHashMapValue("ATTACH_TYPE_ID", SgiConstants.INC_ATTACH_TYPE_COMMON);
				String query = custAttachDao.getQueryLoadIncAttach();
				beans = custAttachDao.selectItemsFromDDBB(query, attachBean, custAttachDao.getHashMap());
				infoLog("getQueryLoadIncAttach: "+query+ " -- Valores "+custAttachDao.getHashMap().toString());

				//int numReg = custAttachDao.executeSelectCount(custAttachDao.getQuerySelectCountLoadIncAttach(), custAttachDao.getHashMap());

				beanJson = ObjectSerializer.getJsonStore("registros", beans, -1);
			}
			return beanJson;

		}catch(Exception e){
			errorLog("-- Error en la carga del grid de adjutos de la incidencia.", e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
