// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class PrealtaDoctextDescBean {

	private int PREALTA_TEXT_ID;
	private int CR_ID;
	private String DOC_TEXT;

	public PrealtaDoctextDescBean() {
	}

	public PrealtaDoctextDescBean(int PREALTA_TEXT_ID, int CR_ID,
			String DOC_TEXT) {
		this.PREALTA_TEXT_ID = PREALTA_TEXT_ID;
		this.CR_ID = CR_ID;
		this.DOC_TEXT = DOC_TEXT;
	}

	public int getPREALTA_TEXT_ID() {
		return PREALTA_TEXT_ID;

	}

	public void setPREALTA_TEXT_ID(int PREALTA_TEXT_ID) {
		this.PREALTA_TEXT_ID = PREALTA_TEXT_ID;
	}

	public int getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public String getDOC_TEXT() {
		return Utiles.esNulo(DOC_TEXT);

	}

	public void setDOC_TEXT(String DOC_TEXT) {
		this.DOC_TEXT = DOC_TEXT;
	}

	public boolean compare(PrealtaDoctextDescBean Object) throws Exception {
		if (this.getPREALTA_TEXT_ID() != Object.getPREALTA_TEXT_ID()) {
			return false;
		}
		if (this.getCR_ID() != Object.getCR_ID()) {
			return false;
		}
		if (!this.getDOC_TEXT().equals(Object.getDOC_TEXT())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			PREALTA_TEXT_ID = Utiles.getParameterInt(req, "PREALTA_TEXT_ID"
					+ Utiles.esNulo(sufix), 0);
			CR_ID = Utiles.getParameterInt(req, "CR_ID" + Utiles.esNulo(sufix),
					0);
			DOC_TEXT = Utiles.getParameter(req,
					"DOC_TEXT" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
