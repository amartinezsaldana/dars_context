// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Co004ModuleCspConfigBeanID {

	private long CO004_CO003_ID;
	private long CO004_CSP_ID;

	public Co004ModuleCspConfigBeanID() {
	}

	public Co004ModuleCspConfigBeanID(long CO004_CO003_ID, long CO004_CSP_ID) {
		this.CO004_CO003_ID = CO004_CO003_ID;
		this.CO004_CSP_ID = CO004_CSP_ID;
	}

	public long getCO004_CO003_ID() {
		return CO004_CO003_ID;

	}

	public void setCO004_CO003_ID(long CO004_CO003_ID) {
		this.CO004_CO003_ID = CO004_CO003_ID;
	}

	public long getCO004_CSP_ID() {
		return CO004_CSP_ID;

	}

	public void setCO004_CSP_ID(long CO004_CSP_ID) {
		this.CO004_CSP_ID = CO004_CSP_ID;
	}

	public boolean compare(Co004ModuleCspConfigBeanID Object) throws Exception {
		if (this.getCO004_CO003_ID() != Object.getCO004_CO003_ID()) {
			return false;
		}
		if (this.getCO004_CSP_ID() != Object.getCO004_CSP_ID()) {
			return false;
		}
		return true;
	}

}
