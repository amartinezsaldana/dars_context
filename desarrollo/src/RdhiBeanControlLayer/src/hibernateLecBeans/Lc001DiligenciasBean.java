// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

import java.util.Date;

//import util.Utiles;
import utilities.Utiles;

public class Lc001DiligenciasBean {

	private long LC001_ID;
	private String LC001_DIL_PREV_CODE;
	private long LC001_YEAR;
	private long LC001_AD_H_NODE_ID;
	private Date LC001_CREATION_DATE;
	private long LC001_LC024_ID;

	public Lc001DiligenciasBean() {
	}

	public Lc001DiligenciasBean(long LC001_ID, String LC001_DIL_PREV_CODE, long LC001_YEAR, long LC001_AD_H_NODE_ID,
			Date LC001_CREATION_DATE, long LC001_LC024_ID) {
		this.LC001_ID = LC001_ID;
		this.LC001_DIL_PREV_CODE = LC001_DIL_PREV_CODE;
		this.LC001_YEAR = LC001_YEAR;
		this.LC001_AD_H_NODE_ID = LC001_AD_H_NODE_ID;
		this.LC001_CREATION_DATE = LC001_CREATION_DATE;
		this.LC001_LC024_ID = LC001_LC024_ID;
	}

	public long getLC001_ID() {
		return LC001_ID;

	}

	public void setLC001_ID(long LC001_ID) {
		this.LC001_ID = LC001_ID;
	}

	public String getLC001_DIL_PREV_CODE() {
		return Utiles.esNulo(LC001_DIL_PREV_CODE);

	}

	public void setLC001_DIL_PREV_CODE(String LC001_DIL_PREV_CODE) {
		this.LC001_DIL_PREV_CODE = LC001_DIL_PREV_CODE;
	}

	public long getLC001_YEAR() {
		return LC001_YEAR;

	}

	public void setLC001_YEAR(long LC001_YEAR) {
		this.LC001_YEAR = LC001_YEAR;
	}

	public long getLC001_AD_H_NODE_ID() {
		return LC001_AD_H_NODE_ID;

	}

	public void setLC001_AD_H_NODE_ID(long LC001_AD_H_NODE_ID) {
		this.LC001_AD_H_NODE_ID = LC001_AD_H_NODE_ID;
	}

	public Date getLC001_CREATION_DATE() {
		return LC001_CREATION_DATE;

	}

	public void setLC001_CREATION_DATE(Date LC001_CREATION_DATE) {
		this.LC001_CREATION_DATE = LC001_CREATION_DATE;
	}

	public long getLC001_LC024_ID() {
		return LC001_LC024_ID;

	}

	public void setLC001_LC024_ID(long LC001_LC024_ID) {
		this.LC001_LC024_ID = LC001_LC024_ID;
	}

	public boolean compare(Lc001DiligenciasBean Object) throws Exception {
		if (this.getLC001_ID() != Object.getLC001_ID()) {
			return false;
		}
		if (!this.getLC001_DIL_PREV_CODE().equals(Object.getLC001_DIL_PREV_CODE())) {
			return false;
		}
		if (this.getLC001_YEAR() != Object.getLC001_YEAR()) {
			return false;
		}
		if (this.getLC001_AD_H_NODE_ID() != Object.getLC001_AD_H_NODE_ID()) {
			return false;
		}
		if (this.getLC001_LC024_ID() != Object.getLC001_LC024_ID()) {
			return false;
		}
		return true;
	}

}
