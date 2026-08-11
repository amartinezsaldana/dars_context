// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

import java.util.Date;

//import util.Utiles;
import utilities.Utiles;

public class AuditRegisterBean {

	private long AUDIT_ID;
	private long ACTION_ID;
	private long SENT_REQUEST_ID;
	private long SILC_USER_ID;
	private String AUDIT_DESC;
	private Date AUDIT_DATE_TIME;
	private long CANCEL_REQUEST_ID;
	private long GET_STATUS_REQUEST_ID;
	private String WARRANT_PROCEDURE_NUMBER;

	public AuditRegisterBean() {
	}

	public AuditRegisterBean(long AUDIT_ID, long ACTION_ID, Date AUDIT_DATE_TIME) {
		this.AUDIT_ID = AUDIT_ID;
		this.ACTION_ID = ACTION_ID;
		this.AUDIT_DATE_TIME = AUDIT_DATE_TIME;
	}

	public AuditRegisterBean(long AUDIT_ID, long ACTION_ID, long SENT_REQUEST_ID, long SILC_USER_ID, String AUDIT_DESC,
			Date AUDIT_DATE_TIME, long CANCEL_REQUEST_ID, long GET_STATUS_REQUEST_ID, String WARRANT_PROCEDURE_NUMBER) {
		this.AUDIT_ID = AUDIT_ID;
		this.ACTION_ID = ACTION_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.AUDIT_DESC = AUDIT_DESC;
		this.AUDIT_DATE_TIME = AUDIT_DATE_TIME;
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.WARRANT_PROCEDURE_NUMBER = WARRANT_PROCEDURE_NUMBER;
	}

	public long getAUDIT_ID() {
		return AUDIT_ID;

	}

	public void setAUDIT_ID(long AUDIT_ID) {
		this.AUDIT_ID = AUDIT_ID;
	}

	public long getACTION_ID() {
		return ACTION_ID;

	}

	public void setACTION_ID(long ACTION_ID) {
		this.ACTION_ID = ACTION_ID;
	}

	public long getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;

	}

	public void setSENT_REQUEST_ID(long SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public long getSILC_USER_ID() {
		return SILC_USER_ID;

	}

	public void setSILC_USER_ID(long SILC_USER_ID) {
		this.SILC_USER_ID = SILC_USER_ID;
	}

	public String getAUDIT_DESC() {
		return Utiles.esNulo(AUDIT_DESC);

	}

	public void setAUDIT_DESC(String AUDIT_DESC) {
		this.AUDIT_DESC = AUDIT_DESC;
	}

	public Date getAUDIT_DATE_TIME() {
		return AUDIT_DATE_TIME;

	}

	public void setAUDIT_DATE_TIME(Date AUDIT_DATE_TIME) {
		this.AUDIT_DATE_TIME = AUDIT_DATE_TIME;
	}

	public long getCANCEL_REQUEST_ID() {
		return CANCEL_REQUEST_ID;

	}

	public void setCANCEL_REQUEST_ID(long CANCEL_REQUEST_ID) {
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
	}

	public long getGET_STATUS_REQUEST_ID() {
		return GET_STATUS_REQUEST_ID;

	}

	public void setGET_STATUS_REQUEST_ID(long GET_STATUS_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
	}

	public String getWARRANT_PROCEDURE_NUMBER() {
		return Utiles.esNulo(WARRANT_PROCEDURE_NUMBER);

	}

	public void setWARRANT_PROCEDURE_NUMBER(String WARRANT_PROCEDURE_NUMBER) {
		this.WARRANT_PROCEDURE_NUMBER = WARRANT_PROCEDURE_NUMBER;
	}

	public boolean compare(AuditRegisterBean Object) throws Exception {
		if (this.getAUDIT_ID() != Object.getAUDIT_ID()) {
			return false;
		}
		if (this.getACTION_ID() != Object.getACTION_ID()) {
			return false;
		}
		if (this.getSENT_REQUEST_ID() != Object.getSENT_REQUEST_ID()) {
			return false;
		}
		if (this.getSILC_USER_ID() != Object.getSILC_USER_ID()) {
			return false;
		}
		if (!this.getAUDIT_DESC().equals(Object.getAUDIT_DESC())) {
			return false;
		}
		if (this.getCANCEL_REQUEST_ID() != Object.getCANCEL_REQUEST_ID()) {
			return false;
		}
		if (this.getGET_STATUS_REQUEST_ID() != Object.getGET_STATUS_REQUEST_ID()) {
			return false;
		}
		if (!this.getWARRANT_PROCEDURE_NUMBER().equals(Object.getWARRANT_PROCEDURE_NUMBER())) {
			return false;
		}
		return true;
	}

}
