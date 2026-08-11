// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AdUsersBean {

	private int AD_USER_PK_ID;
	private String USER_CODE;

	public AdUsersBean() {
	}

	public AdUsersBean(int AD_USER_PK_ID, String USER_CODE) {
		this.AD_USER_PK_ID = AD_USER_PK_ID;
		this.USER_CODE = USER_CODE;
	}

	public int getAD_USER_PK_ID() {
		return AD_USER_PK_ID;

	}

	public void setAD_USER_PK_ID(int AD_USER_PK_ID) {
		this.AD_USER_PK_ID = AD_USER_PK_ID;
	}

	public String getUSER_CODE() {
		return Utiles.esNulo(USER_CODE);

	}

	public void setUSER_CODE(String USER_CODE) {
		this.USER_CODE = USER_CODE;
	}

	public boolean compare(AdUsersBean Object) throws Exception {
		if (this.getAD_USER_PK_ID() != Object.getAD_USER_PK_ID()) {
			return false;
		}
		if (!this.getUSER_CODE().equals(Object.getUSER_CODE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AD_USER_PK_ID = Utiles.getParameterInt(req, "AD_USER_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_CODE = Utiles.getParameter(req,
					"USER_CODE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
