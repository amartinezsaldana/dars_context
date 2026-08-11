// Generated 22-ene-2018 16:50:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditSgiBean {

	private String AU_SGI_ID;
	private String AU_SGI_DATE;
	private int AUDIT_ACION_ID;
	private String USER_NAME;
	private String SGI_REFERENCE_NUMBER;
	private String COD_GRUPO;

	public AuditSgiBean() {
	}

	public AuditSgiBean(String AU_SGI_ID, String AU_SGI_DATE,
			int AUDIT_ACION_ID, String USER_NAME, String SGI_REFERENCE_NUMBER,
			String COD_GRUPO) {
		this.AU_SGI_ID = AU_SGI_ID;
		this.AU_SGI_DATE = AU_SGI_DATE;
		this.AUDIT_ACION_ID = AUDIT_ACION_ID;
		this.USER_NAME = USER_NAME;
		this.SGI_REFERENCE_NUMBER = SGI_REFERENCE_NUMBER;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_SGI_ID() {
		return Utiles.esNulo(AU_SGI_ID);

	}

	public void setAU_SGI_ID(String AU_SGI_ID) {
		this.AU_SGI_ID = AU_SGI_ID;
	}

	public String getAU_SGI_DATE() {
		return Utiles.esNulo(AU_SGI_DATE);

	}

	public void setAU_SGI_DATE(String AU_SGI_DATE) {
		this.AU_SGI_DATE = AU_SGI_DATE;
	}

	public int getAUDIT_ACION_ID() {
		return AUDIT_ACION_ID;

	}

	public void setAUDIT_ACION_ID(int AUDIT_ACION_ID) {
		this.AUDIT_ACION_ID = AUDIT_ACION_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);

	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getSGI_REFERENCE_NUMBER() {
		return Utiles.esNulo(SGI_REFERENCE_NUMBER);

	}

	public void setSGI_REFERENCE_NUMBER(String SGI_REFERENCE_NUMBER) {
		this.SGI_REFERENCE_NUMBER = SGI_REFERENCE_NUMBER;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public boolean compare(AuditSgiBean Object) throws Exception {
		if (!this.getAU_SGI_ID().equals(Object.getAU_SGI_ID())) {
			return false;
		}
		if (!this.getAU_SGI_DATE().equals(Object.getAU_SGI_DATE())) {
			return false;
		}
		if (this.getAUDIT_ACION_ID() != Object.getAUDIT_ACION_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getSGI_REFERENCE_NUMBER().equals(
				Object.getSGI_REFERENCE_NUMBER())) {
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
			AU_SGI_ID = Utiles.getParameter(req,
					"AU_SGI_ID" + Utiles.esNulo(sufix));
			AU_SGI_DATE = Utiles.getParameter(req,
					"AU_SGI_DATE" + Utiles.esNulo(sufix));
			AUDIT_ACION_ID = Utiles.getParameterInt(req, "AUDIT_ACION_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			SGI_REFERENCE_NUMBER = Utiles.getParameter(req,
					"SGI_REFERENCE_NUMBER" + Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
