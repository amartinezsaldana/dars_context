// Generated 27-nov-2019 17:51:43 by Hibernate Tools 4.0.1.Final
package hibernateLecBeans;

import java.util.Date;

//import util.Utiles;
import utilities.Utiles;

public class V001LecrimRequestsBean {

	private long LC003_ID;
	private String LC003_LEC_NUMBER;
	private long LC003_HI_STATE_ID;
	private Date LC003_CREATION_DATE;
	private long LC003_FLOW_STATE_ID;
	private Date LC003_START_DATE;
	private Date LC003_END_DATE;
	private long LC003_IS_DELETED;
	private long LC003_AD_H_NODE_ID;
	private long LC002_ID;
	private String LC002_OFICIO_XML_ID;
	private String LC002_PROC_NUMBER;
	private String LC019_IN_FIELD_VALUE;
	private String LC019_IN_FIELD_SHOW;
	private String CSP_SHOW;
	private String COD_H_NODE_STR;
	private String IN_FIELD_TYPE_VALUE;
	private long PRIORITY_ID;
	private String PRIORITY_DESC;
	private String USER_CODE;
	private String HI_STATE_SHOW;
	private String FLOW_STATE_SHOW;

	public V001LecrimRequestsBean() {
	}

	public V001LecrimRequestsBean(long LC003_ID, long LC003_HI_STATE_ID, long LC003_FLOW_STATE_ID,
			long LC003_AD_H_NODE_ID, long LC002_ID, String COD_H_NODE_STR, String IN_FIELD_TYPE_VALUE, long PRIORITY_ID,
			String PRIORITY_DESC, String USER_CODE, String HI_STATE_SHOW, String FLOW_STATE_SHOW) {
		this.LC003_ID = LC003_ID;
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
		this.LC002_ID = LC002_ID;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
		this.PRIORITY_ID = PRIORITY_ID;
		this.PRIORITY_DESC = PRIORITY_DESC;
		this.USER_CODE = USER_CODE;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
	}

