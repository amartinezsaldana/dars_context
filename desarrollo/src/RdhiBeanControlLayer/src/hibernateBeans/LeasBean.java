// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class LeasBean {

	private int LEA_ID;
	private String LEA_DESC;
	private String LEA_SHOW;
	private String LEA_ALIAS;
	private int LEA_HI1_ID_PATH_DEFAULT;
	private int LEA_HI1_ID_PATH_INTEGRATION;
	private int LEA_HIA_ID_PATH_DEFAULT;
	private int LEA_HIA_ID_PATH_INTEGRATION;
	private int MODULE_ID;
	private int ROOT_ID;
	private int LEA_HIB_ID_PATH_INTEGRATION;
	private int LEA_HI1_OMV_ID_PATH_INT;
	private int LEA_MC_SYSTEM_ID;
	private int LEA_DEPARTMENT_ID;

	public LeasBean() {
	}

	public LeasBean(int LEA_ID, String LEA_ALIAS) {
		this.LEA_ID = LEA_ID;
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public LeasBean(int LEA_ID, String LEA_DESC, String LEA_SHOW,
			String LEA_ALIAS, int LEA_HI1_ID_PATH_DEFAULT,
			int LEA_HI1_ID_PATH_INTEGRATION, int LEA_HIA_ID_PATH_DEFAULT,
			int LEA_HIA_ID_PATH_INTEGRATION, int MODULE_ID, int ROOT_ID,
			int LEA_HIB_ID_PATH_INTEGRATION, int LEA_HI1_OMV_ID_PATH_INT,
			int LEA_MC_SYSTEM_ID, int LEA_DEPARTMENT_ID) {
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

	public int getLEA_ID() {
		return LEA_ID;

	}

	public void setLEA_ID(int LEA_ID) {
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

	public int getLEA_HI1_ID_PATH_DEFAULT() {
		return LEA_HI1_ID_PATH_DEFAULT;

	}

	public void setLEA_HI1_ID_PATH_DEFAULT(int LEA_HI1_ID_PATH_DEFAULT) {
		this.LEA_HI1_ID_PATH_DEFAULT = LEA_HI1_ID_PATH_DEFAULT;
	}

	public int getLEA_HI1_ID_PATH_INTEGRATION() {
		return LEA_HI1_ID_PATH_INTEGRATION;

	}

	public void setLEA_HI1_ID_PATH_INTEGRATION(int LEA_HI1_ID_PATH_INTEGRATION) {
		this.LEA_HI1_ID_PATH_INTEGRATION = LEA_HI1_ID_PATH_INTEGRATION;
	}

	public int getLEA_HIA_ID_PATH_DEFAULT() {
		return LEA_HIA_ID_PATH_DEFAULT;

	}

	public void setLEA_HIA_ID_PATH_DEFAULT(int LEA_HIA_ID_PATH_DEFAULT) {
		this.LEA_HIA_ID_PATH_DEFAULT = LEA_HIA_ID_PATH_DEFAULT;
	}

	public int getLEA_HIA_ID_PATH_INTEGRATION() {
		return LEA_HIA_ID_PATH_INTEGRATION;

	}

	public void setLEA_HIA_ID_PATH_INTEGRATION(int LEA_HIA_ID_PATH_INTEGRATION) {
		this.LEA_HIA_ID_PATH_INTEGRATION = LEA_HIA_ID_PATH_INTEGRATION;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public int getROOT_ID() {
		return ROOT_ID;

	}

	public void setROOT_ID(int ROOT_ID) {
		this.ROOT_ID = ROOT_ID;
	}

	public int getLEA_HIB_ID_PATH_INTEGRATION() {
		return LEA_HIB_ID_PATH_INTEGRATION;

	}

	public void setLEA_HIB_ID_PATH_INTEGRATION(int LEA_HIB_ID_PATH_INTEGRATION) {
		this.LEA_HIB_ID_PATH_INTEGRATION = LEA_HIB_ID_PATH_INTEGRATION;
	}

	public int getLEA_HI1_OMV_ID_PATH_INT() {
		return LEA_HI1_OMV_ID_PATH_INT;

	}

	public void setLEA_HI1_OMV_ID_PATH_INT(int LEA_HI1_OMV_ID_PATH_INT) {
		this.LEA_HI1_OMV_ID_PATH_INT = LEA_HI1_OMV_ID_PATH_INT;
	}

	public int getLEA_MC_SYSTEM_ID() {
		return LEA_MC_SYSTEM_ID;

	}

	public void setLEA_MC_SYSTEM_ID(int LEA_MC_SYSTEM_ID) {
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public int getLEA_DEPARTMENT_ID() {
		return LEA_DEPARTMENT_ID;

	}

	public void setLEA_DEPARTMENT_ID(int LEA_DEPARTMENT_ID) {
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
		if (this.getLEA_HI1_ID_PATH_DEFAULT() != Object
				.getLEA_HI1_ID_PATH_DEFAULT()) {
			return false;
		}
		if (this.getLEA_HI1_ID_PATH_INTEGRATION() != Object
				.getLEA_HI1_ID_PATH_INTEGRATION()) {
			return false;
		}
		if (this.getLEA_HIA_ID_PATH_DEFAULT() != Object
				.getLEA_HIA_ID_PATH_DEFAULT()) {
			return false;
		}
		if (this.getLEA_HIA_ID_PATH_INTEGRATION() != Object
				.getLEA_HIA_ID_PATH_INTEGRATION()) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		if (this.getROOT_ID() != Object.getROOT_ID()) {
			return false;
		}
		if (this.getLEA_HIB_ID_PATH_INTEGRATION() != Object
				.getLEA_HIB_ID_PATH_INTEGRATION()) {
			return false;
		}
		if (this.getLEA_HI1_OMV_ID_PATH_INT() != Object
				.getLEA_HI1_OMV_ID_PATH_INT()) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			LEA_ID = Utiles.getParameterInt(req,
					"LEA_ID" + Utiles.esNulo(sufix), 0);
			LEA_DESC = Utiles.getParameter(req,
					"LEA_DESC" + Utiles.esNulo(sufix));
			LEA_SHOW = Utiles.getParameter(req,
					"LEA_SHOW" + Utiles.esNulo(sufix));
			LEA_ALIAS = Utiles.getParameter(req,
					"LEA_ALIAS" + Utiles.esNulo(sufix));
			LEA_HI1_ID_PATH_DEFAULT = Utiles.getParameterInt(req,
					"LEA_HI1_ID_PATH_DEFAULT" + Utiles.esNulo(sufix), 0);
			LEA_HI1_ID_PATH_INTEGRATION = Utiles.getParameterInt(req,
					"LEA_HI1_ID_PATH_INTEGRATION" + Utiles.esNulo(sufix), 0);
			LEA_HIA_ID_PATH_DEFAULT = Utiles.getParameterInt(req,
					"LEA_HIA_ID_PATH_DEFAULT" + Utiles.esNulo(sufix), 0);
			LEA_HIA_ID_PATH_INTEGRATION = Utiles.getParameterInt(req,
					"LEA_HIA_ID_PATH_INTEGRATION" + Utiles.esNulo(sufix), 0);
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
			ROOT_ID = Utiles.getParameterInt(req,
					"ROOT_ID" + Utiles.esNulo(sufix), 0);
			LEA_HIB_ID_PATH_INTEGRATION = Utiles.getParameterInt(req,
					"LEA_HIB_ID_PATH_INTEGRATION" + Utiles.esNulo(sufix), 0);
			LEA_HI1_OMV_ID_PATH_INT = Utiles.getParameterInt(req,
					"LEA_HI1_OMV_ID_PATH_INT" + Utiles.esNulo(sufix), 0);
			LEA_MC_SYSTEM_ID = Utiles.getParameterInt(req, "LEA_MC_SYSTEM_ID"
					+ Utiles.esNulo(sufix), 0);
			LEA_DEPARTMENT_ID = Utiles.getParameterInt(req, "LEA_DEPARTMENT_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
