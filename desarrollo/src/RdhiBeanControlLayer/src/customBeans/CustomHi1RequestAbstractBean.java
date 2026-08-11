package customBeans;

import java.sql.Blob;

public class CustomHi1RequestAbstractBean{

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
	//private Blob SYSTEM_USERS;
	private String LIID;
	private int CR_ID;
	private int LEA_ID;
	private int FLAG_CLOSER;
	private int AD_H_NODE_ID;
	private int HI1_ROOT_ID;
	private int ROOT_MONITORING_STATE;
	private int ROOT_RECEPTION_STATE;
	private int CO001_PROCESS_ID;

	/***/
	//atributos para la carga de datos de la petición de otras tablas como por ejemplo input fields
	private String INPUT_FIELD_VALUE;
	private int INTERCEPTION_CRITERIA_ID;

	private int HI1_REQUEST_TYPE_ID;
	private int HI1_DELIVERY_AUDIO_TYPE_ID;
	private String START_HOUR;
	private String END_HOUR;
	private int COUNTRY_ID;

	/***/	

	public int getHI1_REQUEST_PK_ID() {
		return HI1_REQUEST_PK_ID;
	}

	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID) {
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
	}

	public int getHI1_REQUEST_ID() {
		return HI1_REQUEST_ID;
	}

	public void setHI1_REQUEST_ID(int hI1_REQUEST_ID) {
		HI1_REQUEST_ID = hI1_REQUEST_ID;
	}

	public String getSTART_DATE() {
		return START_DATE;
	}

	public void setSTART_DATE(String sTART_DATE) {
		START_DATE = sTART_DATE;
		//Seteamos tambien la hora de inicio
		//this.setSTART_HOUR(sTART_DATE);
	}

	public String getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(String eND_DATE) {
		END_DATE = eND_DATE;
		//Seteamos tambien la hora de inicio
		//this.setEND_HOUR(eND_DATE);
	}

	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}

	public String getCREATION_DATE() {
		return CREATION_DATE;
	}

	public void setCREATION_DATE(String cREATION_DATE) {
		CREATION_DATE = cREATION_DATE;
	}

	public int getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(int pRIORITY_ID) {
		PRIORITY_ID = pRIORITY_ID;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(int wARRANT_ID) {
		WARRANT_ID = wARRANT_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int iNPUT_FIELD_ID) {
		INPUT_FIELD_ID = iNPUT_FIELD_ID;
	}

	public String getCONTACT_INFO() {
		return CONTACT_INFO;
	}

	public void setCONTACT_INFO(String cONTACT_INFO) {
		CONTACT_INFO = cONTACT_INFO;
	}

	public int getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(int hI_STATE_ID) {
		HI_STATE_ID = hI_STATE_ID;
	}

	public String getREJECTION_CAUSE() {
		return REJECTION_CAUSE;
	}

	public void setREJECTION_CAUSE(String rEJECTION_CAUSE) {
		REJECTION_CAUSE = rEJECTION_CAUSE;
	}

	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int dILIG_PREV_ID) {
		DILIG_PREV_ID = dILIG_PREV_ID;
	}

	public String getEDITING_USER_NAME() {
		return EDITING_USER_NAME;
	}

	public void setEDITING_USER_NAME(String eDITING_USER_NAME) {
		EDITING_USER_NAME = eDITING_USER_NAME;
	}

	public String getMODIFICATION_DATE() {
		return MODIFICATION_DATE;
	}

	public void setMODIFICATION_DATE(String mODIFICATION_DATE) {
		MODIFICATION_DATE = mODIFICATION_DATE;
	}

	public int getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;
	}

	public void setINTERCEPTION_MODE_ID(int iNTERCEPTION_MODE_ID) {
		INTERCEPTION_MODE_ID = iNTERCEPTION_MODE_ID;
	}

	public int getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;
	}

	public void setHI1_FILE_TYPE_ID(int hI1_FILE_TYPE_ID) {
		HI1_FILE_TYPE_ID = hI1_FILE_TYPE_ID;
	}

	public int getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(int nETWORK_ID) {
		NETWORK_ID = nETWORK_ID;
	}

	public String getFILE_PATH() {
		return FILE_PATH;
	}

	public void setFILE_PATH(String fILE_PATH) {
		FILE_PATH = fILE_PATH;
	}

	public String getFILE_NAME() {
		return FILE_NAME;
	}

	public void setFILE_NAME(String fILE_NAME) {
		FILE_NAME = fILE_NAME;
	}

	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int iS_DELETED) {
		IS_DELETED = iS_DELETED;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return COMMENTS_TO_ADMIN;
	}

	public void setCOMMENTS_TO_ADMIN(String cOMMENTS_TO_ADMIN) {
		COMMENTS_TO_ADMIN = cOMMENTS_TO_ADMIN;
	}

	public int getCSP_STATUS_ID() {
		return CSP_STATUS_ID;
	}

	public void setCSP_STATUS_ID(int cSP_STATUS_ID) {
		CSP_STATUS_ID = cSP_STATUS_ID;
	}

	public int getMC_STATUS_ID() {
		return MC_STATUS_ID;
	}

	public void setMC_STATUS_ID(int mC_STATUS_ID) {
		MC_STATUS_ID = mC_STATUS_ID;
	}

	public int getWMS_STATUS_ID() {
		return WMS_STATUS_ID;
	}

	public void setWMS_STATUS_ID(int wMS_STATUS_ID) {
		WMS_STATUS_ID = wMS_STATUS_ID;
	}

	public String getREQUEST_ID() {
		return REQUEST_ID;
	}

	public void setREQUEST_ID(String rEQUEST_ID) {
		REQUEST_ID = rEQUEST_ID;
	}

	public int getDELIVERY_AUDIO_TYPE_ID() {
		return DELIVERY_AUDIO_TYPE_ID;
	}

	public void setDELIVERY_AUDIO_TYPE_ID(int dELIVERY_AUDIO_TYPE_ID) {
		DELIVERY_AUDIO_TYPE_ID = dELIVERY_AUDIO_TYPE_ID;
	}

	public String getCSP_MESSAGE() {
		return CSP_MESSAGE;
	}

	public void setCSP_MESSAGE(String cSP_MESSAGE) {
		CSP_MESSAGE = cSP_MESSAGE;
	}

	public int getSOURCE_SYSTEM_ID() {
		return SOURCE_SYSTEM_ID;
	}

	public void setSOURCE_SYSTEM_ID(int sOURCE_SYSTEM_ID) {
		SOURCE_SYSTEM_ID = sOURCE_SYSTEM_ID;
	}

