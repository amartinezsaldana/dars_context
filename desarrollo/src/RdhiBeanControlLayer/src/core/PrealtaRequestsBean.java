// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class PrealtaRequestsBean {

	private long PREALTA_REQUEST_ID;
	private long INPUT_FIELD_ID;
	private long INPUT_FIELD_TYPE_ID;
	private long CSP_ID;
	private long IS_HIA;
	private String START_DATE;
	private String END_DATE;
	private long PREALTA_ID;
	private long CR_ID;
	private long PREALTA_REQUEST_STATE_ID;
	private String COMMENTS_TO_CSP;
	private String COMMENTS_TO_ADMIN;
	private long ADDITIONAL_ATTACHMENT_ID;

	public PrealtaRequestsBean() {
	}

	public PrealtaRequestsBean(long PREALTA_REQUEST_ID, long INPUT_FIELD_ID, long INPUT_FIELD_TYPE_ID, long CSP_ID,
			long IS_HIA, long PREALTA_ID, long CR_ID) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.CSP_ID = CSP_ID;
		this.IS_HIA = IS_HIA;
		this.PREALTA_ID = PREALTA_ID;
		this.CR_ID = CR_ID;
	}

	public PrealtaRequestsBean(long PREALTA_REQUEST_ID, long INPUT_FIELD_ID, long INPUT_FIELD_TYPE_ID, long CSP_ID,
			long IS_HIA, String START_DATE, String END_DATE, long PREALTA_ID, long CR_ID, long PREALTA_REQUEST_STATE_ID,
			String COMMENTS_TO_CSP, String COMMENTS_TO_ADMIN, long ADDITIONAL_ATTACHMENT_ID) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.CSP_ID = CSP_ID;
		this.IS_HIA = IS_HIA;
		this.START_DATE = START_DATE;
		this.END_DATE = END_DATE;
		this.PREALTA_ID = PREALTA_ID;
		this.CR_ID = CR_ID;
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
		this.COMMENTS_TO_CSP = COMMENTS_TO_CSP;
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public long getPREALTA_REQUEST_ID() {
		return PREALTA_REQUEST_ID;

	}

	public void setPREALTA_REQUEST_ID(long PREALTA_REQUEST_ID) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;

	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public long getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getIS_HIA() {
		return IS_HIA;

	}

	public void setIS_HIA(long IS_HIA) {
		this.IS_HIA = IS_HIA;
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

	public long getPREALTA_ID() {
		return PREALTA_ID;

	}

	public void setPREALTA_ID(long PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public long getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getPREALTA_REQUEST_STATE_ID() {
		return PREALTA_REQUEST_STATE_ID;

	}

	public void setPREALTA_REQUEST_STATE_ID(long PREALTA_REQUEST_STATE_ID) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
	}

	public String getCOMMENTS_TO_CSP() {
		return Utiles.esNulo(COMMENTS_TO_CSP);

	}

	public void setCOMMENTS_TO_CSP(String COMMENTS_TO_CSP) {
		this.COMMENTS_TO_CSP = COMMENTS_TO_CSP;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return Utiles.esNulo(COMMENTS_TO_ADMIN);

	}

	public void setCOMMENTS_TO_ADMIN(String COMMENTS_TO_ADMIN) {
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
	}

	public long getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;

	}

	public void setADDITIONAL_ATTACHMENT_ID(long ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public boolean compare(PrealtaRequestsBean Object) throws Exception {
		if (this.getPREALTA_REQUEST_ID() != Object.getPREALTA_REQUEST_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_ID() != Object.getINPUT_FIELD_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (this.getIS_HIA() != Object.getIS_HIA()) {
			return false;
		}
		if (!this.getSTART_DATE().equals(Object.getSTART_DATE())) {
			return false;
		}
		if (!this.getEND_DATE().equals(Object.getEND_DATE())) {
			return false;
		}
		if (this.getPREALTA_ID() != Object.getPREALTA_ID()) {
			return false;
		}
		if (this.getCR_ID() != Object.getCR_ID()) {
			return false;
		}
		if (this.getPREALTA_REQUEST_STATE_ID() != Object.getPREALTA_REQUEST_STATE_ID()) {
			return false;
		}
		if (!this.getCOMMENTS_TO_CSP().equals(Object.getCOMMENTS_TO_CSP())) {
			return false;
		}
		if (!this.getCOMMENTS_TO_ADMIN().equals(Object.getCOMMENTS_TO_ADMIN())) {
			return false;
		}
		if (this.getADDITIONAL_ATTACHMENT_ID() != Object.getADDITIONAL_ATTACHMENT_ID()) {
			return false;
		}
		return true;
	}

}
