// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class PrealtaRequestStatesBean {

	private int PREALTA_REQUEST_STATE_ID;
	private String PREALTA_REQUEST_STATE_NAME;

	public PrealtaRequestStatesBean() {
	}

	public PrealtaRequestStatesBean(int PREALTA_REQUEST_STATE_ID) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
	}

	public PrealtaRequestStatesBean(int PREALTA_REQUEST_STATE_ID,
			String PREALTA_REQUEST_STATE_NAME) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
		this.PREALTA_REQUEST_STATE_NAME = PREALTA_REQUEST_STATE_NAME;
	}

	public int getPREALTA_REQUEST_STATE_ID() {
		return PREALTA_REQUEST_STATE_ID;

	}

	public void setPREALTA_REQUEST_STATE_ID(int PREALTA_REQUEST_STATE_ID) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
	}

	public String getPREALTA_REQUEST_STATE_NAME() {
		return Utiles.esNulo(PREALTA_REQUEST_STATE_NAME);

	}

	public void setPREALTA_REQUEST_STATE_NAME(String PREALTA_REQUEST_STATE_NAME) {
		this.PREALTA_REQUEST_STATE_NAME = PREALTA_REQUEST_STATE_NAME;
	}

	public boolean compare(PrealtaRequestStatesBean Object) throws Exception {
		if (this.getPREALTA_REQUEST_STATE_ID() != Object
				.getPREALTA_REQUEST_STATE_ID()) {
			return false;
		}
		if (!this.getPREALTA_REQUEST_STATE_NAME().equals(
				Object.getPREALTA_REQUEST_STATE_NAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			PREALTA_REQUEST_STATE_ID = Utiles.getParameterInt(req,
					"PREALTA_REQUEST_STATE_ID" + Utiles.esNulo(sufix), 0);
			PREALTA_REQUEST_STATE_NAME = Utiles.getParameter(req,
					"PREALTA_REQUEST_STATE_NAME" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
