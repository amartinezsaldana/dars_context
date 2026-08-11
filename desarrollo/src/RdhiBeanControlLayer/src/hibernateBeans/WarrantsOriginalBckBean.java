// Generated 17-jul-2018 11:13:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class WarrantsOriginalBckBean {

	private int WARRANT_PK_ID;
	private int WARRANT_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private int NUM_CONTAINED_REQUESTS;
	private String NUM_REF_INTERNA;
	private int DILIG_PREV_ID;
	private int COURT_ID;
	private String EDITING_USER_NAME;
	private int CSP_ID;
	private int WARRANT_ATTACHMENT_ID;
	private String ORIGINAL_WARRANT_DATE;
	private int WARRANT_STATE_ID;
	private int WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_DOCUMENT_DATE;
	private int IS_DELETED;
	private int LEA_ID;
	private int WARRANT_ROOT_ID;

	public WarrantsOriginalBckBean() {
	}

	public WarrantsOriginalBckBean(int WARRANT_PK_ID, int WARRANT_ID,
			int NUM_CONTAINED_REQUESTS, String NUM_REF_INTERNA,
			int DILIG_PREV_ID, int COURT_ID, int WARRANT_ROOT_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID = WARRANT_ID;
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.COURT_ID = COURT_ID;
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public WarrantsOriginalBckBean(int WARRANT_PK_ID, int WARRANT_ID,
			String WARRANT_ID_XML, String WARRANT_CREATION_DATE,
			int PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER,
			int NUM_CONTAINED_REQUESTS, String NUM_REF_INTERNA,
			int DILIG_PREV_ID, int COURT_ID, String EDITING_USER_NAME,
			int CSP_ID, int WARRANT_ATTACHMENT_ID,
			String ORIGINAL_WARRANT_DATE, int WARRANT_STATE_ID,
			int WARRANT_REQUEST_TYPE_ID, String WARRANT_DOCUMENT_DATE,
			int IS_DELETED, int LEA_ID, int WARRANT_ROOT_ID) {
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

	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;

	}

	public void setWARRANT_PK_ID(int WARRANT_PK_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;

	}

	public void setWARRANT_ID(int WARRANT_ID) {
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

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;

	}

	public void setPROCEDURE_TYPE_ID(int PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return Utiles.esNulo(PROCEDURE_NUMBER);

	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public int getNUM_CONTAINED_REQUESTS() {
		return NUM_CONTAINED_REQUESTS;

	}

	public void setNUM_CONTAINED_REQUESTS(int NUM_CONTAINED_REQUESTS) {
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
	}

	public String getNUM_REF_INTERNA() {
		return Utiles.esNulo(NUM_REF_INTERNA);

	}

	public void setNUM_REF_INTERNA(String NUM_REF_INTERNA) {
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;

	}

	public void setDILIG_PREV_ID(int DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public int getCOURT_ID() {
		return COURT_ID;

	}

	public void setCOURT_ID(int COURT_ID) {
		this.COURT_ID = COURT_ID;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);

	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public int getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;

	}

	public void setWARRANT_ATTACHMENT_ID(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getORIGINAL_WARRANT_DATE() {
		return Utiles.esNulo(ORIGINAL_WARRANT_DATE);

	}

	public void setORIGINAL_WARRANT_DATE(String ORIGINAL_WARRANT_DATE) {
		this.ORIGINAL_WARRANT_DATE = ORIGINAL_WARRANT_DATE;
	}

	public int getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;

	}

	public void setWARRANT_STATE_ID(int WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public int getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;

	}

	public void setWARRANT_REQUEST_TYPE_ID(int WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return Utiles.esNulo(WARRANT_DOCUMENT_DATE);

	}

	public void setWARRANT_DOCUMENT_DATE(String WARRANT_DOCUMENT_DATE) {
		this.WARRANT_DOCUMENT_DATE = WARRANT_DOCUMENT_DATE;
	}

	public int getIS_DELETED() {
		return IS_DELETED;

	}

	public void setIS_DELETED(int IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public int getLEA_ID() {
		return LEA_ID;

	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public int getWARRANT_ROOT_ID() {
		return WARRANT_ROOT_ID;

	}

	public void setWARRANT_ROOT_ID(int WARRANT_ROOT_ID) {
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
		if (!this.getWARRANT_CREATION_DATE().equals(
				Object.getWARRANT_CREATION_DATE())) {
			return false;
		}
		if (this.getPROCEDURE_TYPE_ID() != Object.getPROCEDURE_TYPE_ID()) {
			return false;
		}
		if (!this.getPROCEDURE_NUMBER().equals(Object.getPROCEDURE_NUMBER())) {
			return false;
		}
		if (this.getNUM_CONTAINED_REQUESTS() != Object
				.getNUM_CONTAINED_REQUESTS()) {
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
		if (this.getWARRANT_ATTACHMENT_ID() != Object
				.getWARRANT_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getORIGINAL_WARRANT_DATE().equals(
				Object.getORIGINAL_WARRANT_DATE())) {
			return false;
		}
		if (this.getWARRANT_STATE_ID() != Object.getWARRANT_STATE_ID()) {
			return false;
		}
		if (this.getWARRANT_REQUEST_TYPE_ID() != Object
				.getWARRANT_REQUEST_TYPE_ID()) {
			return false;
		}
		if (!this.getWARRANT_DOCUMENT_DATE().equals(
				Object.getWARRANT_DOCUMENT_DATE())) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			WARRANT_PK_ID = Utiles.getParameterInt(req, "WARRANT_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			WARRANT_ID = Utiles.getParameterInt(req,
					"WARRANT_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_ID_XML = Utiles.getParameter(req,
					"WARRANT_ID_XML" + Utiles.esNulo(sufix));
			WARRANT_CREATION_DATE = Utiles.getParameter(req,
					"WARRANT_CREATION_DATE" + Utiles.esNulo(sufix));
			PROCEDURE_TYPE_ID = Utiles.getParameterInt(req, "PROCEDURE_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			PROCEDURE_NUMBER = Utiles.getParameter(req, "PROCEDURE_NUMBER"
					+ Utiles.esNulo(sufix));
			NUM_CONTAINED_REQUESTS = Utiles.getParameterInt(req,
					"NUM_CONTAINED_REQUESTS" + Utiles.esNulo(sufix), 0);
			NUM_REF_INTERNA = Utiles.getParameter(req, "NUM_REF_INTERNA"
					+ Utiles.esNulo(sufix));
			DILIG_PREV_ID = Utiles.getParameterInt(req, "DILIG_PREV_ID"
					+ Utiles.esNulo(sufix), 0);
			COURT_ID = Utiles.getParameterInt(req,
					"COURT_ID" + Utiles.esNulo(sufix), 0);
			EDITING_USER_NAME = Utiles.getParameter(req, "EDITING_USER_NAME"
					+ Utiles.esNulo(sufix));
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_ATTACHMENT_ID = Utiles.getParameterInt(req,
					"WARRANT_ATTACHMENT_ID" + Utiles.esNulo(sufix), 0);
			ORIGINAL_WARRANT_DATE = Utiles.getParameter(req,
					"ORIGINAL_WARRANT_DATE" + Utiles.esNulo(sufix));
			WARRANT_STATE_ID = Utiles.getParameterInt(req, "WARRANT_STATE_ID"
					+ Utiles.esNulo(sufix), 0);
			WARRANT_REQUEST_TYPE_ID = Utiles.getParameterInt(req,
					"WARRANT_REQUEST_TYPE_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_DOCUMENT_DATE = Utiles.getParameter(req,
					"WARRANT_DOCUMENT_DATE" + Utiles.esNulo(sufix));
			IS_DELETED = Utiles.getParameterInt(req,
					"IS_DELETED" + Utiles.esNulo(sufix), 0);
			LEA_ID = Utiles.getParameterInt(req,
					"LEA_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_ROOT_ID = Utiles.getParameterInt(req, "WARRANT_ROOT_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
