// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class UserActionsBean {

	private long USER_ACTION_ID;
	private String USER_ACTION_NAME;
	private String USER_ACTION_DESC;
	private long USER_ACTION_ACTIVE;
	private String USER_ACTION_ATTR_NAME;

	public UserActionsBean() {
	}

	public UserActionsBean(long USER_ACTION_ID, String USER_ACTION_NAME, long USER_ACTION_ACTIVE) {
		this.USER_ACTION_ID = USER_ACTION_ID;
		this.USER_ACTION_NAME = USER_ACTION_NAME;
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
	}

	public UserActionsBean(long USER_ACTION_ID, String USER_ACTION_NAME, String USER_ACTION_DESC,
			long USER_ACTION_ACTIVE, String USER_ACTION_ATTR_NAME) {
		this.USER_ACTION_ID = USER_ACTION_ID;
		this.USER_ACTION_NAME = USER_ACTION_NAME;
		this.USER_ACTION_DESC = USER_ACTION_DESC;
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
		this.USER_ACTION_ATTR_NAME = USER_ACTION_ATTR_NAME;
	}

	public long getUSER_ACTION_ID() {
		return USER_ACTION_ID;

	}

	public void setUSER_ACTION_ID(long USER_ACTION_ID) {
		this.USER_ACTION_ID = USER_ACTION_ID;
	}

	public String getUSER_ACTION_NAME() {
		return Utiles.esNulo(USER_ACTION_NAME);

	}

	public void setUSER_ACTION_NAME(String USER_ACTION_NAME) {
		this.USER_ACTION_NAME = USER_ACTION_NAME;
	}

	public String getUSER_ACTION_DESC() {
		return Utiles.esNulo(USER_ACTION_DESC);

	}

	public void setUSER_ACTION_DESC(String USER_ACTION_DESC) {
		this.USER_ACTION_DESC = USER_ACTION_DESC;
	}

	public long getUSER_ACTION_ACTIVE() {
		return USER_ACTION_ACTIVE;

	}

	public void setUSER_ACTION_ACTIVE(long USER_ACTION_ACTIVE) {
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
	}

	public String getUSER_ACTION_ATTR_NAME() {
		return Utiles.esNulo(USER_ACTION_ATTR_NAME);

	}

	public void setUSER_ACTION_ATTR_NAME(String USER_ACTION_ATTR_NAME) {
		this.USER_ACTION_ATTR_NAME = USER_ACTION_ATTR_NAME;
	}

	public boolean compare(UserActionsBean Object) throws Exception {
		if (this.getUSER_ACTION_ID() != Object.getUSER_ACTION_ID()) {
			return false;
		}
		if (!this.getUSER_ACTION_NAME().equals(Object.getUSER_ACTION_NAME())) {
			return false;
		}
		if (!this.getUSER_ACTION_DESC().equals(Object.getUSER_ACTION_DESC())) {
			return false;
		}
		if (this.getUSER_ACTION_ACTIVE() != Object.getUSER_ACTION_ACTIVE()) {
			return false;
		}
		if (!this.getUSER_ACTION_ATTR_NAME().equals(Object.getUSER_ACTION_ATTR_NAME())) {
			return false;
		}
		return true;
	}

}
