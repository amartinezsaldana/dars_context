// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class HiStatesBckBean {

	private long HI_STATES_BCK_TMP_ID;
	private long PK_ID;
	private long HI_STATE_ID;
	private long MODULE_ID;

	public HiStatesBckBean() {
	}

	public HiStatesBckBean(long HI_STATES_BCK_TMP_ID, long PK_ID, long HI_STATE_ID, long MODULE_ID) {
		this.HI_STATES_BCK_TMP_ID = HI_STATES_BCK_TMP_ID;
		this.PK_ID = PK_ID;
		this.HI_STATE_ID = HI_STATE_ID;
		this.MODULE_ID = MODULE_ID;
	}

	public long getHI_STATES_BCK_TMP_ID() {
		return HI_STATES_BCK_TMP_ID;

	}

	public void setHI_STATES_BCK_TMP_ID(long HI_STATES_BCK_TMP_ID) {
		this.HI_STATES_BCK_TMP_ID = HI_STATES_BCK_TMP_ID;
	}

	public long getPK_ID() {
		return PK_ID;

	}

	public void setPK_ID(long PK_ID) {
		this.PK_ID = PK_ID;
	}

	public long getHI_STATE_ID() {
		return HI_STATE_ID;

	}

	public void setHI_STATE_ID(long HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public long getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public boolean compare(HiStatesBckBean Object) throws Exception {
		if (this.getHI_STATES_BCK_TMP_ID() != Object.getHI_STATES_BCK_TMP_ID()) {
			return false;
		}
		if (this.getPK_ID() != Object.getPK_ID()) {
			return false;
		}
		if (this.getHI_STATE_ID() != Object.getHI_STATE_ID()) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		return true;
	}

}
