// Generated 22-ene-2018 16:50:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditPrealtaBean {

	private String AU_PREALTA_ID;
	private String AU_PREALTA_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String PREALTA_ID;
	private String COD_GRUPO;

	public AuditPrealtaBean() {
	}

	public AuditPrealtaBean(String AU_PREALTA_ID, String AU_PREALTA_DATE,
			int AUDIT_ACTION_ID, String USER_NAME, String PREALTA_ID,
			String COD_GRUPO) {
		this.AU_PREALTA_ID = AU_PREALTA_ID;
		this.AU_PREALTA_DATE = AU_PREALTA_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.PREALTA_ID = PREALTA_ID;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_PREALTA_ID() {
		return Utiles.esNulo(AU_PREALTA_ID);

	}

	public void setAU_PREALTA_ID(String AU_PREALTA_ID) {
		this.AU_PREALTA_ID = AU_PREALTA_ID;
	}

	public String getAU_PREALTA_DATE() {
		return Utiles.esNulo(AU_PREALTA_DATE);

	}

	public void setAU_PREALTA_DATE(String AU_PREALTA_DATE) {
		this.AU_PREALTA_DATE = AU_PREALTA_DATE;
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

	public String getPREALTA_ID() {
		return Utiles.esNulo(PREALTA_ID);

	}

	public void setPREALTA_ID(String PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public boolean compare(AuditPrealtaBean Object) throws Exception {
		if (!this.getAU_PREALTA_ID().equals(Object.getAU_PREALTA_ID())) {
			return false;
		}
		if (!this.getAU_PREALTA_DATE().equals(Object.getAU_PREALTA_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACTION_ID() != Object.getAUDIT_ACTION_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getPREALTA_ID().equals(Object.getPREALTA_ID())) {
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
			AU_PREALTA_ID = Utiles.getParameter(req,
					"AU_PREALTA_ID" + Utiles.esNulo(sufix));
			AU_PREALTA_DATE = Utiles.getParameter(req, "AU_PREALTA_DATE"
					+ Utiles.esNulo(sufix));
			AUDIT_ACTION_ID = Utiles.getParameterInt(req, "AUDIT_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			PREALTA_ID = Utiles.getParameter(req,
					"PREALTA_ID" + Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
