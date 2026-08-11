// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

import java.sql.Timestamp;
import java.util.Date;

//import util.Utiles;
import utilities.Utiles;

public class Lc003RequestsBean {

	private long LC003_ID;
	private String LC003_LEC_NUMBER;
	private long LC003_LC002_ID;
	private Timestamp LC003_CREATION_DATE;
	private Timestamp LC003_MODIFICATION_DATE;
	private Timestamp LC003_START_DATE;
	private Timestamp LC003_END_DATE;
	private long LC003_HI_STATE_ID;
	private long LC003_FLOW_STATE_ID;
	private long LC003_LC009_ID;
	private long LC003_AD_H_NODE_ID;
	private long LC003_CREATE_USER;
	private String LC003_EDITING_USER;
	private long LC003_IS_DELETED;
	private Date LC003_LC002_DATE;
	private long LC003_PRIORITY_ID;
	private long LC003_CO001_ID;

	public Lc003RequestsBean() {
	}

	public Lc003RequestsBean(long LC003_ID, long LC003_LC002_ID, long LC003_HI_STATE_ID, long LC003_FLOW_STATE_ID,
			long LC003_LC009_ID, long LC003_AD_H_NODE_ID, long LC003_CREATE_USER, Date LC003_LC002_DATE,
			long LC003_PRIORITY_ID, long LC003_CO001_ID) {
		this.LC003_ID = LC003_ID;
		this.LC003_LC002_ID = LC003_LC002_ID;
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
		this.LC003_LC009_ID = LC003_LC009_ID;
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
		this.LC003_CREATE_USER = LC003_CREATE_USER;
		this.LC003_LC002_DATE = LC003_LC002_DATE;
		this.LC003_PRIORITY_ID = LC003_PRIORITY_ID;
		this.LC003_CO001_ID = LC003_CO001_ID;
	}

	public Lc003RequestsBean(long LC003_ID, String LC003_LEC_NUMBER, long LC003_LC002_ID, Timestamp LC003_CREATION_DATE,
			Timestamp LC003_MODIFICATION_DATE, Timestamp LC003_START_DATE, Timestamp LC003_END_DATE,
			long LC003_HI_STATE_ID, long LC003_FLOW_STATE_ID, long LC003_LC009_ID, long LC003_AD_H_NODE_ID,
			long LC003_CREATE_USER, String LC003_EDITING_USER, long LC003_IS_DELETED, Date LC003_LC002_DATE,
			long LC003_PRIORITY_ID, long LC003_CO001_ID) {
		this.LC003_ID = LC003_ID;
		this.LC003_LEC_NUMBER = LC003_LEC_NUMBER;
		this.LC003_LC002_ID = LC003_LC002_ID;
		this.LC003_CREATION_DATE = LC003_CREATION_DATE;
		this.LC003_MODIFICATION_DATE = LC003_MODIFICATION_DATE;
		this.LC003_START_DATE = LC003_START_DATE;
		this.LC003_END_DATE = LC003_END_DATE;
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
		this.LC003_LC009_ID = LC003_LC009_ID;
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
		this.LC003_CREATE_USER = LC003_CREATE_USER;
		this.LC003_EDITING_USER = LC003_EDITING_USER;
		this.LC003_IS_DELETED = LC003_IS_DELETED;
		this.LC003_LC002_DATE = LC003_LC002_DATE;
		this.LC003_PRIORITY_ID = LC003_PRIORITY_ID;
		this.LC003_CO001_ID = LC003_CO001_ID;
	}

	public long getLC003_ID() {
		return LC003_ID;

	}

	public void setLC003_ID(long LC003_ID) {
		this.LC003_ID = LC003_ID;
	}

	public String getLC003_LEC_NUMBER() {
		return Utiles.esNulo(LC003_LEC_NUMBER);

	}

	public void setLC003_LEC_NUMBER(String LC003_LEC_NUMBER) {
		this.LC003_LEC_NUMBER = LC003_LEC_NUMBER;
	}

	public long getLC003_LC002_ID() {
		return LC003_LC002_ID;

	}

	public void setLC003_LC002_ID(long LC003_LC002_ID) {
		this.LC003_LC002_ID = LC003_LC002_ID;
	}

	public Timestamp getLC003_CREATION_DATE() {
		return LC003_CREATION_DATE;

	}

	public void setLC003_CREATION_DATE(Timestamp LC003_CREATION_DATE) {
		this.LC003_CREATION_DATE = LC003_CREATION_DATE;
	}

	public Timestamp getLC003_MODIFICATION_DATE() {
		return LC003_MODIFICATION_DATE;

	}

