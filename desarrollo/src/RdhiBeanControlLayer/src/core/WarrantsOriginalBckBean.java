// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class WarrantsOriginalBckBean {

	private long WARRANT_PK_ID;
	private long WARRANT_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private long PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private long NUM_CONTAINED_REQUESTS;
	private String NUM_REF_INTERNA;
	private long DILIG_PREV_ID;
	private long COURT_ID;
	private String EDITING_USER_NAME;
	private long CSP_ID;
	private long WARRANT_ATTACHMENT_ID;
	private String ORIGINAL_WARRANT_DATE;
	private long WARRANT_STATE_ID;
	private long WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_DOCUMENT_DATE;
	private long IS_DELETED;
	private long LEA_ID;
	private long WARRANT_ROOT_ID;

	public WarrantsOriginalBckBean() {
	}

	public WarrantsOriginalBckBean(long WARRANT_PK_ID, long WARRANT_ID, long NUM_CONTAINED_REQUESTS,
			String NUM_REF_INTERNA, long DILIG_PREV_ID, long COURT_ID, long WARRANT_ROOT_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID = WARRANT_ID;
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.COURT_ID = COURT_ID;
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public WarrantsOriginalBckBean(long WARRANT_PK_ID, long WARRANT_ID, String WARRANT_ID_XML,
			String WARRANT_CREATION_DATE, long PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER, long NUM_CONTAINED_REQUESTS,
			String NUM_REF_INTERNA, long DILIG_PREV_ID, long COURT_ID, String EDITING_USER_NAME, long CSP_ID,
			long WARRANT_ATTACHMENT_ID, String ORIGINAL_WARRANT_DATE, long WARRANT_STATE_ID,
			long WARRANT_REQUEST_TYPE_ID, String WARRANT_DOCUMENT_DATE, long IS_DELETED, long LEA_ID,
			long WARRANT_ROOT_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID = WARRANT_ID;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.COURT_ID = COURT_ID;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.CSP_ID = CSP_ID;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.ORIGINAL_WARRANT_DATE = ORIGINAL_WARRANT_DATE;
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
		this.WARRANT_DOCUMENT_DATE = WARRANT_DOCUMENT_DATE;
		this.IS_DELETED = IS_DELETED;
		this.LEA_ID = LEA_ID;
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public long getWARRANT_PK_ID() {
		return WARRANT_PK_ID;

	}

	public void setWARRANT_PK_ID(long WARRANT_PK_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
	}

	public long getWARRANT_ID() {
		return WARRANT_ID;

	}

	public void setWARRANT_ID(long WARRANT_ID) {
		this.WARRANT_ID = WARRANT_ID;
	}

	public String getWARRANT_ID_XML() {
		return Utiles.esNulo(WARRANT_ID_XML);

	}

	public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
		this.WARRANT_ID_XML = WARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return Utiles.esNulo(WARRANT_CREATION_DATE);

	}

	public void setWARRANT_CREATION_DATE(String WARRANT_CREATION_DATE) {
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
	}

	public long getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;

	}

	public void setPROCEDURE_TYPE_ID(long PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return Utiles.esNulo(PROCEDURE_NUMBER);

	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public long getNUM_CONTAINED_REQUESTS() {
		return NUM_CONTAINED_REQUESTS;

	}

	public void setNUM_CONTAINED_REQUESTS(long NUM_CONTAINED_REQUESTS) {
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
	}

	public String getNUM_REF_INTERNA() {
		return Utiles.esNulo(NUM_REF_INTERNA);

	}

	public void setNUM_REF_INTERNA(String NUM_REF_INTERNA) {
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
	}

	public long getDILIG_PREV_ID() {
		return DILIG_PREV_ID;

	}

	public void setDILIG_PREV_ID(long DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public long getCOURT_ID() {
		return COURT_ID;

	}

	public void setCOURT_ID(long COURT_ID) {
		this.COURT_ID = COURT_ID;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);

	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public long getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;

	}

	public void setWARRANT_ATTACHMENT_ID(long WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getORIGINAL_WARRANT_DATE() {
		return Utiles.esNulo(ORIGINAL_WARRANT_DATE);

	}

	public void setORIGINAL_WARRANT_DATE(String ORIGINAL_WARRANT_DATE) {
		this.ORIGINAL_WARRANT_DATE = ORIGINAL_WARRANT_DATE;
	}

	public long getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;

	}

	public void setWARRANT_STATE_ID(long WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public long getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;

	}

	public void setWARRANT_REQUEST_TYPE_ID(long WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return Utiles.esNulo(WARRANT_DOCUMENT_DATE);

	}

	public void setWARRANT_DOCUMENT_DATE(String WARRANT_DOCUMENT_DATE) {
		this.WARRANT_DOCUMENT_DATE = WARRANT_DOCUMENT_DATE;
	}

	public long getIS_DELETED() {
		return IS_DELETED;

	}

	public void setIS_DELETED(long IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public long getLEA_ID() {
		return LEA_ID;

	}

	public void setLEA_ID(long LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public long getWARRANT_ROOT_ID() {
		return WARRANT_ROOT_ID;

	}

	public void setWARRANT_ROOT_ID(long WARRANT_ROOT_ID) {
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public boolean compare(WarrantsOriginalBckBean Object) throws Exception {
		if (this.getWARRANT_PK_ID() != Object.getWARRANT_PK_ID()) {
			return false;
		}
		if (this.getWARRANT_ID() != Object.getWARRANT_ID()) {
			return false;
		}
		if (!this.getWARRANT_ID_XML().equals(Object.getWARRANT_ID_XML())) {
			return false;
		}
		if (!this.getWARRANT_CREATION_DATE().equals(Object.getWARRANT_CREATION_DATE())) {
			return false;
		}
		if (this.getPROCEDURE_TYPE_ID() != Object.getPROCEDURE_TYPE_ID()) {
			return false;
		}
		if (!this.getPROCEDURE_NUMBER().equals(Object.getPROCEDURE_NUMBER())) {
			return false;
		}
		if (this.getNUM_CONTAINED_REQUESTS() != Object.getNUM_CONTAINED_REQUESTS()) {
			return false;
		}
		if (!this.getNUM_REF_INTERNA().equals(Object.getNUM_REF_INTERNA())) {
			return false;
		}
		if (this.getDILIG_PREV_ID() != Object.getDILIG_PREV_ID()) {
			return false;
		}
		if (this.getCOURT_ID() != Object.getCOURT_ID()) {
			return false;
		}
		if (!this.getEDITING_USER_NAME().equals(Object.getEDITING_USER_NAME())) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (this.getWARRANT_ATTACHMENT_ID() != Object.getWARRANT_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getORIGINAL_WARRANT_DATE().equals(Object.getORIGINAL_WARRANT_DATE())) {
			return false;
		}
		if (this.getWARRANT_STATE_ID() != Object.getWARRANT_STATE_ID()) {
			return false;
		}
		if (this.getWARRANT_REQUEST_TYPE_ID() != Object.getWARRANT_REQUEST_TYPE_ID()) {
			return false;
		}
		if (!this.getWARRANT_DOCUMENT_DATE().equals(Object.getWARRANT_DOCUMENT_DATE())) {
			return false;
		}
		if (this.getIS_DELETED() != Object.getIS_DELETED()) {
			return false;
		}
		if (this.getLEA_ID() != Object.getLEA_ID()) {
			return false;
		}
		if (this.getWARRANT_ROOT_ID() != Object.getWARRANT_ROOT_ID()) {
			return false;
		}
		return true;
	}

}
