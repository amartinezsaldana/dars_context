// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CspImplementsCrBean {

	private int CSP_IMPLEMENTS_CR_ID;
	private int CSP_ID;
	private int CR_ID;
	private int CR_IMPLEMENTED;

	public CspImplementsCrBean() {
	}

	public CspImplementsCrBean(int CSP_IMPLEMENTS_CR_ID, int CSP_ID, int CR_ID,
			int CR_IMPLEMENTED) {
		this.CSP_IMPLEMENTS_CR_ID = CSP_IMPLEMENTS_CR_ID;
		this.CSP_ID = CSP_ID;
		this.CR_ID = CR_ID;
		this.CR_IMPLEMENTED = CR_IMPLEMENTED;
	}

	public int getCSP_IMPLEMENTS_CR_ID() {
		return CSP_IMPLEMENTS_CR_ID;

	}

	public void setCSP_IMPLEMENTS_CR_ID(int CSP_IMPLEMENTS_CR_ID) {
		this.CSP_IMPLEMENTS_CR_ID = CSP_IMPLEMENTS_CR_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getCR_IMPLEMENTED() {
		return CR_IMPLEMENTED;

	}

	public void setCR_IMPLEMENTED(int CR_IMPLEMENTED) {
		this.CR_IMPLEMENTED = CR_IMPLEMENTED;
	}

	public boolean compare(CspImplementsCrBean Object) throws Exception {
		if (this.getCSP_IMPLEMENTS_CR_ID() != Object.getCSP_IMPLEMENTS_CR_ID()) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (this.getCR_ID() != Object.getCR_ID()) {
			return false;
		}
		if (this.getCR_IMPLEMENTED() != Object.getCR_IMPLEMENTED()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			CSP_IMPLEMENTS_CR_ID = Utiles.getParameterInt(req,
					"CSP_IMPLEMENTS_CR_ID" + Utiles.esNulo(sufix), 0);
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			CR_ID = Utiles.getParameterInt(req, "CR_ID" + Utiles.esNulo(sufix),
					0);
			CR_IMPLEMENTED = Utiles.getParameterInt(req, "CR_IMPLEMENTED"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
