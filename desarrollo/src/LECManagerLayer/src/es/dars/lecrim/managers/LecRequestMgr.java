package es.dars.lecrim.managers;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

import es.dars.sigma.generic.managers.FileConfigurationMgr;
import es.dars.sigma.generic.managers.RemoteSystemMgr;
import es.dars.utiles.UtilesMgr;
import files.FileUtilities;
import files.PathItem;
import hibernateBeans.AdUsersBean;
import hibernateBeans.CspsBean;
import hibernateBeans.LeasBean;
import hibernateDaos.AdUsersDAO;
import hibernateLecBeans.Fc001FileGenerationBean;
import hibernateLecBeans.Fc002FileModesBean;
import hibernateLecBeans.Fc003DestinatariosBean;
import hibernateLecBeans.Lc002OficiosBean;
import hibernateLecBeans.Lc003RequestsBean;
import hibernateLecBeans.Lc009CatalogueBean;
import hibernateLecBeans.custom.CstFc004FileGenModesBean;
import hibernateLecBeans.custom.CstLc004RequestFilesBean;
import hibernateLecDaos.Fc001FileGenerationDAO;
import hibernateLecDaos.Fc002FileModesDAO;
import hibernateLecDaos.Fc003DestinatariosDAO;
import hibernateLecDaos.Lc002OficiosDAO;
import hibernateLecDaos.Lc003RequestsDAO;
import hibernateLecDaos.Lc009CatalogueDAO;
import hibernateLecDaos.Lc032ContactDataDAO;
import hibernateLecDaos.custom.CstFc004FileGenModesDAO;
import hibernateLecDaos.custom.CstLc004RequestFilesDAO;
import hibernateLecDaos.custom.CustomFc001FileGenerationDAO;
import hibernateLecDaos.custom.CustomFc003DestinatariosDAO;
import hibernateLecDaos.custom.CustomLc003RequestsDAO;
import net.sf.json.JSONObject;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.LecConstants;
import utilities.manager.AbstractMgr;

public class LecRequestMgr extends AbstractMgr {

