// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class AuditActionsBean {

	private long ACTION_ID;
	private long MODULE_ID;
	private String ACTION_NAME;
	private String ACTION_DESC;
	private String ACTION_SHOW;

	public AuditActionsBean() {
	}

	public AuditActionsBean(long ACTION_ID, long MODULE_ID, String ACTION_NAME) {
		this.ACTION_ID = ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.ACTION_NAME = ACTION_NAME;
	}

	public AuditActionsBean(long ACTION_ID, long MODULE_ID, String ACTION_NAME, String ACTION_DESC,
			String ACTION_SHOW) {
		this.ACTION_ID = ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.ACTION_NAME = ACTION_NAME;
		this.ACTION_DESC = ACTION_DESC;
		this.ACTION_SHOW = ACTION_SHOW;
	}

	public long getACTION_ID() {
		return ACTION_ID;

	}

	public void setACTION_ID(long ACTION_ID) {
		this.ACTION_ID = ACTION_ID;
	}

	public long getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getACTION_NAME() {
		return Utiles.esNulo(ACTION_NAME);

	}

	public void setACTION_NAME(String ACTION_NAME) {
		this.ACTION_NAME = ACTION_NAME;
	}

	public String getACTION_DESC() {
		return Utiles.esNulo(ACTION_DESC);

	}

	public void setACTION_DESC(String ACTION_DESC) {
		this.ACTION_DESC = ACTION_DESC;
	}

	public String getACTION_SHOW() {
		return Utiles.esNulo(ACTION_SHOW);

	}

	public void setACTION_SHOW(String ACTION_SHOW) {
		this.ACTION_SHOW = ACTION_SHOW;
	}

	public boolean compare(AuditActionsBean Object) throws Exception {
		if (this.getACTION_ID() != Object.getACTION_ID()) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		if (!this.getACTION_NAME().equals(Object.getACTION_NAME())) {
			return false;
		}
		if (!this.getACTION_DESC().equals(Object.getACTION_DESC())) {
			return false;
		}
		if (!this.getACTION_SHOW().equals(Object.getACTION_SHOW())) {
			return false;
		}
		return true;
	}

}
