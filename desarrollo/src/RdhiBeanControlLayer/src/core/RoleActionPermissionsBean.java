// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class RoleActionPermissionsBean {

	private long ROLE_ACTION_PERMISSION_ID;
	private long VALUE;
	private String ROLE_NAME;
	private String ACTION_ATTR_NAME;

	public RoleActionPermissionsBean() {
	}

	public RoleActionPermissionsBean(long ROLE_ACTION_PERMISSION_ID, long VALUE, String ROLE_NAME,
			String ACTION_ATTR_NAME) {
		this.ROLE_ACTION_PERMISSION_ID = ROLE_ACTION_PERMISSION_ID;
		this.VALUE = VALUE;
		this.ROLE_NAME = ROLE_NAME;
		this.ACTION_ATTR_NAME = ACTION_ATTR_NAME;
	}

	public long getROLE_ACTION_PERMISSION_ID() {
		return ROLE_ACTION_PERMISSION_ID;

	}

	public void setROLE_ACTION_PERMISSION_ID(long ROLE_ACTION_PERMISSION_ID) {
		this.ROLE_ACTION_PERMISSION_ID = ROLE_ACTION_PERMISSION_ID;
	}

	public long getVALUE() {
		return VALUE;

	}

	public void setVALUE(long VALUE) {
		this.VALUE = VALUE;
	}

	public String getROLE_NAME() {
		return Utiles.esNulo(ROLE_NAME);

	}

	public void setROLE_NAME(String ROLE_NAME) {
		this.ROLE_NAME = ROLE_NAME;
	}

	public String getACTION_ATTR_NAME() {
		return Utiles.esNulo(ACTION_ATTR_NAME);

	}

	public void setACTION_ATTR_NAME(String ACTION_ATTR_NAME) {
		this.ACTION_ATTR_NAME = ACTION_ATTR_NAME;
	}

	public boolean compare(RoleActionPermissionsBean Object) throws Exception {
		if (this.getROLE_ACTION_PERMISSION_ID() != Object.getROLE_ACTION_PERMISSION_ID()) {
			return false;
		}
		if (this.getVALUE() != Object.getVALUE()) {
			return false;
		}
		if (!this.getROLE_NAME().equals(Object.getROLE_NAME())) {
			return false;
		}
		if (!this.getACTION_ATTR_NAME().equals(Object.getACTION_ATTR_NAME())) {
			return false;
		}
		return true;
	}

}
