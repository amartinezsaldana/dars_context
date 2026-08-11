package customBeans;

import hibernateBeans.PrealtaRequestsBean;

public class CustomPrealtaRequestBean extends PrealtaRequestsBean{

	private String CSP_SHOW;
	private String IN_FIELD_TYPE_SHOW;
//	private int INPUT_FIELD_ID;
//	private String START_DATE;
//	private String END_DATE;
//	private int CR_ID;
	private String CATALOGUE_REQUEST_SHOW;
	private int PREALTA_REQUEST_ID;
	private int INPUT_FIELD_ID;
	private int INPUT_FIELD_TYPE_ID;
	private int CSP_ID;
	private int IS_HIA;
	private String START_DATE;
	private String END_DATE;
	private int PREALTA_ID;
	private int CR_ID;
	private String INPUT_FIELD_VALUE;
	private String QTIP;
	private String PREALTA_REQUEST_STATE_NAME;	
	
	public CustomPrealtaRequestBean(){
		
	}
	
	public CustomPrealtaRequestBean(String cSP_SHOW, String iN_FIELD_TYPE_SHOW,
			String cATALOGUE_REQUEST_SHOW, int pREALTA_REQUEST_ID,
			int iNPUT_FIELD_ID, int iNPUT_FIELD_TYPE_ID, int cSP_ID,
			int iS_HIA, String sTART_DATE, String eND_DATE, int pREALTA_ID,
			int cR_ID, String dATO_APORTADO, int aDDITIONAL_ATTACHMENT_ID, 
			String cOMMENTS_TO_CSP, String cOMMENTS_TO_ADMIN) {
		super();
		CSP_SHOW = cSP_SHOW;
		IN_FIELD_TYPE_SHOW = iN_FIELD_TYPE_SHOW;
		CATALOGUE_REQUEST_SHOW = cATALOGUE_REQUEST_SHOW;
		PREALTA_REQUEST_ID = pREALTA_REQUEST_ID;
		INPUT_FIELD_ID = iNPUT_FIELD_ID;
		INPUT_FIELD_TYPE_ID = iNPUT_FIELD_TYPE_ID;
		CSP_ID = cSP_ID;
		IS_HIA = iS_HIA;
		START_DATE = sTART_DATE;
		END_DATE = eND_DATE;
		PREALTA_ID = pREALTA_ID;
		CR_ID = cR_ID;
		INPUT_FIELD_VALUE = dATO_APORTADO;
	}

	public String getCSP_SHOW() {
		return CSP_SHOW;
	}

	public void setCSP_SHOW(String cSP_SHOW) {
		CSP_SHOW = cSP_SHOW;
	}

	public String getIN_FIELD_TYPE_SHOW() {
		return IN_FIELD_TYPE_SHOW;
	}

	public void setIN_FIELD_TYPE_SHOW(String iN_FIELD_TYPE_SHOW) {
		IN_FIELD_TYPE_SHOW = iN_FIELD_TYPE_SHOW;
	}

	public String getCATALOGUE_REQUEST_SHOW() {
		return CATALOGUE_REQUEST_SHOW;
	}

	public void setCATALOGUE_REQUEST_SHOW(String cATALOGUE_REQUEST_SHOW) {
		CATALOGUE_REQUEST_SHOW = cATALOGUE_REQUEST_SHOW;
	}

	public int getPREALTA_REQUEST_ID() {
		return PREALTA_REQUEST_ID;
	}

	public void setPREALTA_REQUEST_ID(int pREALTA_REQUEST_ID) {
		PREALTA_REQUEST_ID = pREALTA_REQUEST_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int iNPUT_FIELD_ID) {
		INPUT_FIELD_ID = iNPUT_FIELD_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int iNPUT_FIELD_TYPE_ID) {
		INPUT_FIELD_TYPE_ID = iNPUT_FIELD_TYPE_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public int getIS_HIA() {
		return IS_HIA;
	}

	public void setIS_HIA(int iS_HIA) {
		IS_HIA = iS_HIA;
	}

	public String getSTART_DATE() {
		return START_DATE;
	}

	public void setSTART_DATE(String sTART_DATE) {
		START_DATE = sTART_DATE;
	}

	public String getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(String eND_DATE) {
		END_DATE = eND_DATE;
	}

	public int getPREALTA_ID() {
		return PREALTA_ID;
	}

	public void setPREALTA_ID(int pREALTA_ID) {
		PREALTA_ID = pREALTA_ID;
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int cR_ID) {
		CR_ID = cR_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}
	
	public String getQTIP() {
		return QTIP;
	}

	public void setQTIP(String qTIP) {
		QTIP = qTIP;
	}
	
	public String getPREALTA_REQUEST_STATE_NAME() {
		return PREALTA_REQUEST_STATE_NAME;
	}

	public void setPREALTA_REQUEST_STATE_NAME(String pREALTA_REQUEST_STATE_NAME) {
		PREALTA_REQUEST_STATE_NAME = pREALTA_REQUEST_STATE_NAME;
	}

}
