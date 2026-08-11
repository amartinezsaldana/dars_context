// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class RequestResponseDataTypesBean {

	private int REQ_RSP_DATA_TYPE_ID;
	private String REQ_RSP_DATA_TYPE_VALUE;
	private String REQ_RSP_DATA_TYPE_SHOW;
	private String REQ_RSP_DATA_TYPE_DESC;

	public RequestResponseDataTypesBean() {
	}

	public RequestResponseDataTypesBean(int REQ_RSP_DATA_TYPE_ID,
			String REQ_RSP_DATA_TYPE_VALUE) {
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
		this.REQ_RSP_DATA_TYPE_VALUE = REQ_RSP_DATA_TYPE_VALUE;
	}

	public RequestResponseDataTypesBean(int REQ_RSP_DATA_TYPE_ID,
			String REQ_RSP_DATA_TYPE_VALUE, String REQ_RSP_DATA_TYPE_SHOW,
			String REQ_RSP_DATA_TYPE_DESC) {
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
		this.REQ_RSP_DATA_TYPE_VALUE = REQ_RSP_DATA_TYPE_VALUE;
		this.REQ_RSP_DATA_TYPE_SHOW = REQ_RSP_DATA_TYPE_SHOW;
		this.REQ_RSP_DATA_TYPE_DESC = REQ_RSP_DATA_TYPE_DESC;
	}

	public int getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;

	}

	public void setREQ_RSP_DATA_TYPE_ID(int REQ_RSP_DATA_TYPE_ID) {
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
	}

	public String getREQ_RSP_DATA_TYPE_VALUE() {
		return Utiles.esNulo(REQ_RSP_DATA_TYPE_VALUE);

	}

	public void setREQ_RSP_DATA_TYPE_VALUE(String REQ_RSP_DATA_TYPE_VALUE) {
		this.REQ_RSP_DATA_TYPE_VALUE = REQ_RSP_DATA_TYPE_VALUE;
	}

	public String getREQ_RSP_DATA_TYPE_SHOW() {
		return Utiles.esNulo(REQ_RSP_DATA_TYPE_SHOW);

	}

	public void setREQ_RSP_DATA_TYPE_SHOW(String REQ_RSP_DATA_TYPE_SHOW) {
		this.REQ_RSP_DATA_TYPE_SHOW = REQ_RSP_DATA_TYPE_SHOW;
	}

	public String getREQ_RSP_DATA_TYPE_DESC() {
		return Utiles.esNulo(REQ_RSP_DATA_TYPE_DESC);

	}

	public void setREQ_RSP_DATA_TYPE_DESC(String REQ_RSP_DATA_TYPE_DESC) {
		this.REQ_RSP_DATA_TYPE_DESC = REQ_RSP_DATA_TYPE_DESC;
	}

	public boolean compare(RequestResponseDataTypesBean Object)
			throws Exception {
		if (this.getREQ_RSP_DATA_TYPE_ID() != Object.getREQ_RSP_DATA_TYPE_ID()) {
			return false;
		}
		if (!this.getREQ_RSP_DATA_TYPE_VALUE().equals(
				Object.getREQ_RSP_DATA_TYPE_VALUE())) {
			return false;
		}
		if (!this.getREQ_RSP_DATA_TYPE_SHOW().equals(
				Object.getREQ_RSP_DATA_TYPE_SHOW())) {
			return false;
		}
		if (!this.getREQ_RSP_DATA_TYPE_DESC().equals(
				Object.getREQ_RSP_DATA_TYPE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			REQ_RSP_DATA_TYPE_ID = Utiles.getParameterInt(req,
					"REQ_RSP_DATA_TYPE_ID" + Utiles.esNulo(sufix), 0);
			REQ_RSP_DATA_TYPE_VALUE = Utiles.getParameter(req,
					"REQ_RSP_DATA_TYPE_VALUE" + Utiles.esNulo(sufix));
			REQ_RSP_DATA_TYPE_SHOW = Utiles.getParameter(req,
					"REQ_RSP_DATA_TYPE_SHOW" + Utiles.esNulo(sufix));
			REQ_RSP_DATA_TYPE_DESC = Utiles.getParameter(req,
					"REQ_RSP_DATA_TYPE_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