	/**
	 * Metodo para mapear los datos de la request y crear una nueva peticion de
	 * lecrim en BBDD
	 * 
	 * @param ofiData
	 * @param reqData
	 * @return
	 * @throws Exception
	 */
	// TODO FIXME revisar la implementacion del metodo
	public long mapCreationReqData(JSONObject reqData) throws Exception {

		long lc003Id = 0;
		try {
			infoLog("Mapeamos los datos para una nueva solicitud de LECRIM");
			LecInFieldsMgr inputMgr = new LecInFieldsMgr();
			// Recuperamos los datos del oficio
			Lc002OficiosDAO lc002Dao = new Lc002OficiosDAO();
			lc002Dao.setLC002_ID(reqData.getLong("LC002_ID"));
			// Cargamos los datos recuperados en el dao
			lc002Dao = (Lc002OficiosDAO) lc002Dao.SelectData(lc002Dao);

			HashMap<String, Object> inputData = inputMgr.mapInputToMap(reqData);

			HashMap<String, Object> lecReqData = new HashMap<>();
			// Formateamos las fechas
			infoLog("Formateamos las fechas");
			Timestamp startDateTimeStamp = UtilesMgr.getTimeStampFromDateString(reqData.getString("LC003_START_DATE"),
					UtilesMgr.JS_DATE_FORMAT);
			Timestamp endDateTimeStamp = UtilesMgr.getTimeStampFromDateString(reqData.getString("LC003_END_DATE"),
					UtilesMgr.JS_DATE_FORMAT);

			/*********
			 * TODO sustituit por el id de usuario cuando este bien implementada la sesion
			 ***********/
			AdUsersDAO userDao = new AdUsersDAO();
			AdUsersBean dbUBean = new AdUsersBean();
			String queryUser = "SELECT * FROM AD_USERS WHERE UPPER(USER_CODE) = UPPER ('"
					+ reqData.getString("LC003_CREATE_USER_CODE") + "') ";
			dbUBean = (AdUsersBean) userDao.getBeanObject(queryUser, 0);

			// TODO implementar el RELATED_REQ_ID
			lecReqData.put("LC002_ID", reqData.getLong("LC002_ID"));
			lecReqData.put("LC003_START_DATE", startDateTimeStamp);
			lecReqData.put("LC003_END_DATE", endDateTimeStamp);
			lecReqData.put("LC003_CREATE_USER", dbUBean.getAD_USER_PK_ID());
			lecReqData.put("LC003_PRIORITY_ID", reqData.getLong("LC003_PRIORITY_ID"));
			lecReqData.put("LC003_AD_H_NODE_ID", reqData.getLong("LC003_AD_H_NODE_ID"));
			lecReqData.put("LC009_ID", reqData.getLong("LC009_ID"));
			lecReqData.put("LC032_CONTACT_PHONE", reqData.getString("LC032_CONTACT_PHONE"));
			lecReqData.put("LC032_CONTACT_EMAIL", reqData.getString("LC032_CONTACT_EMAIL"));

			// Recuperamos el requestNumber auxiliar basandonos en los datos del
			// mandamiento.
			lecReqData.put("LC003_LEC_NUMBER_TEMPLATE",
					getLecNumberFromOficioId(reqData.getLong("LC002_ID"), reqData.getLong("LC009_ID")));

			lc003Id = createLecRequest(lc002Dao.getLC002_ID(), lc002Dao.getLC002_PARTITION_DATE(), inputData,
					lecReqData);

			return lc003Id;

		} catch (Exception e) {
			infoErrorLog("Error al mapear los datos para una nueva solicitud de LECRIM: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para crear una peticion de lecrim en el sistema a partir de los datos
	 * proporcionados
	 * 
	 * @param lc002Id
	 * @param oficioPartDate
	 * @param inputFieldData
	 * @param lecReqData
	 * @return
	 * @throws Exception
	 */
	public long createLecRequest(long lc002Id, Date oficioPartDate, HashMap<String, Object> inputFieldData,
			HashMap<String, Object> lecReqData) throws Exception {

		long lc003Id = 0;
		try {
			infoLog("Creación de una nueva solicitud de LECRIM");
			LecInFieldsMgr inputMgr = new LecInFieldsMgr();

			// TODO meter control usuario administrador para controlar el estado de la
			// peticion
			Timestamp startDate = (Timestamp) lecReqData.get("LC003_START_DATE");
			Timestamp endDate = (Timestamp) lecReqData.get("LC003_END_DATE");
			String lecNumberTemplate = (String) lecReqData.get("LC003_LEC_NUMBER_TEMPLATE");

			// long hiState = 4;
			long hiState = Constants.SENT_TO_ADMIN;
			long flowState = Constants.DRAFT_STATE;
			long lc009Id = (long) lecReqData.get("LC009_ID");
			long nodeId = (long) lecReqData.get("LC003_AD_H_NODE_ID");// new
																		// Long((int)lecReqData.get("LC003_AD_H_NODE_ID")).longValue();
			long userId = new Long((int) lecReqData.get("LC003_CREATE_USER")).longValue(); // (long)
																							// lecReqData.get("LC003_CREATE_USER");
			long priorityId = (long) lecReqData.get("LC003_PRIORITY_ID");
			// long xmlState = Constants.CO001_INITIAL_STATE;
			long xmlState = Constants.CO001_INITIAL_STATE;

			// Insertamos la peticion
			lc003Id = insertLecRequestProcedure(lc002Id, oficioPartDate, startDate, endDate, hiState, flowState,
					lc009Id, nodeId, userId, lecNumberTemplate, priorityId, xmlState);

			// Insertamos el dato aportado de la peticion
			inputMgr.insertInputFieldByTypeId(lc003Id, inputFieldData);

			// TODO insertamos el adjunto de la peticion
			/***********
			 * Bloque pendiente de implementar
			 *********/

			// Insertamos los datos de contacto
			Lc032ContactDataDAO lc032Dao = new Lc032ContactDataDAO();
			lc032Dao.setLC032_LC003_ID(lc003Id);
			lc032Dao.setLC032_CONTACT_PHONE((String) lecReqData.get("LC032_CONTACT_PHONE"));
			lc032Dao.setLC032_CONTACT_EMAIL((String) lecReqData.get("LC032_CONTACT_EMAIL"));
			lc032Dao.insertObjectDDBB(lc032Dao.getInsertWithId());
			infoLog("Solicitud de LECRIM creada");
			return lc003Id;

		} catch (Exception e) {
			infoErrorLog("Error al crear una nueva solicitud de LECRIM: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para crear una nueva peticion en BBDD usando el procedimiento
	 * almacenado correspondiente.
	 * 
	 * @param oficioId
	 * @param oficioPartDate
	 * @param startDate
	 * @param endDate
	 * @param hiState
	 * @param flowState
	 * @param catalogId
	 * @param nodeId
	 * @param userId
	 * @param lecNumber
	 * @param priorityId
	 * @param xmlState
	 * @return
	 * @throws Exception
	 */
	public long insertLecRequestProcedure(long oficioId, Date oficioPartDate, Timestamp startDate, Timestamp endDate,
			long hiState, long flowState, long catalogId, long nodeId, long userId, String lecNumber, long priorityId,
			long xmlState) throws Exception {

		try {
			CustomLc003RequestsDAO custLecReqDao = new CustomLc003RequestsDAO();
			long id = 0;
			infoLog("Creación de una petición en BBDD");

			custLecReqDao.setPI_LC003_LEC_NUMBER(lecNumber);
			custLecReqDao.setPI_LC003_LC002_ID(oficioId);
			custLecReqDao.setPI_LC003_START_DATE(startDate);
			custLecReqDao.setPI_LC003_END_DATE(endDate);
			custLecReqDao.setPI_LC003_HI_STATE_ID(hiState);
			custLecReqDao.setPI_LC003_FLOW_STATE_ID(flowState);
			custLecReqDao.setPI_LC003_LC009_ID(catalogId);
			custLecReqDao.setPI_LC003_AD_H_NODE_ID(nodeId);
			custLecReqDao.setPI_LC003_CREATE_USER(userId);
			custLecReqDao.setPI_LC003_EDITING_USER("");
			custLecReqDao.setPI_LC003_IS_DELETED(0);
			custLecReqDao.setPI_LC003_LC002_DATE(oficioPartDate);
			custLecReqDao.setPI_LC003_PRIORITY_ID(priorityId);
			custLecReqDao.setPI_LC003_CO001_ID(xmlState);

			id = ((BigDecimal) custLecReqDao.executeProcedureFromPkg(LecConstants.PROC_INSERT_LEC_REQUEST,
					LecConstants.LEC_REQUEST_PKG, id)).longValueExact();
			infoLog("Petición en BBDD creada");
			return id;

		} catch (Exception e) {
			infoErrorLog("Error al crear una nueva petición de LECRIM en BBDD: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para recuperar los datos de una petición a partir de su requestNumber
	 * 
	 * @param lecRequestNumber
	 * @return
	 * @throws Exception
	 */
	public Lc003RequestsBean getLecRequestFromRequestNumber(String lecRequestNumber) throws Exception {

		try {
			infoLog("Recuperamos los datos de una petición a partir del requestNumber...");
			Lc003RequestsBean lc003Bean = new Lc003RequestsBean();
			Lc003RequestsDAO lc003Dao = new Lc003RequestsDAO();

			String query = "SELECT * FROM LC003_REQUESTS WHERE LC003_LEC_NUMBER = '" + lecRequestNumber + " ";
			lc003Bean = (Lc003RequestsBean) lc003Dao.selectObjectFromDAO(query, lc003Bean);
			infoLog("Datos recuperadodos");
			return null;
		} catch (Exception e) {
			infoErrorLog("Error al recuperar los datos de una petición a partir del requestNumber: " + e.getMessage());
			throw e;
		}
	}

	// TODO hacer la implementacion de frontEnd para incluir el adjunto del
	// mandamiento.
	// public long insertLc005Attachment()throws Exception{
	// long id = 0;
	// try{
	//
	// return id;
	// }catch(Exception e){
	// //TODO control de excepciones
	// throw(e);
	// }
	// }

	/**
	 * Metodo que devuelve el bean de LC003_REQUESTS a partir del lecNumber
	 * 
	 * @param lecNumber
	 * @return
	 * @throws Exception
	 */
	public Lc003RequestsBean getRequestByLecNumber(String lecNumber) throws Exception {
		Lc003RequestsBean lc003RequestsBean = new Lc003RequestsBean();
		CustomLc003RequestsDAO customLc003RequestsDAO = new CustomLc003RequestsDAO();

		try {
			customLc003RequestsDAO.setHashMapValue("P_LEC_NUMBER", lecNumber);
			customLc003RequestsDAO.setHashMapValue("P_DELETED", 0);

			String query = customLc003RequestsDAO.getSelectRequestByLecNumber();
			lc003RequestsBean = (Lc003RequestsBean) customLc003RequestsDAO.selectObjectWithHash(query,
					lc003RequestsBean);

			return lc003RequestsBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver el bean de LC003_REQUESTS a partir del lecNumber :" + e.getMessage());
			throw e;
		}

	}

	/**
	 * Metodo que devuelve el Bean de LC003_REQUESTS a partir de su LC003_ID
	 * 
	 * @param lcId
	 * @return
	 * @throws Exception
	 */
	public Lc003RequestsBean getRequestBeanById(long lc003Id) throws Exception {
		Lc003RequestsBean lc003RequestsBean = new Lc003RequestsBean();
		Lc003RequestsDAO lc003RequestsDAO = new Lc003RequestsDAO();

		try {
			lc003RequestsDAO.setLC003_ID(lc003Id);
			lc003RequestsBean = (Lc003RequestsBean) lc003RequestsDAO.SelectData(lc003RequestsBean);

			return lc003RequestsBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver el bean de LC003_REQUESTS a partir de LC003_ID : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve el Dao de LC003_REQUESTS a partir de su LC003_ID
	 * 
	 * @param lc003Id
	 * @return
	 * @throws Exception
	 */
	public Lc003RequestsDAO getRequestDaoById(long lc003Id) throws Exception {
		Lc003RequestsDAO lc003RequestsDAO = new Lc003RequestsDAO();

		try {
			lc003RequestsDAO.setLC003_ID(lc003Id);
			lc003RequestsDAO = (Lc003RequestsDAO) lc003RequestsDAO.SelectData(lc003RequestsDAO);

			return lc003RequestsDAO;
		} catch (Exception e) {
			infoErrorLog("Error al devolver el dao de LC003_REQUESTS a partir de LC003_ID : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve los datos de las peticiones de un oficio que se
	 * encuentren en un estado determinado
	 * 
	 * @param oficioId
	 * @param stateId
	 * @param co001Id
	 * @return
	 * @throws Exception
	 */
	public ArrayList<Lc003RequestsBean> getRequestsFromOficioByState(int oficioId, int stateId, int co001Id)
			throws Exception {
		CustomLc003RequestsDAO customLc003RequestsDao = new CustomLc003RequestsDAO();
		Lc003RequestsDAO lc003RequestsDao = new Lc003RequestsDAO();
		Lc003RequestsBean lc003RequestsBean = new Lc003RequestsBean();
		ArrayList<Lc003RequestsBean> lc003RequestsBeanArray = new ArrayList<Lc003RequestsBean>();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();

		try {
			String query = customLc003RequestsDao.getSelectRequestsFromOficioByState();

			bindParams.put("P_OFICIO_ID", oficioId);
			bindParams.put("P_STATE_ID", stateId);
			bindParams.put("P_CO001_ID", co001Id);
			bindParams.put("P_DELETED", 0);

			lc003RequestsBeanArray = (ArrayList<Lc003RequestsBean>) lc003RequestsDao.selectItemsFromDDBB(query,
					lc003RequestsBean, bindParams);

			return lc003RequestsBeanArray;
		} catch (Exception e) {
			infoErrorLog(
					"Error al devolver los datos de las peticiones de un oficio que se encuentren en un estado determinado: "
							+ e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve los ficheros asociados a una peticion a partir de su
	 * LC003_ID
	 * 
	 * @param lc003Id
	 * @return
	 * @throws Exception
	 */
	public ArrayList<CstLc004RequestFilesBean> getFileDataByLc003Id(long lc003Id) throws Exception {
		CstLc004RequestFilesDAO cstLc004RequestFilesDao = new CstLc004RequestFilesDAO();
		ArrayList<CstLc004RequestFilesBean> cstLc004RequestFilesBeanArray = new ArrayList<CstLc004RequestFilesBean>();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();

		try {
			String query = cstLc004RequestFilesDao.getSelectFileDataByLc003Id();
			bindParams.put("P_LC003_ID", lc003Id);

			cstLc004RequestFilesBeanArray = (ArrayList<CstLc004RequestFilesBean>) cstLc004RequestFilesDao
					.selectItemsFromDDBB(query, new CstLc004RequestFilesBean(), bindParams);

			return cstLc004RequestFilesBeanArray;
		} catch (Exception e) {
			infoErrorLog("Error al devolver los ficheros asociados a una petición a partir de su LC003_ID : "
					+ e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve los datos del catalogo a partir de su LC009_ID
	 * 
	 * @param lc009Id
	 * @return
	 * @throws Exception
	 */
	public Lc009CatalogueBean getCatalogueById(long lc009Id) throws Exception {
		Lc009CatalogueDAO lc009CatalogueDao = new Lc009CatalogueDAO();
		Lc009CatalogueBean lc009CatalogueBean = new Lc009CatalogueBean();

		try {
			lc009CatalogueDao.setLC009_ID(lc009Id);
			lc009CatalogueBean = (Lc009CatalogueBean) lc009CatalogueDao.SelectData(lc009CatalogueBean);

			return lc009CatalogueBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver los datos del catálogo a partir de su LC009_ID : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve el LEC_NUMBER construido a partir del OFICIO_ID y del
	 * LC009_ID
	 * 
	 * @param oficioId
	 * @param catalogueId
	 * @return
	 * @throws Exception
	 */
	public String getLecNumberFromOficioId(long oficioId, long catalogueId) throws Exception {
		Lc002OficiosDAO lc002OficiosDao = new Lc002OficiosDAO();
		Lc002OficiosBean lc002OficiosBean = new Lc002OficiosBean();
		CspsBean cspBean = new CspsBean();
		LeasBean leasBean = new LeasBean();
		Lc009CatalogueBean lc009CatalogueBean = new Lc009CatalogueBean();
		RemoteSystemMgr remSysMgr = new RemoteSystemMgr();
		String lecNumber = null;
		String year = null;
		String lea = null;
		String csp = null;
		String catalogReq = null;

		try {
			lc002OficiosDao.setLC002_ID(oficioId);
			lc002OficiosBean = (Lc002OficiosBean) lc002OficiosDao.SelectData(lc002OficiosBean);

			cspBean = remSysMgr.getCspBeanFromId((int) lc002OficiosBean.getLC002_CSP_ID());
			csp = cspBean.getCSP_ALIAS();

			leasBean = remSysMgr.getLeaBeanById((int) lc002OficiosBean.getLC002_LEA_ID());
			lea = leasBean.getLEA_ALIAS();

			lc009CatalogueBean = getCatalogueById(catalogueId);
			catalogReq = lc009CatalogueBean.getLC009_CATALOGUE_CODE();

			year = UtilesMgr.getTodayYearSubStr();

			lecNumber = lea + "_" + csp + "_" + "L" + catalogReq + "_%%_" + year;
			return lecNumber;
		} catch (Exception e) {
			infoErrorLog("Error al devolver el LEC_NUMBER construido a partir del OFICIO_ID y del LC009_ID : "
					+ e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve el numero de peticiones de un oficio en un estado
	 * determinado
	 * 
	 * @param oficioId
	 * @param stateId
	 * @param co001Id
	 * @return
	 * @throws Exception
	 */
	public int getCountRequestsFromOficioByState(long oficioId, int stateId, int co001Id) throws Exception {
		CustomLc003RequestsDAO customLc003RequestsDao = new CustomLc003RequestsDAO();
		Lc003RequestsDAO lc003RequestsDao = new Lc003RequestsDAO();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();
		int count = 0;

		try {
			String countQuery = customLc003RequestsDao.getSelectCountRequestsFromOficioByState();

			bindParams.put("P_OFICIO_ID", oficioId);
			bindParams.put("P_STATE_ID", stateId);
			bindParams.put("P_CO001_ID", co001Id);
			bindParams.put("P_DELETED", 0);
			count = lc003RequestsDao.executeSelectCount(countQuery, bindParams);

			return count;
		} catch (Exception e) {
			infoErrorLog("Error al devolver el número de peticiones de un oficio en un estado determinado: "
					+ e.getMessage());
			throw e;
		}
	}

	// TODO Revisar este metodo
	/**
	 * Metodo que devuelve la ruta de envio de una peticion (Necesario Revisar)
	 * 
	 * @param lecNumber
	 * @return
	 * @throws Exception
	 */
	public String getFilePathByLecNumber(String lecNumber) throws Exception {
		String filePath = null;
		Lc003RequestsBean lc003RequestsBean = new Lc003RequestsBean();
		ArrayList<CstLc004RequestFilesBean> cstLc004RequestFilesBeanArray = new ArrayList<CstLc004RequestFilesBean>();
		ArrayList<Fc003DestinatariosBean> fc003DestinatariosBeanArray = new ArrayList<Fc003DestinatariosBean>();
		RemoteSystemMgr remoteSystemMgr = new RemoteSystemMgr();
		FileConfigurationMgr fileConfigMgr = new FileConfigurationMgr();
		PathItem pi = new PathItem();
		FileUtilities fu = new FileUtilities();

		try {
			lc003RequestsBean = getRequestByLecNumber(lecNumber);
			cstLc004RequestFilesBeanArray = getFileDataByLc003Id(lc003RequestsBean.getLC003_ID());
			CstLc004RequestFilesBean fileBean = cstLc004RequestFilesBeanArray.get(0);

			fc003DestinatariosBeanArray = fileConfigMgr.getDestinatarioByFc001IdAndFc002Id(fileBean.getLC004_FC001_ID(),
					fileBean.getLC004_FC002_ID());
			Fc003DestinatariosBean destBean = fc003DestinatariosBeanArray.get(0);

			String fechaDir = Utiles.formatDateToMil(new Date());
			pi.setDate(fechaDir);

			CspsBean cspbean = remoteSystemMgr.getCspBeanFromId((int) destBean.getFC003_CSP_ID());
			pi.setCsp(cspbean.getCSP_ALIAS());

			fu.loadPathByInfoPathId((int) destBean.getFC003_INFO_PATH_ID(), pi);
			filePath = fu.getPathAfterLoad();

			return filePath;
		} catch (Exception e) {
			infoErrorLog("Error al devolver la ruta de envío de una petición: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que insertara un nuevo fichero de Lecrim en la tabla LC004
	 * 
	 * @param lc003Id
	 * @param fc002Id
	 * @param fc001Id
	 * @param fileName
	 * @param filePath
	 * @param co001Id
	 * @throws Exception
	 */
	public void insertLecFile(long lc003Id, long fc002Id, long fc001Id, String fileName, String filePath, long co001Id)
			throws Exception {
		CstLc004RequestFilesDAO cstLc004RequestFilesDao = new CstLc004RequestFilesDAO();

		try {
			infoLog("Insertamos un nuevo fichero de LECRIM en la tabla LC004");
			cstLc004RequestFilesDao.setLC004_LC003_ID(lc003Id);
			cstLc004RequestFilesDao.setLC004_FC002_ID(fc002Id);
			cstLc004RequestFilesDao.setLC004_FC001_ID(fc001Id);
			cstLc004RequestFilesDao.setLC004_FILE_NAME(fileName);
			cstLc004RequestFilesDao.setLC004_FILE_PATH(filePath);
			cstLc004RequestFilesDao.setLC004_CO001_ID(co001Id);

			cstLc004RequestFilesDao.insertObjectDDBB(cstLc004RequestFilesDao.getInsert());
			infoLog("Fichero " + fileName + " insertado");
		} catch (Exception e) {
			infoErrorLog("Error al insertar el fichero " + fileName + " en la tabla LC004 : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve el Dao con los datos del fichero a partir de su LC003_ID
	 * y su FC002_ID
	 * 
	 * @param lc003Id
	 * @param fc002Id
	 * @return
	 * @throws Exception
	 */
	public CstLc004RequestFilesDAO getRequestFileDaoById(long lc003Id, long fc002Id) throws Exception {
		CstLc004RequestFilesDAO cstLc004RequestFilesDao = new CstLc004RequestFilesDAO();

		try {
			cstLc004RequestFilesDao.setLC004_LC003_ID(lc003Id);
			cstLc004RequestFilesDao.setLC004_FC002_ID(fc002Id);
			cstLc004RequestFilesDao = (CstLc004RequestFilesDAO) cstLc004RequestFilesDao
					.SelectData(cstLc004RequestFilesDao);

			return cstLc004RequestFilesDao;
		} catch (Exception e) {
			infoErrorLog("Error al devolver el Dao con los datos del fichero a partir de su LC003_ID y su FC002_ID : "
					+ e.getMessage());
			throw e;
		}
	}
}
