// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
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
	private int MODULE_ID;
	private int ROOT_ID;

	public LeasBean() {
	}

	public LeasBean(int LEA_ID, String LEA_ALIAS) {
		this.LEA_ID = LEA_ID;
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public LeasBean(int LEA_ID, String LEA_DESC, String LEA_SHOW,
			String LEA_ALIAS, int MODULE_ID, int ROOT_ID) {
		this.LEA_ID = LEA_ID;
		this.LEA_DESC = LEA_DESC;
		this.LEA_SHOW = LEA_SHOW;
		this.LEA_ALIAS = LEA_ALIAS;
		this.MODULE_ID = MODULE_ID;
		this.ROOT_ID = ROOT_ID;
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
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		if (this.getROOT_ID() != Object.getROOT_ID()) {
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
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
			ROOT_ID = Utiles.getParameterInt(req,
					"ROOT_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
