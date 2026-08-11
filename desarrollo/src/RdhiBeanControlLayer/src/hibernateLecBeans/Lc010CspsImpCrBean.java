// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc010CspsImpCrBean {

	private Lc010CspsImpCrBeanID id;
	private long LC010_IMPLEMENTS;

	public Lc010CspsImpCrBean() {
	}

	public Lc010CspsImpCrBean(Lc010CspsImpCrBeanID id) {
		this.id = id;
	}

	public Lc010CspsImpCrBean(Lc010CspsImpCrBeanID id, long LC010_IMPLEMENTS) {
		this.id = id;
		this.LC010_IMPLEMENTS = LC010_IMPLEMENTS;
	}

	public Lc010CspsImpCrBeanID getId() {
		return id;

	}

	public void setId(Lc010CspsImpCrBeanID id) {
		this.id = id;
	}

	public long getLC010_IMPLEMENTS() {
		return LC010_IMPLEMENTS;

	}

	public void setLC010_IMPLEMENTS(long LC010_IMPLEMENTS) {
		this.LC010_IMPLEMENTS = LC010_IMPLEMENTS;
	}

	public boolean compare(Lc010CspsImpCrBean Object) throws Exception {

		if (!this.getId().compare(Object.getId())) {
			return false;
		}

		if (this.getLC010_IMPLEMENTS() != Object.getLC010_IMPLEMENTS()) {
			return false;
		}
		return true;
	}

}
