package es.dars.core;
import java.io.File;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.FileUtils;

import customDaos.CustomAdUsersDAO;
import es.dars.utiles.UtilesMgr;
import exceptions.RdhiManagerException;
import hibernateBeans.AdUsersBean;
import hibernateDaos.AdUsersDAO;
import hibernateDaos.LeasDAO;
import hibernateLecBeans.Lc002OficiosBean;
import hibernateLecBeans.Lc003RequestsBean;
import hibernateLecBeans.custom.CustomOficiosFormBean;
import hibernateLecDaos.Lc002OficiosDAO;
import hibernateLecDaos.Lc022OficioAttachmentDAO;
import hibernateLecDaos.custom.CustomLc002OficiosDAO;
import hibernateLecDaos.custom.CustomLc003RequestsDAO;
import hibernateLecDaos.custom.CustomOficiosFormDAO;
import managers.SFIAqMgr;
import utilities.ADUtiles;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.LecConstants;
import utilities.constants.SFIConstants;
import utilities.manager.AbstractMgr;

public class OficiosMgr extends AbstractMgr {

	
	/**
	 * Método para insertar un nuevo oficio en BBDD usando el procedimiento
	 * almacenado incluido en el PKG_OFICIO_FUNCTIONS
	 * 
	 * @param diligId
	 * @param oficioXmlId
	 * @param creationDate
	 * @param docDate
	 * @param cspId
	 * @param courtId
	 * @param procNumber
	 * @param proctypId
	 * @param partitionDate
	 * @param groupId
	 * @param leaId
	 * @return
	 * @throws Exception
	 */
	public long insertOficioProcedure(long diligId, String oficioXmlId, Timestamp creationDate, Timestamp docDate, long cspId, long courtId,
			String procNumber, long proctypId, Date partitionDate, long groupId, long leaId, long requestType, long oficioState) throws Exception{
		
		try {
			long oficioId = 0;
			infoLog("Insertamos nuevo oficio en BBDD usando el método pkg_oficio_functions.insert_lc002_oficio");
			CustomLc002OficiosDAO custOficioDao = new CustomLc002OficiosDAO();

			custOficioDao.setPI_LC002_LC001_ID(diligId);
			custOficioDao.setPI_LC002_OFICIO_XML_ID(oficioXmlId);
			custOficioDao.setPI_LC002_CREATION_DATE(creationDate);
			custOficioDao.setPI_LC002_DOCUMENT_DATE(docDate);
			custOficioDao.setPI_LC002_CSP_ID(cspId);
			custOficioDao.setPI_LC002_COURT_ID(courtId);
			custOficioDao.setPI_LC002_PROC_NUMBER(procNumber);
			custOficioDao.setPI_LC002_PROC_TYPE_PK_ID(proctypId);
			custOficioDao.setPI_LC002_EDITING_USER(0);
			custOficioDao.setPI_LC002_IS_DELETED(0);
			custOficioDao.setPI_LC002_PARTITION_DATE(partitionDate);
			custOficioDao.setPI_LC002_AD_H_NODE_ID(groupId);
			custOficioDao.setPI_LC002_LEA_ID(leaId);
			custOficioDao.setPI_LC002_LC033_ID(oficioState);
			custOficioDao.setPI_LC002_LC034_ID(requestType);
			
			oficioId = ((BigDecimal) custOficioDao.executeProcedureFromPkg(LecConstants.PROC_INSERT_OFICIO, LecConstants.LEC_OFICIO_PKG, oficioId)).longValueExact();
			return oficioId;
			
		}catch(Exception e) {
			infoErrorLog("Error al insertar un nuevo oficio en BBDD usando el método pkg_oficio_functions.insert_lc002_oficio "+e.getMessage());
			throw e;
		}
	}

