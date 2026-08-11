// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class AuditModulesBean {

	private long MODULE_ID;
	private String MODULE_NAME;
	private String MODULE_SHOW;

	public AuditModulesBean() {
	}

	public AuditModulesBean(long MODULE_ID, String MODULE_NAME) {
		this.MODULE_ID = MODULE_ID;
		this.MODULE_NAME = MODULE_NAME;
	}

	public AuditModulesBean(long MODULE_ID, String MODULE_NAME, String MODULE_SHOW) {
		this.MODULE_ID = MODULE_ID;
		this.MODULE_NAME = MODULE_NAME;
		this.MODULE_SHOW = MODULE_SHOW;
	}

	public long getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getMODULE_NAME() {
		return Utiles.esNulo(MODULE_NAME);

	}

	public void setMODULE_NAME(String MODULE_NAME) {
		this.MODULE_NAME = MODULE_NAME;
	}

	public String getMODULE_SHOW() {
		return Utiles.esNulo(MODULE_SHOW);

	}

	public void setMODULE_SHOW(String MODULE_SHOW) {
		this.MODULE_SHOW = MODULE_SHOW;
	}

	public boolean compare(AuditModulesBean Object) throws Exception {
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		if (!this.getMODULE_NAME().equals(Object.getMODULE_NAME())) {
			return false;
		}
		if (!this.getMODULE_SHOW().equals(Object.getMODULE_SHOW())) {
			return false;
		}
		return true;
	}

}
