// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import java.sql.Blob;

import core.Hi1RequestsOriginalBckBean;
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

public class Hi1RequestsOriginalBckDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_REQUESTS_ORIGINAL_BCK";
	public static final String ALIAS = "hi1_requests_original_bck";

	public static final String PRIMARY_KEY_COLUMN_NAME = "HI1_REQUEST_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long HI1_REQUEST_PK_ID;
	private long HI1_REQUEST_ID;
	private String START_DATE;
	private String END_DATE;
	private String USER_NAME;
	private String CREATION_DATE;
	private long PRIORITY_ID;
	private long WARRANT_ID;
	private long CSP_ID;
	private long INPUT_FIELD_ID;
	private String CONTACT_INFO;
	private long HI_STATE_ID;
	private String REJECTION_CAUSE;
	private String COD_GRUPO;
	private long DILIG_PREV_ID;
	private String EDITING_USER_NAME;
	private String MODIFICATION_DATE;
	private long INTERCEPTION_MODE_ID;
	private long HI1_FILE_TYPE_ID;
	private long NETWORK_ID;
	private String FILE_PATH;
	private String FILE_NAME;
	private long IS_DELETED;
	private String COMMENTS_TO_ADMIN;
	private long CSP_STATUS_ID;
	private long MC_STATUS_ID;
	private long WMS_STATUS_ID;
	private String REQUEST_ID;
	private long DELIVERY_AUDIO_TYPE_ID;
	private String CSP_MESSAGE;
	private long SOURCE_SYSTEM_ID;
	private Blob SYSTEM_USERS;
	private String LIID;
	private long CR_ID;
	private long LEA_ID;
	private long FLAG_CLOSER;
	private long AD_H_NODE_ID;
	private long HI1_ROOT_ID;
	private long ROOT_MONITORING_STATE;
	private long ROOT_RECEPTION_STATE;
	private long CO001_PROCESS_ID;

	public Hi1RequestsOriginalBckDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1RequestsOriginalBckDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1RequestsOriginalBckDAO(String dbConnection, long HI1_REQUEST_PK_ID, long HI1_REQUEST_ID,
			String START_DATE, String END_DATE, String USER_NAME, long WARRANT_ID, long CSP_ID, long INPUT_FIELD_ID,
			long HI_STATE_ID, long IS_DELETED, long ROOT_MONITORING_STATE, long ROOT_RECEPTION_STATE,
			long CO001_PROCESS_ID) {
		super(dbConnection);
		this.HI1_REQUEST_PK_ID = HI1_REQUEST_PK_ID;
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
		this.START_DATE = START_DATE;
		this.END_DATE = END_DATE;
		this.USER_NAME = USER_NAME;
		this.WARRANT_ID = WARRANT_ID;
		this.CSP_ID = CSP_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.HI_STATE_ID = HI_STATE_ID;
		this.IS_DELETED = IS_DELETED;
		this.ROOT_MONITORING_STATE = ROOT_MONITORING_STATE;
		this.ROOT_RECEPTION_STATE = ROOT_RECEPTION_STATE;
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public Hi1RequestsOriginalBckDAO(String dbConnection, long HI1_REQUEST_PK_ID, long HI1_REQUEST_ID,
			String START_DATE, String END_DATE, String USER_NAME, String CREATION_DATE, long PRIORITY_ID,
			long WARRANT_ID, long CSP_ID, long INPUT_FIELD_ID, String CONTACT_INFO, long HI_STATE_ID,
			String REJECTION_CAUSE, String COD_GRUPO, long DILIG_PREV_ID, String EDITING_USER_NAME,
			String MODIFICATION_DATE, long INTERCEPTION_MODE_ID, long HI1_FILE_TYPE_ID, long NETWORK_ID,
			String FILE_PATH, String FILE_NAME, long IS_DELETED, String COMMENTS_TO_ADMIN, long CSP_STATUS_ID,
			long MC_STATUS_ID, long WMS_STATUS_ID, String REQUEST_ID, long DELIVERY_AUDIO_TYPE_ID, String CSP_MESSAGE,
			long SOURCE_SYSTEM_ID, Blob SYSTEM_USERS, String LIID, long CR_ID, long LEA_ID, long FLAG_CLOSER,
			long AD_H_NODE_ID, long HI1_ROOT_ID, long ROOT_MONITORING_STATE, long ROOT_RECEPTION_STATE,
			long CO001_PROCESS_ID) {
		super(dbConnection);
		this.HI1_REQUEST_PK_ID = HI1_REQUEST_PK_ID;
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
		this.START_DATE = START_DATE;
		this.END_DATE = END_DATE;
		this.USER_NAME = USER_NAME;
		this.CREATION_DATE = CREATION_DATE;
		this.PRIORITY_ID = PRIORITY_ID;
		this.WARRANT_ID = WARRANT_ID;
		this.CSP_ID = CSP_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.CONTACT_INFO = CONTACT_INFO;
		this.HI_STATE_ID = HI_STATE_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.COD_GRUPO = COD_GRUPO;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.MODIFICATION_DATE = MODIFICATION_DATE;
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
		this.NETWORK_ID = NETWORK_ID;
		this.FILE_PATH = FILE_PATH;
		this.FILE_NAME = FILE_NAME;
		this.IS_DELETED = IS_DELETED;
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.REQUEST_ID = REQUEST_ID;
		this.DELIVERY_AUDIO_TYPE_ID = DELIVERY_AUDIO_TYPE_ID;
		this.CSP_MESSAGE = CSP_MESSAGE;
		this.SOURCE_SYSTEM_ID = SOURCE_SYSTEM_ID;
		this.SYSTEM_USERS = SYSTEM_USERS;
		this.LIID = LIID;
		this.CR_ID = CR_ID;
		this.LEA_ID = LEA_ID;
		this.FLAG_CLOSER = FLAG_CLOSER;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
		this.HI1_ROOT_ID = HI1_ROOT_ID;
		this.ROOT_MONITORING_STATE = ROOT_MONITORING_STATE;
		this.ROOT_RECEPTION_STATE = ROOT_RECEPTION_STATE;
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public long getHI1_REQUEST_PK_ID() {
		return HI1_REQUEST_PK_ID;
	}

	public void setHI1_REQUEST_PK_ID(long HI1_REQUEST_PK_ID) {
		this.HI1_REQUEST_PK_ID = HI1_REQUEST_PK_ID;
	}

	public long getHI1_REQUEST_ID() {
		return HI1_REQUEST_ID;
	}

	public void setHI1_REQUEST_ID(long HI1_REQUEST_ID) {
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
	}

	public String getSTART_DATE() {
		return Utiles.esNulo(START_DATE);
	}

	public void setSTART_DATE(String START_DATE) {
		this.START_DATE = START_DATE;
	}

	public String getEND_DATE() {
		return Utiles.esNulo(END_DATE);
	}

	public void setEND_DATE(String END_DATE) {
		this.END_DATE = END_DATE;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public long getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(long PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public long getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(long WARRANT_ID) {
		this.WARRANT_ID = WARRANT_ID;
	}

	public long getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public String getCONTACT_INFO() {
		return Utiles.esNulo(CONTACT_INFO);
	}

	public void setCONTACT_INFO(String CONTACT_INFO) {
		this.CONTACT_INFO = CONTACT_INFO;
	}

	public long getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(long HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public String getREJECTION_CAUSE() {
		return Utiles.esNulo(REJECTION_CAUSE);
	}

	public void setREJECTION_CAUSE(String REJECTION_CAUSE) {
		this.REJECTION_CAUSE = REJECTION_CAUSE;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public long getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(long DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);
	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public String getMODIFICATION_DATE() {
		return Utiles.esNulo(MODIFICATION_DATE);
	}

	public void setMODIFICATION_DATE(String MODIFICATION_DATE) {
		this.MODIFICATION_DATE = MODIFICATION_DATE;
	}

	public long getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;
	}

	public void setINTERCEPTION_MODE_ID(long INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public long getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;
	}

	public void setHI1_FILE_TYPE_ID(long HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public long getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(long NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public String getFILE_PATH() {
		return Utiles.esNulo(FILE_PATH);
	}

	public void setFILE_PATH(String FILE_PATH) {
		this.FILE_PATH = FILE_PATH;
	}

	public String getFILE_NAME() {
		return Utiles.esNulo(FILE_NAME);
	}

	public void setFILE_NAME(String FILE_NAME) {
		this.FILE_NAME = FILE_NAME;
	}

	public long getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(long IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return Utiles.esNulo(COMMENTS_TO_ADMIN);
	}

	public void setCOMMENTS_TO_ADMIN(String COMMENTS_TO_ADMIN) {
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
	}

	public long getCSP_STATUS_ID() {
		return CSP_STATUS_ID;
	}

	public void setCSP_STATUS_ID(long CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public long getMC_STATUS_ID() {
		return MC_STATUS_ID;
	}

	public void setMC_STATUS_ID(long MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public long getWMS_STATUS_ID() {
		return WMS_STATUS_ID;
	}

	public void setWMS_STATUS_ID(long WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getREQUEST_ID() {
		return Utiles.esNulo(REQUEST_ID);
	}

	public void setREQUEST_ID(String REQUEST_ID) {
		this.REQUEST_ID = REQUEST_ID;
	}

	public long getDELIVERY_AUDIO_TYPE_ID() {
		return DELIVERY_AUDIO_TYPE_ID;
	}

	public void setDELIVERY_AUDIO_TYPE_ID(long DELIVERY_AUDIO_TYPE_ID) {
		this.DELIVERY_AUDIO_TYPE_ID = DELIVERY_AUDIO_TYPE_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);
	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public long getSOURCE_SYSTEM_ID() {
		return SOURCE_SYSTEM_ID;
	}

	public void setSOURCE_SYSTEM_ID(long SOURCE_SYSTEM_ID) {
		this.SOURCE_SYSTEM_ID = SOURCE_SYSTEM_ID;
	}

	public Blob getSYSTEM_USERS() {
		return SYSTEM_USERS;
	}

	public void setSYSTEM_USERS(Blob SYSTEM_USERS) {
		this.SYSTEM_USERS = SYSTEM_USERS;
	}

	public String getLIID() {
		return Utiles.esNulo(LIID);
	}

	public void setLIID(String LIID) {
		this.LIID = LIID;
	}

	public long getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(long LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public long getFLAG_CLOSER() {
		return FLAG_CLOSER;
	}

	public void setFLAG_CLOSER(long FLAG_CLOSER) {
		this.FLAG_CLOSER = FLAG_CLOSER;
	}

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public long getHI1_ROOT_ID() {
		return HI1_ROOT_ID;
	}

	public void setHI1_ROOT_ID(long HI1_ROOT_ID) {
		this.HI1_ROOT_ID = HI1_ROOT_ID;
	}

	public long getROOT_MONITORING_STATE() {
		return ROOT_MONITORING_STATE;
	}

	public void setROOT_MONITORING_STATE(long ROOT_MONITORING_STATE) {
		this.ROOT_MONITORING_STATE = ROOT_MONITORING_STATE;
	}

	public long getROOT_RECEPTION_STATE() {
		return ROOT_RECEPTION_STATE;
	}

	public void setROOT_RECEPTION_STATE(long ROOT_RECEPTION_STATE) {
		this.ROOT_RECEPTION_STATE = ROOT_RECEPTION_STATE;
	}

	public long getCO001_PROCESS_ID() {
		return CO001_PROCESS_ID;
	}

	public void setCO001_PROCESS_ID(long CO001_PROCESS_ID) {
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_REQUEST_PK_ID = r.getLong("HI1_REQUEST_PK_ID");
			HI1_REQUEST_ID = r.getLong("HI1_REQUEST_ID");
			START_DATE = r.getString("START_DATE");
			END_DATE = r.getString("END_DATE");
			USER_NAME = r.getString("USER_NAME");
			CREATION_DATE = r.getString("CREATION_DATE");
			PRIORITY_ID = r.getLong("PRIORITY_ID");
			WARRANT_ID = r.getLong("WARRANT_ID");
			CSP_ID = r.getLong("CSP_ID");
			INPUT_FIELD_ID = r.getLong("INPUT_FIELD_ID");
			CONTACT_INFO = r.getString("CONTACT_INFO");
			HI_STATE_ID = r.getLong("HI_STATE_ID");
			REJECTION_CAUSE = r.getString("REJECTION_CAUSE");
			COD_GRUPO = r.getString("COD_GRUPO");
			DILIG_PREV_ID = r.getLong("DILIG_PREV_ID");
			EDITING_USER_NAME = r.getString("EDITING_USER_NAME");
			MODIFICATION_DATE = r.getString("MODIFICATION_DATE");
			INTERCEPTION_MODE_ID = r.getLong("INTERCEPTION_MODE_ID");
			HI1_FILE_TYPE_ID = r.getLong("HI1_FILE_TYPE_ID");
			NETWORK_ID = r.getLong("NETWORK_ID");
			FILE_PATH = r.getString("FILE_PATH");
			FILE_NAME = r.getString("FILE_NAME");
			IS_DELETED = r.getLong("IS_DELETED");
			COMMENTS_TO_ADMIN = r.getString("COMMENTS_TO_ADMIN");
			CSP_STATUS_ID = r.getLong("CSP_STATUS_ID");
			MC_STATUS_ID = r.getLong("MC_STATUS_ID");
			WMS_STATUS_ID = r.getLong("WMS_STATUS_ID");
			REQUEST_ID = r.getString("REQUEST_ID");
			DELIVERY_AUDIO_TYPE_ID = r.getLong("DELIVERY_AUDIO_TYPE_ID");
			CSP_MESSAGE = r.getString("CSP_MESSAGE");
			SOURCE_SYSTEM_ID = r.getLong("SOURCE_SYSTEM_ID");
			SYSTEM_USERS = r.getBlob("SYSTEM_USERS");
			LIID = r.getString("LIID");
			CR_ID = r.getLong("CR_ID");
			LEA_ID = r.getLong("LEA_ID");
			FLAG_CLOSER = r.getLong("FLAG_CLOSER");
			AD_H_NODE_ID = r.getLong("AD_H_NODE_ID");
			HI1_ROOT_ID = r.getLong("HI1_ROOT_ID");
			ROOT_MONITORING_STATE = r.getLong("ROOT_MONITORING_STATE");
			ROOT_RECEPTION_STATE = r.getLong("ROOT_RECEPTION_STATE");
			CO001_PROCESS_ID = r.getLong("CO001_PROCESS_ID");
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
			if (jsonData.has("HI1_REQUEST_PK_ID")) {
				HI1_REQUEST_PK_ID = jsonData.getLong("HI1_REQUEST_PK_ID");
			}

			if (jsonData.has("HI1_REQUEST_ID")) {
				HI1_REQUEST_ID = jsonData.getLong("HI1_REQUEST_ID");
			}

			if (jsonData.has("START_DATE")) {
				START_DATE = jsonData.getString("START_DATE");
			}

			if (jsonData.has("END_DATE")) {
				END_DATE = jsonData.getString("END_DATE");
			}

			if (jsonData.has("USER_NAME")) {
				USER_NAME = jsonData.getString("USER_NAME");
			}

			if (jsonData.has("CREATION_DATE")) {
				CREATION_DATE = jsonData.getString("CREATION_DATE");
			}

			if (jsonData.has("PRIORITY_ID")) {
				PRIORITY_ID = jsonData.getLong("PRIORITY_ID");
			}

			if (jsonData.has("WARRANT_ID")) {
				WARRANT_ID = jsonData.getLong("WARRANT_ID");
			}

			if (jsonData.has("CSP_ID")) {
				CSP_ID = jsonData.getLong("CSP_ID");
			}

			if (jsonData.has("INPUT_FIELD_ID")) {
				INPUT_FIELD_ID = jsonData.getLong("INPUT_FIELD_ID");
			}

			if (jsonData.has("CONTACT_INFO")) {
				CONTACT_INFO = jsonData.getString("CONTACT_INFO");
			}

			if (jsonData.has("HI_STATE_ID")) {
				HI_STATE_ID = jsonData.getLong("HI_STATE_ID");
			}

			if (jsonData.has("REJECTION_CAUSE")) {
				REJECTION_CAUSE = jsonData.getString("REJECTION_CAUSE");
			}

			if (jsonData.has("COD_GRUPO")) {
				COD_GRUPO = jsonData.getString("COD_GRUPO");
			}

			if (jsonData.has("DILIG_PREV_ID")) {
				DILIG_PREV_ID = jsonData.getLong("DILIG_PREV_ID");
			}

			if (jsonData.has("EDITING_USER_NAME")) {
				EDITING_USER_NAME = jsonData.getString("EDITING_USER_NAME");
			}

			if (jsonData.has("MODIFICATION_DATE")) {
				MODIFICATION_DATE = jsonData.getString("MODIFICATION_DATE");
			}

			if (jsonData.has("INTERCEPTION_MODE_ID")) {
				INTERCEPTION_MODE_ID = jsonData.getLong("INTERCEPTION_MODE_ID");
			}

			if (jsonData.has("HI1_FILE_TYPE_ID")) {
				HI1_FILE_TYPE_ID = jsonData.getLong("HI1_FILE_TYPE_ID");
			}

			if (jsonData.has("NETWORK_ID")) {
				NETWORK_ID = jsonData.getLong("NETWORK_ID");
			}

			if (jsonData.has("FILE_PATH")) {
				FILE_PATH = jsonData.getString("FILE_PATH");
			}

			if (jsonData.has("FILE_NAME")) {
				FILE_NAME = jsonData.getString("FILE_NAME");
			}

			if (jsonData.has("IS_DELETED")) {
				IS_DELETED = jsonData.getLong("IS_DELETED");
			}

			if (jsonData.has("COMMENTS_TO_ADMIN")) {
				COMMENTS_TO_ADMIN = jsonData.getString("COMMENTS_TO_ADMIN");
			}

			if (jsonData.has("CSP_STATUS_ID")) {
				CSP_STATUS_ID = jsonData.getLong("CSP_STATUS_ID");
			}

			if (jsonData.has("MC_STATUS_ID")) {
				MC_STATUS_ID = jsonData.getLong("MC_STATUS_ID");
			}

			if (jsonData.has("WMS_STATUS_ID")) {
				WMS_STATUS_ID = jsonData.getLong("WMS_STATUS_ID");
			}

			if (jsonData.has("REQUEST_ID")) {
				REQUEST_ID = jsonData.getString("REQUEST_ID");
			}

			if (jsonData.has("DELIVERY_AUDIO_TYPE_ID")) {
				DELIVERY_AUDIO_TYPE_ID = jsonData.getLong("DELIVERY_AUDIO_TYPE_ID");
			}

			if (jsonData.has("CSP_MESSAGE")) {
				CSP_MESSAGE = jsonData.getString("CSP_MESSAGE");
			}

			if (jsonData.has("SOURCE_SYSTEM_ID")) {
				SOURCE_SYSTEM_ID = jsonData.getLong("SOURCE_SYSTEM_ID");
			}

			if (jsonData.has("SYSTEM_USERS")) {
			}

			if (jsonData.has("LIID")) {
				LIID = jsonData.getString("LIID");
			}

			if (jsonData.has("CR_ID")) {
				CR_ID = jsonData.getLong("CR_ID");
			}

			if (jsonData.has("LEA_ID")) {
				LEA_ID = jsonData.getLong("LEA_ID");
			}

			if (jsonData.has("FLAG_CLOSER")) {
				FLAG_CLOSER = jsonData.getLong("FLAG_CLOSER");
			}

			if (jsonData.has("AD_H_NODE_ID")) {
				AD_H_NODE_ID = jsonData.getLong("AD_H_NODE_ID");
			}

			if (jsonData.has("HI1_ROOT_ID")) {
				HI1_ROOT_ID = jsonData.getLong("HI1_ROOT_ID");
			}

			if (jsonData.has("ROOT_MONITORING_STATE")) {
				ROOT_MONITORING_STATE = jsonData.getLong("ROOT_MONITORING_STATE");
			}

			if (jsonData.has("ROOT_RECEPTION_STATE")) {
				ROOT_RECEPTION_STATE = jsonData.getLong("ROOT_RECEPTION_STATE");
			}

			if (jsonData.has("CO001_PROCESS_ID")) {
				CO001_PROCESS_ID = jsonData.getLong("CO001_PROCESS_ID");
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

		String[] var = { "HI1_REQUEST_PK_ID" };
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
				+ " ( HI1_REQUEST_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, PRIORITY_ID, WARRANT_ID, CSP_ID, INPUT_FIELD_ID, CONTACT_INFO, HI_STATE_ID, REJECTION_CAUSE, COD_GRUPO, DILIG_PREV_ID, EDITING_USER_NAME, MODIFICATION_DATE, INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID, NETWORK_ID, FILE_PATH, FILE_NAME, IS_DELETED, COMMENTS_TO_ADMIN, CSP_STATUS_ID, MC_STATUS_ID, WMS_STATUS_ID, REQUEST_ID, DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, SOURCE_SYSTEM_ID, SYSTEM_USERS, LIID, CR_ID, LEA_ID, FLAG_CLOSER, AD_H_NODE_ID, HI1_ROOT_ID, ROOT_MONITORING_STATE, ROOT_RECEPTION_STATE, CO001_PROCESS_ID ) Values ( :HI1_REQUEST_ID, :START_DATE, :END_DATE, :USER_NAME, :CREATION_DATE, :PRIORITY_ID, :WARRANT_ID, :CSP_ID, :INPUT_FIELD_ID, :CONTACT_INFO, :HI_STATE_ID, :REJECTION_CAUSE, :COD_GRUPO, :DILIG_PREV_ID, :EDITING_USER_NAME, :MODIFICATION_DATE, :INTERCEPTION_MODE_ID, :HI1_FILE_TYPE_ID, :NETWORK_ID, :FILE_PATH, :FILE_NAME, :IS_DELETED, :COMMENTS_TO_ADMIN, :CSP_STATUS_ID, :MC_STATUS_ID, :WMS_STATUS_ID, :REQUEST_ID, :DELIVERY_AUDIO_TYPE_ID, :CSP_MESSAGE, :SOURCE_SYSTEM_ID, :SYSTEM_USERS, :LIID, :CR_ID, :LEA_ID, :FLAG_CLOSER, :AD_H_NODE_ID, :HI1_ROOT_ID, :ROOT_MONITORING_STATE, :ROOT_RECEPTION_STATE, :CO001_PROCESS_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( HI1_REQUEST_PK_ID, HI1_REQUEST_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, PRIORITY_ID, WARRANT_ID, CSP_ID, INPUT_FIELD_ID, CONTACT_INFO, HI_STATE_ID, REJECTION_CAUSE, COD_GRUPO, DILIG_PREV_ID, EDITING_USER_NAME, MODIFICATION_DATE, INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID, NETWORK_ID, FILE_PATH, FILE_NAME, IS_DELETED, COMMENTS_TO_ADMIN, CSP_STATUS_ID, MC_STATUS_ID, WMS_STATUS_ID, REQUEST_ID, DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, SOURCE_SYSTEM_ID, SYSTEM_USERS, LIID, CR_ID, LEA_ID, FLAG_CLOSER, AD_H_NODE_ID, HI1_ROOT_ID, ROOT_MONITORING_STATE, ROOT_RECEPTION_STATE, CO001_PROCESS_ID ) Values ( :HI1_REQUEST_PK_ID, :HI1_REQUEST_ID, :START_DATE, :END_DATE, :USER_NAME, :CREATION_DATE, :PRIORITY_ID, :WARRANT_ID, :CSP_ID, :INPUT_FIELD_ID, :CONTACT_INFO, :HI_STATE_ID, :REJECTION_CAUSE, :COD_GRUPO, :DILIG_PREV_ID, :EDITING_USER_NAME, :MODIFICATION_DATE, :INTERCEPTION_MODE_ID, :HI1_FILE_TYPE_ID, :NETWORK_ID, :FILE_PATH, :FILE_NAME, :IS_DELETED, :COMMENTS_TO_ADMIN, :CSP_STATUS_ID, :MC_STATUS_ID, :WMS_STATUS_ID, :REQUEST_ID, :DELIVERY_AUDIO_TYPE_ID, :CSP_MESSAGE, :SOURCE_SYSTEM_ID, :SYSTEM_USERS, :LIID, :CR_ID, :LEA_ID, :FLAG_CLOSER, :AD_H_NODE_ID, :HI1_ROOT_ID, :ROOT_MONITORING_STATE, :ROOT_RECEPTION_STATE, :CO001_PROCESS_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where HI1_REQUEST_PK_ID=:HI1_REQUEST_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_REQUEST_PK_ID=:HI1_REQUEST_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".HI1_REQUEST_PK_ID=:HI1_REQUEST_PK_ID," + ALIAS
				+ ".HI1_REQUEST_ID= :HI1_REQUEST_ID ," + ALIAS + ".START_DATE= :START_DATE ," + ALIAS
				+ ".END_DATE= :END_DATE ," + ALIAS + ".USER_NAME= :USER_NAME ," + ALIAS
				+ ".CREATION_DATE= :CREATION_DATE ," + ALIAS + ".PRIORITY_ID= :PRIORITY_ID ," + ALIAS
				+ ".WARRANT_ID= :WARRANT_ID ," + ALIAS + ".CSP_ID= :CSP_ID ," + ALIAS
				+ ".INPUT_FIELD_ID= :INPUT_FIELD_ID ," + ALIAS + ".CONTACT_INFO= :CONTACT_INFO ," + ALIAS
				+ ".HI_STATE_ID= :HI_STATE_ID ," + ALIAS + ".REJECTION_CAUSE= :REJECTION_CAUSE ," + ALIAS
				+ ".COD_GRUPO= :COD_GRUPO ," + ALIAS + ".DILIG_PREV_ID= :DILIG_PREV_ID ," + ALIAS
				+ ".EDITING_USER_NAME= :EDITING_USER_NAME ," + ALIAS + ".MODIFICATION_DATE= :MODIFICATION_DATE ,"
				+ ALIAS + ".INTERCEPTION_MODE_ID= :INTERCEPTION_MODE_ID ," + ALIAS
				+ ".HI1_FILE_TYPE_ID= :HI1_FILE_TYPE_ID ," + ALIAS + ".NETWORK_ID= :NETWORK_ID ," + ALIAS
				+ ".FILE_PATH= :FILE_PATH ," + ALIAS + ".FILE_NAME= :FILE_NAME ," + ALIAS + ".IS_DELETED= :IS_DELETED ,"
				+ ALIAS + ".COMMENTS_TO_ADMIN= :COMMENTS_TO_ADMIN ," + ALIAS + ".CSP_STATUS_ID= :CSP_STATUS_ID ,"
				+ ALIAS + ".MC_STATUS_ID= :MC_STATUS_ID ," + ALIAS + ".WMS_STATUS_ID= :WMS_STATUS_ID ," + ALIAS
				+ ".REQUEST_ID= :REQUEST_ID ," + ALIAS + ".DELIVERY_AUDIO_TYPE_ID= :DELIVERY_AUDIO_TYPE_ID ," + ALIAS
				+ ".CSP_MESSAGE= :CSP_MESSAGE ," + ALIAS + ".SOURCE_SYSTEM_ID= :SOURCE_SYSTEM_ID ," + ALIAS
				+ ".SYSTEM_USERS= :SYSTEM_USERS ," + ALIAS + ".LIID= :LIID ," + ALIAS + ".CR_ID= :CR_ID ," + ALIAS
				+ ".LEA_ID= :LEA_ID ," + ALIAS + ".FLAG_CLOSER= :FLAG_CLOSER ," + ALIAS
				+ ".AD_H_NODE_ID= :AD_H_NODE_ID ," + ALIAS + ".HI1_ROOT_ID= :HI1_ROOT_ID ," + ALIAS
				+ ".ROOT_MONITORING_STATE= :ROOT_MONITORING_STATE ," + ALIAS
				+ ".ROOT_RECEPTION_STATE= :ROOT_RECEPTION_STATE ," + ALIAS + ".CO001_PROCESS_ID= :CO001_PROCESS_ID "
				+ " where " + ALIAS + ".HI1_REQUEST_PK_ID=:HI1_REQUEST_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1RequestsOriginalBckBean
	 */
	public Hi1RequestsOriginalBckBean toBean() throws RdhiDAOException {
		try {
			Hi1RequestsOriginalBckBean obj = new Hi1RequestsOriginalBckBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
