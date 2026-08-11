package es.dars.sigma.lecrim.managers;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;

import org.apache.commons.io.FilenameUtils;

import customs.mappers.LecrimRequestNumberMapper;
import es.dars.lecrim.managers.LecRequestMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiSQLConnectionException;
import hibernateLecBeans.Lc003RequestsBean;
import hibernateLecDaos.Lc003RequestsDAO;
import hibernateLecRspDaos.Lc025ResponsesDAO;
import hibernateLecRspDaos.custom.CustomLc025ResponsesDAO;
import sigma.core.mgr.LecIntegrationMgr;
import utilities.Log4jGenerator;
import utilities.Utiles;
import utilities.constants.DBConstants;
import utilities.constants.ResponseConstants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.constants.ResponsesTypeConstants;
import utilities.manager.AbstractMgr;

public class LecrimResponseManager extends AbstractMgr {

	public static Log4jGenerator log = new Log4jGenerator();

	/**
	 * Este metodo se llamará para insertar los ficheros en la tabla y evitar
	 * ficheros duplicados.
	 * 
	 * @param fileName
	 * @throws Exception
	 */
	public int insertPreUnmarshalLecResponse(String fileName, String filePath) throws Exception {
		LecRequestMgr lecReqMgr = new LecRequestMgr();
		Lc003RequestsBean lc003RequestsBean = new Lc003RequestsBean();
		int rspId = 0;
		String lecNumber = null;

		try {
			infoLog("Insertamos en la tabla RESPONSES un nuevo nombre de fichero");
			Lc025ResponsesDAO lecRspDao = new Lc025ResponsesDAO(DBConstants.DB_CONNECTION_LEC_RSP);

			// Obtenemos el LEC_NUMBER a partir del nombre del fichero y buscamos el id de
			// la petición que corresponde a la respuesta
			infoLog("Obtenemos el LEC_NUMBER a partir del nombre del fichero " + fileName
					+ " y buscamos el id de la petición que corresponde a la respuesta");
			LecrimRequestNumberMapper lecReqMapper = new LecrimRequestNumberMapper(fileName);
			lecNumber = lecReqMapper.getLecNumber();

			// Recuperamos el bean a partir del lecNumber
			infoLog("Recuperamos el bean a partir del lecNumber.");
			lc003RequestsBean = lecReqMgr.getRequestByLecNumber(lecNumber);

			// Le asignamos el id de su petición correspondiente
			infoLog("Le asignamos el id de la petición correspondiente.");
			lecRspDao.setLC025_LC003_ID(lc003RequestsBean.getLC003_ID());

			lecRspDao.setLC025_FILENAME(fileName);
			lecRspDao.setLC025_FILEPATH(filePath);
			lecRspDao.setLC025_RSP_PROC_STATE_ID(ResponseProcessStateConstants.XML_RECIBIDO);
			lecRspDao.setLC025_RSP_STATUS_ID(ResponseConstants.RESPONSE_STATUS_COMPLETE);

			lecRspDao.setLC025_RECEPTION_DATE(getCurrentTimeStamp());
			lecRspDao.setLC025_CREATION_DATE(getCurrentTimeStamp());

			lecRspDao.setLC025_ETSI_TYPE(0);
			// TODO cargar el tipo de dato correspondiente
			lecRspDao.setLC025_DATA_TYPE(0);
			lecRspDao.setLC025_LC027_ID(99);

			rspId = lecRspDao.InsertData();

			return rspId;
		} catch (Exception e) {
			infoErrorLog("Error al insertar la respuesta en la base de datos: " + e.getMessage());
			throw e;
		}

	}

