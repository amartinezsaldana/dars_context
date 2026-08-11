// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class CspImplementsCspCasesBean {

	private long CSP_IMP_CSP_CASES_PK_ID;
	private long CSP_ROOT_ID;
	private long CSP_RELATED_ID;
	private long CATALOG_REQ_ID;
	private long MODULE_ID;

	public CspImplementsCspCasesBean() {
	}

	public CspImplementsCspCasesBean(long CSP_IMP_CSP_CASES_PK_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
	}

	public CspImplementsCspCasesBean(long CSP_IMP_CSP_CASES_PK_ID, long CSP_ROOT_ID, long CSP_RELATED_ID,
			long CATALOG_REQ_ID, long MODULE_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
		this.CSP_ROOT_ID = CSP_ROOT_ID;
		this.CSP_RELATED_ID = CSP_RELATED_ID;
		this.CATALOG_REQ_ID = CATALOG_REQ_ID;
		this.MODULE_ID = MODULE_ID;
	}

	public long getCSP_IMP_CSP_CASES_PK_ID() {
		return CSP_IMP_CSP_CASES_PK_ID;

	}

	public void setCSP_IMP_CSP_CASES_PK_ID(long CSP_IMP_CSP_CASES_PK_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
	}

	public long getCSP_ROOT_ID() {
		return CSP_ROOT_ID;

	}

	public void setCSP_ROOT_ID(long CSP_ROOT_ID) {
		this.CSP_ROOT_ID = CSP_ROOT_ID;
	}

	public long getCSP_RELATED_ID() {
		return CSP_RELATED_ID;

	}

	public void setCSP_RELATED_ID(long CSP_RELATED_ID) {
		this.CSP_RELATED_ID = CSP_RELATED_ID;
	}

	public long getCATALOG_REQ_ID() {
		return CATALOG_REQ_ID;

	}

	public void setCATALOG_REQ_ID(long CATALOG_REQ_ID) {
		this.CATALOG_REQ_ID = CATALOG_REQ_ID;
	}

	public long getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public boolean compare(CspImplementsCspCasesBean Object) throws Exception {
		if (this.getCSP_IMP_CSP_CASES_PK_ID() != Object.getCSP_IMP_CSP_CASES_PK_ID()) {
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

}
