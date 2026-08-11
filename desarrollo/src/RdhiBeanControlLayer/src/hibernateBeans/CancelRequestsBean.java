// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CancelRequestsBean {

	private int CANCEL_REQUEST_ID;
	private String RD_HEADER_ID;
	private int DATA_HEADER_ID;
	private int SENT_REQUEST_ID;

	public CancelRequestsBean() {
	}

	public CancelRequestsBean(int CANCEL_REQUEST_ID, int DATA_HEADER_ID,
			int SENT_REQUEST_ID) {
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public CancelRequestsBean(int CANCEL_REQUEST_ID, String RD_HEADER_ID,
			int DATA_HEADER_ID, int SENT_REQUEST_ID) {
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public int getCANCEL_REQUEST_ID() {
		return CANCEL_REQUEST_ID;

	}

	public void setCANCEL_REQUEST_ID(int CANCEL_REQUEST_ID) {
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
	}

	public String getRD_HEADER_ID() {
		return Utiles.esNulo(RD_HEADER_ID);

	}

	public void setRD_HEADER_ID(String RD_HEADER_ID) {
		this.RD_HEADER_ID = RD_HEADER_ID;
	}

	public int getDATA_HEADER_ID() {
		return DATA_HEADER_ID;

	}

	public void setDATA_HEADER_ID(int DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public int getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;

	}

	public void setSENT_REQUEST_ID(int SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public boolean compare(CancelRequestsBean Object) throws Exception {
		if (this.getCANCEL_REQUEST_ID() != Object.getCANCEL_REQUEST_ID()) {
			return false;
		}
		if (!this.getRD_HEADER_ID().equals(Object.getRD_HEADER_ID())) {
			return false;
		}
		if (this.getDATA_HEADER_ID() != Object.getDATA_HEADER_ID()) {
			return false;
		}
		if (this.getSENT_REQUEST_ID() != Object.getSENT_REQUEST_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			CANCEL_REQUEST_ID = Utiles.getParameterInt(req, "CANCEL_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			RD_HEADER_ID = Utiles.getParameter(req,
					"RD_HEADER_ID" + Utiles.esNulo(sufix));
			DATA_HEADER_ID = Utiles.getParameterInt(req, "DATA_HEADER_ID"
					+ Utiles.esNulo(sufix), 0);
			SENT_REQUEST_ID = Utiles.getParameterInt(req, "SENT_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
