// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Fc001FileGenerationBean {

	private long FC001_ID;
	private long FC001_MODULE_ID;
	private long FC001_CSP_ID;
	private long FC001_LEA_ID;
	private long FC001_CATALOG_ID;

	public Fc001FileGenerationBean() {
	}

	public Fc001FileGenerationBean(long FC001_ID) {
		this.FC001_ID = FC001_ID;
	}

	public Fc001FileGenerationBean(long FC001_ID, long FC001_MODULE_ID, long FC001_CSP_ID, long FC001_LEA_ID,
			long FC001_CATALOG_ID) {
		this.FC001_ID = FC001_ID;
		this.FC001_MODULE_ID = FC001_MODULE_ID;
		this.FC001_CSP_ID = FC001_CSP_ID;
		this.FC001_LEA_ID = FC001_LEA_ID;
		this.FC001_CATALOG_ID = FC001_CATALOG_ID;
	}

	public long getFC001_ID() {
		return FC001_ID;

	}

	public void setFC001_ID(long FC001_ID) {
		this.FC001_ID = FC001_ID;
	}

	public long getFC001_MODULE_ID() {
		return FC001_MODULE_ID;

	}

	public void setFC001_MODULE_ID(long FC001_MODULE_ID) {
		this.FC001_MODULE_ID = FC001_MODULE_ID;
	}

	public long getFC001_CSP_ID() {
		return FC001_CSP_ID;

	}

	public void setFC001_CSP_ID(long FC001_CSP_ID) {
		this.FC001_CSP_ID = FC001_CSP_ID;
	}

	public long getFC001_LEA_ID() {
		return FC001_LEA_ID;

	}

	public void setFC001_LEA_ID(long FC001_LEA_ID) {
		this.FC001_LEA_ID = FC001_LEA_ID;
	}

	public long getFC001_CATALOG_ID() {
		return FC001_CATALOG_ID;

	}

	public void setFC001_CATALOG_ID(long FC001_CATALOG_ID) {
		this.FC001_CATALOG_ID = FC001_CATALOG_ID;
	}

	public boolean compare(Fc001FileGenerationBean Object) throws Exception {
		if (this.getFC001_ID() != Object.getFC001_ID()) {
			return false;
		}
		if (this.getFC001_MODULE_ID() != Object.getFC001_MODULE_ID()) {
			return false;
		}
		if (this.getFC001_CSP_ID() != Object.getFC001_CSP_ID()) {
			return false;
		}
		if (this.getFC001_LEA_ID() != Object.getFC001_LEA_ID()) {
			return false;
		}
		if (this.getFC001_CATALOG_ID() != Object.getFC001_CATALOG_ID()) {
			return false;
		}
		return true;
	}

}
