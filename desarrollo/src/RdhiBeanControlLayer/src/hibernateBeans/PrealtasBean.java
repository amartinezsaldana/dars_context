// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class PrealtasBean {

	private int PREALTA_PK_ID;
	private String PREALTA_ID;
	private String CREATION_DATE;
	private int CSP_ID;
	private String COD_GRUPO;
	private String PREALTA_STATE_NAME;
	private String EDITING_USER_NAME;
	private int AD_H_NODE_ID;

	public PrealtasBean() {
	}

	public PrealtasBean(int PREALTA_PK_ID, String PREALTA_ID,
			String CREATION_DATE) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
		this.PREALTA_ID = PREALTA_ID;
		this.CREATION_DATE = CREATION_DATE;
	}

	public PrealtasBean(int PREALTA_PK_ID, String PREALTA_ID,
			String CREATION_DATE, int CSP_ID, String COD_GRUPO,
			String PREALTA_STATE_NAME, String EDITING_USER_NAME,
			int AD_H_NODE_ID, String NIV) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
		this.PREALTA_ID = PREALTA_ID;
		this.CREATION_DATE = CREATION_DATE;
		this.CSP_ID = CSP_ID;
		this.COD_GRUPO = COD_GRUPO;
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getPREALTA_PK_ID() {
		return PREALTA_PK_ID;

	}

	public void setPREALTA_PK_ID(int PREALTA_PK_ID) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
	}

	public String getPREALTA_ID() {
		return Utiles.esNulo(PREALTA_ID);

	}

	public void setPREALTA_ID(String PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);

	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public int getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getPREALTA_STATE_NAME() {
		return Utiles.esNulo(PREALTA_STATE_NAME);

	}

	public void setPREALTA_STATE_NAME(String PREALTA_STATE_NAME) {
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);

	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;

	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	
	public boolean compare(PrealtasBean Object) throws Exception {
		if (this.getPREALTA_PK_ID() != Object.getPREALTA_PK_ID()) {
			return false;
		}
		if (!this.getPREALTA_ID().equals(Object.getPREALTA_ID())) {
			return false;
		}
		if (!this.getCREATION_DATE().equals(Object.getCREATION_DATE())) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
			return false;
		}
		if (!this.getPREALTA_STATE_NAME()
				.equals(Object.getPREALTA_STATE_NAME())) {
			return false;
		}
		if (!this.getEDITING_USER_NAME().equals(Object.getEDITING_USER_NAME())) {
			return false;
		}
		if (this.getAD_H_NODE_ID() != Object.getAD_H_NODE_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			PREALTA_PK_ID = Utiles.getParameterInt(req, "PREALTA_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			PREALTA_ID = Utiles.getParameter(req,
					"PREALTA_ID" + Utiles.esNulo(sufix));
			CREATION_DATE = Utiles.getParameter(req,
					"CREATION_DATE" + Utiles.esNulo(sufix));
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
			PREALTA_STATE_NAME = Utiles.getParameter(req, "PREALTA_STATE_NAME"
					+ Utiles.esNulo(sufix));
			EDITING_USER_NAME = Utiles.getParameter(req, "EDITING_USER_NAME"
					+ Utiles.esNulo(sufix));
			AD_H_NODE_ID = Utiles.getParameterInt(req,
					"AD_H_NODE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
