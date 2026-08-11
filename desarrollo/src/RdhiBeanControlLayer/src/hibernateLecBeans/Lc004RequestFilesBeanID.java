// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc004RequestFilesBeanID {

	private long LC004_FC002_ID;
	private long LC004_LC003_ID;

	public Lc004RequestFilesBeanID() {
	}

	public Lc004RequestFilesBeanID(long LC004_FC002_ID, long LC004_LC003_ID) {
		this.LC004_FC002_ID = LC004_FC002_ID;
		this.LC004_LC003_ID = LC004_LC003_ID;
	}

	public long getLC004_FC002_ID() {
		return LC004_FC002_ID;

	}

	public void setLC004_FC002_ID(long LC004_FC002_ID) {
		this.LC004_FC002_ID = LC004_FC002_ID;
	}

	public long getLC004_LC003_ID() {
		return LC004_LC003_ID;

	}

	public void setLC004_LC003_ID(long LC004_LC003_ID) {
		this.LC004_LC003_ID = LC004_LC003_ID;
	}

	public boolean compare(Lc004RequestFilesBeanID Object) throws Exception {
		if (this.getLC004_FC002_ID() != Object.getLC004_FC002_ID()) {
			return false;
		}
		if (this.getLC004_LC003_ID() != Object.getLC004_LC003_ID()) {
			return false;
		}
		return true;
	}

}
