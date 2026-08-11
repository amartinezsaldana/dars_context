// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class RequestStatusBean {

	private int REQUEST_STATUS_ID;
	private String REQUEST_STATUS_NAME;
	private String REQUEST_STATUS_SHOW;

	public RequestStatusBean() {
	}

	public RequestStatusBean(int REQUEST_STATUS_ID, String REQUEST_STATUS_NAME) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
	}

	public RequestStatusBean(int REQUEST_STATUS_ID, String REQUEST_STATUS_NAME,
			String REQUEST_STATUS_SHOW) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
		this.REQUEST_STATUS_SHOW = REQUEST_STATUS_SHOW;
	}

	public int getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;

	}

	public void setREQUEST_STATUS_ID(int REQUEST_STATUS_ID) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public String getREQUEST_STATUS_NAME() {
		return Utiles.esNulo(REQUEST_STATUS_NAME);

	}

	public void setREQUEST_STATUS_NAME(String REQUEST_STATUS_NAME) {
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
	}

	public String getREQUEST_STATUS_SHOW() {
		return Utiles.esNulo(REQUEST_STATUS_SHOW);

	}

	public void setREQUEST_STATUS_SHOW(String REQUEST_STATUS_SHOW) {
		this.REQUEST_STATUS_SHOW = REQUEST_STATUS_SHOW;
	}

	public boolean compare(RequestStatusBean Object) throws Exception {
		if (this.getREQUEST_STATUS_ID() != Object.getREQUEST_STATUS_ID()) {
			return false;
		}
		if (!this.getREQUEST_STATUS_NAME().equals(
				Object.getREQUEST_STATUS_NAME())) {
			return false;
		}
		if (!this.getREQUEST_STATUS_SHOW().equals(
				Object.getREQUEST_STATUS_SHOW())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			REQUEST_STATUS_ID = Utiles.getParameterInt(req, "REQUEST_STATUS_ID"
					+ Utiles.esNulo(sufix), 0);
			REQUEST_STATUS_NAME = Utiles.getParameter(req,
					"REQUEST_STATUS_NAME" + Utiles.esNulo(sufix));
			REQUEST_STATUS_SHOW = Utiles.getParameter(req,
					"REQUEST_STATUS_SHOW" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