//	public Blob getSYSTEM_USERS() {
//		return SYSTEM_USERS;
//	}
//
//	public void setSYSTEM_USERS(Blob sYSTEM_USERS) {
//		SYSTEM_USERS = sYSTEM_USERS;
//	}

	public String getLIID() {
		return LIID;
	}

	public void setLIID(String lIID) {
		LIID = lIID;
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int cR_ID) {
		CR_ID = cR_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int lEA_ID) {
		LEA_ID = lEA_ID;
	}

	public int getFLAG_CLOSER() {
		return FLAG_CLOSER;
	}

	public void setFLAG_CLOSER(int fLAG_CLOSER) {
		FLAG_CLOSER = fLAG_CLOSER;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(int aD_H_NODE_ID) {
		AD_H_NODE_ID = aD_H_NODE_ID;
	}

	public int getHI1_ROOT_ID() {
		return HI1_ROOT_ID;
	}

	public void setHI1_ROOT_ID(int hI1_ROOT_ID) {
		HI1_ROOT_ID = hI1_ROOT_ID;
	}

	public int getROOT_MONITORING_STATE() {
		return ROOT_MONITORING_STATE;
	}

	public void setROOT_MONITORING_STATE(int rOOT_MONITORING_STATE) {
		ROOT_MONITORING_STATE = rOOT_MONITORING_STATE;
	}

	public int getROOT_RECEPTION_STATE() {
		return ROOT_RECEPTION_STATE;
	}

	public void setROOT_RECEPTION_STATE(int rOOT_RECEPTION_STATE) {
		ROOT_RECEPTION_STATE = rOOT_RECEPTION_STATE;
	}

	public int getCO001_PROCESS_ID() {
		return CO001_PROCESS_ID;
	}

	public void setCO001_PROCESS_ID(int cO001_PROCESS_ID) {
		CO001_PROCESS_ID = cO001_PROCESS_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(int iNTERCEPTION_CRITERIA_ID) {
		INTERCEPTION_CRITERIA_ID = iNTERCEPTION_CRITERIA_ID;
	}	

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}

	public void setHI1_REQUEST_TYPE_ID(int hI1_REQUEST_TYPE_ID) {
		HI1_REQUEST_TYPE_ID = hI1_REQUEST_TYPE_ID;
	}

	public int getHI1_DELIVERY_AUDIO_TYPE_ID() {
		return HI1_DELIVERY_AUDIO_TYPE_ID;
	}

	public void setHI1_DELIVERY_AUDIO_TYPE_ID(int hI1_DELIVERY_AUDIO_TYPE_ID) {
		HI1_DELIVERY_AUDIO_TYPE_ID = hI1_DELIVERY_AUDIO_TYPE_ID;
	}

	public String getSTART_HOUR() {
		return START_HOUR;
	}

	public void setSTART_HOUR(String sTART_HOUR) {
		START_HOUR = sTART_HOUR;
	}

	public String getEND_HOUR() {
		return END_HOUR;
	}

	public void setEND_HOUR(String eND_HOUR) {
		END_HOUR = eND_HOUR;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(int cOUNTRY_ID) {
		COUNTRY_ID = cOUNTRY_ID;
	}	
}
