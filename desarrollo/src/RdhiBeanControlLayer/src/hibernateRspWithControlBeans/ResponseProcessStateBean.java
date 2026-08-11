// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ResponseProcessStateBean {

	private int RESPONSE_PROCESS_STATE_ID;
	private String RESPONSE_PROCESS_STATE_SHOW;
	private String RESPONSE_PROCESS_STATE_DESC;

	public ResponseProcessStateBean() {
	}

	public ResponseProcessStateBean(int RESPONSE_PROCESS_STATE_ID,
			String RESPONSE_PROCESS_STATE_SHOW) {
		this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
		this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
	}

	public ResponseProcessStateBean(int RESPONSE_PROCESS_STATE_ID,
			String RESPONSE_PROCESS_STATE_SHOW,
			String RESPONSE_PROCESS_STATE_DESC) {
		this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
		this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
		this.RESPONSE_PROCESS_STATE_DESC = RESPONSE_PROCESS_STATE_DESC;
	}

	public int getRESPONSE_PROCESS_STATE_ID() {
		return RESPONSE_PROCESS_STATE_ID;

	}

	public void setRESPONSE_PROCESS_STATE_ID(int RESPONSE_PROCESS_STATE_ID) {
		this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
	}

	public String getRESPONSE_PROCESS_STATE_SHOW() {
		return Utiles.esNulo(RESPONSE_PROCESS_STATE_SHOW);

	}

	public void setRESPONSE_PROCESS_STATE_SHOW(
			String RESPONSE_PROCESS_STATE_SHOW) {
		this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
	}

	public String getRESPONSE_PROCESS_STATE_DESC() {
		return Utiles.esNulo(RESPONSE_PROCESS_STATE_DESC);

	}

	public void setRESPONSE_PROCESS_STATE_DESC(
			String RESPONSE_PROCESS_STATE_DESC) {
		this.RESPONSE_PROCESS_STATE_DESC = RESPONSE_PROCESS_STATE_DESC;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			RESPONSE_PROCESS_STATE_ID = Utiles.getParameterInt(req,
					"RESPONSE_PROCESS_STATE_ID" + Utiles.esNulo(sufix), 0);
			RESPONSE_PROCESS_STATE_SHOW = Utiles.getParameter(req,
					"RESPONSE_PROCESS_STATE_SHOW" + Utiles.esNulo(sufix));
			RESPONSE_PROCESS_STATE_DESC = Utiles.getParameter(req,
					"RESPONSE_PROCESS_STATE_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
