// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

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
	private int CSP_HIDDEN_HI1;
	private int CSP_STANDARD;
	private String CSP_ADDRESS;
	private int CSP_STANDARD_HI1;
	private String CSP_HOST_ALIAS_HI1;

	public CspsBean() {
	}

	public CspsBean(int CSP_ID, String CSP_DESC, int CSP_HIDDEN) {
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public CspsBean(int CSP_ID, String CSP_DESC, String CSP_SHOW,
			String CSP_ALIAS, String CSP_HOST_ALIAS, int CSP_HIDDEN,
			int CSP_HIDDEN_HI1, int CSP_STANDARD, String CSP_ADDRESS,
			int CSP_STANDARD_HI1, String CSP_HOST_ALIAS_HI1) {
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_SHOW = CSP_SHOW;
		this.CSP_ALIAS = CSP_ALIAS;
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
		this.CSP_HIDDEN = CSP_HIDDEN;
		this.CSP_HIDDEN_HI1 = CSP_HIDDEN_HI1;
		this.CSP_STANDARD = CSP_STANDARD;
		this.CSP_ADDRESS = CSP_ADDRESS;
		this.CSP_STANDARD_HI1 = CSP_STANDARD_HI1;
		this.CSP_HOST_ALIAS_HI1 = CSP_HOST_ALIAS_HI1;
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

	public int getCSP_HIDDEN_HI1() {
		return CSP_HIDDEN_HI1;

	}

	public void setCSP_HIDDEN_HI1(int CSP_HIDDEN_HI1) {
		this.CSP_HIDDEN_HI1 = CSP_HIDDEN_HI1;
	}

	public int getCSP_STANDARD() {
		return CSP_STANDARD;

	}

	public void setCSP_STANDARD(int CSP_STANDARD) {
		this.CSP_STANDARD = CSP_STANDARD;
	}

	public String getCSP_ADDRESS() {
		return Utiles.esNulo(CSP_ADDRESS);

	}

	public void setCSP_ADDRESS(String CSP_ADDRESS) {
		this.CSP_ADDRESS = CSP_ADDRESS;
	}

	public int getCSP_STANDARD_HI1() {
		return CSP_STANDARD_HI1;

	}

	public void setCSP_STANDARD_HI1(int CSP_STANDARD_HI1) {
		this.CSP_STANDARD_HI1 = CSP_STANDARD_HI1;
	}

	public String getCSP_HOST_ALIAS_HI1() {
		return Utiles.esNulo(CSP_HOST_ALIAS_HI1);

	}

	public void setCSP_HOST_ALIAS_HI1(String CSP_HOST_ALIAS_HI1) {
		this.CSP_HOST_ALIAS_HI1 = CSP_HOST_ALIAS_HI1;
	}

	public boolean compare(CspsBean Object) throws Exception {
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (!this.getCSP_DESC().equals(Object.getCSP_DESC())) {
			return false;
		}
		if (!this.getCSP_SHOW().equals(Object.getCSP_SHOW())) {
			return false;
		}
		if (!this.getCSP_ALIAS().equals(Object.getCSP_ALIAS())) {
			return false;
		}
		if (!this.getCSP_HOST_ALIAS().equals(Object.getCSP_HOST_ALIAS())) {
			return false;
		}
		if (this.getCSP_HIDDEN() != Object.getCSP_HIDDEN()) {
			return false;
		}
		if (this.getCSP_HIDDEN_HI1() != Object.getCSP_HIDDEN_HI1()) {
			return false;
		}
		if (this.getCSP_STANDARD() != Object.getCSP_STANDARD()) {
			return false;
		}
		if (!this.getCSP_ADDRESS().equals(Object.getCSP_ADDRESS())) {
			return false;
		}
		if (this.getCSP_STANDARD_HI1() != Object.getCSP_STANDARD_HI1()) {
			return false;
		}
		if (!this.getCSP_HOST_ALIAS_HI1()
				.equals(Object.getCSP_HOST_ALIAS_HI1())) {
			return false;
		}
		return true;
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
			CSP_HIDDEN_HI1 = Utiles.getParameterInt(req, "CSP_HIDDEN_HI1"
					+ Utiles.esNulo(sufix), 0);
			CSP_STANDARD = Utiles.getParameterInt(req,
					"CSP_STANDARD" + Utiles.esNulo(sufix), 0);
			CSP_ADDRESS = Utiles.getParameter(req,
					"CSP_ADDRESS" + Utiles.esNulo(sufix));
			CSP_STANDARD_HI1 = Utiles.getParameterInt(req, "CSP_STANDARD_HI1"
					+ Utiles.esNulo(sufix), 0);
			CSP_HOST_ALIAS_HI1 = Utiles.getParameter(req, "CSP_HOST_ALIAS_HI1"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
