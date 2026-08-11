// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Co005ModuleInputConfigBeanID {

	private long CO005_CO003_ID;
	private long CO005_INPUT_ID;

	public Co005ModuleInputConfigBeanID() {
	}

	public Co005ModuleInputConfigBeanID(long CO005_CO003_ID, long CO005_INPUT_ID) {
		this.CO005_CO003_ID = CO005_CO003_ID;
		this.CO005_INPUT_ID = CO005_INPUT_ID;
	}

	public long getCO005_CO003_ID() {
		return CO005_CO003_ID;

	}

	public void setCO005_CO003_ID(long CO005_CO003_ID) {
		this.CO005_CO003_ID = CO005_CO003_ID;
	}

	public long getCO005_INPUT_ID() {
		return CO005_INPUT_ID;

	}

	public void setCO005_INPUT_ID(long CO005_INPUT_ID) {
		this.CO005_INPUT_ID = CO005_INPUT_ID;
	}

	public boolean compare(Co005ModuleInputConfigBeanID Object) throws Exception {
		if (this.getCO005_CO003_ID() != Object.getCO005_CO003_ID()) {
			return false;
		}
		if (this.getCO005_INPUT_ID() != Object.getCO005_INPUT_ID()) {
			return false;
		}
		return true;
	}

}
