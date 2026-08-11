// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc006PermissionsBean {

	private Lc006PermissionsBeanID id;
	private long LC006_VISIBILITY;

	public Lc006PermissionsBean() {
	}

	public Lc006PermissionsBean(Lc006PermissionsBeanID id) {
		this.id = id;
	}

	public Lc006PermissionsBean(Lc006PermissionsBeanID id, long LC006_VISIBILITY) {
		this.id = id;
		this.LC006_VISIBILITY = LC006_VISIBILITY;
	}

	public Lc006PermissionsBeanID getId() {
		return id;

	}

	public void setId(Lc006PermissionsBeanID id) {
		this.id = id;
	}

	public long getLC006_VISIBILITY() {
		return LC006_VISIBILITY;

	}

	public void setLC006_VISIBILITY(long LC006_VISIBILITY) {
		this.LC006_VISIBILITY = LC006_VISIBILITY;
	}

	public boolean compare(Lc006PermissionsBean Object) throws Exception {

		if (!this.getId().compare(Object.getId())) {
			return false;
		}

		if (this.getLC006_VISIBILITY() != Object.getLC006_VISIBILITY()) {
			return false;
		}
		return true;
	}

}
