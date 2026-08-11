// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc010CspsImpCrBeanID {

	private long LC010_CSP_PK_ID;
	private long LC010_LC009_ID;

	public Lc010CspsImpCrBeanID() {
	}

	public Lc010CspsImpCrBeanID(long LC010_CSP_PK_ID, long LC010_LC009_ID) {
		this.LC010_CSP_PK_ID = LC010_CSP_PK_ID;
		this.LC010_LC009_ID = LC010_LC009_ID;
	}

	public long getLC010_CSP_PK_ID() {
		return LC010_CSP_PK_ID;

	}

	public void setLC010_CSP_PK_ID(long LC010_CSP_PK_ID) {
		this.LC010_CSP_PK_ID = LC010_CSP_PK_ID;
	}

	public long getLC010_LC009_ID() {
		return LC010_LC009_ID;

	}

	public void setLC010_LC009_ID(long LC010_LC009_ID) {
		this.LC010_LC009_ID = LC010_LC009_ID;
	}

	public boolean compare(Lc010CspsImpCrBeanID Object) throws Exception {
		if (this.getLC010_CSP_PK_ID() != Object.getLC010_CSP_PK_ID()) {
			return false;
		}
		if (this.getLC010_LC009_ID() != Object.getLC010_LC009_ID()) {
			return false;
		}
		return true;
	}

}
