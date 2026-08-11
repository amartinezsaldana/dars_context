// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class UserReqPermissionsBean {

	private int USER_REQ_PERM_ID;
	private String USER_NAME;
	private int HI_REQUEST_ID;
	private int MODULE_REQ_ID;
	private int VISIBILITY;

	public UserReqPermissionsBean() {
	}

	public UserReqPermissionsBean(int USER_REQ_PERM_ID, String USER_NAME,
			int HI_REQUEST_ID, int MODULE_REQ_ID, int VISIBILITY) {
		this.USER_REQ_PERM_ID = USER_REQ_PERM_ID;
		this.USER_NAME = USER_NAME;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.MODULE_REQ_ID = MODULE_REQ_ID;
		this.VISIBILITY = VISIBILITY;
	}

	public int getUSER_REQ_PERM_ID() {
		return USER_REQ_PERM_ID;

	}

	public void setUSER_REQ_PERM_ID(int USER_REQ_PERM_ID) {
		this.USER_REQ_PERM_ID = USER_REQ_PERM_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);

	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public int getHI_REQUEST_ID() {
		return HI_REQUEST_ID;

	}

	public void setHI_REQUEST_ID(int HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public int getMODULE_REQ_ID() {
		return MODULE_REQ_ID;

	}

	public void setMODULE_REQ_ID(int MODULE_REQ_ID) {
		this.MODULE_REQ_ID = MODULE_REQ_ID;
	}

	public int getVISIBILITY() {
		return VISIBILITY;

	}

	public void setVISIBILITY(int VISIBILITY) {
		this.VISIBILITY = VISIBILITY;
	}

	public boolean compare(UserReqPermissionsBean Object) throws Exception {
		if (this.getUSER_REQ_PERM_ID() != Object.getUSER_REQ_PERM_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (this.getHI_REQUEST_ID() != Object.getHI_REQUEST_ID()) {
			return false;
		}
		if (this.getMODULE_REQ_ID() != Object.getMODULE_REQ_ID()) {
			return false;
		}
		if (this.getVISIBILITY() != Object.getVISIBILITY()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			USER_REQ_PERM_ID = Utiles.getParameterInt(req, "USER_REQ_PERM_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			HI_REQUEST_ID = Utiles.getParameterInt(req, "HI_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			MODULE_REQ_ID = Utiles.getParameterInt(req, "MODULE_REQ_ID"
					+ Utiles.esNulo(sufix), 0);
			VISIBILITY = Utiles.getParameterInt(req,
					"VISIBILITY" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
