// Generated 22-ene-2018 16:50:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditWarrantBean {

	private String AU_WARRANT_ID;
	private String AU_WARRANT_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String WARRANT_ID_XML;
	private String COD_GRUPO;
	private String ORIGINAL_WARRAN_ID_XML;

	public AuditWarrantBean() {
	}

	public AuditWarrantBean(String AU_WARRANT_ID, String AU_WARRANT_DATE,
			int AUDIT_ACTION_ID, String USER_NAME, String WARRANT_ID_XML,
			String COD_GRUPO) {
		this.AU_WARRANT_ID = AU_WARRANT_ID;
		this.AU_WARRANT_DATE = AU_WARRANT_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.COD_GRUPO = COD_GRUPO;
	}

	public AuditWarrantBean(String AU_WARRANT_ID, String AU_WARRANT_DATE,
			int AUDIT_ACTION_ID, String USER_NAME, String WARRANT_ID_XML,
			String COD_GRUPO, String ORIGINAL_WARRAN_ID_XML) {
		this.AU_WARRANT_ID = AU_WARRANT_ID;
		this.AU_WARRANT_DATE = AU_WARRANT_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.COD_GRUPO = COD_GRUPO;
		this.ORIGINAL_WARRAN_ID_XML = ORIGINAL_WARRAN_ID_XML;
	}

	public String getAU_WARRANT_ID() {
		return Utiles.esNulo(AU_WARRANT_ID);

	}

	public void setAU_WARRANT_ID(String AU_WARRANT_ID) {
		this.AU_WARRANT_ID = AU_WARRANT_ID;
	}

	public String getAU_WARRANT_DATE() {
		return Utiles.esNulo(AU_WARRANT_DATE);

	}

	public void setAU_WARRANT_DATE(String AU_WARRANT_DATE) {
		this.AU_WARRANT_DATE = AU_WARRANT_DATE;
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

	public String getWARRANT_ID_XML() {
		return Utiles.esNulo(WARRANT_ID_XML);

	}

	public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
		this.WARRANT_ID_XML = WARRANT_ID_XML;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getORIGINAL_WARRAN_ID_XML() {
		return Utiles.esNulo(ORIGINAL_WARRAN_ID_XML);

	}

	public void setORIGINAL_WARRAN_ID_XML(String ORIGINAL_WARRAN_ID_XML) {
		this.ORIGINAL_WARRAN_ID_XML = ORIGINAL_WARRAN_ID_XML;
	}

	public boolean compare(AuditWarrantBean Object) throws Exception {
		if (!this.getAU_WARRANT_ID().equals(Object.getAU_WARRANT_ID())) {
			return false;
		}
		if (!this.getAU_WARRANT_DATE().equals(Object.getAU_WARRANT_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACTION_ID() != Object.getAUDIT_ACTION_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getWARRANT_ID_XML().equals(Object.getWARRANT_ID_XML())) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
			return false;
		}
		if (!this.getORIGINAL_WARRAN_ID_XML().equals(
				Object.getORIGINAL_WARRAN_ID_XML())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AU_WARRANT_ID = Utiles.getParameter(req,
					"AU_WARRANT_ID" + Utiles.esNulo(sufix));
			AU_WARRANT_DATE = Utiles.getParameter(req, "AU_WARRANT_DATE"
					+ Utiles.esNulo(sufix));
			AUDIT_ACTION_ID = Utiles.getParameterInt(req, "AUDIT_ACTION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			WARRANT_ID_XML = Utiles.getParameter(req,
					"WARRANT_ID_XML" + Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
			ORIGINAL_WARRAN_ID_XML = Utiles.getParameter(req,
					"ORIGINAL_WARRAN_ID_XML" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
