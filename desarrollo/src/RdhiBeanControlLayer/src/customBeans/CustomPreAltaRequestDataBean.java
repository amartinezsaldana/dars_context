package customBeans;

import hibernateBeans.PrealtaRequestsBean;

public class CustomPreAltaRequestDataBean extends PrealtaRequestsBean {
	private int SERVICE_ID;
	private String SERVICE_BLOCK_ID;
	private String START_HOUR;
	private String END_HOUR;
	
	public CustomPreAltaRequestDataBean() {
	}
	
	public CustomPreAltaRequestDataBean(int PREALTA_REQUEST_ID,
			int INPUT_FIELD_ID, int INPUT_FIELD_TYPE_ID, int CSP_ID,
			int IS_HIA, String START_DATE, String END_DATE, int PREALTA_ID,
			int CR_ID, int PREALTA_REQUEST_STATE_ID, String COMMENTS_TO_CSP, String COMMENTS_TO_ADMIN, int ADDITIONAL_ATTACHMENT_ID, String NIV) {
		super(PREALTA_REQUEST_ID, INPUT_FIELD_ID, INPUT_FIELD_TYPE_ID, CSP_ID, IS_HIA,
				START_DATE, END_DATE, PREALTA_ID, CR_ID, PREALTA_REQUEST_STATE_ID, COMMENTS_TO_CSP, COMMENTS_TO_ADMIN, ADDITIONAL_ATTACHMENT_ID, NIV);
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(int sERVICE_ID) {
		SERVICE_ID = sERVICE_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return SERVICE_BLOCK_ID;
	}

	public void setSERVICE_BLOCK_ID(String sEVICE_BLOCK_ID) {
		SERVICE_BLOCK_ID = sEVICE_BLOCK_ID;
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
}
