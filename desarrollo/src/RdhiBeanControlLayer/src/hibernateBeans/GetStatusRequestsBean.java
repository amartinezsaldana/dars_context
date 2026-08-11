// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class GetStatusRequestsBean {

	private int GET_STATUS_REQUEST_ID;
	private String RD_HEADER_ID;
	private int DATA_HEADER_ID;
	private int SENT_REQUEST_ID;
	private int REQUEST_STATUS_ID;

	public GetStatusRequestsBean() {
	}

	public GetStatusRequestsBean(int GET_STATUS_REQUEST_ID,
			String RD_HEADER_ID, int DATA_HEADER_ID, int SENT_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public GetStatusRequestsBean(int GET_STATUS_REQUEST_ID,
			String RD_HEADER_ID, int DATA_HEADER_ID, int SENT_REQUEST_ID,
			int REQUEST_STATUS_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public int getGET_STATUS_REQUEST_ID() {
		return GET_STATUS_REQUEST_ID;

	}

	public void setGET_STATUS_REQUEST_ID(int GET_STATUS_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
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

	public int getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;

	}

	public void setREQUEST_STATUS_ID(int REQUEST_STATUS_ID) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public boolean compare(GetStatusRequestsBean Object) throws Exception {
		if (this.getGET_STATUS_REQUEST_ID() != Object
				.getGET_STATUS_REQUEST_ID()) {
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
		if (this.getREQUEST_STATUS_ID() != Object.getREQUEST_STATUS_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			GET_STATUS_REQUEST_ID = Utiles.getParameterInt(req,
					"GET_STATUS_REQUEST_ID" + Utiles.esNulo(sufix), 0);
			RD_HEADER_ID = Utiles.getParameter(req,
					"RD_HEADER_ID" + Utiles.esNulo(sufix));
			DATA_HEADER_ID = Utiles.getParameterInt(req, "DATA_HEADER_ID"
					+ Utiles.esNulo(sufix), 0);
			SENT_REQUEST_ID = Utiles.getParameterInt(req, "SENT_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			REQUEST_STATUS_ID = Utiles.getParameterInt(req, "REQUEST_STATUS_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
