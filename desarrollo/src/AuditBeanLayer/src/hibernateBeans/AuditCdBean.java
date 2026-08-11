// Generated 07-jun-2016 12:50:35 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditCdBean {

	private int AU_CD_ID;
	private String AU_CD_DATE;
	private int AUDIT_ACTION_ID;
	private int USER_ID;
	private int HIA_REQUEST_ID;

	public AuditCdBean() {
	}

	public AuditCdBean(int AU_CD_ID, String AU_CD_DATE, int AUDIT_ACTION_ID,
			int USER_ID, int HIA_REQUEST_ID) {
		this.AU_CD_ID = AU_CD_ID;
		this.AU_CD_DATE = AU_CD_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_ID = USER_ID;
		this.HIA_REQUEST_ID = HIA_REQUEST_ID;
	}

	public int getAU_CD_ID() {
		return AU_CD_ID;

	}

	public void setAU_CD_ID(int AU_CD_ID) {
		this.AU_CD_ID = AU_CD_ID;
	}

	public String getAU_CD_DATE() {
		return Utiles.esNulo(AU_CD_DATE);

	}

	public void setAU_CD_DATE(String AU_CD_DATE) {
		this.AU_CD_DATE = AU_CD_DATE;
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

	public int getHIA_REQUEST_ID() {
		return HIA_REQUEST_ID;

	}

	public void setHIA_REQUEST_ID(int HIA_REQUEST_ID) {
		this.HIA_REQUEST_ID = HIA_REQUEST_ID;
	}

	public boolean compare(AuditCdBean Object) throws Exception {
		if (this.getAU_CD_ID() != Object.getAU_CD_ID()) {
			return false;
		}
		if (!this.getAU_CD_DATE().equals(Object.getAU_CD_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACTION_ID() != Object.getAUDIT_ACTION_ID()) {
			return false;
		}
		if (this.getUSER_ID() != Object.getUSER_ID()) {
			return false;
		}
		if (this.getHIA_REQUEST_ID() != Object.getHIA_REQUEST_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AU_CD_ID = Utiles.getParameterInt(req,
					"AU_CD_ID" + Utiles.esNulo(sufix), 0);
			AU_CD_DATE = Utiles.getParameter(req,
					"AU_CD_DATE" + Utiles.esNulo(sufix));
			AUDIT_ACTION_ID = Utiles.getParameterInt(req, "AUDIT_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_ID = Utiles.getParameterInt(req,
					"USER_ID" + Utiles.esNulo(sufix), 0);
			HIA_REQUEST_ID = Utiles.getParameterInt(req, "HIA_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