	/**
	 * 
	 * @param fileName
	 * @throws Exception
	 */
	public void updateLecReqResponse(String fileName) throws Exception {
		try {
			infoLog("Actualizamos la tabla de respuesta con su petición en la tabla RESPONSES un nuevo nombre de fichero.");

			LecrimRequestNumberMapper lecReqMapper = new LecrimRequestNumberMapper(fileName);
			// Lc025ResponsesDAO lecRspDao = new
			// Lc025ResponsesDAO(DBConstants.DB_CONNECTION_LEC_RSP);
			// String query = "SELECT * FROM LC025_RESPONSES WHERE LC025_FILENAME = '" +
			// fileName+ "'";
			// lecRspDao = (Lc025ResponsesDAO) lecRspDao.selectObjectFromDAO(query,
			// lecRspDao);
			LecIntegrationMgr lecIntMgr = new LecIntegrationMgr();
			Lc003RequestsDAO lc003Dao = lecIntMgr.getLC003DaoFromReqNumber(lecReqMapper.getLecNumber());

			Lc025ResponsesDAO lecRspDao = new Lc025ResponsesDAO(DBConstants.DB_CONNECTION_LEC_RSP);
			String query = "SELECT * FROM LC025_RESPONSES WHERE LC025_FILENAME = '" + fileName + "'";
			lecRspDao = (Lc025ResponsesDAO) lecRspDao.selectObjectFromDAO(query, lecRspDao);
			lecRspDao.setLC025_LC003_ID(lc003Dao.getLC003_ID());
			lecRspDao.updateData();

		} catch (Exception e) {
			infoErrorLog("Error al actualizar la respuesta en la base de datos: " + e.getMessage());
			throw e;
		}

	}

	/**
	 * Método para obtener el id de una respuesta a partir de
	 * 
	 * @param fileName
	 * @throws Exception
	 */
	public int getResponseIdFromFileName(String fileName) throws Exception {
		try {

			Lc025ResponsesDAO lecRspDao = new Lc025ResponsesDAO(DBConstants.DB_CONNECTION_LEC_RSP);
			String query = "SELECT * FROM LC025_RESPONSES WHERE LC025_FILENAME = '" + fileName + "'";
			lecRspDao = (Lc025ResponsesDAO) lecRspDao.selectObjectFromDAO(query, lecRspDao);

			return (int) lecRspDao.getLC025_ID();
		} catch (Exception e) {
			infoErrorLog("Error al obtener el id de la respuesta a partir de fileName: " + e.getMessage());
			throw e;
		}

	}

	/**
	 * Metodo que busca el nombre de un fichero en la tabla RESPONSES y devuelve si
	 * existen ocurrencias
	 * 
	 * @param fileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public int lecrimResponseExists(String fileName) throws RdhiManagerException {

		infoLog("Buscamos en la tabla LC025_RESPONSES el nombre del fichero.");
		int count = 0;
		try {
			// TODO verificar como vamso a gestionar la conexion
			// Lc025ResponsesDAO lecRspDao = new Lc025ResponsesDAO();
			Lc025ResponsesDAO lecRspDao = new Lc025ResponsesDAO(DBConstants.DB_CONNECTION_LEC_RSP);
			count = lecRspDao.executeSelectCount(
					"SELECT COUNT (*) FROM LC025_RESPONSES WHERE LC025_FILENAME = '" + fileName + "'");
		} catch (Exception e) {
			infoErrorLog(
					"Error al buscar el nombre del fichero " + fileName + " en la tabla RESPONSES: " + e.getMessage());
			throw new RdhiManagerException(e.getMessage());
		}
		return count;
	}

	/****************** QUERYS DE ACTUALIZACION *************************/