	/**
	 * 
	 * @param diligId
	 * @param oficioXmlId
	 * @param creationDate
	 * @param docDate
	 * @param cspId
	 * @param courtId
	 * @param procNumber
	 * @param proctypId
	 * @param partitionDate
	 * @param groupId
	 * @return
	 * @throws Exception
	 */
	public long insertOficio(long diligId, String oficioXmlId, Timestamp creationDate, Timestamp docDate, long cspId, long courtId,
			String procNumber, long proctypId, Date partitionDate, long groupId, long leaId) throws Exception{
		
		try{
			long id = 0;
			infoLog("Insertamos nuevo oficio en BBDD usando el método Dao.InsertData");
			Lc002OficiosDAO oficioDao = new Lc002OficiosDAO();

			oficioDao.setLC002_LC001_ID(diligId);
			oficioDao.setLC002_OFICIO_XML_ID(oficioXmlId);
			oficioDao.setLC002_CREATION_DATE(creationDate);
			oficioDao.setLC002_DOCUMENT_DATE(docDate);
			oficioDao.setLC002_CSP_ID(cspId);
			oficioDao.setLC002_COURT_ID(courtId);
			oficioDao.setLC002_PROC_NUMBER(procNumber);
			oficioDao.setLC002_PROC_TYPE_PK_ID(proctypId);
			// Valores por defecto
			oficioDao.setLC002_EDITING_USER(0);
			oficioDao.setLC002_IS_DELETED(0);
			oficioDao.setLC002_PARTITION_DATE(partitionDate);
			oficioDao.setLC002_AD_H_NODE_ID(groupId);
			oficioDao.setLC002_LEA_ID(leaId);

			id = oficioDao.InsertData();

			return id;
		}catch(Exception e){
			infoErrorLog("Error al insertar un nuevo oficio en BBDD usando el método Dao.InsertData "+e.getMessage());
			throw e;
		}

	}

