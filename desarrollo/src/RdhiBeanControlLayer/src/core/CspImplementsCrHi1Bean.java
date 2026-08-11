// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class CspImplementsCrHi1Bean {

	private long CSP_IMPLEMENTS_CR_HI1_PK_ID;
	private long CSP_ID;
	private long HI1_CR_ID;
	private long HI1_CR_IMPL;

	public CspImplementsCrHi1Bean() {
	}

	public CspImplementsCrHi1Bean(long CSP_IMPLEMENTS_CR_HI1_PK_ID, long CSP_ID, long HI1_CR_ID) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
		this.CSP_ID = CSP_ID;
		this.HI1_CR_ID = HI1_CR_ID;
	}

	public CspImplementsCrHi1Bean(long CSP_IMPLEMENTS_CR_HI1_PK_ID, long CSP_ID, long HI1_CR_ID, long HI1_CR_IMPL) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
		this.CSP_ID = CSP_ID;
		this.HI1_CR_ID = HI1_CR_ID;
		this.HI1_CR_IMPL = HI1_CR_IMPL;
	}

	public long getCSP_IMPLEMENTS_CR_HI1_PK_ID() {
		return CSP_IMPLEMENTS_CR_HI1_PK_ID;

	}

	public void setCSP_IMPLEMENTS_CR_HI1_PK_ID(long CSP_IMPLEMENTS_CR_HI1_PK_ID) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
	}

	public long getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getHI1_CR_ID() {
		return HI1_CR_ID;

	}

	public void setHI1_CR_ID(long HI1_CR_ID) {
		this.HI1_CR_ID = HI1_CR_ID;
	}

	public long getHI1_CR_IMPL() {
		return HI1_CR_IMPL;

	}

	public void setHI1_CR_IMPL(long HI1_CR_IMPL) {
		this.HI1_CR_IMPL = HI1_CR_IMPL;
	}

	public boolean compare(CspImplementsCrHi1Bean Object) throws Exception {
		if (this.getCSP_IMPLEMENTS_CR_HI1_PK_ID() != Object.getCSP_IMPLEMENTS_CR_HI1_PK_ID()) {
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

}