	public V001LecrimRequestsBean(long LC003_ID, String LC003_LEC_NUMBER, long LC003_HI_STATE_ID,
			Date LC003_CREATION_DATE, long LC003_FLOW_STATE_ID, Date LC003_START_DATE, Date LC003_END_DATE,
			long LC003_IS_DELETED, long LC003_AD_H_NODE_ID, long LC002_ID, String LC002_OFICIO_XML_ID,
			String LC002_PROC_NUMBER, String LC019_IN_FIELD_VALUE, String LC019_IN_FIELD_SHOW, String CSP_SHOW,
			String COD_H_NODE_STR, String IN_FIELD_TYPE_VALUE, long PRIORITY_ID, String PRIORITY_DESC, String USER_CODE,
			String HI_STATE_SHOW, String FLOW_STATE_SHOW) {
		this.LC003_ID = LC003_ID;
		this.LC003_LEC_NUMBER = LC003_LEC_NUMBER;
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
		this.LC003_CREATION_DATE = LC003_CREATION_DATE;
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
		this.LC003_START_DATE = LC003_START_DATE;
		this.LC003_END_DATE = LC003_END_DATE;
		this.LC003_IS_DELETED = LC003_IS_DELETED;
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
		this.LC002_ID = LC002_ID;
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
		this.LC019_IN_FIELD_VALUE = LC019_IN_FIELD_VALUE;
		this.LC019_IN_FIELD_SHOW = LC019_IN_FIELD_SHOW;
		this.CSP_SHOW = CSP_SHOW;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
		this.PRIORITY_ID = PRIORITY_ID;
		this.PRIORITY_DESC = PRIORITY_DESC;
		this.USER_CODE = USER_CODE;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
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

	public long getLC003_HI_STATE_ID() {
		return LC003_HI_STATE_ID;

	}

	public void setLC003_HI_STATE_ID(long LC003_HI_STATE_ID) {
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
	}

	public Date getLC003_CREATION_DATE() {
		return LC003_CREATION_DATE;

	}

	public void setLC003_CREATION_DATE(Date LC003_CREATION_DATE) {
		this.LC003_CREATION_DATE = LC003_CREATION_DATE;
	}

	public long getLC003_FLOW_STATE_ID() {
		return LC003_FLOW_STATE_ID;

	}

	public void setLC003_FLOW_STATE_ID(long LC003_FLOW_STATE_ID) {
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
	}

	public Date getLC003_START_DATE() {
		return LC003_START_DATE;

	}

	public void setLC003_START_DATE(Date LC003_START_DATE) {
		this.LC003_START_DATE = LC003_START_DATE;
	}

	public Date getLC003_END_DATE() {
		return LC003_END_DATE;

	}

	public void setLC003_END_DATE(Date LC003_END_DATE) {
		this.LC003_END_DATE = LC003_END_DATE;
	}

	public long getLC003_IS_DELETED() {
		return LC003_IS_DELETED;

	}

	public void setLC003_IS_DELETED(long LC003_IS_DELETED) {
		this.LC003_IS_DELETED = LC003_IS_DELETED;
	}

	public long getLC003_AD_H_NODE_ID() {
		return LC003_AD_H_NODE_ID;

	}

	public void setLC003_AD_H_NODE_ID(long LC003_AD_H_NODE_ID) {
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
	}

	public long getLC002_ID() {
		return LC002_ID;

	}

	public void setLC002_ID(long LC002_ID) {
		this.LC002_ID = LC002_ID;
	}

	public String getLC002_OFICIO_XML_ID() {
		return Utiles.esNulo(LC002_OFICIO_XML_ID);

	}

	public void setLC002_OFICIO_XML_ID(String LC002_OFICIO_XML_ID) {
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
	}

	public String getLC002_PROC_NUMBER() {
		return Utiles.esNulo(LC002_PROC_NUMBER);

	}

	public void setLC002_PROC_NUMBER(String LC002_PROC_NUMBER) {
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
	}

	public String getLC019_IN_FIELD_VALUE() {
		return Utiles.esNulo(LC019_IN_FIELD_VALUE);

	}

	public void setLC019_IN_FIELD_VALUE(String LC019_IN_FIELD_VALUE) {
		this.LC019_IN_FIELD_VALUE = LC019_IN_FIELD_VALUE;
	}

	public String getLC019_IN_FIELD_SHOW() {
		return Utiles.esNulo(LC019_IN_FIELD_SHOW);

	}

	public void setLC019_IN_FIELD_SHOW(String LC019_IN_FIELD_SHOW) {
		this.LC019_IN_FIELD_SHOW = LC019_IN_FIELD_SHOW;
	}

	public String getCSP_SHOW() {
		return Utiles.esNulo(CSP_SHOW);

	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}

	public String getCOD_H_NODE_STR() {
		return Utiles.esNulo(COD_H_NODE_STR);

	}

	public void setCOD_H_NODE_STR(String COD_H_NODE_STR) {
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public String getIN_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(IN_FIELD_TYPE_VALUE);

	}

	public void setIN_FIELD_TYPE_VALUE(String IN_FIELD_TYPE_VALUE) {
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	}

	public long getPRIORITY_ID() {
		return PRIORITY_ID;

	}

	public void setPRIORITY_ID(long PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public String getPRIORITY_DESC() {
		return Utiles.esNulo(PRIORITY_DESC);

	}

	public void setPRIORITY_DESC(String PRIORITY_DESC) {
		this.PRIORITY_DESC = PRIORITY_DESC;
	}

	public String getUSER_CODE() {
		return Utiles.esNulo(USER_CODE);

	}

	public void setUSER_CODE(String USER_CODE) {
		this.USER_CODE = USER_CODE;
	}

	public String getHI_STATE_SHOW() {
		return Utiles.esNulo(HI_STATE_SHOW);

	}

	public void setHI_STATE_SHOW(String HI_STATE_SHOW) {
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public String getFLOW_STATE_SHOW() {
		return Utiles.esNulo(FLOW_STATE_SHOW);

	}

	public void setFLOW_STATE_SHOW(String FLOW_STATE_SHOW) {
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
	}

	public boolean compare(V001LecrimRequestsBean Object) throws Exception {
		if (this.getLC003_ID() != Object.getLC003_ID()) {
			return false;
		}
		if (!this.getLC003_LEC_NUMBER().equals(Object.getLC003_LEC_NUMBER())) {
			return false;
		}
		if (this.getLC003_HI_STATE_ID() != Object.getLC003_HI_STATE_ID()) {
			return false;
		}
		if (this.getLC003_FLOW_STATE_ID() != Object.getLC003_FLOW_STATE_ID()) {
			return false;
		}
		if (this.getLC003_IS_DELETED() != Object.getLC003_IS_DELETED()) {
			return false;
		}
		if (this.getLC003_AD_H_NODE_ID() != Object.getLC003_AD_H_NODE_ID()) {
			return false;
		}
		if (this.getLC002_ID() != Object.getLC002_ID()) {
			return false;
		}
		if (!this.getLC002_OFICIO_XML_ID().equals(Object.getLC002_OFICIO_XML_ID())) {
			return false;
		}
		if (!this.getLC002_PROC_NUMBER().equals(Object.getLC002_PROC_NUMBER())) {
			return false;
		}
		if (!this.getLC019_IN_FIELD_VALUE().equals(Object.getLC019_IN_FIELD_VALUE())) {
			return false;
		}
		if (!this.getLC019_IN_FIELD_SHOW().equals(Object.getLC019_IN_FIELD_SHOW())) {
			return false;
		}
		if (!this.getCSP_SHOW().equals(Object.getCSP_SHOW())) {
			return false;
		}
		if (!this.getCOD_H_NODE_STR().equals(Object.getCOD_H_NODE_STR())) {
			return false;
		}
		if (!this.getIN_FIELD_TYPE_VALUE().equals(Object.getIN_FIELD_TYPE_VALUE())) {
			return false;
		}
		if (this.getPRIORITY_ID() != Object.getPRIORITY_ID()) {
			return false;
		}
		if (!this.getPRIORITY_DESC().equals(Object.getPRIORITY_DESC())) {
			return false;
		}
		if (!this.getUSER_CODE().equals(Object.getUSER_CODE())) {
			return false;
		}
		if (!this.getHI_STATE_SHOW().equals(Object.getHI_STATE_SHOW())) {
			return false;
		}
		if (!this.getFLOW_STATE_SHOW().equals(Object.getFLOW_STATE_SHOW())) {
			return false;
		}
		return true;
	}

}
