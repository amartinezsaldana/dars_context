// Generated 07-jun-2016 12:50:35 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditIlcBean {

	private int AU_ILC_ID;
	private String AU_ILC_DATE;
	private int AUDIT_ACTION_ID;
	private int USER_ID;
	private int HI1_REQUEST_ID;

	public AuditIlcBean() {
	}

	public AuditIlcBean(int AU_ILC_ID, String AU_ILC_DATE, int AUDIT_ACTION_ID,
			int USER_ID, int HI1_REQUEST_ID) {
		this.AU_ILC_ID = AU_ILC_ID;
		this.AU_ILC_DATE = AU_ILC_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_ID = USER_ID;
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
	}

	public int getAU_ILC_ID() {
		return AU_ILC_ID;

	}

	public void setAU_ILC_ID(int AU_ILC_ID) {
		this.AU_ILC_ID = AU_ILC_ID;
	}

	public String getAU_ILC_DATE() {
		return Utiles.esNulo(AU_ILC_DATE);

	}

	public void setAU_ILC_DATE(String AU_ILC_DATE) {
		this.AU_ILC_DATE = AU_ILC_DATE;
	}

	public int getAUDIT_ACTION_ID() {
		return AUDIT_ACTION_ID;

	}

	public void setAUDIT_ACTION_ID(int AUDIT_ACTION_ID) {
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
	}

	public int getUSER_ID() {
		return USER_ID;

	}

	public void setUSER_ID(int USER_ID) {
		this.USER_ID = USER_ID;
	}

	public int getHI1_REQUEST_ID() {
		return HI1_REQUEST_ID;

	}

	public void setHI1_REQUEST_ID(int HI1_REQUEST_ID) {
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
	}

	public boolean compare(AuditIlcBean Object) throws Exception {
		if (this.getAU_ILC_ID() != Object.getAU_ILC_ID()) {
			return false;
		}
		if (!this.getAU_ILC_DATE().equals(Object.getAU_ILC_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACTION_ID() != Object.getAUDIT_ACTION_ID()) {
			return false;
		}
		if (this.getUSER_ID() != Object.getUSER_ID()) {
			return false;
		}
		if (this.getHI1_REQUEST_ID() != Object.getHI1_REQUEST_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AU_ILC_ID = Utiles.getParameterInt(req,
					"AU_ILC_ID" + Utiles.esNulo(sufix), 0);
			AU_ILC_DATE = Utiles.getParameter(req,
					"AU_ILC_DATE" + Utiles.esNulo(sufix));
			AUDIT_ACTION_ID = Utiles.getParameterInt(req, "AUDIT_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_ID = Utiles.getParameterInt(req,
					"USER_ID" + Utiles.esNulo(sufix), 0);
			HI1_REQUEST_ID = Utiles.getParameterInt(req, "HI1_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
