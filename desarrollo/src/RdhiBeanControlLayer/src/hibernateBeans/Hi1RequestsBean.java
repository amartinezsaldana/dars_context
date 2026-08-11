// Generated 17-jul-2018 11:13:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import java.sql.Blob;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1RequestsBean {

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
	
	public Hi1RequestsBean() {
	}

	public Hi1RequestsBean(int HI1_REQUEST_PK_ID, int HI1_REQUEST_ID,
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

	public Hi1RequestsBean(int HI1_REQUEST_PK_ID, int HI1_REQUEST_ID,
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

	public boolean compare(Hi1RequestsBean Object) throws Exception {
		if (this.getHI1_REQUEST_PK_ID() != Object.getHI1_REQUEST_PK_ID()) {
			return false;
		}
		if (this.getHI1_REQUEST_ID() != Object.getHI1_REQUEST_ID()) {
			return false;
		}
		if (!this.getSTART_DATE().equals(Object.getSTART_DATE())) {
			return false;
		}
		if (!this.getEND_DATE().equals(Object.getEND_DATE())) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getCREATION_DATE().equals(Object.getCREATION_DATE())) {
			return false;
		}
		if (this.getPRIORITY_ID() != Object.getPRIORITY_ID()) {
			return false;
		}
		if (this.getWARRANT_ID() != Object.getWARRANT_ID()) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_ID() != Object.getINPUT_FIELD_ID()) {
			return false;
		}
		if (!this.getCONTACT_INFO().equals(Object.getCONTACT_INFO())) {
			return false;
		}
		if (this.getHI_STATE_ID() != Object.getHI_STATE_ID()) {
			return false;
		}
		if (!this.getREJECTION_CAUSE().equals(Object.getREJECTION_CAUSE())) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
			return false;
		}
		if (this.getDILIG_PREV_ID() != Object.getDILIG_PREV_ID()) {
			return false;
		}
		if (!this.getEDITING_USER_NAME().equals(Object.getEDITING_USER_NAME())) {
			return false;
		}
		if (!this.getMODIFICATION_DATE().equals(Object.getMODIFICATION_DATE())) {
			return false;
		}
		if (this.getINTERCEPTION_MODE_ID() != Object.getINTERCEPTION_MODE_ID()) {
			return false;
		}
		if (this.getHI1_FILE_TYPE_ID() != Object.getHI1_FILE_TYPE_ID()) {
			return false;
		}
		if (this.getNETWORK_ID() != Object.getNETWORK_ID()) {
			return false;
		}
		if (!this.getFILE_PATH().equals(Object.getFILE_PATH())) {
			return false;
		}
		if (!this.getFILE_NAME().equals(Object.getFILE_NAME())) {
			return false;
		}
		if (this.getIS_DELETED() != Object.getIS_DELETED()) {
			return false;
		}
		if (!this.getCOMMENTS_TO_ADMIN().equals(Object.getCOMMENTS_TO_ADMIN())) {
			return false;
		}
		if (this.getCSP_STATUS_ID() != Object.getCSP_STATUS_ID()) {
			return false;
		}
		if (this.getMC_STATUS_ID() != Object.getMC_STATUS_ID()) {
			return false;
		}
		if (this.getWMS_STATUS_ID() != Object.getWMS_STATUS_ID()) {
			return false;
		}
		if (!this.getREQUEST_ID().equals(Object.getREQUEST_ID())) {
			return false;
		}
		if (this.getDELIVERY_AUDIO_TYPE_ID() != Object
				.getDELIVERY_AUDIO_TYPE_ID()) {
			return false;
		}
		if (!this.getCSP_MESSAGE().equals(Object.getCSP_MESSAGE())) {
			return false;
		}
		if (this.getSOURCE_SYSTEM_ID() != Object.getSOURCE_SYSTEM_ID()) {
			return false;
		}
		if (!this.getLIID().equals(Object.getLIID())) {
			return false;
		}
		if (this.getCR_ID() != Object.getCR_ID()) {
			return false;
		}
		if (this.getLEA_ID() != Object.getLEA_ID()) {
			return false;
		}
		if (this.getFLAG_CLOSER() != Object.getFLAG_CLOSER()) {
			return false;
		}
		if (this.getAD_H_NODE_ID() != Object.getAD_H_NODE_ID()) {
			return false;
		}
		if (this.getHI1_ROOT_ID() != Object.getHI1_ROOT_ID()) {
			return false;
		}
		if (this.getROOT_MONITORING_STATE() != Object
				.getROOT_MONITORING_STATE()) {
			return false;
		}
		if (this.getROOT_RECEPTION_STATE() != Object.getROOT_RECEPTION_STATE()) {
			return false;
		}
		if (this.getCO001_PROCESS_ID() != Object.getCO001_PROCESS_ID()) {
			return false;
		}
		if (this.getFINAL_LIID() != Object.getFINAL_LIID()) {
			return false;
		}
		if (this.getLI_LIID_FORMAT_ID() != Object.getLI_LIID_FORMAT_ID()) {
			return false;
		}
		if (this.getNIV() != Object.getNIV()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI1_REQUEST_PK_ID = Utiles.getParameterInt(req, "HI1_REQUEST_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			HI1_REQUEST_ID = Utiles.getParameterInt(req, "HI1_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			START_DATE = Utiles.getParameter(req,
					"START_DATE" + Utiles.esNulo(sufix));
			END_DATE = Utiles.getParameter(req,
					"END_DATE" + Utiles.esNulo(sufix));
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			CREATION_DATE = Utiles.getParameter(req,
					"CREATION_DATE" + Utiles.esNulo(sufix));
			PRIORITY_ID = Utiles.getParameterInt(req,
					"PRIORITY_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_ID = Utiles.getParameterInt(req,
					"WARRANT_ID" + Utiles.esNulo(sufix), 0);
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_ID = Utiles.getParameterInt(req, "INPUT_FIELD_ID"
					+ Utiles.esNulo(sufix), 0);
			CONTACT_INFO = Utiles.getParameter(req,
					"CONTACT_INFO" + Utiles.esNulo(sufix));
			HI_STATE_ID = Utiles.getParameterInt(req,
					"HI_STATE_ID" + Utiles.esNulo(sufix), 0);
			REJECTION_CAUSE = Utiles.getParameter(req, "REJECTION_CAUSE"
					+ Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
			DILIG_PREV_ID = Utiles.getParameterInt(req, "DILIG_PREV_ID"
					+ Utiles.esNulo(sufix), 0);
			EDITING_USER_NAME = Utiles.getParameter(req, "EDITING_USER_NAME"
					+ Utiles.esNulo(sufix));
			MODIFICATION_DATE = Utiles.getParameter(req, "MODIFICATION_DATE"
					+ Utiles.esNulo(sufix));
			INTERCEPTION_MODE_ID = Utiles.getParameterInt(req,
					"INTERCEPTION_MODE_ID" + Utiles.esNulo(sufix), 0);
			HI1_FILE_TYPE_ID = Utiles.getParameterInt(req, "HI1_FILE_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			NETWORK_ID = Utiles.getParameterInt(req,
					"NETWORK_ID" + Utiles.esNulo(sufix), 0);
			FILE_PATH = Utiles.getParameter(req,
					"FILE_PATH" + Utiles.esNulo(sufix));
			FILE_NAME = Utiles.getParameter(req,
					"FILE_NAME" + Utiles.esNulo(sufix));
			IS_DELETED = Utiles.getParameterInt(req,
					"IS_DELETED" + Utiles.esNulo(sufix), 0);
			COMMENTS_TO_ADMIN = Utiles.getParameter(req, "COMMENTS_TO_ADMIN"
					+ Utiles.esNulo(sufix));
			CSP_STATUS_ID = Utiles.getParameterInt(req, "CSP_STATUS_ID"
					+ Utiles.esNulo(sufix), 0);
			MC_STATUS_ID = Utiles.getParameterInt(req,
					"MC_STATUS_ID" + Utiles.esNulo(sufix), 0);
			WMS_STATUS_ID = Utiles.getParameterInt(req, "WMS_STATUS_ID"
					+ Utiles.esNulo(sufix), 0);
			REQUEST_ID = Utiles.getParameter(req,
					"REQUEST_ID" + Utiles.esNulo(sufix));
			DELIVERY_AUDIO_TYPE_ID = Utiles.getParameterInt(req,
					"DELIVERY_AUDIO_TYPE_ID" + Utiles.esNulo(sufix), 0);
			CSP_MESSAGE = Utiles.getParameter(req,
					"CSP_MESSAGE" + Utiles.esNulo(sufix));
			SOURCE_SYSTEM_ID = Utiles.getParameterInt(req, "SOURCE_SYSTEM_ID"
					+ Utiles.esNulo(sufix), 0);
			SYSTEM_USERS = Utiles.getParameterBlob(req,
					"SYSTEM_USERS" + Utiles.esNulo(sufix));
			LIID = Utiles.getParameter(req, "LIID" + Utiles.esNulo(sufix));
			CR_ID = Utiles.getParameterInt(req, "CR_ID" + Utiles.esNulo(sufix),
					0);
			LEA_ID = Utiles.getParameterInt(req,
					"LEA_ID" + Utiles.esNulo(sufix), 0);
			FLAG_CLOSER = Utiles.getParameterInt(req,
					"FLAG_CLOSER" + Utiles.esNulo(sufix), 0);
			AD_H_NODE_ID = Utiles.getParameterInt(req,
					"AD_H_NODE_ID" + Utiles.esNulo(sufix), 0);
			HI1_ROOT_ID = Utiles.getParameterInt(req,
					"HI1_ROOT_ID" + Utiles.esNulo(sufix), 0);
			ROOT_MONITORING_STATE = Utiles.getParameterInt(req,
					"ROOT_MONITORING_STATE" + Utiles.esNulo(sufix), 0);
			ROOT_RECEPTION_STATE = Utiles.getParameterInt(req,
					"ROOT_RECEPTION_STATE" + Utiles.esNulo(sufix), 0);
			CO001_PROCESS_ID = Utiles.getParameterInt(req, "CO001_PROCESS_ID"
					+ Utiles.esNulo(sufix), 0);
			FINAL_LIID = Utiles.getParameter(req, "FINAL_LIID"
					+ Utiles.esNulo(sufix));
			LI_LIID_FORMAT_ID = Utiles.getParameterInt(req,
					"LI_LIID_FORMAT_ID" + Utiles.esNulo(sufix), 0);
			NIV = Utiles.getParameter(req, "NIV"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
