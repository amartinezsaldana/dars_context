// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class CspImplementsCrBean {

	private long CSP_IMPLEMENTS_CR_ID;
	private long CSP_ID;
	private long CR_ID;
	private long CR_IMPLEMENTED;

	public CspImplementsCrBean() {
	}

	public CspImplementsCrBean(long CSP_IMPLEMENTS_CR_ID, long CSP_ID, long CR_ID, long CR_IMPLEMENTED) {
		this.CSP_IMPLEMENTS_CR_ID = CSP_IMPLEMENTS_CR_ID;
		this.CSP_ID = CSP_ID;
		this.CR_ID = CR_ID;
		this.CR_IMPLEMENTED = CR_IMPLEMENTED;
	}

	public long getCSP_IMPLEMENTS_CR_ID() {
		return CSP_IMPLEMENTS_CR_ID;

	}

	public void setCSP_IMPLEMENTS_CR_ID(long CSP_IMPLEMENTS_CR_ID) {
		this.CSP_IMPLEMENTS_CR_ID = CSP_IMPLEMENTS_CR_ID;
	}

	public long getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getCR_IMPLEMENTED() {
		return CR_IMPLEMENTED;

	}

	public void setCR_IMPLEMENTED(long CR_IMPLEMENTED) {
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

}
