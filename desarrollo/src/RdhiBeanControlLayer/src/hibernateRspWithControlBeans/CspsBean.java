// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CspsBean {

	private int CSP_ID;
	private String CSP_DESC;
	private String CSP_SHOW;
	private String CSP_ALIAS;
	private String CSP_HOST_ALIAS;
	private int CSP_HIDDEN;

	public CspsBean() {
	}

	public CspsBean(int CSP_ID, String CSP_DESC, int CSP_HIDDEN) {
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public CspsBean(int CSP_ID, String CSP_DESC, String CSP_SHOW,
			String CSP_ALIAS, String CSP_HOST_ALIAS, int CSP_HIDDEN) {
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_SHOW = CSP_SHOW;
		this.CSP_ALIAS = CSP_ALIAS;
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public int getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public String getCSP_DESC() {
		return Utiles.esNulo(CSP_DESC);

	}

	public void setCSP_DESC(String CSP_DESC) {
		this.CSP_DESC = CSP_DESC;
	}

	public String getCSP_SHOW() {
		return Utiles.esNulo(CSP_SHOW);

	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}

	public String getCSP_ALIAS() {
		return Utiles.esNulo(CSP_ALIAS);

	}

	public void setCSP_ALIAS(String CSP_ALIAS) {
		this.CSP_ALIAS = CSP_ALIAS;
	}

	public String getCSP_HOST_ALIAS() {
		return Utiles.esNulo(CSP_HOST_ALIAS);

	}

	public void setCSP_HOST_ALIAS(String CSP_HOST_ALIAS) {
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
	}

	public int getCSP_HIDDEN() {
		return CSP_HIDDEN;

	}

	public void setCSP_HIDDEN(int CSP_HIDDEN) {
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			CSP_DESC = Utiles.getParameter(req,
					"CSP_DESC" + Utiles.esNulo(sufix));
			CSP_SHOW = Utiles.getParameter(req,
					"CSP_SHOW" + Utiles.esNulo(sufix));
			CSP_ALIAS = Utiles.getParameter(req,
					"CSP_ALIAS" + Utiles.esNulo(sufix));
			CSP_HOST_ALIAS = Utiles.getParameter(req,
					"CSP_HOST_ALIAS" + Utiles.esNulo(sufix));
			CSP_HIDDEN = Utiles.getParameterInt(req,
					"CSP_HIDDEN" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
