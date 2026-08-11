// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CspImplementsCrHi1Bean {

	private int CSP_IMPLEMENTS_CR_HI1_PK_ID;
	private int CSP_ID;
	private int HI1_CR_ID;
	private int HI1_CR_IMPL;

	public CspImplementsCrHi1Bean() {
	}

	public CspImplementsCrHi1Bean(int CSP_IMPLEMENTS_CR_HI1_PK_ID, int CSP_ID,
			int HI1_CR_ID) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
		this.CSP_ID = CSP_ID;
		this.HI1_CR_ID = HI1_CR_ID;
	}

	public CspImplementsCrHi1Bean(int CSP_IMPLEMENTS_CR_HI1_PK_ID, int CSP_ID,
			int HI1_CR_ID, int HI1_CR_IMPL) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
		this.CSP_ID = CSP_ID;
		this.HI1_CR_ID = HI1_CR_ID;
		this.HI1_CR_IMPL = HI1_CR_IMPL;
	}

	public int getCSP_IMPLEMENTS_CR_HI1_PK_ID() {
		return CSP_IMPLEMENTS_CR_HI1_PK_ID;

	}

	public void setCSP_IMPLEMENTS_CR_HI1_PK_ID(int CSP_IMPLEMENTS_CR_HI1_PK_ID) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getHI1_CR_ID() {
		return HI1_CR_ID;

	}

	public void setHI1_CR_ID(int HI1_CR_ID) {
		this.HI1_CR_ID = HI1_CR_ID;
	}

	public int getHI1_CR_IMPL() {
		return HI1_CR_IMPL;

	}

	public void setHI1_CR_IMPL(int HI1_CR_IMPL) {
		this.HI1_CR_IMPL = HI1_CR_IMPL;
	}

	public boolean compare(CspImplementsCrHi1Bean Object) throws Exception {
		if (this.getCSP_IMPLEMENTS_CR_HI1_PK_ID() != Object
				.getCSP_IMPLEMENTS_CR_HI1_PK_ID()) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (this.getHI1_CR_ID() != Object.getHI1_CR_ID()) {
			return false;
		}
		if (this.getHI1_CR_IMPL() != Object.getHI1_CR_IMPL()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			CSP_IMPLEMENTS_CR_HI1_PK_ID = Utiles.getParameterInt(req,
					"CSP_IMPLEMENTS_CR_HI1_PK_ID" + Utiles.esNulo(sufix), 0);
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			HI1_CR_ID = Utiles.getParameterInt(req,
					"HI1_CR_ID" + Utiles.esNulo(sufix), 0);
			HI1_CR_IMPL = Utiles.getParameterInt(req,
					"HI1_CR_IMPL" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
