// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class RoleActionPermissionsBean {

	private int ROLE_ACTION_PERMISSION_ID;
	private int VALUE;
	private String ROLE_NAME;
	private String ACTION_ATTR_NAME;

	public RoleActionPermissionsBean() {
	}

	public RoleActionPermissionsBean(int ROLE_ACTION_PERMISSION_ID, int VALUE,
			String ROLE_NAME, String ACTION_ATTR_NAME) {
		this.ROLE_ACTION_PERMISSION_ID = ROLE_ACTION_PERMISSION_ID;
		this.VALUE = VALUE;
		this.ROLE_NAME = ROLE_NAME;
		this.ACTION_ATTR_NAME = ACTION_ATTR_NAME;
	}

	public int getROLE_ACTION_PERMISSION_ID() {
		return ROLE_ACTION_PERMISSION_ID;

	}

	public void setROLE_ACTION_PERMISSION_ID(int ROLE_ACTION_PERMISSION_ID) {
		this.ROLE_ACTION_PERMISSION_ID = ROLE_ACTION_PERMISSION_ID;
	}

	public int getVALUE() {
		return VALUE;

	}

	public void setVALUE(int VALUE) {
		this.VALUE = VALUE;
	}

	public String getROLE_NAME() {
		return Utiles.esNulo(ROLE_NAME);

	}

	public void setROLE_NAME(String ROLE_NAME) {
		this.ROLE_NAME = ROLE_NAME;
	}

	public String getACTION_ATTR_NAME() {
		return Utiles.esNulo(ACTION_ATTR_NAME);

	}

	public void setACTION_ATTR_NAME(String ACTION_ATTR_NAME) {
		this.ACTION_ATTR_NAME = ACTION_ATTR_NAME;
	}

	public boolean compare(RoleActionPermissionsBean Object) throws Exception {
		if (this.getROLE_ACTION_PERMISSION_ID() != Object
				.getROLE_ACTION_PERMISSION_ID()) {
			return false;
		}
		if (this.getVALUE() != Object.getVALUE()) {
			return false;
		}
		if (!this.getROLE_NAME().equals(Object.getROLE_NAME())) {
			return false;
		}
		if (!this.getACTION_ATTR_NAME().equals(Object.getACTION_ATTR_NAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ROLE_ACTION_PERMISSION_ID = Utiles.getParameterInt(req,
					"ROLE_ACTION_PERMISSION_ID" + Utiles.esNulo(sufix), 0);
			VALUE = Utiles.getParameterInt(req, "VALUE" + Utiles.esNulo(sufix),
					0);
			ROLE_NAME = Utiles.getParameter(req,
					"ROLE_NAME" + Utiles.esNulo(sufix));
			ACTION_ATTR_NAME = Utiles.getParameter(req, "ACTION_ATTR_NAME"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
