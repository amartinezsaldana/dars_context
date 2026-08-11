// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.SentRequestsBean;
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

public class SentRequestsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "SENT_REQUESTS";
	public static final String ALIAS = "sent_requests";

	public static final String PRIMARY_KEY_COLUMN_NAME = "SENT_REQUEST_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long SENT_REQUEST_PK_ID;
	private long SENT_REQUEST_ID;
	private long CR_ID;
	private long INPUT_FIELD_ID;
	private String START_DATE;
	private String END_DATE;
	private String USER_NAME;
	private String CREATION_DATE;
	private String MODIFICATION_DATE;
	private long RDHI_STATE;
	private long FLOW_STATE_ID;
	private long DATA_HEADER_ID;
	private long PRIORITY_ID;
	private long ADDITIONAL_ATTACHMENT_ID;
	private String BEFORE_REQUEST_ID;
	private String DELIVERY_POINT_HIA;
	private String DELIVERY_POINT_HIB;
	private String RD_HEADER_ID;
	private String COMMENTS;
	private String REQUEST_NUMBER;
	private String COD_GRUPO;
	private long DILIG_PREV_ID;
	private String REJECTION_CAUSE;
	private String EDITING_USER_NAME;
	private long WARRANT_ATTACHMENT_ID;
	private String COMMENTS_TO_ADMIN;
	private String FILEPATH;
	private String FILENAME;
	private long IS_DELETED;
	private long AD_H_NODE_ID;
	private long CO001_PROCESS_ID;

	public SentRequestsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public SentRequestsDAO(String dbConnection) {
		super(dbConnection);
	}

	public SentRequestsDAO(String dbConnection, long SENT_REQUEST_PK_ID, long SENT_REQUEST_ID, long CR_ID,
			long INPUT_FIELD_ID, String CREATION_DATE, long DATA_HEADER_ID, long PRIORITY_ID, String RD_HEADER_ID,
			String REQUEST_NUMBER, long WARRANT_ATTACHMENT_ID, long IS_DELETED, long AD_H_NODE_ID,
			long CO001_PROCESS_ID) {
		super(dbConnection);
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.CR_ID = CR_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.CREATION_DATE = CREATION_DATE;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.PRIORITY_ID = PRIORITY_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.REQUEST_NUMBER = REQUEST_NUMBER;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.IS_DELETED = IS_DELETED;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public SentRequestsDAO(String dbConnection, long SENT_REQUEST_PK_ID, long SENT_REQUEST_ID, long CR_ID,
			long INPUT_FIELD_ID, String START_DATE, String END_DATE, String USER_NAME, String CREATION_DATE,
			String MODIFICATION_DATE, long RDHI_STATE, long FLOW_STATE_ID, long DATA_HEADER_ID, long PRIORITY_ID,
			long ADDITIONAL_ATTACHMENT_ID, String BEFORE_REQUEST_ID, String DELIVERY_POINT_HIA,
			String DELIVERY_POINT_HIB, String RD_HEADER_ID, String COMMENTS, String REQUEST_NUMBER, String COD_GRUPO,
			long DILIG_PREV_ID, String REJECTION_CAUSE, String EDITING_USER_NAME, long WARRANT_ATTACHMENT_ID,
			String COMMENTS_TO_ADMIN, String FILEPATH, String FILENAME, long IS_DELETED, long AD_H_NODE_ID,
			long CO001_PROCESS_ID) {
		super(dbConnection);
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.CR_ID = CR_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.START_DATE = START_DATE;
		this.END_DATE = END_DATE;
		this.USER_NAME = USER_NAME;
		this.CREATION_DATE = CREATION_DATE;
		this.MODIFICATION_DATE = MODIFICATION_DATE;
		this.RDHI_STATE = RDHI_STATE;
		this.FLOW_STATE_ID = FLOW_STATE_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.PRIORITY_ID = PRIORITY_ID;
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.BEFORE_REQUEST_ID = BEFORE_REQUEST_ID;
		this.DELIVERY_POINT_HIA = DELIVERY_POINT_HIA;
		this.DELIVERY_POINT_HIB = DELIVERY_POINT_HIB;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.COMMENTS = COMMENTS;
		this.REQUEST_NUMBER = REQUEST_NUMBER;
		this.COD_GRUPO = COD_GRUPO;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
		this.FILEPATH = FILEPATH;
		this.FILENAME = FILENAME;
		this.IS_DELETED = IS_DELETED;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public long getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;
	}

	public void setSENT_REQUEST_PK_ID(long SENT_REQUEST_PK_ID) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	}

	public long getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;
	}

	public void setSENT_REQUEST_ID(long SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public long getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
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

	public String getMODIFICATION_DATE() {
		return Utiles.esNulo(MODIFICATION_DATE);
	}

	public void setMODIFICATION_DATE(String MODIFICATION_DATE) {
		this.MODIFICATION_DATE = MODIFICATION_DATE;
	}

	public long getRDHI_STATE() {
		return RDHI_STATE;
	}

	public void setRDHI_STATE(long RDHI_STATE) {
		this.RDHI_STATE = RDHI_STATE;
	}

	public long getFLOW_STATE_ID() {
		return FLOW_STATE_ID;
	}

	public void setFLOW_STATE_ID(long FLOW_STATE_ID) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
	}

	public long getDATA_HEADER_ID() {
		return DATA_HEADER_ID;
	}

	public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public long getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(long PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public long getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;
	}

	public void setADDITIONAL_ATTACHMENT_ID(long ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public String getBEFORE_REQUEST_ID() {
		return Utiles.esNulo(BEFORE_REQUEST_ID);
	}

	public void setBEFORE_REQUEST_ID(String BEFORE_REQUEST_ID) {
		this.BEFORE_REQUEST_ID = BEFORE_REQUEST_ID;
	}

	public String getDELIVERY_POINT_HIA() {
		return Utiles.esNulo(DELIVERY_POINT_HIA);
	}

	public void setDELIVERY_POINT_HIA(String DELIVERY_POINT_HIA) {
		this.DELIVERY_POINT_HIA = DELIVERY_POINT_HIA;
	}

	public String getDELIVERY_POINT_HIB() {
		return Utiles.esNulo(DELIVERY_POINT_HIB);
	}

	public void setDELIVERY_POINT_HIB(String DELIVERY_POINT_HIB) {
		this.DELIVERY_POINT_HIB = DELIVERY_POINT_HIB;
	}

	public String getRD_HEADER_ID() {
		return Utiles.esNulo(RD_HEADER_ID);
	}

	public void setRD_HEADER_ID(String RD_HEADER_ID) {
		this.RD_HEADER_ID = RD_HEADER_ID;
	}

	public String getCOMMENTS() {
		return Utiles.esNulo(COMMENTS);
	}

	public void setCOMMENTS(String COMMENTS) {
		this.COMMENTS = COMMENTS;
	}

	public String getREQUEST_NUMBER() {
		return Utiles.esNulo(REQUEST_NUMBER);
	}

	public void setREQUEST_NUMBER(String REQUEST_NUMBER) {
		this.REQUEST_NUMBER = REQUEST_NUMBER;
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

	public String getREJECTION_CAUSE() {
		return Utiles.esNulo(REJECTION_CAUSE);
	}

	public void setREJECTION_CAUSE(String REJECTION_CAUSE) {
		this.REJECTION_CAUSE = REJECTION_CAUSE;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);
	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public long getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(long WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return Utiles.esNulo(COMMENTS_TO_ADMIN);
	}

	public void setCOMMENTS_TO_ADMIN(String COMMENTS_TO_ADMIN) {
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
	}

	public String getFILEPATH() {
		return Utiles.esNulo(FILEPATH);
	}

	public void setFILEPATH(String FILEPATH) {
		this.FILEPATH = FILEPATH;
	}

	public String getFILENAME() {
		return Utiles.esNulo(FILENAME);
	}

	public void setFILENAME(String FILENAME) {
		this.FILENAME = FILENAME;
	}

	public long getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(long IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public long getCO001_PROCESS_ID() {
		return CO001_PROCESS_ID;
	}

	public void setCO001_PROCESS_ID(long CO001_PROCESS_ID) {
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SENT_REQUEST_PK_ID = r.getLong("SENT_REQUEST_PK_ID");
			SENT_REQUEST_ID = r.getLong("SENT_REQUEST_ID");
			CR_ID = r.getLong("CR_ID");
			INPUT_FIELD_ID = r.getLong("INPUT_FIELD_ID");
			START_DATE = r.getString("START_DATE");
			END_DATE = r.getString("END_DATE");
			USER_NAME = r.getString("USER_NAME");
			CREATION_DATE = r.getString("CREATION_DATE");
			MODIFICATION_DATE = r.getString("MODIFICATION_DATE");
			RDHI_STATE = r.getLong("RDHI_STATE");
			FLOW_STATE_ID = r.getLong("FLOW_STATE_ID");
			DATA_HEADER_ID = r.getLong("DATA_HEADER_ID");
			PRIORITY_ID = r.getLong("PRIORITY_ID");
			ADDITIONAL_ATTACHMENT_ID = r.getLong("ADDITIONAL_ATTACHMENT_ID");
			BEFORE_REQUEST_ID = r.getString("BEFORE_REQUEST_ID");
			DELIVERY_POINT_HIA = r.getString("DELIVERY_POINT_HIA");
			DELIVERY_POINT_HIB = r.getString("DELIVERY_POINT_HIB");
			RD_HEADER_ID = r.getString("RD_HEADER_ID");
			COMMENTS = r.getString("COMMENTS");
			REQUEST_NUMBER = r.getString("REQUEST_NUMBER");
			COD_GRUPO = r.getString("COD_GRUPO");
			DILIG_PREV_ID = r.getLong("DILIG_PREV_ID");
			REJECTION_CAUSE = r.getString("REJECTION_CAUSE");
			EDITING_USER_NAME = r.getString("EDITING_USER_NAME");
			WARRANT_ATTACHMENT_ID = r.getLong("WARRANT_ATTACHMENT_ID");
			COMMENTS_TO_ADMIN = r.getString("COMMENTS_TO_ADMIN");
			FILEPATH = r.getString("FILEPATH");
			FILENAME = r.getString("FILENAME");
			IS_DELETED = r.getLong("IS_DELETED");
			AD_H_NODE_ID = r.getLong("AD_H_NODE_ID");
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
			if (jsonData.has("SENT_REQUEST_PK_ID")) {
				SENT_REQUEST_PK_ID = jsonData.getLong("SENT_REQUEST_PK_ID");
			}

			if (jsonData.has("SENT_REQUEST_ID")) {
				SENT_REQUEST_ID = jsonData.getLong("SENT_REQUEST_ID");
			}

			if (jsonData.has("CR_ID")) {
				CR_ID = jsonData.getLong("CR_ID");
			}

			if (jsonData.has("INPUT_FIELD_ID")) {
				INPUT_FIELD_ID = jsonData.getLong("INPUT_FIELD_ID");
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

			if (jsonData.has("MODIFICATION_DATE")) {
				MODIFICATION_DATE = jsonData.getString("MODIFICATION_DATE");
			}

			if (jsonData.has("RDHI_STATE")) {
				RDHI_STATE = jsonData.getLong("RDHI_STATE");
			}

			if (jsonData.has("FLOW_STATE_ID")) {
				FLOW_STATE_ID = jsonData.getLong("FLOW_STATE_ID");
			}

			if (jsonData.has("DATA_HEADER_ID")) {
				DATA_HEADER_ID = jsonData.getLong("DATA_HEADER_ID");
			}

			if (jsonData.has("PRIORITY_ID")) {
				PRIORITY_ID = jsonData.getLong("PRIORITY_ID");
			}

			if (jsonData.has("ADDITIONAL_ATTACHMENT_ID")) {
				ADDITIONAL_ATTACHMENT_ID = jsonData.getLong("ADDITIONAL_ATTACHMENT_ID");
			}

			if (jsonData.has("BEFORE_REQUEST_ID")) {
				BEFORE_REQUEST_ID = jsonData.getString("BEFORE_REQUEST_ID");
			}

			if (jsonData.has("DELIVERY_POINT_HIA")) {
				DELIVERY_POINT_HIA = jsonData.getString("DELIVERY_POINT_HIA");
			}

			if (jsonData.has("DELIVERY_POINT_HIB")) {
				DELIVERY_POINT_HIB = jsonData.getString("DELIVERY_POINT_HIB");
			}

			if (jsonData.has("RD_HEADER_ID")) {
				RD_HEADER_ID = jsonData.getString("RD_HEADER_ID");
			}

			if (jsonData.has("COMMENTS")) {
				COMMENTS = jsonData.getString("COMMENTS");
			}

			if (jsonData.has("REQUEST_NUMBER")) {
				REQUEST_NUMBER = jsonData.getString("REQUEST_NUMBER");
			}

			if (jsonData.has("COD_GRUPO")) {
				COD_GRUPO = jsonData.getString("COD_GRUPO");
			}

			if (jsonData.has("DILIG_PREV_ID")) {
				DILIG_PREV_ID = jsonData.getLong("DILIG_PREV_ID");
			}

			if (jsonData.has("REJECTION_CAUSE")) {
				REJECTION_CAUSE = jsonData.getString("REJECTION_CAUSE");
			}

			if (jsonData.has("EDITING_USER_NAME")) {
				EDITING_USER_NAME = jsonData.getString("EDITING_USER_NAME");
			}

			if (jsonData.has("WARRANT_ATTACHMENT_ID")) {
				WARRANT_ATTACHMENT_ID = jsonData.getLong("WARRANT_ATTACHMENT_ID");
			}

			if (jsonData.has("COMMENTS_TO_ADMIN")) {
				COMMENTS_TO_ADMIN = jsonData.getString("COMMENTS_TO_ADMIN");
			}

			if (jsonData.has("FILEPATH")) {
				FILEPATH = jsonData.getString("FILEPATH");
			}

			if (jsonData.has("FILENAME")) {
				FILENAME = jsonData.getString("FILENAME");
			}

			if (jsonData.has("IS_DELETED")) {
				IS_DELETED = jsonData.getLong("IS_DELETED");
			}

			if (jsonData.has("AD_H_NODE_ID")) {
				AD_H_NODE_ID = jsonData.getLong("AD_H_NODE_ID");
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

		String[] var = { "SENT_REQUEST_PK_ID" };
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
				+ " ( SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, MODIFICATION_DATE, RDHI_STATE, FLOW_STATE_ID, DATA_HEADER_ID, PRIORITY_ID, ADDITIONAL_ATTACHMENT_ID, BEFORE_REQUEST_ID, DELIVERY_POINT_HIA, DELIVERY_POINT_HIB, RD_HEADER_ID, COMMENTS, REQUEST_NUMBER, COD_GRUPO, DILIG_PREV_ID, REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENTS_TO_ADMIN, FILEPATH, FILENAME, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID ) Values ( :SENT_REQUEST_ID, :CR_ID, :INPUT_FIELD_ID, :START_DATE, :END_DATE, :USER_NAME, :CREATION_DATE, :MODIFICATION_DATE, :RDHI_STATE, :FLOW_STATE_ID, :DATA_HEADER_ID, :PRIORITY_ID, :ADDITIONAL_ATTACHMENT_ID, :BEFORE_REQUEST_ID, :DELIVERY_POINT_HIA, :DELIVERY_POINT_HIB, :RD_HEADER_ID, :COMMENTS, :REQUEST_NUMBER, :COD_GRUPO, :DILIG_PREV_ID, :REJECTION_CAUSE, :EDITING_USER_NAME, :WARRANT_ATTACHMENT_ID, :COMMENTS_TO_ADMIN, :FILEPATH, :FILENAME, :IS_DELETED, :AD_H_NODE_ID, :CO001_PROCESS_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, MODIFICATION_DATE, RDHI_STATE, FLOW_STATE_ID, DATA_HEADER_ID, PRIORITY_ID, ADDITIONAL_ATTACHMENT_ID, BEFORE_REQUEST_ID, DELIVERY_POINT_HIA, DELIVERY_POINT_HIB, RD_HEADER_ID, COMMENTS, REQUEST_NUMBER, COD_GRUPO, DILIG_PREV_ID, REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENTS_TO_ADMIN, FILEPATH, FILENAME, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID ) Values ( :SENT_REQUEST_PK_ID, :SENT_REQUEST_ID, :CR_ID, :INPUT_FIELD_ID, :START_DATE, :END_DATE, :USER_NAME, :CREATION_DATE, :MODIFICATION_DATE, :RDHI_STATE, :FLOW_STATE_ID, :DATA_HEADER_ID, :PRIORITY_ID, :ADDITIONAL_ATTACHMENT_ID, :BEFORE_REQUEST_ID, :DELIVERY_POINT_HIA, :DELIVERY_POINT_HIB, :RD_HEADER_ID, :COMMENTS, :REQUEST_NUMBER, :COD_GRUPO, :DILIG_PREV_ID, :REJECTION_CAUSE, :EDITING_USER_NAME, :WARRANT_ATTACHMENT_ID, :COMMENTS_TO_ADMIN, :FILEPATH, :FILENAME, :IS_DELETED, :AD_H_NODE_ID, :CO001_PROCESS_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where SENT_REQUEST_PK_ID=:SENT_REQUEST_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".SENT_REQUEST_PK_ID=:SENT_REQUEST_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".SENT_REQUEST_PK_ID=:SENT_REQUEST_PK_ID," + ALIAS
				+ ".SENT_REQUEST_ID= :SENT_REQUEST_ID ," + ALIAS + ".CR_ID= :CR_ID ," + ALIAS
				+ ".INPUT_FIELD_ID= :INPUT_FIELD_ID ," + ALIAS + ".START_DATE= :START_DATE ," + ALIAS
				+ ".END_DATE= :END_DATE ," + ALIAS + ".USER_NAME= :USER_NAME ," + ALIAS
				+ ".CREATION_DATE= :CREATION_DATE ," + ALIAS + ".MODIFICATION_DATE= :MODIFICATION_DATE ," + ALIAS
				+ ".RDHI_STATE= :RDHI_STATE ," + ALIAS + ".FLOW_STATE_ID= :FLOW_STATE_ID ," + ALIAS
				+ ".DATA_HEADER_ID= :DATA_HEADER_ID ," + ALIAS + ".PRIORITY_ID= :PRIORITY_ID ," + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_ID= :ADDITIONAL_ATTACHMENT_ID ," + ALIAS
				+ ".BEFORE_REQUEST_ID= :BEFORE_REQUEST_ID ," + ALIAS + ".DELIVERY_POINT_HIA= :DELIVERY_POINT_HIA ,"
				+ ALIAS + ".DELIVERY_POINT_HIB= :DELIVERY_POINT_HIB ," + ALIAS + ".RD_HEADER_ID= :RD_HEADER_ID ,"
				+ ALIAS + ".COMMENTS= :COMMENTS ," + ALIAS + ".REQUEST_NUMBER= :REQUEST_NUMBER ," + ALIAS
				+ ".COD_GRUPO= :COD_GRUPO ," + ALIAS + ".DILIG_PREV_ID= :DILIG_PREV_ID ," + ALIAS
				+ ".REJECTION_CAUSE= :REJECTION_CAUSE ," + ALIAS + ".EDITING_USER_NAME= :EDITING_USER_NAME ," + ALIAS
				+ ".WARRANT_ATTACHMENT_ID= :WARRANT_ATTACHMENT_ID ," + ALIAS
				+ ".COMMENTS_TO_ADMIN= :COMMENTS_TO_ADMIN ," + ALIAS + ".FILEPATH= :FILEPATH ," + ALIAS
				+ ".FILENAME= :FILENAME ," + ALIAS + ".IS_DELETED= :IS_DELETED ," + ALIAS
				+ ".AD_H_NODE_ID= :AD_H_NODE_ID ," + ALIAS + ".CO001_PROCESS_ID= :CO001_PROCESS_ID " + " where " + ALIAS
				+ ".SENT_REQUEST_PK_ID=:SENT_REQUEST_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return SentRequestsBean
	 */
	public SentRequestsBean toBean() throws RdhiDAOException {
		try {
			SentRequestsBean obj = new SentRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
