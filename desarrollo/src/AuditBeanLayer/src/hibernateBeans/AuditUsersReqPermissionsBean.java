// Generated 13-jun-2016 9:53:29 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditUsersReqPermissionsBean {

	private String AU_USER_PERMISSION_ID;
	private String AU_USER_PERMISSION_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String USER_GIVEN_PERMISSIONS_NAME;
	private String ENTITY_PERMISSIONS_NAME;

	public AuditUsersReqPermissionsBean() {
	}

	public AuditUsersReqPermissionsBean(String AU_USER_PERMISSION_ID,
			String AU_USER_PERMISSION_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String USER_GIVEN_PERMISSIONS_NAME,
			String ENTITY_PERMISSIONS_NAME) {
		this.AU_USER_PERMISSION_ID = AU_USER_PERMISSION_ID;
		this.AU_USER_PERMISSION_DATE = AU_USER_PERMISSION_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.USER_GIVEN_PERMISSIONS_NAME = USER_GIVEN_PERMISSIONS_NAME;
		this.ENTITY_PERMISSIONS_NAME = ENTITY_PERMISSIONS_NAME;
	}

	public String getAU_USER_PERMISSION_ID() {
		return Utiles.esNulo(AU_USER_PERMISSION_ID);

	}

	public void setAU_USER_PERMISSION_ID(String AU_USER_PERMISSION_ID) {
		this.AU_USER_PERMISSION_ID = AU_USER_PERMISSION_ID;
	}

	public String getAU_USER_PERMISSION_DATE() {
		return Utiles.esNulo(AU_USER_PERMISSION_DATE);

	}

	public void setAU_USER_PERMISSION_DATE(String AU_USER_PERMISSION_DATE) {
		this.AU_USER_PERMISSION_DATE = AU_USER_PERMISSION_DATE;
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

	public String getUSER_GIVEN_PERMISSIONS_NAME() {
		return Utiles.esNulo(USER_GIVEN_PERMISSIONS_NAME);

	}

	public void setUSER_GIVEN_PERMISSIONS_NAME(
			String USER_GIVEN_PERMISSIONS_NAME) {
		this.USER_GIVEN_PERMISSIONS_NAME = USER_GIVEN_PERMISSIONS_NAME;
	}

	public String getENTITY_PERMISSIONS_NAME() {
		return Utiles.esNulo(ENTITY_PERMISSIONS_NAME);

	}

	public void setENTITY_PERMISSIONS_NAME(String ENTITY_PERMISSIONS_NAME) {
		this.ENTITY_PERMISSIONS_NAME = ENTITY_PERMISSIONS_NAME;
	}

	public boolean compare(AuditUsersReqPermissionsBean Object)
			throws Exception {
		if (!this.getAU_USER_PERMISSION_ID().equals(
				Object.getAU_USER_PERMISSION_ID())) {
			return false;
		}
		if (!this.getAU_USER_PERMISSION_DATE().equals(
				Object.getAU_USER_PERMISSION_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACTION_ID() != Object.getAUDIT_ACTION_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getUSER_GIVEN_PERMISSIONS_NAME().equals(
				Object.getUSER_GIVEN_PERMISSIONS_NAME())) {
			return false;
		}
		if (!this.getENTITY_PERMISSIONS_NAME().equals(
				Object.getENTITY_PERMISSIONS_NAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AU_USER_PERMISSION_ID = Utiles.getParameter(req,
					"AU_USER_PERMISSION_ID" + Utiles.esNulo(sufix));
			AU_USER_PERMISSION_DATE = Utiles.getParameter(req,
					"AU_USER_PERMISSION_DATE" + Utiles.esNulo(sufix));
			AUDIT_ACTION_ID = Utiles.getParameterInt(req, "AUDIT_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			USER_GIVEN_PERMISSIONS_NAME = Utiles.getParameter(req,
					"USER_GIVEN_PERMISSIONS_NAME" + Utiles.esNulo(sufix));
			ENTITY_PERMISSIONS_NAME = Utiles.getParameter(req,
					"ENTITY_PERMISSIONS_NAME" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