	/**
	 * Método para crear un nuevo oficio en la tabla de oficio correspondiente.
	 * 
	 * @param diligId
	 * @param docDate
	 * @param cspId
	 * @param courtId
	 * @param procNumber
	 * @param proctypId
	 * @param groupId
	 * @param leaId
	 * @return
	 * @throws Exception
	 */
	public long createOficio(long diligId, Timestamp docDate, long cspId, long courtId,
			String procNumber, long proctypId, long groupId, long leaId, long requestType, long oficioState) throws Exception{		
		try {
			infoLog("Creamos nuevo oficio");
			Calendar today = Calendar.getInstance();
			//TODO encapsular en un proyecto comun de funcionalidades de backend (NewLeaMgr)
			LeasDAO leaDao = new LeasDAO();
			leaDao.setLEA_ID((int) leaId);
			leaDao.select(null, 0);

			String oficioXmlId = getAuxOficioXmlString(leaDao.getLEA_ALIAS(), UtilesMgr.getTodayYearSubStr());
			long idOficio = insertOficioProcedure(diligId, oficioXmlId, new Timestamp(today.getTimeInMillis()), docDate, cspId, courtId, procNumber, proctypId, today.getTime(), groupId, leaId, requestType, oficioState);

			String fileName = Utiles.readConfig("oficioFileName");
			String filePath = Utiles.readConfig("oficioFilePath");
			insertOficioAttachment(fileName, filePath, idOficio);

			return idOficio;

		} catch (Exception e) {
			infoErrorLog("Error al crear un nuevo oficio :" + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo para recuperar la cadena auxiliar para buscar el siguiente
	 * 
	 * @return
	 * @throws Exception
	 */
	public String getAuxOficioXmlString(String leaAlias, String year) throws Exception {
		try {
			infoLog("Generamos la cadena auxiliar del oficio");
			String auxOficioXml = leaAlias + "_" + year + "_" + "%%";
			return auxOficioXml;
		} catch (Exception e) {
			infoErrorLog("Error al generar la cadena auxiliar del oficio: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para insertar en BBDD los datos del fichero de oficio
	 * 
	 * @param fileName
	 * @param filePath
	 * @param oficioId
	 * @return
	 * @throws Exception
	 */
	public long insertOficioAttachment(String fileName, String filePath, long oficioId) throws Exception {
		try {
			infoLog("Insertamos los datos del fichero de oficio en BBDD");
			Lc022OficioAttachmentDAO ofiAttDao = new Lc022OficioAttachmentDAO();
			ofiAttDao.setLC022_ATT_FILENAME(fileName);
			ofiAttDao.setLC022_ATT_FILEPATH(filePath);
			ofiAttDao.setLC022_LC002_ID(oficioId);

			return ofiAttDao.InsertData();

		} catch (Exception e) {
			infoErrorLog("Error al insertar los datos del fichero de oficio en BBDD: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve los datos del Oficio a partir de su LC002_ID
	 * 
	 * @param lcId
	 * @return
	 * @throws Exception
	 */
	public Lc002OficiosBean getOficioById(long oficioId) throws Exception {
		Lc002OficiosDAO lc002OficiosDao = new Lc002OficiosDAO();
		Lc002OficiosBean lc002OficiosBean = new Lc002OficiosBean();

		try {
			infoLog("Devolvemos los datos del oficio a partir de su LC002_ID");
			lc002OficiosDao.setLC002_ID(oficioId);
			lc002OficiosBean = (Lc002OficiosBean)lc002OficiosDao.SelectData(lc002OficiosBean);
			
			return lc002OficiosBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver los datos del oficio a partir de su LC002_ID :" + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que publicara el oficio en la cola correspondiente
	 * 
	 * @param oficioId
	 * @throws Exception
	 */
	public void publishOficio(int oficioId, String queueName, int processId) throws Exception {
		SFIAqMgr sfiAqMgr = new SFIAqMgr();

		try {
			// Recogemos los datos de la conexion a BBDD
			String url = Utiles.readConfig("DB_URL", "DwmsConfig");
			String username = Utiles.readConfig("DB_USERNAME", "DwmsConfig");
			String password = Utiles.readConfig("DB_PASSWORD", "DwmsConfig");

			// Creamos el objeto de conexion a BBDD
			DBConfigObject dbConfigObj = new DBConfigObject(username, password, url);

			// Creamos el publisher para la cola de firma
			sfiAqMgr.createPublisherSFI(SFIConstants.LECRIM_MODULE_NAME, queueName, dbConfigObj);

			// Publicamos el OFICIO_ID en la cola correspondiente
			infoLog("Publicamos el Oficio " + oficioId + " en la cola " + queueName);
			sfiAqMgr.publishMessageSFI(oficioId, SFIConstants.LECRIM_MODULE_ID, processId);
			infoLog("Oficio " + oficioId + " publicado con éxito");
		}
		catch(Exception e) {
			infoErrorLog("Error al intentar recuperar el EDITING_USER del Oficio: " + oficioId);
			throw e;
		}
	}
	
	
	/**
	 * Metodo que devuelve el nombre del usuario que se encuentra editando el Oficio
	 * 
	 * @param oficioId
	 * @return
	 * @throws Exception
	 */
	public String getOficioEditingUserName(long oficioId) throws Exception{
		Lc002OficiosDAO lc002OficiosDao = new Lc002OficiosDAO();
		Lc002OficiosBean lc002OficiosBean = new Lc002OficiosBean();
		AdUsersDAO adUsersDao = new AdUsersDAO();
		String editingUserName = "";
		
		try {
			lc002OficiosDao.setLC002_ID(oficioId);
			lc002OficiosBean = (Lc002OficiosBean)lc002OficiosDao.SelectData(lc002OficiosBean);
			
			/* Si el id de ususario es 0 devolvemos un String vacio */ 
			if(lc002OficiosBean.getLC002_EDITING_USER() != 0) {
				adUsersDao.setAD_USER_PK_ID((int)lc002OficiosBean.getLC002_EDITING_USER());
				adUsersDao.select(null, 0);
				editingUserName = adUsersDao.getUSER_CODE();
			}
			
			return editingUserName;
		}
		catch(Exception e) {
			infoErrorLog("Error al intentar recuperar el EDITING_USER del Oficio: " + oficioId);
			throw e;
		}
	}
	
	
	/**
	 * Metodo que actualiza el nombre del usuario que se encuentra editando el Oficio
	 * 
	 * @param oficioId
	 * @param userName
	 * @throws Exception
	 */
	public void updateOficioEditingUserName(long oficioId, String userName) throws Exception{
		Lc002OficiosDAO lc002OficiosDao = new Lc002OficiosDAO();
		AdUsersBean adUsersBean = new AdUsersBean();
		CustomAdUsersDAO customAdUsersDao = new CustomAdUsersDAO();
		
		try {
			String query = customAdUsersDao.getSelectAdUserByUserCode(userName);
			adUsersBean = (AdUsersBean)customAdUsersDao.getBeanObject(query, 0);
			
			lc002OficiosDao = (Lc002OficiosDAO)lc002OficiosDao.SelectData(lc002OficiosDao);
			if(lc002OficiosDao.getLC002_EDITING_USER() == 0) {
				lc002OficiosDao.setLC002_EDITING_USER(adUsersBean.getAD_USER_PK_ID());
			}
			else {
				lc002OficiosDao.setLC002_EDITING_USER(0);
			}
			
			lc002OficiosDao.updateData();
		}
		catch(Exception e) {
			infoErrorLog("Error al intentar actualizar el EDITING_USER del Oficio: " + oficioId);
			throw e;
		}
	}
	
	
	
	/**
	 * Metodo que devuelve la informacion del Oficio para cargarla en el formulario
	 * 
	 * @param oficioId
	 * @return
	 * @throws Exception
	 */
	public CustomOficiosFormBean getOficioFormInfo(long oficioId) throws Exception{
		CustomOficiosFormDAO customOficiosFormDao = new CustomOficiosFormDAO();
		CustomOficiosFormBean customOficiosFormBean = new CustomOficiosFormBean();
		
		try {
			String query = customOficiosFormDao.getSelectOficiosFormInfo();
			customOficiosFormDao.setHashMapValue("P_LC002_ID", oficioId);
			
			customOficiosFormBean = (CustomOficiosFormBean)customOficiosFormDao.selectObjectWithHash(query, customOficiosFormBean);
			
			/* Mapeamos manualmente la informacion que falta */
			customOficiosFormBean.setUNIDAD(ADUtiles.getUnidad(customOficiosFormBean.getAD_H_NODE()));
			customOficiosFormBean.setESPECIALIDAD(ADUtiles.getEspecialidad(customOficiosFormBean.getAD_H_NODE()));	
			
			/* Formateamos la fecha LC002_DOCUMENT_DATE */
			customOficiosFormBean.setLC002_DOCUMENT_DATE_STR(UtilesMgr.getStringFromDate(customOficiosFormBean.getLC002_DOCUMENT_DATE(), UtilesMgr.DATE_FORMAT_DDMMYYYY));
			
			return customOficiosFormBean;
		}
		catch(Exception e) {
			infoErrorLog("Error al recuperar la información del Oficio para cargarla en el formulario: " + e.getMessage());
			throw e;
		}
	}
	

	/**
	 * Metodo que devuelve las peticiones de Lecrim de un Oficio a partir de su id
	 * 
	 * @param oficioId
	 * @return
	 * @throws Exception
	 */
	public ArrayList<Lc003RequestsBean> getLecRequestsFromOficio(long oficioId) throws Exception{
		CustomLc003RequestsDAO customLc003RequestsDao = new CustomLc003RequestsDAO();
		ArrayList<Lc003RequestsBean> lc003RequestsBeanArray = new ArrayList<Lc003RequestsBean>();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();
		
		try {
			String query = customLc003RequestsDao.getSelectRequestsFromOficio();
			bindParams.put("P_OFICIO_ID", oficioId);
			bindParams.put("P_DELETED", 0);
			lc003RequestsBeanArray = (ArrayList<Lc003RequestsBean>)customLc003RequestsDao.selectItemsFromDDBB(query, new Lc003RequestsBean(), bindParams);
			
			return lc003RequestsBeanArray;
		}
		catch(Exception e) {
			infoErrorLog("Error en la generacion del PDF para el Oficio " + oficioId + ": " + e.getMessage());
			throw e;
		}
	}
	
}