	/**
	 * Metodo que cambia de estado una respuesta-
	 * 
	 * @param fileName
	 *            Registro de respuesta.
	 * @param State
	 *            Estado al que le vamos a pasar.
	 * @throws RdhiManagerException
	 * @throws RdhiSQLConnectionException
	 * @throws RdhiDAOException
	 * @throws Exception
	 */
	public void updateResponseProcessState(String fileName, int State) throws Exception {

		try {

			Lc025ResponsesDAO lcRspDao = new Lc025ResponsesDAO(DBConstants.DB_CONNECTION_LEC_RSP);
			// FIXME
			// Recuperamos los datos de la respuesta de BBDDs
			String query = "UPDATE LC025_RESPONSES SET LC025_RSP_PROC_STATE_ID = " + State + " WHERE LC025_FILENAME = '"
					+ fileName + "'";
			lcRspDao.executeUpdateDDBB(query);

		} catch (Exception e) {
			infoErrorLog("Error al actualizar el estado de la respuesta: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que actualiza las columnas de la respuesta que almacenan su nombre y
	 * su localizacion.
	 * 
	 * @throws RdhiManagerException
	 */
	public void updateFilePath(String srcPath, String newFilePath) throws Exception {
		String fileName = "error en lecrimResponseManager updateFilePath";
		try {
			fileName = FilenameUtils.getName(srcPath);
			Lc025ResponsesDAO lcRspDao = new Lc025ResponsesDAO(DBConstants.DB_CONNECTION_LEC_RSP);

			// FCG HARDCODE
			// Actualizamos la ruta del fichero de la respuesta
			String query = "UPDATE LC025_RESPONSES SET LC025_FILEPATH ='" + newFilePath + "' WHERE LC025_FILENAME = '"
					+ fileName + "'";
			// Recuperamos los datos de la respuesta de BBDDs
			lcRspDao.executeUpdateDDBB(query);

		} catch (Exception e) {
			infoErrorLog("Error al actualizar el filePath de la petición con el fichero " + fileName + " : "
					+ e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo para obtener la fecha de recepcion del xml
	 * 
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public Timestamp getFirstReceptionDate(String fileName) throws Exception {
		// Lc025ResponsesDAO lecRspDao = new Lc025ResponsesDAO();
		try {
			Lc025ResponsesDAO lecRspDao = new Lc025ResponsesDAO(DBConstants.DB_CONNECTION_LEC_RSP);
			// lecRspDao.setLC025_FILENAME(fileName);;
			String querySelect = "SELECT * FROM LC025_RESPONSES WHERE LC025_FILENAME = '" + fileName + "'";
			// Recuperamos los datos de la respuesta de BBDDs
			lecRspDao = (Lc025ResponsesDAO) lecRspDao.selectObjectFromDAO(querySelect, lecRspDao);

			return lecRspDao.getLC025_RECEPTION_DATE();

		} catch (RdhiDAOException e) {
			// Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			infoErrorLog("Error al recuperar la fecha de la última respuesta existente");
			throw e;
		} catch (Exception e) {
			infoErrorLog("Error al obtener la fecha de recepción del xml " + fileName + " : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para devolver la fecha de recepcion de una respuesta con formato
	 * RDHIDate
	 * 
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public String getFirstReceptionDateWithFormat(String fileName) throws Exception {
		String strDate = "";
		try {

			Timestamp tstmp = getFirstReceptionDate(fileName);
			Date auxdate = new Date(tstmp.getTime());
			strDate = Utiles.formatDatetoGeneralizedTimeRDHI(auxdate);
			return strDate;
		} catch (Exception e) {
			infoErrorLog("Error al devolver la fecha de recepción de la respuesta: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método que devuelve el timestamp de la fecha actual del servidor
	 * 
	 * @return
	 */
	private static Timestamp getCurrentTimeStamp() throws Exception {
		Date today = new java.util.Date();
		Timestamp time = new Timestamp(today.getTime());
		return time;
	}

	/**
	 * Metodo que actualiza el tipo de fichero de respuesta recibido una vez
	 * superadas las validaciones
	 * 
	 * @param fileTypeId
	 * @param fileName
	 * @throws Exception
	 */
	public void updateResponseFileTypeAfterValidation(int fileTypeId, String fileName) throws Exception {
		HashMap<String, Object> bindParams = new HashMap<String, Object>();
		CustomLc025ResponsesDAO customLc025ResponsesDao = new CustomLc025ResponsesDAO();

		bindParams.put("P_LC027_ID", fileTypeId);
		bindParams.put("P_FILENAME", fileName);

		try {
			String query = customLc025ResponsesDao.getUpdateLc0027IdByLecNumber();
			customLc025ResponsesDao.executeUpdateDDBB(query, bindParams);
		} catch (Exception e) {
			infoErrorLog("Error al actualizar el tipo de fichero de respuesta recibido: " + e.getMessage());
			throw e;
		}
	}

}
