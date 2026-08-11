// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class LeasBean {

	private long LEA_ID;
	private String LEA_DESC;
	private String LEA_SHOW;
	private String LEA_ALIAS;
	private long LEA_HI1_ID_PATH_DEFAULT;
	private long LEA_HI1_ID_PATH_INTEGRATION;
	private long LEA_HIA_ID_PATH_DEFAULT;
	private long LEA_HIA_ID_PATH_INTEGRATION;
	private long MODULE_ID;
	private long ROOT_ID;
	private long LEA_HIB_ID_PATH_INTEGRATION;
	private long LEA_HI1_OMV_ID_PATH_INT;
	private long LEA_MC_SYSTEM_ID;
	private long LEA_DEPARTMENT_ID;

	public LeasBean() {
	}

	public LeasBean(long LEA_ID, String LEA_ALIAS) {
		this.LEA_ID = LEA_ID;
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public LeasBean(long LEA_ID, String LEA_DESC, String LEA_SHOW, String LEA_ALIAS, long LEA_HI1_ID_PATH_DEFAULT,
			long LEA_HI1_ID_PATH_INTEGRATION, long LEA_HIA_ID_PATH_DEFAULT, long LEA_HIA_ID_PATH_INTEGRATION,
			long MODULE_ID, long ROOT_ID, long LEA_HIB_ID_PATH_INTEGRATION, long LEA_HI1_OMV_ID_PATH_INT,
			long LEA_MC_SYSTEM_ID, long LEA_DEPARTMENT_ID) {
		this.LEA_ID = LEA_ID;
		this.LEA_DESC = LEA_DESC;
		this.LEA_SHOW = LEA_SHOW;
		this.LEA_ALIAS = LEA_ALIAS;
		this.LEA_HI1_ID_PATH_DEFAULT = LEA_HI1_ID_PATH_DEFAULT;
		this.LEA_HI1_ID_PATH_INTEGRATION = LEA_HI1_ID_PATH_INTEGRATION;
		this.LEA_HIA_ID_PATH_DEFAULT = LEA_HIA_ID_PATH_DEFAULT;
		this.LEA_HIA_ID_PATH_INTEGRATION = LEA_HIA_ID_PATH_INTEGRATION;
		this.MODULE_ID = MODULE_ID;
		this.ROOT_ID = ROOT_ID;
		this.LEA_HIB_ID_PATH_INTEGRATION = LEA_HIB_ID_PATH_INTEGRATION;
		this.LEA_HI1_OMV_ID_PATH_INT = LEA_HI1_OMV_ID_PATH_INT;
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public long getLEA_ID() {
		return LEA_ID;

	}

	public void setLEA_ID(long LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public String getLEA_DESC() {
		return Utiles.esNulo(LEA_DESC);

	}

	public void setLEA_DESC(String LEA_DESC) {
		this.LEA_DESC = LEA_DESC;
	}

	public String getLEA_SHOW() {
		return Utiles.esNulo(LEA_SHOW);

	}

	public void setLEA_SHOW(String LEA_SHOW) {
		this.LEA_SHOW = LEA_SHOW;
	}

	public String getLEA_ALIAS() {
		return Utiles.esNulo(LEA_ALIAS);

	}

	public void setLEA_ALIAS(String LEA_ALIAS) {
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public long getLEA_HI1_ID_PATH_DEFAULT() {
		return LEA_HI1_ID_PATH_DEFAULT;

	}

	public void setLEA_HI1_ID_PATH_DEFAULT(long LEA_HI1_ID_PATH_DEFAULT) {
		this.LEA_HI1_ID_PATH_DEFAULT = LEA_HI1_ID_PATH_DEFAULT;
	}

	public long getLEA_HI1_ID_PATH_INTEGRATION() {
		return LEA_HI1_ID_PATH_INTEGRATION;

	}

	public void setLEA_HI1_ID_PATH_INTEGRATION(long LEA_HI1_ID_PATH_INTEGRATION) {
		this.LEA_HI1_ID_PATH_INTEGRATION = LEA_HI1_ID_PATH_INTEGRATION;
	}

	public long getLEA_HIA_ID_PATH_DEFAULT() {
		return LEA_HIA_ID_PATH_DEFAULT;

	}

	public void setLEA_HIA_ID_PATH_DEFAULT(long LEA_HIA_ID_PATH_DEFAULT) {
		this.LEA_HIA_ID_PATH_DEFAULT = LEA_HIA_ID_PATH_DEFAULT;
	}

	public long getLEA_HIA_ID_PATH_INTEGRATION() {
		return LEA_HIA_ID_PATH_INTEGRATION;

	}

	public void setLEA_HIA_ID_PATH_INTEGRATION(long LEA_HIA_ID_PATH_INTEGRATION) {
		this.LEA_HIA_ID_PATH_INTEGRATION = LEA_HIA_ID_PATH_INTEGRATION;
	}

	public long getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public long getROOT_ID() {
		return ROOT_ID;

	}

	public void setROOT_ID(long ROOT_ID) {
		this.ROOT_ID = ROOT_ID;
	}

	public long getLEA_HIB_ID_PATH_INTEGRATION() {
		return LEA_HIB_ID_PATH_INTEGRATION;

	}

	public void setLEA_HIB_ID_PATH_INTEGRATION(long LEA_HIB_ID_PATH_INTEGRATION) {
		this.LEA_HIB_ID_PATH_INTEGRATION = LEA_HIB_ID_PATH_INTEGRATION;
	}

	public long getLEA_HI1_OMV_ID_PATH_INT() {
		return LEA_HI1_OMV_ID_PATH_INT;

	}

	public void setLEA_HI1_OMV_ID_PATH_INT(long LEA_HI1_OMV_ID_PATH_INT) {
		this.LEA_HI1_OMV_ID_PATH_INT = LEA_HI1_OMV_ID_PATH_INT;
	}

	public long getLEA_MC_SYSTEM_ID() {
		return LEA_MC_SYSTEM_ID;

	}

	public void setLEA_MC_SYSTEM_ID(long LEA_MC_SYSTEM_ID) {
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public long getLEA_DEPARTMENT_ID() {
		return LEA_DEPARTMENT_ID;

	}

	public void setLEA_DEPARTMENT_ID(long LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public boolean compare(LeasBean Object) throws Exception {
		if (this.getLEA_ID() != Object.getLEA_ID()) {
			return false;
		}
		if (!this.getLEA_DESC().equals(Object.getLEA_DESC())) {
			return false;
		}
		if (!this.getLEA_SHOW().equals(Object.getLEA_SHOW())) {
			return false;
		}
		if (!this.getLEA_ALIAS().equals(Object.getLEA_ALIAS())) {
			return false;
		}
		if (this.getLEA_HI1_ID_PATH_DEFAULT() != Object.getLEA_HI1_ID_PATH_DEFAULT()) {
			return false;
		}
		if (this.getLEA_HI1_ID_PATH_INTEGRATION() != Object.getLEA_HI1_ID_PATH_INTEGRATION()) {
			return false;
		}
		if (this.getLEA_HIA_ID_PATH_DEFAULT() != Object.getLEA_HIA_ID_PATH_DEFAULT()) {
			return false;
		}
		if (this.getLEA_HIA_ID_PATH_INTEGRATION() != Object.getLEA_HIA_ID_PATH_INTEGRATION()) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		if (this.getROOT_ID() != Object.getROOT_ID()) {
			return false;
		}
		if (this.getLEA_HIB_ID_PATH_INTEGRATION() != Object.getLEA_HIB_ID_PATH_INTEGRATION()) {
			return false;
		}
		if (this.getLEA_HI1_OMV_ID_PATH_INT() != Object.getLEA_HI1_OMV_ID_PATH_INT()) {
			return false;
		}
		if (this.getLEA_MC_SYSTEM_ID() != Object.getLEA_MC_SYSTEM_ID()) {
			return false;
		}
		if (this.getLEA_DEPARTMENT_ID() != Object.getLEA_DEPARTMENT_ID()) {
			return false;
		}
		return true;
	}

}
