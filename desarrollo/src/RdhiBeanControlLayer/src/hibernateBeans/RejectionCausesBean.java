// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class RejectionCausesBean {

	private int REJECTION_CAUSE_ID;
	private String REJECTION_CAUSE_NAME;
	private String REJECTION_CAUSE_CODE;

	public RejectionCausesBean() {
	}

	public RejectionCausesBean(int REJECTION_CAUSE_ID,
			String REJECTION_CAUSE_NAME) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
	}

	public RejectionCausesBean(int REJECTION_CAUSE_ID,
			String REJECTION_CAUSE_NAME, String REJECTION_CAUSE_CODE) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
		this.REJECTION_CAUSE_CODE = REJECTION_CAUSE_CODE;
	}

	public int getREJECTION_CAUSE_ID() {
		return REJECTION_CAUSE_ID;

	}

	public void setREJECTION_CAUSE_ID(int REJECTION_CAUSE_ID) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
	}

	public String getREJECTION_CAUSE_NAME() {
		return Utiles.esNulo(REJECTION_CAUSE_NAME);

	}

	public void setREJECTION_CAUSE_NAME(String REJECTION_CAUSE_NAME) {
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
	}

	public String getREJECTION_CAUSE_CODE() {
		return Utiles.esNulo(REJECTION_CAUSE_CODE);

	}

	public void setREJECTION_CAUSE_CODE(String REJECTION_CAUSE_CODE) {
		this.REJECTION_CAUSE_CODE = REJECTION_CAUSE_CODE;
	}

	public boolean compare(RejectionCausesBean Object) throws Exception {
		if (this.getREJECTION_CAUSE_ID() != Object.getREJECTION_CAUSE_ID()) {
			return false;
		}
		if (!this.getREJECTION_CAUSE_NAME().equals(
				Object.getREJECTION_CAUSE_NAME())) {
			return false;
		}
		if (!this.getREJECTION_CAUSE_CODE().equals(
				Object.getREJECTION_CAUSE_CODE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			REJECTION_CAUSE_ID = Utiles.getParameterInt(req,
					"REJECTION_CAUSE_ID" + Utiles.esNulo(sufix), 0);
			REJECTION_CAUSE_NAME = Utiles.getParameter(req,
					"REJECTION_CAUSE_NAME" + Utiles.esNulo(sufix));
			REJECTION_CAUSE_CODE = Utiles.getParameter(req,
					"REJECTION_CAUSE_CODE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
