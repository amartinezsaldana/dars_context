// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class HiRejectionsBean {

	private long REJECTION_ID;
	private String REJECTION_CAUSE;
	private long HI_REQUEST_ID;
	private String HI_USER_NAME;
	private String CREATION_DATE;
	private long MODULE_ID;

	public HiRejectionsBean() {
	}

	public HiRejectionsBean(long REJECTION_ID, String REJECTION_CAUSE, long HI_REQUEST_ID) {
		this.REJECTION_ID = REJECTION_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public HiRejectionsBean(long REJECTION_ID, String REJECTION_CAUSE, long HI_REQUEST_ID, String HI_USER_NAME,
			String CREATION_DATE, long MODULE_ID) {
		this.REJECTION_ID = REJECTION_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.HI_USER_NAME = HI_USER_NAME;
		this.CREATION_DATE = CREATION_DATE;
		this.MODULE_ID = MODULE_ID;
	}

	public long getREJECTION_ID() {
		return REJECTION_ID;

	}

	public void setREJECTION_ID(long REJECTION_ID) {
		this.REJECTION_ID = REJECTION_ID;
	}

	public String getREJECTION_CAUSE() {
		return Utiles.esNulo(REJECTION_CAUSE);

	}

	public void setREJECTION_CAUSE(String REJECTION_CAUSE) {
		this.REJECTION_CAUSE = REJECTION_CAUSE;
	}

	public long getHI_REQUEST_ID() {
		return HI_REQUEST_ID;

	}

	public void setHI_REQUEST_ID(long HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public String getHI_USER_NAME() {
		return Utiles.esNulo(HI_USER_NAME);

	}

	public void setHI_USER_NAME(String HI_USER_NAME) {
		this.HI_USER_NAME = HI_USER_NAME;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);

	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public long getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public boolean compare(HiRejectionsBean Object) throws Exception {
		if (this.getREJECTION_ID() != Object.getREJECTION_ID()) {
			return false;
		}
		if (!this.getREJECTION_CAUSE().equals(Object.getREJECTION_CAUSE())) {
			return false;
		}
		if (this.getHI_REQUEST_ID() != Object.getHI_REQUEST_ID()) {
			return false;
		}
		if (!this.getHI_USER_NAME().equals(Object.getHI_USER_NAME())) {
			return false;
		}
		if (!this.getCREATION_DATE().equals(Object.getCREATION_DATE())) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		return true;
	}

}
