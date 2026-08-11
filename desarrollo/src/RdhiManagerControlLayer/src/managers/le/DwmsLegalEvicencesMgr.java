package managers.le;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.AdUsersBean;
import hibernateDaos.DwmsLePetitionsDAO;
import hibernateDaos.DwmsLegalEvidencesDAO;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ADDBMgr;
import managers.UserSessionMgr;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.LEConstants;
import utilities.manager.AbstractMgr;
import adBeans.ADUsersBean;
import customDaos.WithControl.CustomDwmsLePetitionsDAO;
import customDaos.WithControl.CustomDwmsLegalEvidencesDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import files.zip.ZipBuilder;

public class DwmsLegalEvicencesMgr extends AbstractMgr{

	/**
	 * Método que obtiene la LE_PK_ID para poder insertar las peticiones que derivan de ella
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getDlePkId(HttpServletRequest req) throws RdhiManagerException{
		
		String responseMgr = "";
	
		String dleRes = insertDle(req);
		
		infoLog(" La creada es la siguiente: " + responseMgr);
		return dleRes;
	}
	
	/**
	 * Método para insertar una nueva evidencia legal en la BBDD.
	 * @param req
	 * @param cspId
	 * @param prealtaPkId
	 * @throws RdhiManagerException
	 */
	public String insertDle(HttpServletRequest req) throws RdhiManagerException {
		
		String res= "";
		
		infoLog("Insertando DWMS-LE en BBDD");
		JSONObject json = new JSONObject();
		
		try {
			Calendar calendar = Calendar.getInstance();
			Date fecha = calendar.getTime();
			String formatedDate = Utiles.formatDatetoGeneralizedTimeRDHI(fecha);
			int year = calendar.get(Calendar.YEAR);
					

			/* Obtiene el numero de secuencia */
			CustomDwmsLegalEvidencesDAO customDleDAO = new CustomDwmsLegalEvidencesDAO();
			String query = customDleDAO.getNextDleId();
			String nextIdNum = String.valueOf(customDleDAO.obtainNextValIdNum(query));
			String idNum = String.valueOf(StringUtils.leftPad(nextIdNum, 6, '0'));

			String dleId = LEConstants.REFERENCE_NUM_KEY+idNum + "_" + year;

			DwmsLegalEvidencesDAO dleDAO = new DwmsLegalEvidencesDAO();
			dleDAO.setLE_PK_ID(Integer.parseInt(nextIdNum));
			dleDAO.setLE_REFERENCE_NUMBER(dleId);
			dleDAO.setLE_DATE(formatedDate);
			//FIXME crear un estado auxiliar de creacion para que no coja una entrada incompleta la tarea
			dleDAO.setLE_STATE_ID(LEConstants.BORRADOR);
			
			//Anadimos el codigo de grupo del usuario conectado
			String connectedUser = UserSessionMgr.getUserName(req);
			dleDAO.setLE_USER_NAME(connectedUser);
			String codGrupo = UserSessionMgr.getCodGrupo(req);
			dleDAO.setCOD_GRUPO(codGrupo);
			
			//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//			int ADHNodeId = 0;
//			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
//				ADHNodeId = Utiles.getParameterInt(req, Constants.USER_H_NODE_PK_ID);
//			}else if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_DGP)
//					|| Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_PFN)){
//				ADDBMgr adDbMgr = new ADDBMgr();
//				AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(codGrupo);
//				ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
//			}
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(codGrupo);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			dleDAO.setAD_H_NODE_ID(ADHNodeId);
			
			int dlePkId = dleDAO.insert(null, 0);
			
			json.put(LEConstants.SERVLET_RESPONSE_KEY, dlePkId);
			json.put(LEConstants.SERVLET_RESPONSE_REFERENCE,dleId);
			
		} catch (Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		}
		
		return json.toString();
	}
	
	/**
	 * Método que inserta las peticiones que derivan de la LE_PK_ID que recogemos del metodo anterior
	 * @param req
	 * @throws RdhiManagerException
	 */
	public int insertLEPetition (HttpServletRequest req) throws RdhiManagerException {
		
		int dlePetitionId = 0;
		infoLog("Insertando LE en la BBDD");

		try {

			int sentRequestPKId = Utiles.getParameterInt(req, "SentRequestPKId");
			debugLog("sent request leido: " + sentRequestPKId);
			int lePkId = Utiles.getParameterInt(req,"LEPkId");
			debugLog("lepkid leido: " + lePkId);
			
			DwmsLePetitionsDAO dlepDAO = new DwmsLePetitionsDAO();
			dlepDAO.setLEP_LE_PK_ID(lePkId);
			dlepDAO.setLEP_SENT_REQUEST_PK_ID(sentRequestPKId);

			dlePetitionId = dlepDAO.insert(null, 0);

		} catch (Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		}
		
		return dlePetitionId;
	}
	
