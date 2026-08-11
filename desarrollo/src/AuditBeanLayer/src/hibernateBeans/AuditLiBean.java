// Generated 22-ene-2018 16:50:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditLiBean {

	private String AU_LI_ID;
	private String AU_LI_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String LI_REQUEST_ID;
	private String COD_GRUPO;
	private String ORIGINAL_LI_REQUEST_ID;

	public AuditLiBean() {
	}

	public AuditLiBean(String AU_LI_ID, String AU_LI_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String LI_REQUEST_ID, String COD_GRUPO) {
		this.AU_LI_ID = AU_LI_ID;
		this.AU_LI_DATE = AU_LI_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.LI_REQUEST_ID = LI_REQUEST_ID;
		this.COD_GRUPO = COD_GRUPO;
	}

	public AuditLiBean(String AU_LI_ID, String AU_LI_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String LI_REQUEST_ID, String COD_GRUPO,
			String ORIGINAL_LI_REQUEST_ID) {
		this.AU_LI_ID = AU_LI_ID;
		this.AU_LI_DATE = AU_LI_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.LI_REQUEST_ID = LI_REQUEST_ID;
		this.COD_GRUPO = COD_GRUPO;
		this.ORIGINAL_LI_REQUEST_ID = ORIGINAL_LI_REQUEST_ID;
	}

	public String getAU_LI_ID() {
		return Utiles.esNulo(AU_LI_ID);

	}

	public void setAU_LI_ID(String AU_LI_ID) {
		this.AU_LI_ID = AU_LI_ID;
	}

	public String getAU_LI_DATE() {
		return Utiles.esNulo(AU_LI_DATE);

	}

	public void setAU_LI_DATE(String AU_LI_DATE) {
		this.AU_LI_DATE = AU_LI_DATE;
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

	public String getLI_REQUEST_ID() {
		return Utiles.esNulo(LI_REQUEST_ID);

	}

	public void setLI_REQUEST_ID(String LI_REQUEST_ID) {
		this.LI_REQUEST_ID = LI_REQUEST_ID;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getORIGINAL_LI_REQUEST_ID() {
		return Utiles.esNulo(ORIGINAL_LI_REQUEST_ID);

	}

	public void setORIGINAL_LI_REQUEST_ID(String ORIGINAL_LI_REQUEST_ID) {
		this.ORIGINAL_LI_REQUEST_ID = ORIGINAL_LI_REQUEST_ID;
	}

	public boolean compare(AuditLiBean Object) throws Exception {
		if (!this.getAU_LI_ID().equals(Object.getAU_LI_ID())) {
			return false;
		}
		if (!this.getAU_LI_DATE().equals(Object.getAU_LI_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACTION_ID() != Object.getAUDIT_ACTION_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getLI_REQUEST_ID().equals(Object.getLI_REQUEST_ID())) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
			return false;
		}
		if (!this.getORIGINAL_LI_REQUEST_ID().equals(
				Object.getORIGINAL_LI_REQUEST_ID())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AU_LI_ID = Utiles.getParameter(req,
					"AU_LI_ID" + Utiles.esNulo(sufix));
			AU_LI_DATE = Utiles.getParameter(req,
					"AU_LI_DATE" + Utiles.esNulo(sufix));
			AUDIT_ACTION_ID = Utiles.getParameterInt(req, "AUDIT_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			LI_REQUEST_ID = Utiles.getParameter(req,
					"LI_REQUEST_ID" + Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
			ORIGINAL_LI_REQUEST_ID = Utiles.getParameter(req,
					"ORIGINAL_LI_REQUEST_ID" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
