// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ResponseApiProcessStateBean {

	private int RSP_API_PROCESS_STATE_ID;
	private String RSP_API_PROCESS_STATE_SHOW;
	private String RSP_API_PROCESS_STATE_DESC;

	public ResponseApiProcessStateBean() {
	}

	public ResponseApiProcessStateBean(int RSP_API_PROCESS_STATE_ID) {
		this.RSP_API_PROCESS_STATE_ID = RSP_API_PROCESS_STATE_ID;
	}

	public ResponseApiProcessStateBean(int RSP_API_PROCESS_STATE_ID,
			String RSP_API_PROCESS_STATE_SHOW, String RSP_API_PROCESS_STATE_DESC) {
		this.RSP_API_PROCESS_STATE_ID = RSP_API_PROCESS_STATE_ID;
		this.RSP_API_PROCESS_STATE_SHOW = RSP_API_PROCESS_STATE_SHOW;
		this.RSP_API_PROCESS_STATE_DESC = RSP_API_PROCESS_STATE_DESC;
	}

	public int getRSP_API_PROCESS_STATE_ID() {
		return RSP_API_PROCESS_STATE_ID;

	}

	public void setRSP_API_PROCESS_STATE_ID(int RSP_API_PROCESS_STATE_ID) {
		this.RSP_API_PROCESS_STATE_ID = RSP_API_PROCESS_STATE_ID;
	}

	public String getRSP_API_PROCESS_STATE_SHOW() {
		return Utiles.esNulo(RSP_API_PROCESS_STATE_SHOW);

	}

	public void setRSP_API_PROCESS_STATE_SHOW(String RSP_API_PROCESS_STATE_SHOW) {
		this.RSP_API_PROCESS_STATE_SHOW = RSP_API_PROCESS_STATE_SHOW;
	}

	public String getRSP_API_PROCESS_STATE_DESC() {
		return Utiles.esNulo(RSP_API_PROCESS_STATE_DESC);

	}

	public void setRSP_API_PROCESS_STATE_DESC(String RSP_API_PROCESS_STATE_DESC) {
		this.RSP_API_PROCESS_STATE_DESC = RSP_API_PROCESS_STATE_DESC;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			RSP_API_PROCESS_STATE_ID = Utiles.getParameterInt(req,
					"RSP_API_PROCESS_STATE_ID" + Utiles.esNulo(sufix), 0);
			RSP_API_PROCESS_STATE_SHOW = Utiles.getParameter(req,
					"RSP_API_PROCESS_STATE_SHOW" + Utiles.esNulo(sufix));
			RSP_API_PROCESS_STATE_DESC = Utiles.getParameter(req,
					"RSP_API_PROCESS_STATE_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
