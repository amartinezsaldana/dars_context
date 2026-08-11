// Generated 22-ene-2018 16:50:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditActionsBean {

	private int AU_ACTION_ID;
	private int MODULE_ID;
	private String AU_ACTION_DESC;
	private String AU_ACTION_SHOW;
	private String AU_ACTION_STRING;
	private String DB_TABLE;

	public AuditActionsBean() {
	}

	public AuditActionsBean(int AU_ACTION_ID, int MODULE_ID,
			String AU_ACTION_DESC, String AU_ACTION_SHOW,
			String AU_ACTION_STRING, String DB_TABLE) {
		this.AU_ACTION_ID = AU_ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.AU_ACTION_DESC = AU_ACTION_DESC;
		this.AU_ACTION_SHOW = AU_ACTION_SHOW;
		this.AU_ACTION_STRING = AU_ACTION_STRING;
		this.DB_TABLE = DB_TABLE;
	}

	public int getAU_ACTION_ID() {
		return AU_ACTION_ID;

	}

	public void setAU_ACTION_ID(int AU_ACTION_ID) {
		this.AU_ACTION_ID = AU_ACTION_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getAU_ACTION_DESC() {
		return Utiles.esNulo(AU_ACTION_DESC);

	}

	public void setAU_ACTION_DESC(String AU_ACTION_DESC) {
		this.AU_ACTION_DESC = AU_ACTION_DESC;
	}

	public String getAU_ACTION_SHOW() {
		return Utiles.esNulo(AU_ACTION_SHOW);

	}

	public void setAU_ACTION_SHOW(String AU_ACTION_SHOW) {
		this.AU_ACTION_SHOW = AU_ACTION_SHOW;
	}

	public String getAU_ACTION_STRING() {
		return Utiles.esNulo(AU_ACTION_STRING);

	}

	public void setAU_ACTION_STRING(String AU_ACTION_STRING) {
		this.AU_ACTION_STRING = AU_ACTION_STRING;
	}

	public String getDB_TABLE() {
		return Utiles.esNulo(DB_TABLE);

	}

	public void setDB_TABLE(String DB_TABLE) {
		this.DB_TABLE = DB_TABLE;
	}

	public boolean compare(AuditActionsBean Object) throws Exception {
		if (this.getAU_ACTION_ID() != Object.getAU_ACTION_ID()) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		if (!this.getAU_ACTION_DESC().equals(Object.getAU_ACTION_DESC())) {
			return false;
		}
		if (!this.getAU_ACTION_SHOW().equals(Object.getAU_ACTION_SHOW())) {
			return false;
		}
		if (!this.getAU_ACTION_STRING().equals(Object.getAU_ACTION_STRING())) {
			return false;
		}
		if (!this.getDB_TABLE().equals(Object.getDB_TABLE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AU_ACTION_ID = Utiles.getParameterInt(req,
					"AU_ACTION_ID" + Utiles.esNulo(sufix), 0);
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
			AU_ACTION_DESC = Utiles.getParameter(req,
					"AU_ACTION_DESC" + Utiles.esNulo(sufix));
			AU_ACTION_SHOW = Utiles.getParameter(req,
					"AU_ACTION_SHOW" + Utiles.esNulo(sufix));
			AU_ACTION_STRING = Utiles.getParameter(req, "AU_ACTION_STRING"
					+ Utiles.esNulo(sufix));
			DB_TABLE = Utiles.getParameter(req,
					"DB_TABLE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
