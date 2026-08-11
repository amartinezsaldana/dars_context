// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Fc004FileGenModesBean {

	private Fc004FileGenModesBeanID id;
	private long FC004_CSP_INFO_VALUE;

	public Fc004FileGenModesBean() {
	}

	public Fc004FileGenModesBean(Fc004FileGenModesBeanID id, long FC004_CSP_INFO_VALUE) {
		this.id = id;
		this.FC004_CSP_INFO_VALUE = FC004_CSP_INFO_VALUE;
	}

	public Fc004FileGenModesBeanID getId() {
		return id;

	}

	public void setId(Fc004FileGenModesBeanID id) {
		this.id = id;
	}

	public long getFC004_CSP_INFO_VALUE() {
		return FC004_CSP_INFO_VALUE;

	}

	public void setFC004_CSP_INFO_VALUE(long FC004_CSP_INFO_VALUE) {
		this.FC004_CSP_INFO_VALUE = FC004_CSP_INFO_VALUE;
	}

	public boolean compare(Fc004FileGenModesBean Object) throws Exception {

		if (!this.getId().compare(Object.getId())) {
			return false;
		}

		if (this.getFC004_CSP_INFO_VALUE() != Object.getFC004_CSP_INFO_VALUE()) {
			return false;
		}
		return true;
	}

}
