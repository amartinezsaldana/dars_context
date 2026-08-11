// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class DiligenciasPreviasBean {

	private long DILIG_PREV_ID;
	private String DILIG_PREV_NAME;
	private String COD_GRUPO;
	private long YEAR;
	private long AD_H_NODE_ID;

	public DiligenciasPreviasBean() {
	}

	public DiligenciasPreviasBean(long DILIG_PREV_ID, String DILIG_PREV_NAME) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}

	public DiligenciasPreviasBean(long DILIG_PREV_ID, String DILIG_PREV_NAME, String COD_GRUPO, long YEAR,
			long AD_H_NODE_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
		this.COD_GRUPO = COD_GRUPO;
		this.YEAR = YEAR;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public long getDILIG_PREV_ID() {
		return DILIG_PREV_ID;

	}

	public void setDILIG_PREV_ID(long DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public String getDILIG_PREV_NAME() {
		return Utiles.esNulo(DILIG_PREV_NAME);

	}

	public void setDILIG_PREV_NAME(String DILIG_PREV_NAME) {
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public long getYEAR() {
		return YEAR;

	}

	public void setYEAR(long YEAR) {
		this.YEAR = YEAR;
	}

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;

	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public boolean compare(DiligenciasPreviasBean Object) throws Exception {
		if (this.getDILIG_PREV_ID() != Object.getDILIG_PREV_ID()) {
			return false;
		}
		if (!this.getDILIG_PREV_NAME().equals(Object.getDILIG_PREV_NAME())) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
			return false;
		}
		if (this.getYEAR() != Object.getYEAR()) {
			return false;
		}
		if (this.getAD_H_NODE_ID() != Object.getAD_H_NODE_ID()) {
			return false;
		}
		return true;
	}

}
