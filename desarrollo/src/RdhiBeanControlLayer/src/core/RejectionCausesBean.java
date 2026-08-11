// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class RejectionCausesBean {

	private long REJECTION_CAUSE_ID;
	private String REJECTION_CAUSE_NAME;
	private String REJECTION_CAUSE_CODE;

	public RejectionCausesBean() {
	}

	public RejectionCausesBean(long REJECTION_CAUSE_ID, String REJECTION_CAUSE_NAME) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
	}

	public RejectionCausesBean(long REJECTION_CAUSE_ID, String REJECTION_CAUSE_NAME, String REJECTION_CAUSE_CODE) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
		this.REJECTION_CAUSE_CODE = REJECTION_CAUSE_CODE;
	}

	public long getREJECTION_CAUSE_ID() {
		return REJECTION_CAUSE_ID;

	}

	public void setREJECTION_CAUSE_ID(long REJECTION_CAUSE_ID) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
	}

	public String getREJECTION_CAUSE_NAME() {
		return Utiles.esNulo(REJECTION_CAUSE_NAME);

	}

	public void setREJECTION_CAUSE_NAME(String REJECTION_CAUSE_NAME) {
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
	}

	public String getREJECTION_CAUSE_CODE() {
		return Utiles.esNulo(REJECTION_CAUSE_CODE);

	}

	public void setREJECTION_CAUSE_CODE(String REJECTION_CAUSE_CODE) {
		this.REJECTION_CAUSE_CODE = REJECTION_CAUSE_CODE;
	}

	public boolean compare(RejectionCausesBean Object) throws Exception {
		if (this.getREJECTION_CAUSE_ID() != Object.getREJECTION_CAUSE_ID()) {
			return false;
		}
		if (!this.getREJECTION_CAUSE_NAME().equals(Object.getREJECTION_CAUSE_NAME())) {
			return false;
		}
		if (!this.getREJECTION_CAUSE_CODE().equals(Object.getREJECTION_CAUSE_CODE())) {
			return false;
		}
		return true;
	}

}
