// Generated 17-jul-2018 11:12:50 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import java.sql.Blob;

import hibernateBeans.Hi1RequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1RequestsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_REQUESTS";
	public static final String ALIAS = "hi1_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI1_REQUEST_PK_ID;
	private int HI1_REQUEST_ID;
	private String START_DATE;
	private String END_DATE;
	private String USER_NAME;
	private String CREATION_DATE;
	private int PRIORITY_ID;
	private int WARRANT_ID;
	private int CSP_ID;
	private int INPUT_FIELD_ID;
	private String CONTACT_INFO;
	private int HI_STATE_ID;
	private String REJECTION_CAUSE;
	private String COD_GRUPO;
	private int DILIG_PREV_ID;
	private String EDITING_USER_NAME;
	private String MODIFICATION_DATE;
	private int INTERCEPTION_MODE_ID;
	private int HI1_FILE_TYPE_ID;
	private int NETWORK_ID;
	private String FILE_PATH;
	private String FILE_NAME;
	private int IS_DELETED;
	private String COMMENTS_TO_ADMIN;
	private int CSP_STATUS_ID;
	private int MC_STATUS_ID;
	private int WMS_STATUS_ID;
	private String REQUEST_ID;
	private int DELIVERY_AUDIO_TYPE_ID;
	private String CSP_MESSAGE;
	private int SOURCE_SYSTEM_ID;
	private Blob SYSTEM_USERS;
	private String LIID;
	private int CR_ID;
	private int LEA_ID;
	private int FLAG_CLOSER;
	private int AD_H_NODE_ID;
	private int HI1_ROOT_ID;
	private int ROOT_MONITORING_STATE;
	private int ROOT_RECEPTION_STATE;
	private int CO001_PROCESS_ID;
	private String FINAL_LIID;
	private int LI_LIID_FORMAT_ID;
	private String NIV;

	public Hi1RequestsDAO() {
	}

	public Hi1RequestsDAO(int HI1_REQUEST_PK_ID, int HI1_REQUEST_ID,
			String START_DATE, String END_DATE, String USER_NAME,
			int WARRANT_ID, int CSP_ID, int INPUT_FIELD_ID, int HI_STATE_ID,
			int IS_DELETED, int HI1_ROOT_ID, int ROOT_MONITORING_STATE,
			int ROOT_RECEPTION_STATE, int CO001_PROCESS_ID, String FINAL_LIID, int LI_LIID_FORMAT_ID, String NIV) {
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
		this.HI1_ROOT_ID = HI1_ROOT_ID;
		this.ROOT_MONITORING_STATE = ROOT_MONITORING_STATE;
		this.ROOT_RECEPTION_STATE = ROOT_RECEPTION_STATE;
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
		this.FINAL_LIID = FINAL_LIID;
		this.LI_LIID_FORMAT_ID = LI_LIID_FORMAT_ID;
		this.NIV = NIV;
	}

	public Hi1RequestsDAO(int HI1_REQUEST_PK_ID, int HI1_REQUEST_ID,
			String START_DATE, String END_DATE, String USER_NAME,
			String CREATION_DATE, int PRIORITY_ID, int WARRANT_ID, int CSP_ID,
			int INPUT_FIELD_ID, String CONTACT_INFO, int HI_STATE_ID,
			String REJECTION_CAUSE, String COD_GRUPO, int DILIG_PREV_ID,
			String EDITING_USER_NAME, String MODIFICATION_DATE,
			int INTERCEPTION_MODE_ID, int HI1_FILE_TYPE_ID, int NETWORK_ID,
			String FILE_PATH, String FILE_NAME, int IS_DELETED,
			String COMMENTS_TO_ADMIN, int CSP_STATUS_ID, int MC_STATUS_ID,
			int WMS_STATUS_ID, String REQUEST_ID, int DELIVERY_AUDIO_TYPE_ID,
			String CSP_MESSAGE, int SOURCE_SYSTEM_ID, Blob SYSTEM_USERS,
			String LIID, int CR_ID, int LEA_ID, int FLAG_CLOSER,
			int AD_H_NODE_ID, int HI1_ROOT_ID, int ROOT_MONITORING_STATE,
			int ROOT_RECEPTION_STATE, int CO001_PROCESS_ID, String FINAL_LIID, int LI_LIID_FORMAT_ID, String NIV) {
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
		this.FINAL_LIID = FINAL_LIID;
		this.LI_LIID_FORMAT_ID = LI_LIID_FORMAT_ID;
		this.NIV = NIV;
	}

	public int getHI1_REQUEST_PK_ID() {
		return HI1_REQUEST_PK_ID;
	}

	public void setHI1_REQUEST_PK_ID(int HI1_REQUEST_PK_ID) {
		this.HI1_REQUEST_PK_ID = HI1_REQUEST_PK_ID;
	}

	public int getHI1_REQUEST_ID() {
		return HI1_REQUEST_ID;
	}

	public void setHI1_REQUEST_ID(int HI1_REQUEST_ID) {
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

	public int getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(int PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(int WARRANT_ID) {
		this.WARRANT_ID = WARRANT_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public String getCONTACT_INFO() {
		return Utiles.esNulo(CONTACT_INFO);
	}

	public void setCONTACT_INFO(String CONTACT_INFO) {
		this.CONTACT_INFO = CONTACT_INFO;
	}

	public int getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(int HI_STATE_ID) {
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

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int DILIG_PREV_ID) {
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

	public int getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;
	}

	public void setINTERCEPTION_MODE_ID(int INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public int getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;
	}

	public void setHI1_FILE_TYPE_ID(int HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public int getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(int NETWORK_ID) {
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

	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return Utiles.esNulo(COMMENTS_TO_ADMIN);
	}

	public void setCOMMENTS_TO_ADMIN(String COMMENTS_TO_ADMIN) {
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
	}

	public int getCSP_STATUS_ID() {
		return CSP_STATUS_ID;
	}

	public void setCSP_STATUS_ID(int CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public int getMC_STATUS_ID() {
		return MC_STATUS_ID;
	}

	public void setMC_STATUS_ID(int MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public int getWMS_STATUS_ID() {
		return WMS_STATUS_ID;
	}

	public void setWMS_STATUS_ID(int WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getREQUEST_ID() {
		return Utiles.esNulo(REQUEST_ID);
	}

	public void setREQUEST_ID(String REQUEST_ID) {
		this.REQUEST_ID = REQUEST_ID;
	}

	public int getDELIVERY_AUDIO_TYPE_ID() {
		return DELIVERY_AUDIO_TYPE_ID;
	}

	public void setDELIVERY_AUDIO_TYPE_ID(int DELIVERY_AUDIO_TYPE_ID) {
		this.DELIVERY_AUDIO_TYPE_ID = DELIVERY_AUDIO_TYPE_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);
	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public int getSOURCE_SYSTEM_ID() {
		return SOURCE_SYSTEM_ID;
	}

	public void setSOURCE_SYSTEM_ID(int SOURCE_SYSTEM_ID) {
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

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public int getFLAG_CLOSER() {
		return FLAG_CLOSER;
	}

	public void setFLAG_CLOSER(int FLAG_CLOSER) {
		this.FLAG_CLOSER = FLAG_CLOSER;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getHI1_ROOT_ID() {
		return HI1_ROOT_ID;
	}

	public void setHI1_ROOT_ID(int HI1_ROOT_ID) {
		this.HI1_ROOT_ID = HI1_ROOT_ID;
	}

	public int getROOT_MONITORING_STATE() {
		return ROOT_MONITORING_STATE;
	}

	public void setROOT_MONITORING_STATE(int ROOT_MONITORING_STATE) {
		this.ROOT_MONITORING_STATE = ROOT_MONITORING_STATE;
	}

	public int getROOT_RECEPTION_STATE() {
		return ROOT_RECEPTION_STATE;
	}

	public void setROOT_RECEPTION_STATE(int ROOT_RECEPTION_STATE) {
		this.ROOT_RECEPTION_STATE = ROOT_RECEPTION_STATE;
	}

	public int getCO001_PROCESS_ID() {
		return CO001_PROCESS_ID;
	}

	public void setCO001_PROCESS_ID(int CO001_PROCESS_ID) {
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public String getFINAL_LIID() {
		return FINAL_LIID;
	}

	public void setFINAL_LIID(String fINAL_LIID) {
		FINAL_LIID = fINAL_LIID;
	}
	
	public int getLI_LIID_FORMAT_ID() {
		return LI_LIID_FORMAT_ID;
	}

	public void setLI_LIID_FORMAT_ID(int lI_LIID_FORMAT_ID) {
		LI_LIID_FORMAT_ID = lI_LIID_FORMAT_ID;
	}

	public String getNIV() {
		return Utiles.esNulo(NIV);
	}

	public void setNIV(String nIV) {
		NIV = nIV;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_REQUEST_PK_ID = r.getInt("HI1_REQUEST_PK_ID");
			HI1_REQUEST_ID = r.getInt("HI1_REQUEST_ID");
			START_DATE = r.getString("START_DATE");
			END_DATE = r.getString("END_DATE");
			USER_NAME = r.getString("USER_NAME");
			CREATION_DATE = r.getString("CREATION_DATE");
			PRIORITY_ID = r.getInt("PRIORITY_ID");
			WARRANT_ID = r.getInt("WARRANT_ID");
			CSP_ID = r.getInt("CSP_ID");
			INPUT_FIELD_ID = r.getInt("INPUT_FIELD_ID");
			CONTACT_INFO = r.getString("CONTACT_INFO");
			HI_STATE_ID = r.getInt("HI_STATE_ID");
			REJECTION_CAUSE = r.getString("REJECTION_CAUSE");
			COD_GRUPO = r.getString("COD_GRUPO");
			DILIG_PREV_ID = r.getInt("DILIG_PREV_ID");
			EDITING_USER_NAME = r.getString("EDITING_USER_NAME");
			MODIFICATION_DATE = r.getString("MODIFICATION_DATE");
			INTERCEPTION_MODE_ID = r.getInt("INTERCEPTION_MODE_ID");
			HI1_FILE_TYPE_ID = r.getInt("HI1_FILE_TYPE_ID");
			NETWORK_ID = r.getInt("NETWORK_ID");
			FILE_PATH = r.getString("FILE_PATH");
			FILE_NAME = r.getString("FILE_NAME");
			IS_DELETED = r.getInt("IS_DELETED");
			COMMENTS_TO_ADMIN = r.getString("COMMENTS_TO_ADMIN");
			CSP_STATUS_ID = r.getInt("CSP_STATUS_ID");
			MC_STATUS_ID = r.getInt("MC_STATUS_ID");
			WMS_STATUS_ID = r.getInt("WMS_STATUS_ID");
			REQUEST_ID = r.getString("REQUEST_ID");
			DELIVERY_AUDIO_TYPE_ID = r.getInt("DELIVERY_AUDIO_TYPE_ID");
			CSP_MESSAGE = r.getString("CSP_MESSAGE");
			SOURCE_SYSTEM_ID = r.getInt("SOURCE_SYSTEM_ID");
			SYSTEM_USERS = r.getBlob("SYSTEM_USERS");
			LIID = r.getString("LIID");
			CR_ID = r.getInt("CR_ID");
			LEA_ID = r.getInt("LEA_ID");
			FLAG_CLOSER = r.getInt("FLAG_CLOSER");
			AD_H_NODE_ID = r.getInt("AD_H_NODE_ID");
			HI1_ROOT_ID = r.getInt("HI1_ROOT_ID");
			ROOT_MONITORING_STATE = r.getInt("ROOT_MONITORING_STATE");
			ROOT_RECEPTION_STATE = r.getInt("ROOT_RECEPTION_STATE");
			CO001_PROCESS_ID = r.getInt("CO001_PROCESS_ID");
			FINAL_LIID = r.getString("FINAL_LIID");
			LI_LIID_FORMAT_ID = r.getInt("LI_LIID_FORMAT_ID");
			NIV = r.getString("NIV");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}

	/**
	 * Método que devuelve la query necesaria para la inserción de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que insertará el objeto en base de datos.
	 */
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( HI1_REQUEST_PK_ID, HI1_REQUEST_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, PRIORITY_ID, WARRANT_ID, CSP_ID, INPUT_FIELD_ID, CONTACT_INFO, HI_STATE_ID, REJECTION_CAUSE, COD_GRUPO, DILIG_PREV_ID, EDITING_USER_NAME, MODIFICATION_DATE, INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID, NETWORK_ID, FILE_PATH, FILE_NAME, IS_DELETED, COMMENTS_TO_ADMIN, CSP_STATUS_ID, MC_STATUS_ID, WMS_STATUS_ID, REQUEST_ID, DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, SOURCE_SYSTEM_ID, SYSTEM_USERS, LIID, CR_ID, LEA_ID, FLAG_CLOSER, AD_H_NODE_ID, HI1_ROOT_ID, ROOT_MONITORING_STATE, ROOT_RECEPTION_STATE, CO001_PROCESS_ID ) Values ( '"
				+ this.getHI1_REQUEST_PK_ID() + "', '"
				+ this.getHI1_REQUEST_ID() + "', '"
				+ escapeString(this.getSTART_DATE()) + "', '"
				+ escapeString(this.getEND_DATE()) + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getCREATION_DATE()) + "', '"
				+ this.getPRIORITY_ID() + "', '" + this.getWARRANT_ID()
				+ "', '" + this.getCSP_ID() + "', '" + this.getINPUT_FIELD_ID()
				+ "', '" + escapeString(this.getCONTACT_INFO()) + "', '"
				+ this.getHI_STATE_ID() + "', '"
				+ escapeString(this.getREJECTION_CAUSE()) + "', '"
				+ escapeString(this.getCOD_GRUPO()) + "', '"
				+ this.getDILIG_PREV_ID() + "', '"
				+ escapeString(this.getEDITING_USER_NAME()) + "', '"
				+ escapeString(this.getMODIFICATION_DATE()) + "', '"
				+ this.getINTERCEPTION_MODE_ID() + "', '"
				+ this.getHI1_FILE_TYPE_ID() + "', '" + this.getNETWORK_ID()
				+ "', '" + escapeString(this.getFILE_PATH()) + "', '"
				+ escapeString(this.getFILE_NAME()) + "', '"
				+ this.getIS_DELETED() + "', '"
				+ escapeString(this.getCOMMENTS_TO_ADMIN()) + "', '"
				+ this.getCSP_STATUS_ID() + "', '" + this.getMC_STATUS_ID()
				+ "', '" + this.getWMS_STATUS_ID() + "', '"
				+ escapeString(this.getREQUEST_ID()) + "', '"
				+ this.getDELIVERY_AUDIO_TYPE_ID() + "', '"
				+ escapeString(this.getCSP_MESSAGE()) + "', '"
				+ this.getSOURCE_SYSTEM_ID() + "', '" + this.getSYSTEM_USERS()
				+ "', '" + escapeString(this.getLIID()) + "', '"
				+ this.getCR_ID() + "', '" + this.getLEA_ID() + "', '"
				+ this.getFLAG_CLOSER() + "', '" + this.getAD_H_NODE_ID()
				+ "', '" + this.getHI1_ROOT_ID() + "', '"
				+ this.getROOT_MONITORING_STATE() + "', '"
				+ this.getROOT_RECEPTION_STATE() + "', '"
				+ this.getCO001_PROCESS_ID() + "', '"
				+ this.getFINAL_LIID() + "', '"
				+ this.getLI_LIID_FORMAT_ID() + "', '"
				+ this.getNIV() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_REQUEST_PK_ID='" + this.getHI1_REQUEST_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI1_REQUEST_PK_ID='"
				+ this.getHI1_REQUEST_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_REQUEST_PK_ID='" + this.getHI1_REQUEST_PK_ID() + "'," +

		ALIAS + ".HI1_REQUEST_ID='" + this.getHI1_REQUEST_ID() + "'," +

		ALIAS + ".START_DATE='" + escapeString(this.getSTART_DATE()) + "', " +

		ALIAS + ".END_DATE='" + escapeString(this.getEND_DATE()) + "', " +

		ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME()) + "', " +

		ALIAS + ".CREATION_DATE='" + escapeString(this.getCREATION_DATE())
				+ "', " +

				ALIAS + ".PRIORITY_ID='" + this.getPRIORITY_ID() + "'," +

				ALIAS + ".WARRANT_ID='" + this.getWARRANT_ID() + "'," +

				ALIAS + ".CSP_ID='" + this.getCSP_ID() + "'," +

				ALIAS + ".INPUT_FIELD_ID='" + this.getINPUT_FIELD_ID() + "'," +

				ALIAS + ".CONTACT_INFO='"
				+ escapeString(this.getCONTACT_INFO()) + "', " +

				ALIAS + ".HI_STATE_ID='" + this.getHI_STATE_ID() + "'," +

				ALIAS + ".REJECTION_CAUSE='"
				+ escapeString(this.getREJECTION_CAUSE()) + "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "', " +

				ALIAS + ".DILIG_PREV_ID='" + this.getDILIG_PREV_ID() + "'," +

				ALIAS + ".EDITING_USER_NAME='"
				+ escapeString(this.getEDITING_USER_NAME()) + "', " +

				ALIAS + ".MODIFICATION_DATE='"
				+ escapeString(this.getMODIFICATION_DATE()) + "', " +

				ALIAS + ".INTERCEPTION_MODE_ID='"
				+ this.getINTERCEPTION_MODE_ID() + "'," +

				ALIAS + ".HI1_FILE_TYPE_ID='" + this.getHI1_FILE_TYPE_ID()
				+ "'," +

				ALIAS + ".NETWORK_ID='" + this.getNETWORK_ID() + "'," +

				ALIAS + ".FILE_PATH='" + escapeString(this.getFILE_PATH())
				+ "', " +

				ALIAS + ".FILE_NAME='" + escapeString(this.getFILE_NAME())
				+ "', " +

				ALIAS + ".IS_DELETED='" + this.getIS_DELETED() + "'," +

				ALIAS + ".COMMENTS_TO_ADMIN='"
				+ escapeString(this.getCOMMENTS_TO_ADMIN()) + "', " +

				ALIAS + ".CSP_STATUS_ID='" + this.getCSP_STATUS_ID() + "'," +

				ALIAS + ".MC_STATUS_ID='" + this.getMC_STATUS_ID() + "'," +

				ALIAS + ".WMS_STATUS_ID='" + this.getWMS_STATUS_ID() + "'," +

				ALIAS + ".REQUEST_ID='" + escapeString(this.getREQUEST_ID())
				+ "', " +

				ALIAS + ".DELIVERY_AUDIO_TYPE_ID='"
				+ this.getDELIVERY_AUDIO_TYPE_ID() + "'," +

				ALIAS + ".CSP_MESSAGE='" + escapeString(this.getCSP_MESSAGE())
				+ "', " +

				ALIAS + ".SOURCE_SYSTEM_ID='" + this.getSOURCE_SYSTEM_ID()
				+ "'," +

				ALIAS + ".SYSTEM_USERS='" + this.getSYSTEM_USERS() + "'," +

				ALIAS + ".LIID='" + escapeString(this.getLIID()) + "', " +

				ALIAS + ".CR_ID='" + this.getCR_ID() + "'," +

				ALIAS + ".LEA_ID='" + this.getLEA_ID() + "'," +

				ALIAS + ".FLAG_CLOSER='" + this.getFLAG_CLOSER() + "'," +

				ALIAS + ".AD_H_NODE_ID='" + this.getAD_H_NODE_ID() + "'," +

				ALIAS + ".HI1_ROOT_ID='" + this.getHI1_ROOT_ID() + "'," +

				ALIAS + ".ROOT_MONITORING_STATE='"
				+ this.getROOT_MONITORING_STATE() + "'," +

				ALIAS + ".ROOT_RECEPTION_STATE='"
				+ this.getROOT_RECEPTION_STATE() + "'," +
				
				ALIAS + ".CO001_PROCESS_ID='"
				+ this.getCO001_PROCESS_ID() + "'," +
				
				ALIAS + ".FINAL_LIID='"
				+ this.getFINAL_LIID() + "'," +

				ALIAS + ".LI_LIID_FORMAT_ID='"
				+ this.getLI_LIID_FORMAT_ID() + "'," +
				
				ALIAS + ".NIV='" + this.getNIV()
				+ "'" +

				" where " + ALIAS + ".HI1_REQUEST_PK_ID='"
				+ this.getHI1_REQUEST_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_REQUEST_PK_ID like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_REQUEST_ID like '%" + filtro
				+ "%' or" + ALIAS + ".START_DATE like '%" + filtro + "%' or"
				+ ALIAS + ".END_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".CREATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".PRIORITY_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_ID like '%" + filtro + "%' or" + ALIAS
				+ ".INPUT_FIELD_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".HI_STATE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".REJECTION_CAUSE like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".DILIG_PREV_ID like '%" + filtro + "%' or" + ALIAS
				+ ".EDITING_USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".MODIFICATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".INTERCEPTION_MODE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".HI1_FILE_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".NETWORK_ID like '%" + filtro + "%' or" + ALIAS
				+ ".FILE_PATH like '%" + filtro + "%' or" + ALIAS
				+ ".FILE_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".IS_DELETED like '%" + filtro + "%' or" + ALIAS
				+ ".COMMENTS_TO_ADMIN like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_STATUS_ID like '%" + filtro + "%' or" + ALIAS
				+ ".MC_STATUS_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WMS_STATUS_ID like '%" + filtro + "%' or" + ALIAS
				+ ".REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".DELIVERY_AUDIO_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_MESSAGE like '%" + filtro + "%' or" + ALIAS
				+ ".SOURCE_SYSTEM_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SYSTEM_USERS like '%" + filtro + "%' or" + ALIAS
				+ ".LIID like '%" + filtro + "%' or" + ALIAS + ".CR_ID like '%"
				+ filtro + "%' or" + ALIAS + ".LEA_ID like '%" + filtro
				+ "%' or" + ALIAS + ".FLAG_CLOSER like '%" + filtro + "%' or"
				+ ALIAS + ".AD_H_NODE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".HI1_ROOT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".ROOT_MONITORING_STATE like '%" + filtro + "%' or" + ALIAS
				+ ".ROOT_RECEPTION_STATE like '%" + filtro + "%' or" + ALIAS
				+ ".CO001_PROCESS_ID like '%" + filtro + "%' or" + ALIAS
				+ ".FINAL_LIID like '%" + filtro + "%' or" + ALIAS
				+ ".LI_LIID_FORMAT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".NIV like '%" + filtro + "%' ";
	}

	public Hi1RequestsBean toBean() throws RdhiDAOException {
		try {
			Hi1RequestsBean obj = new Hi1RequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
