// Generated 22-ene-2018 16:50:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditUsersManagementBean {

	private String AU_USER_MANAGEMENT_ID;
	private String AU_USER_MANAGEMENT_DATE;
	private int AUDIT_ACTION_ID;
	private String USERNAME;
	private String ACTION_GIVEN_USER_NAME;
	private String DESCRIPTION;
	private String COD_GRUPO;

	public AuditUsersManagementBean() {
	}

	public AuditUsersManagementBean(String AU_USER_MANAGEMENT_ID,
			String AU_USER_MANAGEMENT_DATE, int AUDIT_ACTION_ID) {
		this.AU_USER_MANAGEMENT_ID = AU_USER_MANAGEMENT_ID;
		this.AU_USER_MANAGEMENT_DATE = AU_USER_MANAGEMENT_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
	}

	public AuditUsersManagementBean(String AU_USER_MANAGEMENT_ID,
			String AU_USER_MANAGEMENT_DATE, int AUDIT_ACTION_ID,
			String USERNAME, String ACTION_GIVEN_USER_NAME, String DESCRIPTION,
			String COD_GRUPO) {
		this.AU_USER_MANAGEMENT_ID = AU_USER_MANAGEMENT_ID;
		this.AU_USER_MANAGEMENT_DATE = AU_USER_MANAGEMENT_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USERNAME = USERNAME;
		this.ACTION_GIVEN_USER_NAME = ACTION_GIVEN_USER_NAME;
		this.DESCRIPTION = DESCRIPTION;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_USER_MANAGEMENT_ID() {
		return Utiles.esNulo(AU_USER_MANAGEMENT_ID);

	}

	public void setAU_USER_MANAGEMENT_ID(String AU_USER_MANAGEMENT_ID) {
		this.AU_USER_MANAGEMENT_ID = AU_USER_MANAGEMENT_ID;
	}

	public String getAU_USER_MANAGEMENT_DATE() {
		return Utiles.esNulo(AU_USER_MANAGEMENT_DATE);

	}

	public void setAU_USER_MANAGEMENT_DATE(String AU_USER_MANAGEMENT_DATE) {
		this.AU_USER_MANAGEMENT_DATE = AU_USER_MANAGEMENT_DATE;
	}

	public int getAUDIT_ACTION_ID() {
		return AUDIT_ACTION_ID;

	}

	public void setAUDIT_ACTION_ID(int AUDIT_ACTION_ID) {
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
	}

	public String getUSERNAME() {
		return Utiles.esNulo(USERNAME);

	}

	public void setUSERNAME(String USERNAME) {
		this.USERNAME = USERNAME;
	}

	public String getACTION_GIVEN_USER_NAME() {
		return Utiles.esNulo(ACTION_GIVEN_USER_NAME);

	}

	public void setACTION_GIVEN_USER_NAME(String ACTION_GIVEN_USER_NAME) {
		this.ACTION_GIVEN_USER_NAME = ACTION_GIVEN_USER_NAME;
	}

	public String getDESCRIPTION() {
		return Utiles.esNulo(DESCRIPTION);

	}

	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public boolean compare(AuditUsersManagementBean Object) throws Exception {
		if (!this.getAU_USER_MANAGEMENT_ID().equals(
				Object.getAU_USER_MANAGEMENT_ID())) {
			return false;
		}
		if (!this.getAU_USER_MANAGEMENT_DATE().equals(
				Object.getAU_USER_MANAGEMENT_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACTION_ID() != Object.getAUDIT_ACTION_ID()) {
			return false;
		}
		if (!this.getUSERNAME().equals(Object.getUSERNAME())) {
			return false;
		}
		if (!this.getACTION_GIVEN_USER_NAME().equals(
				Object.getACTION_GIVEN_USER_NAME())) {
			return false;
		}
		if (!this.getDESCRIPTION().equals(Object.getDESCRIPTION())) {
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
			AU_USER_MANAGEMENT_ID = Utiles.getParameter(req,
					"AU_USER_MANAGEMENT_ID" + Utiles.esNulo(sufix));
			AU_USER_MANAGEMENT_DATE = Utiles.getParameter(req,
					"AU_USER_MANAGEMENT_DATE" + Utiles.esNulo(sufix));
			AUDIT_ACTION_ID = Utiles.getParameterInt(req, "AUDIT_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USERNAME = Utiles.getParameter(req,
					"USERNAME" + Utiles.esNulo(sufix));
			ACTION_GIVEN_USER_NAME = Utiles.getParameter(req,
					"ACTION_GIVEN_USER_NAME" + Utiles.esNulo(sufix));
			DESCRIPTION = Utiles.getParameter(req,
					"DESCRIPTION" + Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
