// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditActionsBean {

	private int ACTION_ID;
	private int MODULE_ID;
	private String ACTION_NAME;
	private String ACTION_DESC;
	private String ACTION_SHOW;

	public AuditActionsBean() {
	}

	public AuditActionsBean(int ACTION_ID, int MODULE_ID, String ACTION_NAME) {
		this.ACTION_ID = ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.ACTION_NAME = ACTION_NAME;
	}

	public AuditActionsBean(int ACTION_ID, int MODULE_ID, String ACTION_NAME,
			String ACTION_DESC, String ACTION_SHOW) {
		this.ACTION_ID = ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.ACTION_NAME = ACTION_NAME;
		this.ACTION_DESC = ACTION_DESC;
		this.ACTION_SHOW = ACTION_SHOW;
	}

	public int getACTION_ID() {
		return ACTION_ID;

	}

	public void setACTION_ID(int ACTION_ID) {
		this.ACTION_ID = ACTION_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ACTION_ID = Utiles.getParameterInt(req,
					"ACTION_ID" + Utiles.esNulo(sufix), 0);
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
			ACTION_NAME = Utiles.getParameter(req,
					"ACTION_NAME" + Utiles.esNulo(sufix));
			ACTION_DESC = Utiles.getParameter(req,
					"ACTION_DESC" + Utiles.esNulo(sufix));
			ACTION_SHOW = Utiles.getParameter(req,
					"ACTION_SHOW" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