	/**
	 * Método para borrar las peticiones de Pre-Alta
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void deleteDLE(HttpServletRequest req) throws RdhiManagerException{
		try{
			Utiles.log.debugLog("Inicio deleteDLE ... ");
			
			String[] source = Utiles.getParameterValues(req, "jsonArray");
			Utiles.log.debugLog("Leido jsonArray: " +Arrays.asList(source));
			String dlePkId = Utiles.getParameter(req, "LEPkId");
			Utiles.log.debugLog("Leido LEPkId: " +dlePkId);
			
			if(null!=source && source.length > 0){
				CustomDwmsLePetitionsDAO customDlepDao = new CustomDwmsLePetitionsDAO();

				List<String> listaIds = Arrays.asList(source);
				String query = customDlepDao.getDeleteQueryFromDLEP(listaIds);
				customDlepDao.executeParamQuery(0, query);
			}
			Utiles.log.debugLog("Lista de ids  de peticiones borrada: " +Arrays.asList(source));
			
			if(null!=dlePkId && dlePkId.isEmpty()){
				DwmsLegalEvidencesDAO dleDao = new DwmsLegalEvidencesDAO();
				dleDao.setLE_PK_ID(Integer.parseInt(dlePkId));
				dleDao.delete(null, 0);
			}
			Utiles.log.debugLog("Pk de la LE borrado: " + dlePkId);
			
			Utiles.log.debugLog("deleteDLE fin");
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	public String updateDleStatus(HttpServletRequest req) throws RdhiManagerException{
		infoLog("Actualiazndo LE en la BBDD a pendiente");

		JSONObject json = new JSONObject();
		String res = "";
		try {

			int lePkId = Utiles.getParameterInt(req,"LEPkId");
			debugLog("lepkid leido: " + lePkId);
			
			DwmsLegalEvidencesDAO dleDAO = new DwmsLegalEvidencesDAO();
			dleDAO.setLE_PK_ID(lePkId);
			dleDAO.select(null,0);
			
			dleDAO.setLE_STATE_ID(LEConstants.PENDIENTE);
			dleDAO.update(null,0);

			json.put(LEConstants.SERVLET_RESPONSE_KEY, lePkId);
			res= json.toString();
			
			return res;
		} catch (Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		}
	}
	
	/**
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadLERequests(HttpServletRequest req) throws RdhiManagerException {
		Vector beans = new Vector();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			int inicio = Utiles.getParameterInt(req, "start");
			int limit = Utiles.getParameterInt(req, "limit");
			String ordenacion = Utiles.getParameter(req, "sort");
			String tabla = Utiles.getParameter(req, "tabla");
			ADUsersBean userBean = UserSessionMgr.getUserBean(req);
			
			//Obtener las propiedades para ordenar
			JSONArray arrayFilters;
			arrayFilters = (JSONArray) JSONSerializer.toJSON(ordenacion);
			JSONObject objFilter = arrayFilters.getJSONObject(0); 
			
			//ordenamos por tabla.columna y se pasa todo en el campor sort
			//String sort = tabla+"."+String.valueOf(objFilter.get("property"));
			//Pasamos el nombre de la tabla a minusculas para usarlo como alias en lugar de nombre de tabla.
			String sort = tabla.toLowerCase()+"."+String.valueOf(objFilter.get("property"));
			String dir = String.valueOf(objFilter.get("direction"));
			
			//Obtener las peticiones
			CustomDwmsLegalEvidencesDAO dleDAO = new CustomDwmsLegalEvidencesDAO();
			//Cargar filtros del grid
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, dleDAO.getTabla());
			
			//Anadimos el filtro por lista de codigos de grupo
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(userBean.getUSER_NAME());
			
			//Obtener query con los filtros, ordenado y para paginar
			String queryDle = dleDAO.getSelectDleForGrid(inicio, inicio+limit, sort, dir, filtros, userBean, dbUserBean);
			//Cargar los valores desde la base de datos
			beans = dleDAO.getVectorBeans(queryDle, 0);		
			
			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
			dleDAO.getSelectCountDleForGrid(filtros, userBean, dbUserBean);
			numReg = dleDAO.getNumRegistros(0);
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
	/**
	 * Metodo que descarga la evidencia legal en un zip
	 * ticket: 0003160: Descarga de evidencias legales
	 * @param request
	 * @param response
	 * @throws RdhiManagerException
	 */
	public void downloadLeOnZip (HttpServletRequest request, HttpServletResponse response) throws RdhiManagerException {

		ServletOutputStream sos = null;
		int LE_PK_ID = 0;
		try{
			LE_PK_ID =  Utiles.getParameterInt(request, "LE_PK_ID", 0);
			//recuperamos la property para saber que debemos descargar
			int leDownloadConfig = Integer.parseInt(Utiles.readConfig(Constants.DOWNLOAD_LE_CONFIGURATION, "DWMSConfig"));
			debugLog("Recuperando la ruta de la Evidencia Legal");
			DwmsLegalEvidencesDAO leDao = new DwmsLegalEvidencesDAO();
			leDao.setLE_PK_ID(LE_PK_ID);
			leDao.select(null, 0);
			//cogemos el directorio padre para tener la carpeta y el iso
			File leaDir = new File(leDao.getLE_FILE_PATH()).getParentFile();
			
			//creamos un array de ficheros para pasar los que vayamos a descargar segun la property
			ArrayList<File> arrayFicheros = new ArrayList<>();
			debugLog("Insertando los archivos a descargar en el array");
			for (File f : leaDir.listFiles()) {
				String extension = FilenameUtils.getExtension(f.getName());
				if(leDownloadConfig==0 && extension.equalsIgnoreCase(Constants.MIMETYPES_ISO) ){
					arrayFicheros.add(f);
				}else if(leDownloadConfig==1 && extension.equalsIgnoreCase(Constants.MIMETYPES_NO_EXTENSION) ){
					arrayFicheros.add(f);
				}else if( leDownloadConfig==2 ){
					arrayFicheros.add(f);
				}
			}

			debugLog("Recuperando OutputStream de la respuesta");
			//recogemos el outputStream de la respuesta del servlet
			sos = response.getOutputStream();
			
			response.setContentType("application/zip");
			
			response.setHeader("Content-Disposition", "attachment;filename=\"" + leaDir.getName() + Constants.DOT + Constants.MIMETYPES_ZIP );
			response.setHeader("Content-Transfer-Encoding", "binary");
			//pasamos el outputStream y el array de ficheros al metodo que los zipea y manda.
			ZipBuilder zipBuilder = new ZipBuilder(sos);
			debugLog("Generando archivo zip");
			for (File file : arrayFicheros) {
				zipBuilder.copyToZip(file, "");
			}
			zipBuilder.close();
			sos.flush();
			infoLog("Evidencia Legal descargada correctamente");
			//se captura la excepcion para que cuando el usuario cancele la descarga no aparezca un error en los logs
		}catch (org.apache.catalina.connector.ClientAbortException e) {
			infoLog("Descarga cancelada por el usuario.");
		}
		catch (IOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+"Error al descargar la evidencia legal con id: "+LE_PK_ID,e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+"Error al descargar la evidencia legal con id: "+LE_PK_ID,e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			if(sos != null) {
				try {
					sos.close();
				}catch (org.apache.catalina.connector.ClientAbortException e) {
					
				}catch (IOException e) {
					errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
	}
	/**
	 * Metodo que comprueba si se puede descargar una evidencia legal
	 * ticket: 0003160: Descarga de evidencias legales
	 * @param lePkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkIfDownloable(int lePkId) throws RdhiManagerException{
		boolean isDownloable = false;
		try{
			debugLog("Recuperando la Evidencia Legal de BBDD");
			DwmsLegalEvidencesDAO leDao = new DwmsLegalEvidencesDAO();
			leDao.setLE_PK_ID(lePkId);
			leDao.select(null, 0);
			
			debugLog("Comprobando que la ruta no esté vacía");
			//Si la query no encuentra ningun resultado en BBDD.
			if(leDao.getLE_FILE_PATH() != null && !leDao.getLE_FILE_PATH().isEmpty()){
				isDownloable = true;
			}
			
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return isDownloable;
	}
	/**
	 * Metodo que comprueba si se trata de descargar más de un dvd
	 * ticket: 0003160: Descarga de evidencias legales
	 * @param lePkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean CheckIfContainsMultipleDvd(int lePkId) throws RdhiManagerException{
		boolean containsMultipleDvd = true;
		try{
			debugLog("Recuperando la ruta de la Evidencia Legal");
			DwmsLegalEvidencesDAO leDao = new DwmsLegalEvidencesDAO();
			leDao.setLE_PK_ID(lePkId);
			leDao.select(null, 0);
			//cogemos el directorio padre para tener la carpeta y el iso
			File leaDir = new File(leDao.getLE_FILE_PATH()).getParentFile();
			
			//creamos un array de ficheros para pasar los que vayamos a descargar segun la property
			ArrayList<File> arrayFicheros = new ArrayList<>();
			debugLog("Recuperando los ficheros a descargar");
			for (File f : leaDir.listFiles()) {
				String extension = FilenameUtils.getExtension(f.getName());
				if(extension.equalsIgnoreCase(Constants.MIMETYPES_ISO) ){
					arrayFicheros.add(f);
				}else if(extension.equalsIgnoreCase(Constants.MIMETYPES_NO_EXTENSION) ){
					arrayFicheros.add(f);
				}
			}
			debugLog("Contando el número de ficheros");
			if(arrayFicheros.size()<3){
				containsMultipleDvd = false;
			}
			
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
		return containsMultipleDvd;
	}
}