	public void setLC003_MODIFICATION_DATE(Timestamp LC003_MODIFICATION_DATE) {
		this.LC003_MODIFICATION_DATE = LC003_MODIFICATION_DATE;
	}

	public Timestamp getLC003_START_DATE() {
		return LC003_START_DATE;

	}

	public void setLC003_START_DATE(Timestamp LC003_START_DATE) {
		this.LC003_START_DATE = LC003_START_DATE;
	}

	public Timestamp getLC003_END_DATE() {
		return LC003_END_DATE;

	}

	public void setLC003_END_DATE(Timestamp LC003_END_DATE) {
		this.LC003_END_DATE = LC003_END_DATE;
	}

	public long getLC003_HI_STATE_ID() {
		return LC003_HI_STATE_ID;

	}

	public void setLC003_HI_STATE_ID(long LC003_HI_STATE_ID) {
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
	}

	public long getLC003_FLOW_STATE_ID() {
		return LC003_FLOW_STATE_ID;

	}

	public void setLC003_FLOW_STATE_ID(long LC003_FLOW_STATE_ID) {
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
	}

	public long getLC003_LC009_ID() {
		return LC003_LC009_ID;

	}

	public void setLC003_LC009_ID(long LC003_LC009_ID) {
		this.LC003_LC009_ID = LC003_LC009_ID;
	}

	public long getLC003_AD_H_NODE_ID() {
		return LC003_AD_H_NODE_ID;

	}

	public void setLC003_AD_H_NODE_ID(long LC003_AD_H_NODE_ID) {
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
	}

	public long getLC003_CREATE_USER() {
		return LC003_CREATE_USER;

	}

	public void setLC003_CREATE_USER(long LC003_CREATE_USER) {
		this.LC003_CREATE_USER = LC003_CREATE_USER;
	}

	public String getLC003_EDITING_USER() {
		return Utiles.esNulo(LC003_EDITING_USER);

	}

	public void setLC003_EDITING_USER(String LC003_EDITING_USER) {
		this.LC003_EDITING_USER = LC003_EDITING_USER;
	}

	public long getLC003_IS_DELETED() {
		return LC003_IS_DELETED;

	}

	public void setLC003_IS_DELETED(long LC003_IS_DELETED) {
		this.LC003_IS_DELETED = LC003_IS_DELETED;
	}

	public Date getLC003_LC002_DATE() {
		return LC003_LC002_DATE;

	}

	public void setLC003_LC002_DATE(Date LC003_LC002_DATE) {
		this.LC003_LC002_DATE = LC003_LC002_DATE;
	}

	public long getLC003_PRIORITY_ID() {
		return LC003_PRIORITY_ID;

	}

	public void setLC003_PRIORITY_ID(long LC003_PRIORITY_ID) {
		this.LC003_PRIORITY_ID = LC003_PRIORITY_ID;
	}

	public long getLC003_CO001_ID() {
		return LC003_CO001_ID;

	}

	public void setLC003_CO001_ID(long LC003_CO001_ID) {
		this.LC003_CO001_ID = LC003_CO001_ID;
	}

	public boolean compare(Lc003RequestsBean Object) throws Exception {
		if (this.getLC003_ID() != Object.getLC003_ID()) {
			return false;
		}
		if (!this.getLC003_LEC_NUMBER().equals(Object.getLC003_LEC_NUMBER())) {
			return false;
		}
		if (this.getLC003_LC002_ID() != Object.getLC003_LC002_ID()) {
			return false;
		}
		if (this.getLC003_HI_STATE_ID() != Object.getLC003_HI_STATE_ID()) {
			return false;
		}
		if (this.getLC003_FLOW_STATE_ID() != Object.getLC003_FLOW_STATE_ID()) {
			return false;
		}
		if (this.getLC003_LC009_ID() != Object.getLC003_LC009_ID()) {
			return false;
		}
		if (this.getLC003_AD_H_NODE_ID() != Object.getLC003_AD_H_NODE_ID()) {
			return false;
		}
		if (this.getLC003_CREATE_USER() != Object.getLC003_CREATE_USER()) {
			return false;
		}
		if (!this.getLC003_EDITING_USER().equals(Object.getLC003_EDITING_USER())) {
			return false;
		}
		if (this.getLC003_IS_DELETED() != Object.getLC003_IS_DELETED()) {
			return false;
		}
		if (this.getLC003_PRIORITY_ID() != Object.getLC003_PRIORITY_ID()) {
			return false;
		}
		if (this.getLC003_CO001_ID() != Object.getLC003_CO001_ID()) {
			return false;
		}
		return true;
	}

}
