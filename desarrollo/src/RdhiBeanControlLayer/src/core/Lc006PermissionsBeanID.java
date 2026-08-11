// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Lc006PermissionsBeanID {

	private long LC006_USER_ID;
	private long LC006_LC003_ID;

	public Lc006PermissionsBeanID() {
	}

	public Lc006PermissionsBeanID(long LC006_USER_ID, long LC006_LC003_ID) {
		this.LC006_USER_ID = LC006_USER_ID;
		this.LC006_LC003_ID = LC006_LC003_ID;
	}

	public long getLC006_USER_ID() {
		return LC006_USER_ID;

	}

	public void setLC006_USER_ID(long LC006_USER_ID) {
		this.LC006_USER_ID = LC006_USER_ID;
	}

	public long getLC006_LC003_ID() {
		return LC006_LC003_ID;

	}

	public void setLC006_LC003_ID(long LC006_LC003_ID) {
		this.LC006_LC003_ID = LC006_LC003_ID;
	}

	public boolean compare(Lc006PermissionsBeanID Object) throws Exception {
		if (this.getLC006_USER_ID() != Object.getLC006_USER_ID()) {
			return false;
		}
		if (this.getLC006_LC003_ID() != Object.getLC006_LC003_ID()) {
			return false;
		}
		return true;
	}

}
