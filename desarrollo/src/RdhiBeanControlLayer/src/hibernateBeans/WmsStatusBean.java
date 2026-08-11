// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class WmsStatusBean {

	private int WMS_STATUS_ID;
	private String WMS_STATUS_VALUE;
	private String WMS_STATUS_SHOW;
	private String WMS_STATUS_DESC;

	public WmsStatusBean() {
	}

	public WmsStatusBean(int WMS_STATUS_ID, String WMS_STATUS_VALUE,
			String WMS_STATUS_SHOW) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
	}

	public WmsStatusBean(int WMS_STATUS_ID, String WMS_STATUS_VALUE,
			String WMS_STATUS_SHOW, String WMS_STATUS_DESC) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
		this.WMS_STATUS_DESC = WMS_STATUS_DESC;
	}

	public int getWMS_STATUS_ID() {
		return WMS_STATUS_ID;

	}

	public void setWMS_STATUS_ID(int WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getWMS_STATUS_VALUE() {
		return Utiles.esNulo(WMS_STATUS_VALUE);

	}

	public void setWMS_STATUS_VALUE(String WMS_STATUS_VALUE) {
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
	}

	public String getWMS_STATUS_SHOW() {
		return Utiles.esNulo(WMS_STATUS_SHOW);

	}

	public void setWMS_STATUS_SHOW(String WMS_STATUS_SHOW) {
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
	}

	public String getWMS_STATUS_DESC() {
		return Utiles.esNulo(WMS_STATUS_DESC);

	}

	public void setWMS_STATUS_DESC(String WMS_STATUS_DESC) {
		this.WMS_STATUS_DESC = WMS_STATUS_DESC;
	}

	public boolean compare(WmsStatusBean Object) throws Exception {
		if (this.getWMS_STATUS_ID() != Object.getWMS_STATUS_ID()) {
			return false;
		}
		if (!this.getWMS_STATUS_VALUE().equals(Object.getWMS_STATUS_VALUE())) {
			return false;
		}
		if (!this.getWMS_STATUS_SHOW().equals(Object.getWMS_STATUS_SHOW())) {
			return false;
		}
		if (!this.getWMS_STATUS_DESC().equals(Object.getWMS_STATUS_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			WMS_STATUS_ID = Utiles.getParameterInt(req, "WMS_STATUS_ID"
					+ Utiles.esNulo(sufix), 0);
			WMS_STATUS_VALUE = Utiles.getParameter(req, "WMS_STATUS_VALUE"
					+ Utiles.esNulo(sufix));
			WMS_STATUS_SHOW = Utiles.getParameter(req, "WMS_STATUS_SHOW"
					+ Utiles.esNulo(sufix));
			WMS_STATUS_DESC = Utiles.getParameter(req, "WMS_STATUS_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
