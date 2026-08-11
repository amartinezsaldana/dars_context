// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditModulesBean {

	private int MODULE_ID;
	private String MODULE_NAME;
	private String MODULE_SHOW;

	public AuditModulesBean() {
	}

	public AuditModulesBean(int MODULE_ID, String MODULE_NAME) {
		this.MODULE_ID = MODULE_ID;
		this.MODULE_NAME = MODULE_NAME;
	}

	public AuditModulesBean(int MODULE_ID, String MODULE_NAME,
			String MODULE_SHOW) {
		this.MODULE_ID = MODULE_ID;
		this.MODULE_NAME = MODULE_NAME;
		this.MODULE_SHOW = MODULE_SHOW;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
			MODULE_NAME = Utiles.getParameter(req,
					"MODULE_NAME" + Utiles.esNulo(sufix));
			MODULE_SHOW = Utiles.getParameter(req,
					"MODULE_SHOW" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
