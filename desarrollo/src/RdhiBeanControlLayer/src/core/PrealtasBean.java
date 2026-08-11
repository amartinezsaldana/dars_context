// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class PrealtasBean {

	private long PREALTA_PK_ID;
	private String PREALTA_ID;
	private String CREATION_DATE;
	private long CSP_ID;
	private String COD_GRUPO;
	private String PREALTA_STATE_NAME;
	private String EDITING_USER_NAME;
	private long AD_H_NODE_ID;

	public PrealtasBean() {
	}

	public PrealtasBean(long PREALTA_PK_ID, String PREALTA_ID, String CREATION_DATE) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
		this.PREALTA_ID = PREALTA_ID;
		this.CREATION_DATE = CREATION_DATE;
	}

	public PrealtasBean(long PREALTA_PK_ID, String PREALTA_ID, String CREATION_DATE, long CSP_ID, String COD_GRUPO,
			String PREALTA_STATE_NAME, String EDITING_USER_NAME, long AD_H_NODE_ID) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
		this.PREALTA_ID = PREALTA_ID;
		this.CREATION_DATE = CREATION_DATE;
		this.CSP_ID = CSP_ID;
		this.COD_GRUPO = COD_GRUPO;
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public long getPREALTA_PK_ID() {
		return PREALTA_PK_ID;

	}

	public void setPREALTA_PK_ID(long PREALTA_PK_ID) {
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

	public long getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(long CSP_ID) {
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

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;

	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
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
		if (!this.getPREALTA_STATE_NAME().equals(Object.getPREALTA_STATE_NAME())) {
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

}
