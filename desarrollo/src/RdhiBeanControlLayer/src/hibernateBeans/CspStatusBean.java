// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CspStatusBean {

	private int CSP_STATUS_ID;
	private String CSP_STATUS_VALUE;
	private String CSP_STATUS_SHOW;
	private String CSP_STATUS_DESC;

	public CspStatusBean() {
	}

	public CspStatusBean(int CSP_STATUS_ID, String CSP_STATUS_VALUE,
			String CSP_STATUS_SHOW) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
	}

	public CspStatusBean(int CSP_STATUS_ID, String CSP_STATUS_VALUE,
			String CSP_STATUS_SHOW, String CSP_STATUS_DESC) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
		this.CSP_STATUS_DESC = CSP_STATUS_DESC;
	}

	public int getCSP_STATUS_ID() {
		return CSP_STATUS_ID;

	}

	public void setCSP_STATUS_ID(int CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public String getCSP_STATUS_VALUE() {
		return Utiles.esNulo(CSP_STATUS_VALUE);

	}

	public void setCSP_STATUS_VALUE(String CSP_STATUS_VALUE) {
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
	}

	public String getCSP_STATUS_SHOW() {
		return Utiles.esNulo(CSP_STATUS_SHOW);

	}

	public void setCSP_STATUS_SHOW(String CSP_STATUS_SHOW) {
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
	}

	public String getCSP_STATUS_DESC() {
		return Utiles.esNulo(CSP_STATUS_DESC);

	}

	public void setCSP_STATUS_DESC(String CSP_STATUS_DESC) {
		this.CSP_STATUS_DESC = CSP_STATUS_DESC;
	}

	public boolean compare(CspStatusBean Object) throws Exception {
		if (this.getCSP_STATUS_ID() != Object.getCSP_STATUS_ID()) {
			return false;
		}
		if (!this.getCSP_STATUS_VALUE().equals(Object.getCSP_STATUS_VALUE())) {
			return false;
		}
		if (!this.getCSP_STATUS_SHOW().equals(Object.getCSP_STATUS_SHOW())) {
			return false;
		}
		if (!this.getCSP_STATUS_DESC().equals(Object.getCSP_STATUS_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			CSP_STATUS_ID = Utiles.getParameterInt(req, "CSP_STATUS_ID"
					+ Utiles.esNulo(sufix), 0);
			CSP_STATUS_VALUE = Utiles.getParameter(req, "CSP_STATUS_VALUE"
					+ Utiles.esNulo(sufix));
			CSP_STATUS_SHOW = Utiles.getParameter(req, "CSP_STATUS_SHOW"
					+ Utiles.esNulo(sufix));
			CSP_STATUS_DESC = Utiles.getParameter(req, "CSP_STATUS_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
