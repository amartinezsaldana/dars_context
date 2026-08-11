// Generated 22-ene-2018 16:50:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditSystemBean {

	private String AU_SYSTEM_ID;
	private String AU_SYSTEM_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String COD_GRUPO;

	public AuditSystemBean() {
	}

	public AuditSystemBean(String AU_SYSTEM_ID, String AU_SYSTEM_DATE,
			int AUDIT_ACTION_ID, String USER_NAME, String COD_GRUPO) {
		this.AU_SYSTEM_ID = AU_SYSTEM_ID;
		this.AU_SYSTEM_DATE = AU_SYSTEM_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_SYSTEM_ID() {
		return Utiles.esNulo(AU_SYSTEM_ID);

	}

	public void setAU_SYSTEM_ID(String AU_SYSTEM_ID) {
		this.AU_SYSTEM_ID = AU_SYSTEM_ID;
	}

	public String getAU_SYSTEM_DATE() {
		return Utiles.esNulo(AU_SYSTEM_DATE);

	}

	public void setAU_SYSTEM_DATE(String AU_SYSTEM_DATE) {
		this.AU_SYSTEM_DATE = AU_SYSTEM_DATE;
	}

	public int getAUDIT_ACTION_ID() {
		return AUDIT_ACTION_ID;

	}

	public void setAUDIT_ACTION_ID(int AUDIT_ACTION_ID) {
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);

	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public boolean compare(AuditSystemBean Object) throws Exception {
		if (!this.getAU_SYSTEM_ID().equals(Object.getAU_SYSTEM_ID())) {
			return false;
		}
		if (!this.getAU_SYSTEM_DATE().equals(Object.getAU_SYSTEM_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACTION_ID() != Object.getAUDIT_ACTION_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AU_SYSTEM_ID = Utiles.getParameter(req,
					"AU_SYSTEM_ID" + Utiles.esNulo(sufix));
			AU_SYSTEM_DATE = Utiles.getParameter(req,
					"AU_SYSTEM_DATE" + Utiles.esNulo(sufix));
			AUDIT_ACTION_ID = Utiles.getParameterInt(req, "AUDIT_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
