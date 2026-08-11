// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ServicesBean {

	private int SERVICE_ID;
	private String SERVICE_VALUE;
	private String SERVICE_SHOW;
	private String SERVICE_DESC;

	public ServicesBean() {
	}

	public ServicesBean(int SERVICE_ID, String SERVICE_VALUE) {
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public ServicesBean(int SERVICE_ID, String SERVICE_VALUE,
			String SERVICE_SHOW, String SERVICE_DESC) {
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
		this.SERVICE_SHOW = SERVICE_SHOW;
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;

	}

	public void setSERVICE_ID(int SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_VALUE() {
		return Utiles.esNulo(SERVICE_VALUE);

	}

	public void setSERVICE_VALUE(String SERVICE_VALUE) {
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public String getSERVICE_SHOW() {
		return Utiles.esNulo(SERVICE_SHOW);

	}

	public void setSERVICE_SHOW(String SERVICE_SHOW) {
		this.SERVICE_SHOW = SERVICE_SHOW;
	}

	public String getSERVICE_DESC() {
		return Utiles.esNulo(SERVICE_DESC);

	}

	public void setSERVICE_DESC(String SERVICE_DESC) {
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public boolean compare(ServicesBean Object) throws Exception {
		if (this.getSERVICE_ID() != Object.getSERVICE_ID()) {
			return false;
		}
		if (!this.getSERVICE_VALUE().equals(Object.getSERVICE_VALUE())) {
			return false;
		}
		if (!this.getSERVICE_SHOW().equals(Object.getSERVICE_SHOW())) {
			return false;
		}
		if (!this.getSERVICE_DESC().equals(Object.getSERVICE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			SERVICE_ID = Utiles.getParameterInt(req,
					"SERVICE_ID" + Utiles.esNulo(sufix), 0);
			SERVICE_VALUE = Utiles.getParameter(req,
					"SERVICE_VALUE" + Utiles.esNulo(sufix));
			SERVICE_SHOW = Utiles.getParameter(req,
					"SERVICE_SHOW" + Utiles.esNulo(sufix));
			SERVICE_DESC = Utiles.getParameter(req,
					"SERVICE_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
