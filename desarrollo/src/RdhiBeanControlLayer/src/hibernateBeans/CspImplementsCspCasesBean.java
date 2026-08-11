// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CspImplementsCspCasesBean {

	private int CSP_IMP_CSP_CASES_PK_ID;
	private int CSP_ROOT_ID;
	private int CSP_RELATED_ID;
	private int CATALOG_REQ_ID;
	private int MODULE_ID;

	public CspImplementsCspCasesBean() {
	}

	public CspImplementsCspCasesBean(int CSP_IMP_CSP_CASES_PK_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
	}

	public CspImplementsCspCasesBean(int CSP_IMP_CSP_CASES_PK_ID,
			int CSP_ROOT_ID, int CSP_RELATED_ID, int CATALOG_REQ_ID,
			int MODULE_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
		this.CSP_ROOT_ID = CSP_ROOT_ID;
		this.CSP_RELATED_ID = CSP_RELATED_ID;
		this.CATALOG_REQ_ID = CATALOG_REQ_ID;
		this.MODULE_ID = MODULE_ID;
	}

	public int getCSP_IMP_CSP_CASES_PK_ID() {
		return CSP_IMP_CSP_CASES_PK_ID;

	}

	public void setCSP_IMP_CSP_CASES_PK_ID(int CSP_IMP_CSP_CASES_PK_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
	}

	public int getCSP_ROOT_ID() {
		return CSP_ROOT_ID;

	}

	public void setCSP_ROOT_ID(int CSP_ROOT_ID) {
		this.CSP_ROOT_ID = CSP_ROOT_ID;
	}

	public int getCSP_RELATED_ID() {
		return CSP_RELATED_ID;

	}

	public void setCSP_RELATED_ID(int CSP_RELATED_ID) {
		this.CSP_RELATED_ID = CSP_RELATED_ID;
	}

	public int getCATALOG_REQ_ID() {
		return CATALOG_REQ_ID;

	}

	public void setCATALOG_REQ_ID(int CATALOG_REQ_ID) {
		this.CATALOG_REQ_ID = CATALOG_REQ_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public boolean compare(CspImplementsCspCasesBean Object) throws Exception {
		if (this.getCSP_IMP_CSP_CASES_PK_ID() != Object
				.getCSP_IMP_CSP_CASES_PK_ID()) {
			return false;
		}
		if (this.getCSP_ROOT_ID() != Object.getCSP_ROOT_ID()) {
			return false;
		}
		if (this.getCSP_RELATED_ID() != Object.getCSP_RELATED_ID()) {
			return false;
		}
		if (this.getCATALOG_REQ_ID() != Object.getCATALOG_REQ_ID()) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			CSP_IMP_CSP_CASES_PK_ID = Utiles.getParameterInt(req,
					"CSP_IMP_CSP_CASES_PK_ID" + Utiles.esNulo(sufix), 0);
			CSP_ROOT_ID = Utiles.getParameterInt(req,
					"CSP_ROOT_ID" + Utiles.esNulo(sufix), 0);
			CSP_RELATED_ID = Utiles.getParameterInt(req, "CSP_RELATED_ID"
					+ Utiles.esNulo(sufix), 0);
			CATALOG_REQ_ID = Utiles.getParameterInt(req, "CATALOG_REQ_ID"
					+ Utiles.esNulo(sufix), 0);
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
