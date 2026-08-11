// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import java.sql.Timestamp;

import core.QtPaExcelRequestBean;
import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class QtPaExcelRequestDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "QT_PA_EXCEL_REQUEST";
	public static final String ALIAS = "qt_pa_excel_request";

	public static final String PRIMARY_KEY_COLUMN_NAME = "MSGID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private byte[] MSGID;
	private String Q_NAME;
	private String CORRID;
	private long PRIORITY;
	private long STATE;
	private Timestamp DELAY;
	private long EXPIRATION;
	private Timestamp TIME_MANAGER_INFO;
	private long LOCAL_ORDER_NO;
	private long CHAIN_NO;
	private long CSCN;
	private long DSCN;
	private Timestamp ENQ_TIME;
	private String ENQ_UID;
	private String ENQ_TID;
	private Timestamp DEQ_TIME;
	private String DEQ_UID;
	private String DEQ_TID;
	private long RETRY_COUNT;
	private String EXCEPTION_QSCHEMA;
	private String EXCEPTION_QUEUE;
	private long STEP_NO;
	private long RECIPIENT_KEY;
	private byte[] DEQUEUE_MSGID;
	private String SENDER_NAME;
	private String SENDER_ADDRESS;
	private long SENDER_PROTOCOL;
	private Timestamp USER_DATA;
	private Timestamp USER_PROP;

	public QtPaExcelRequestDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public QtPaExcelRequestDAO(String dbConnection) {
		super(dbConnection);
	}

	public QtPaExcelRequestDAO(String dbConnection, byte[] MSGID) {
		super(dbConnection);
		this.MSGID = MSGID;
	}

	public QtPaExcelRequestDAO(String dbConnection, byte[] MSGID, String Q_NAME, String CORRID, long PRIORITY,
			long STATE, Timestamp DELAY, long EXPIRATION, Timestamp TIME_MANAGER_INFO, long LOCAL_ORDER_NO,
			long CHAIN_NO, long CSCN, long DSCN, Timestamp ENQ_TIME, String ENQ_UID, String ENQ_TID, Timestamp DEQ_TIME,
			String DEQ_UID, String DEQ_TID, long RETRY_COUNT, String EXCEPTION_QSCHEMA, String EXCEPTION_QUEUE,
			long STEP_NO, long RECIPIENT_KEY, byte[] DEQUEUE_MSGID, String SENDER_NAME, String SENDER_ADDRESS,
			long SENDER_PROTOCOL, Timestamp USER_DATA, Timestamp USER_PROP) {
		super(dbConnection);
		this.MSGID = MSGID;
		this.Q_NAME = Q_NAME;
		this.CORRID = CORRID;
		this.PRIORITY = PRIORITY;
		this.STATE = STATE;
		this.DELAY = DELAY;
		this.EXPIRATION = EXPIRATION;
		this.TIME_MANAGER_INFO = TIME_MANAGER_INFO;
		this.LOCAL_ORDER_NO = LOCAL_ORDER_NO;
		this.CHAIN_NO = CHAIN_NO;
		this.CSCN = CSCN;
		this.DSCN = DSCN;
		this.ENQ_TIME = ENQ_TIME;
		this.ENQ_UID = ENQ_UID;
		this.ENQ_TID = ENQ_TID;
		this.DEQ_TIME = DEQ_TIME;
		this.DEQ_UID = DEQ_UID;
		this.DEQ_TID = DEQ_TID;
		this.RETRY_COUNT = RETRY_COUNT;
		this.EXCEPTION_QSCHEMA = EXCEPTION_QSCHEMA;
		this.EXCEPTION_QUEUE = EXCEPTION_QUEUE;
		this.STEP_NO = STEP_NO;
		this.RECIPIENT_KEY = RECIPIENT_KEY;
		this.DEQUEUE_MSGID = DEQUEUE_MSGID;
		this.SENDER_NAME = SENDER_NAME;
		this.SENDER_ADDRESS = SENDER_ADDRESS;
		this.SENDER_PROTOCOL = SENDER_PROTOCOL;
		this.USER_DATA = USER_DATA;
		this.USER_PROP = USER_PROP;
	}

	public byte[] getMSGID() {
		return MSGID;
	}

	public void setMSGID(byte[] MSGID) {
		this.MSGID = MSGID;
	}

	public String getQ_NAME() {
		return Utiles.esNulo(Q_NAME);
	}

	public void setQ_NAME(String Q_NAME) {
		this.Q_NAME = Q_NAME;
	}

	public String getCORRID() {
		return Utiles.esNulo(CORRID);
	}

	public void setCORRID(String CORRID) {
		this.CORRID = CORRID;
	}

	public long getPRIORITY() {
		return PRIORITY;
	}

	public void setPRIORITY(long PRIORITY) {
		this.PRIORITY = PRIORITY;
	}

	public long getSTATE() {
		return STATE;
	}

	public void setSTATE(long STATE) {
		this.STATE = STATE;
	}

	public Timestamp getDELAY() {
		return DELAY;
	}

	public void setDELAY(Timestamp DELAY) {
		this.DELAY = DELAY;
	}

	public long getEXPIRATION() {
		return EXPIRATION;
	}

	public void setEXPIRATION(long EXPIRATION) {
		this.EXPIRATION = EXPIRATION;
	}

	public Timestamp getTIME_MANAGER_INFO() {
		return TIME_MANAGER_INFO;
	}

	public void setTIME_MANAGER_INFO(Timestamp TIME_MANAGER_INFO) {
		this.TIME_MANAGER_INFO = TIME_MANAGER_INFO;
	}

	public long getLOCAL_ORDER_NO() {
		return LOCAL_ORDER_NO;
	}

	public void setLOCAL_ORDER_NO(long LOCAL_ORDER_NO) {
		this.LOCAL_ORDER_NO = LOCAL_ORDER_NO;
	}

	public long getCHAIN_NO() {
		return CHAIN_NO;
	}

	public void setCHAIN_NO(long CHAIN_NO) {
		this.CHAIN_NO = CHAIN_NO;
	}

	public long getCSCN() {
		return CSCN;
	}

	public void setCSCN(long CSCN) {
		this.CSCN = CSCN;
	}

	public long getDSCN() {
		return DSCN;
	}

	public void setDSCN(long DSCN) {
		this.DSCN = DSCN;
	}

	public Timestamp getENQ_TIME() {
		return ENQ_TIME;
	}

	public void setENQ_TIME(Timestamp ENQ_TIME) {
		this.ENQ_TIME = ENQ_TIME;
	}

	public String getENQ_UID() {
		return Utiles.esNulo(ENQ_UID);
	}

	public void setENQ_UID(String ENQ_UID) {
		this.ENQ_UID = ENQ_UID;
	}

	public String getENQ_TID() {
		return Utiles.esNulo(ENQ_TID);
	}

	public void setENQ_TID(String ENQ_TID) {
		this.ENQ_TID = ENQ_TID;
	}

	public Timestamp getDEQ_TIME() {
		return DEQ_TIME;
	}

	public void setDEQ_TIME(Timestamp DEQ_TIME) {
		this.DEQ_TIME = DEQ_TIME;
	}

	public String getDEQ_UID() {
		return Utiles.esNulo(DEQ_UID);
	}

	public void setDEQ_UID(String DEQ_UID) {
		this.DEQ_UID = DEQ_UID;
	}

	public String getDEQ_TID() {
		return Utiles.esNulo(DEQ_TID);
	}

	public void setDEQ_TID(String DEQ_TID) {
		this.DEQ_TID = DEQ_TID;
	}

	public long getRETRY_COUNT() {
		return RETRY_COUNT;
	}

	public void setRETRY_COUNT(long RETRY_COUNT) {
		this.RETRY_COUNT = RETRY_COUNT;
	}

	public String getEXCEPTION_QSCHEMA() {
		return Utiles.esNulo(EXCEPTION_QSCHEMA);
	}

	public void setEXCEPTION_QSCHEMA(String EXCEPTION_QSCHEMA) {
		this.EXCEPTION_QSCHEMA = EXCEPTION_QSCHEMA;
	}

	public String getEXCEPTION_QUEUE() {
		return Utiles.esNulo(EXCEPTION_QUEUE);
	}

	public void setEXCEPTION_QUEUE(String EXCEPTION_QUEUE) {
		this.EXCEPTION_QUEUE = EXCEPTION_QUEUE;
	}

	public long getSTEP_NO() {
		return STEP_NO;
	}

	public void setSTEP_NO(long STEP_NO) {
		this.STEP_NO = STEP_NO;
	}

	public long getRECIPIENT_KEY() {
		return RECIPIENT_KEY;
	}

	public void setRECIPIENT_KEY(long RECIPIENT_KEY) {
		this.RECIPIENT_KEY = RECIPIENT_KEY;
	}

	public byte[] getDEQUEUE_MSGID() {
		return DEQUEUE_MSGID;
	}

	public void setDEQUEUE_MSGID(byte[] DEQUEUE_MSGID) {
		this.DEQUEUE_MSGID = DEQUEUE_MSGID;
	}

	public String getSENDER_NAME() {
		return Utiles.esNulo(SENDER_NAME);
	}

	public void setSENDER_NAME(String SENDER_NAME) {
		this.SENDER_NAME = SENDER_NAME;
	}

	public String getSENDER_ADDRESS() {
		return Utiles.esNulo(SENDER_ADDRESS);
	}

	public void setSENDER_ADDRESS(String SENDER_ADDRESS) {
		this.SENDER_ADDRESS = SENDER_ADDRESS;
	}

	public long getSENDER_PROTOCOL() {
		return SENDER_PROTOCOL;
	}

	public void setSENDER_PROTOCOL(long SENDER_PROTOCOL) {
		this.SENDER_PROTOCOL = SENDER_PROTOCOL;
	}

	public Timestamp getUSER_DATA() {
		return USER_DATA;
	}

	public void setUSER_DATA(Timestamp USER_DATA) {
		this.USER_DATA = USER_DATA;
	}

	public Timestamp getUSER_PROP() {
		return USER_PROP;
	}

	public void setUSER_PROP(Timestamp USER_PROP) {
		this.USER_PROP = USER_PROP;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			MSGID = r.getBytes("MSGID");
			Q_NAME = r.getString("Q_NAME");
			CORRID = r.getString("CORRID");
			PRIORITY = r.getLong("PRIORITY");
			STATE = r.getLong("STATE");
			DELAY = r.getTimestamp("DELAY");
			EXPIRATION = r.getLong("EXPIRATION");
			TIME_MANAGER_INFO = r.getTimestamp("TIME_MANAGER_INFO");
			LOCAL_ORDER_NO = r.getLong("LOCAL_ORDER_NO");
			CHAIN_NO = r.getLong("CHAIN_NO");
			CSCN = r.getLong("CSCN");
			DSCN = r.getLong("DSCN");
			ENQ_TIME = r.getTimestamp("ENQ_TIME");
			ENQ_UID = r.getString("ENQ_UID");
			ENQ_TID = r.getString("ENQ_TID");
			DEQ_TIME = r.getTimestamp("DEQ_TIME");
			DEQ_UID = r.getString("DEQ_UID");
			DEQ_TID = r.getString("DEQ_TID");
			RETRY_COUNT = r.getLong("RETRY_COUNT");
			EXCEPTION_QSCHEMA = r.getString("EXCEPTION_QSCHEMA");
			EXCEPTION_QUEUE = r.getString("EXCEPTION_QUEUE");
			STEP_NO = r.getLong("STEP_NO");
			RECIPIENT_KEY = r.getLong("RECIPIENT_KEY");
			DEQUEUE_MSGID = r.getBytes("DEQUEUE_MSGID");
			SENDER_NAME = r.getString("SENDER_NAME");
			SENDER_ADDRESS = r.getString("SENDER_ADDRESS");
			SENDER_PROTOCOL = r.getLong("SENDER_PROTOCOL");
			USER_DATA = r.getTimestamp("USER_DATA");
			USER_PROP = r.getTimestamp("USER_PROP");
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de " + this.getClass().getName());
		}
	}

	/**  
	* Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
	*/
	public void loadJson(JSONObject jsonData) throws RdhiDAOException {
		try {
			if (jsonData.has("MSGID")) {
				MSGID = jsonData.getString("MSGID").getBytes();
			}

			if (jsonData.has("Q_NAME")) {
				Q_NAME = jsonData.getString("Q_NAME");
			}

			if (jsonData.has("CORRID")) {
				CORRID = jsonData.getString("CORRID");
			}

			if (jsonData.has("PRIORITY")) {
				PRIORITY = jsonData.getLong("PRIORITY");
			}

			if (jsonData.has("STATE")) {
				STATE = jsonData.getLong("STATE");
			}

			if (jsonData.has("DELAY")) {
				DELAY = Utiles.parseJSONStringToTimestamp(jsonData.getString("DELAY"));
			}

			if (jsonData.has("EXPIRATION")) {
				EXPIRATION = jsonData.getLong("EXPIRATION");
			}

			if (jsonData.has("TIME_MANAGER_INFO")) {
				TIME_MANAGER_INFO = Utiles.parseJSONStringToTimestamp(jsonData.getString("TIME_MANAGER_INFO"));
			}

			if (jsonData.has("LOCAL_ORDER_NO")) {
				LOCAL_ORDER_NO = jsonData.getLong("LOCAL_ORDER_NO");
			}

			if (jsonData.has("CHAIN_NO")) {
				CHAIN_NO = jsonData.getLong("CHAIN_NO");
			}

			if (jsonData.has("CSCN")) {
				CSCN = jsonData.getLong("CSCN");
			}

			if (jsonData.has("DSCN")) {
				DSCN = jsonData.getLong("DSCN");
			}

			if (jsonData.has("ENQ_TIME")) {
				ENQ_TIME = Utiles.parseJSONStringToTimestamp(jsonData.getString("ENQ_TIME"));
			}

			if (jsonData.has("ENQ_UID")) {
				ENQ_UID = jsonData.getString("ENQ_UID");
			}

			if (jsonData.has("ENQ_TID")) {
				ENQ_TID = jsonData.getString("ENQ_TID");
			}

			if (jsonData.has("DEQ_TIME")) {
				DEQ_TIME = Utiles.parseJSONStringToTimestamp(jsonData.getString("DEQ_TIME"));
			}

			if (jsonData.has("DEQ_UID")) {
				DEQ_UID = jsonData.getString("DEQ_UID");
			}

			if (jsonData.has("DEQ_TID")) {
				DEQ_TID = jsonData.getString("DEQ_TID");
			}

			if (jsonData.has("RETRY_COUNT")) {
				RETRY_COUNT = jsonData.getLong("RETRY_COUNT");
			}

			if (jsonData.has("EXCEPTION_QSCHEMA")) {
				EXCEPTION_QSCHEMA = jsonData.getString("EXCEPTION_QSCHEMA");
			}

			if (jsonData.has("EXCEPTION_QUEUE")) {
				EXCEPTION_QUEUE = jsonData.getString("EXCEPTION_QUEUE");
			}

			if (jsonData.has("STEP_NO")) {
				STEP_NO = jsonData.getLong("STEP_NO");
			}

			if (jsonData.has("RECIPIENT_KEY")) {
				RECIPIENT_KEY = jsonData.getLong("RECIPIENT_KEY");
			}

			if (jsonData.has("DEQUEUE_MSGID")) {
				DEQUEUE_MSGID = jsonData.getString("DEQUEUE_MSGID").getBytes();
			}

			if (jsonData.has("SENDER_NAME")) {
				SENDER_NAME = jsonData.getString("SENDER_NAME");
			}

			if (jsonData.has("SENDER_ADDRESS")) {
				SENDER_ADDRESS = jsonData.getString("SENDER_ADDRESS");
			}

			if (jsonData.has("SENDER_PROTOCOL")) {
				SENDER_PROTOCOL = jsonData.getLong("SENDER_PROTOCOL");
			}

			if (jsonData.has("USER_DATA")) {
				USER_DATA = Utiles.parseJSONStringToTimestamp(jsonData.getString("USER_DATA"));
			}

			if (jsonData.has("USER_PROP")) {
				USER_PROP = Utiles.parseJSONStringToTimestamp(jsonData.getString("USER_PROP"));
			}

		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de " + this.getClass().getName());
		}
	}

	/**
	* 
	* @return 
	*/
	public String[] getPkColumnNames() {

		String[] var = { "MSGID" };
		return var;
	}

	/**
	* Funcion quedevolverá la estructura necesaria para poder realizar las querys a través de spring
	* No deberíamos utilizarla manualmente nunca
	* 
	* @return 
	*/
	protected SqlParameterSource getSqlParameterSource() {
		SqlParameterSource namedParameters = new BeanPropertySqlParameterSource(this);
		return namedParameters;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase sin utilizar los ids. Esta query esta pensada para las tablas que tienen
	* una clave secuencial autogenerada. no enviamos el id y es la bd la que la genera
	* 
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsert() {
		insert = "Insert into " + TABLA
				+ " ( Q_NAME, CORRID, PRIORITY, STATE, DELAY, EXPIRATION, TIME_MANAGER_INFO, LOCAL_ORDER_NO, CHAIN_NO, CSCN, DSCN, ENQ_TIME, ENQ_UID, ENQ_TID, DEQ_TIME, DEQ_UID, DEQ_TID, RETRY_COUNT, EXCEPTION_QSCHEMA, EXCEPTION_QUEUE, STEP_NO, RECIPIENT_KEY, DEQUEUE_MSGID, SENDER_NAME, SENDER_ADDRESS, SENDER_PROTOCOL, USER_DATA, USER_PROP ) Values ( :Q_NAME, :CORRID, :PRIORITY, :STATE, :DELAY, :EXPIRATION, :TIME_MANAGER_INFO, :LOCAL_ORDER_NO, :CHAIN_NO, :CSCN, :DSCN, :ENQ_TIME, :ENQ_UID, :ENQ_TID, :DEQ_TIME, :DEQ_UID, :DEQ_TID, :RETRY_COUNT, :EXCEPTION_QSCHEMA, :EXCEPTION_QUEUE, :STEP_NO, :RECIPIENT_KEY, :DEQUEUE_MSGID, :SENDER_NAME, :SENDER_ADDRESS, :SENDER_PROTOCOL, :USER_DATA, :USER_PROP )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( MSGID, Q_NAME, CORRID, PRIORITY, STATE, DELAY, EXPIRATION, TIME_MANAGER_INFO, LOCAL_ORDER_NO, CHAIN_NO, CSCN, DSCN, ENQ_TIME, ENQ_UID, ENQ_TID, DEQ_TIME, DEQ_UID, DEQ_TID, RETRY_COUNT, EXCEPTION_QSCHEMA, EXCEPTION_QUEUE, STEP_NO, RECIPIENT_KEY, DEQUEUE_MSGID, SENDER_NAME, SENDER_ADDRESS, SENDER_PROTOCOL, USER_DATA, USER_PROP ) Values ( :MSGID, :Q_NAME, :CORRID, :PRIORITY, :STATE, :DELAY, :EXPIRATION, :TIME_MANAGER_INFO, :LOCAL_ORDER_NO, :CHAIN_NO, :CSCN, :DSCN, :ENQ_TIME, :ENQ_UID, :ENQ_TID, :DEQ_TIME, :DEQ_UID, :DEQ_TID, :RETRY_COUNT, :EXCEPTION_QSCHEMA, :EXCEPTION_QUEUE, :STEP_NO, :RECIPIENT_KEY, :DEQUEUE_MSGID, :SENDER_NAME, :SENDER_ADDRESS, :SENDER_PROTOCOL, :USER_DATA, :USER_PROP )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where MSGID=:MSGID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".MSGID=:MSGID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".MSGID=:MSGID," + ALIAS + ".Q_NAME= :Q_NAME ,"
				+ ALIAS + ".CORRID= :CORRID ," + ALIAS + ".PRIORITY= :PRIORITY ," + ALIAS + ".STATE= :STATE ," + ALIAS
				+ ".DELAY= :DELAY ," + ALIAS + ".EXPIRATION= :EXPIRATION ," + ALIAS
				+ ".TIME_MANAGER_INFO= :TIME_MANAGER_INFO ," + ALIAS + ".LOCAL_ORDER_NO= :LOCAL_ORDER_NO ," + ALIAS
				+ ".CHAIN_NO= :CHAIN_NO ," + ALIAS + ".CSCN= :CSCN ," + ALIAS + ".DSCN= :DSCN ," + ALIAS
				+ ".ENQ_TIME= :ENQ_TIME ," + ALIAS + ".ENQ_UID= :ENQ_UID ," + ALIAS + ".ENQ_TID= :ENQ_TID ," + ALIAS
				+ ".DEQ_TIME= :DEQ_TIME ," + ALIAS + ".DEQ_UID= :DEQ_UID ," + ALIAS + ".DEQ_TID= :DEQ_TID ," + ALIAS
				+ ".RETRY_COUNT= :RETRY_COUNT ," + ALIAS + ".EXCEPTION_QSCHEMA= :EXCEPTION_QSCHEMA ," + ALIAS
				+ ".EXCEPTION_QUEUE= :EXCEPTION_QUEUE ," + ALIAS + ".STEP_NO= :STEP_NO ," + ALIAS
				+ ".RECIPIENT_KEY= :RECIPIENT_KEY ," + ALIAS + ".DEQUEUE_MSGID= :DEQUEUE_MSGID ," + ALIAS
				+ ".SENDER_NAME= :SENDER_NAME ," + ALIAS + ".SENDER_ADDRESS= :SENDER_ADDRESS ," + ALIAS
				+ ".SENDER_PROTOCOL= :SENDER_PROTOCOL ," + ALIAS + ".USER_DATA= :USER_DATA ," + ALIAS
				+ ".USER_PROP= :USER_PROP " + " where " + ALIAS + ".MSGID=:MSGID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return QtPaExcelRequestBean
	 */
	public QtPaExcelRequestBean toBean() throws RdhiDAOException {
		try {
			QtPaExcelRequestBean obj = new QtPaExcelRequestBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
