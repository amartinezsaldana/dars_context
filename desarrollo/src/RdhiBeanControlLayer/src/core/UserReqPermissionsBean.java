// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class UserReqPermissionsBean {

	private long USER_REQ_PERM_ID;
	private String USER_NAME;
	private long HI_REQUEST_ID;
	private long MODULE_REQ_ID;
	private long VISIBILITY;

	public UserReqPermissionsBean() {
	}

	public UserReqPermissionsBean(long USER_REQ_PERM_ID, String USER_NAME, long HI_REQUEST_ID, long MODULE_REQ_ID,
			long VISIBILITY) {
		this.USER_REQ_PERM_ID = USER_REQ_PERM_ID;
		this.USER_NAME = USER_NAME;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.MODULE_REQ_ID = MODULE_REQ_ID;
		this.VISIBILITY = VISIBILITY;
	}

	public long getUSER_REQ_PERM_ID() {
		return USER_REQ_PERM_ID;

	}

	public void setUSER_REQ_PERM_ID(long USER_REQ_PERM_ID) {
		this.USER_REQ_PERM_ID = USER_REQ_PERM_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);

	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public long getHI_REQUEST_ID() {
		return HI_REQUEST_ID;

	}

	public void setHI_REQUEST_ID(long HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public long getMODULE_REQ_ID() {
		return MODULE_REQ_ID;

	}

	public void setMODULE_REQ_ID(long MODULE_REQ_ID) {
		this.MODULE_REQ_ID = MODULE_REQ_ID;
	}

	public long getVISIBILITY() {
		return VISIBILITY;

	}

	public void setVISIBILITY(long VISIBILITY) {
		this.VISIBILITY = VISIBILITY;
	}

	public boolean compare(UserReqPermissionsBean Object) throws Exception {
		if (this.getUSER_REQ_PERM_ID() != Object.getUSER_REQ_PERM_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (this.getHI_REQUEST_ID() != Object.getHI_REQUEST_ID()) {
			return false;
		}
		if (this.getMODULE_REQ_ID() != Object.getMODULE_REQ_ID()) {
			return false;
		}
		if (this.getVISIBILITY() != Object.getVISIBILITY()) {
			return false;
		}
		return true;
	}

}
