// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class PrealtaRequestsBean {

	private int PREALTA_REQUEST_ID;
	private int INPUT_FIELD_ID;
	private int INPUT_FIELD_TYPE_ID;
	private int CSP_ID;
	private int IS_HIA;
	private String START_DATE;
	private String END_DATE;
	private int PREALTA_ID;
	private int CR_ID;
	private int PREALTA_REQUEST_STATE_ID;
	private String COMMENTS_TO_CSP;
	private String COMMENTS_TO_ADMIN;
	private int ADDITIONAL_ATTACHMENT_ID;
	private String NIV;

	public PrealtaRequestsBean() {
	}

	public PrealtaRequestsBean(int PREALTA_REQUEST_ID, int INPUT_FIELD_ID,
			int INPUT_FIELD_TYPE_ID, int CSP_ID, int IS_HIA, int PREALTA_ID,
			int CR_ID) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.CSP_ID = CSP_ID;
		this.IS_HIA = IS_HIA;
		this.PREALTA_ID = PREALTA_ID;
		this.CR_ID = CR_ID;
	}

	public PrealtaRequestsBean(int PREALTA_REQUEST_ID, int INPUT_FIELD_ID,
			int INPUT_FIELD_TYPE_ID, int CSP_ID, int IS_HIA, String START_DATE,
			String END_DATE, int PREALTA_ID, int CR_ID,
			int PREALTA_REQUEST_STATE_ID, String COMMENTS_TO_CSP,
			String COMMENTS_TO_ADMIN, int ADDITIONAL_ATTACHMENT_ID, String NIV) {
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
		this.NIV = NIV;
	}

	public int getPREALTA_REQUEST_ID() {
		return PREALTA_REQUEST_ID;

	}

	public void setPREALTA_REQUEST_ID(int PREALTA_REQUEST_ID) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;

	}

	public void setINPUT_FIELD_ID(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getIS_HIA() {
		return IS_HIA;

	}

	public void setIS_HIA(int IS_HIA) {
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

	public int getPREALTA_ID() {
		return PREALTA_ID;

	}

	public void setPREALTA_ID(int PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public int getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getPREALTA_REQUEST_STATE_ID() {
		return PREALTA_REQUEST_STATE_ID;

	}

	public void setPREALTA_REQUEST_STATE_ID(int PREALTA_REQUEST_STATE_ID) {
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

	public int getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;

	}

	public void setADDITIONAL_ATTACHMENT_ID(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public String getNIV() {
		return NIV;
	}

	public void setNIV(String nIV) {
		NIV = nIV;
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
		if (this.getPREALTA_REQUEST_STATE_ID() != Object
				.getPREALTA_REQUEST_STATE_ID()) {
			return false;
		}
		if (!this.getCOMMENTS_TO_CSP().equals(Object.getCOMMENTS_TO_CSP())) {
			return false;
		}
		if (!this.getCOMMENTS_TO_ADMIN().equals(Object.getCOMMENTS_TO_ADMIN())) {
			return false;
		}
		if (this.getADDITIONAL_ATTACHMENT_ID() != Object
				.getADDITIONAL_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getNIV().equals(Object.getNIV())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			PREALTA_REQUEST_ID = Utiles.getParameterInt(req,
					"PREALTA_REQUEST_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_ID = Utiles.getParameterInt(req, "INPUT_FIELD_ID"
					+ Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			IS_HIA = Utiles.getParameterInt(req,
					"IS_HIA" + Utiles.esNulo(sufix), 0);
			START_DATE = Utiles.getParameter(req,
					"START_DATE" + Utiles.esNulo(sufix));
			END_DATE = Utiles.getParameter(req,
					"END_DATE" + Utiles.esNulo(sufix));
			PREALTA_ID = Utiles.getParameterInt(req,
					"PREALTA_ID" + Utiles.esNulo(sufix), 0);
			CR_ID = Utiles.getParameterInt(req, "CR_ID" + Utiles.esNulo(sufix),
					0);
			PREALTA_REQUEST_STATE_ID = Utiles.getParameterInt(req,
					"PREALTA_REQUEST_STATE_ID" + Utiles.esNulo(sufix), 0);
			COMMENTS_TO_CSP = Utiles.getParameter(req, "COMMENTS_TO_CSP"
					+ Utiles.esNulo(sufix));
			COMMENTS_TO_ADMIN = Utiles.getParameter(req, "COMMENTS_TO_ADMIN"
					+ Utiles.esNulo(sufix));
			ADDITIONAL_ATTACHMENT_ID = Utiles.getParameterInt(req,
					"ADDITIONAL_ATTACHMENT_ID" + Utiles.esNulo(sufix), 0);
			NIV = Utiles.getParameter(req,
					"NIV" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
