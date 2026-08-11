// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class UserActionsBean {

	private int USER_ACTION_ID;
	private String USER_ACTION_NAME;
	private String USER_ACTION_DESC;
	private int USER_ACTION_ACTIVE;
	private String USER_ACTION_ATTR_NAME;

	public UserActionsBean() {
	}

	public UserActionsBean(int USER_ACTION_ID, String USER_ACTION_NAME,
			int USER_ACTION_ACTIVE) {
		this.USER_ACTION_ID = USER_ACTION_ID;
		this.USER_ACTION_NAME = USER_ACTION_NAME;
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
	}

	public UserActionsBean(int USER_ACTION_ID, String USER_ACTION_NAME,
			String USER_ACTION_DESC, int USER_ACTION_ACTIVE,
			String USER_ACTION_ATTR_NAME) {
		this.USER_ACTION_ID = USER_ACTION_ID;
		this.USER_ACTION_NAME = USER_ACTION_NAME;
		this.USER_ACTION_DESC = USER_ACTION_DESC;
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
		this.USER_ACTION_ATTR_NAME = USER_ACTION_ATTR_NAME;
	}

	public int getUSER_ACTION_ID() {
		return USER_ACTION_ID;

	}

	public void setUSER_ACTION_ID(int USER_ACTION_ID) {
		this.USER_ACTION_ID = USER_ACTION_ID;
	}

	public String getUSER_ACTION_NAME() {
		return Utiles.esNulo(USER_ACTION_NAME);

	}

	public void setUSER_ACTION_NAME(String USER_ACTION_NAME) {
		this.USER_ACTION_NAME = USER_ACTION_NAME;
	}

	public String getUSER_ACTION_DESC() {
		return Utiles.esNulo(USER_ACTION_DESC);

	}

	public void setUSER_ACTION_DESC(String USER_ACTION_DESC) {
		this.USER_ACTION_DESC = USER_ACTION_DESC;
	}

	public int getUSER_ACTION_ACTIVE() {
		return USER_ACTION_ACTIVE;

	}

	public void setUSER_ACTION_ACTIVE(int USER_ACTION_ACTIVE) {
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
	}

	public String getUSER_ACTION_ATTR_NAME() {
		return Utiles.esNulo(USER_ACTION_ATTR_NAME);

	}

	public void setUSER_ACTION_ATTR_NAME(String USER_ACTION_ATTR_NAME) {
		this.USER_ACTION_ATTR_NAME = USER_ACTION_ATTR_NAME;
	}

	public boolean compare(UserActionsBean Object) throws Exception {
		if (this.getUSER_ACTION_ID() != Object.getUSER_ACTION_ID()) {
			return false;
		}
		if (!this.getUSER_ACTION_NAME().equals(Object.getUSER_ACTION_NAME())) {
			return false;
		}
		if (!this.getUSER_ACTION_DESC().equals(Object.getUSER_ACTION_DESC())) {
			return false;
		}
		if (this.getUSER_ACTION_ACTIVE() != Object.getUSER_ACTION_ACTIVE()) {
			return false;
		}
		if (!this.getUSER_ACTION_ATTR_NAME().equals(
				Object.getUSER_ACTION_ATTR_NAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			USER_ACTION_ID = Utiles.getParameterInt(req, "USER_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_ACTION_NAME = Utiles.getParameter(req, "USER_ACTION_NAME"
					+ Utiles.esNulo(sufix));
			USER_ACTION_DESC = Utiles.getParameter(req, "USER_ACTION_DESC"
					+ Utiles.esNulo(sufix));
			USER_ACTION_ACTIVE = Utiles.getParameterInt(req,
					"USER_ACTION_ACTIVE" + Utiles.esNulo(sufix), 0);
			USER_ACTION_ATTR_NAME = Utiles.getParameter(req,
					"USER_ACTION_ATTR_NAME" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
