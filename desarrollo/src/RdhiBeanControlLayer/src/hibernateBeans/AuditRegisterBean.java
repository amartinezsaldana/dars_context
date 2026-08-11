// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AuditRegisterBean {

	private int AUDIT_ID;
	private int ACTION_ID;
	private int SENT_REQUEST_ID;
	private int SILC_USER_ID;
	private String AUDIT_DESC;
	private Date AUDIT_DATE_TIME;
	private int CANCEL_REQUEST_ID;
	private int GET_STATUS_REQUEST_ID;
	private String WARRANT_PROCEDURE_NUMBER;

	public AuditRegisterBean() {
	}

	public AuditRegisterBean(int AUDIT_ID, int ACTION_ID, Date AUDIT_DATE_TIME) {
		this.AUDIT_ID = AUDIT_ID;
		this.ACTION_ID = ACTION_ID;
		this.AUDIT_DATE_TIME = AUDIT_DATE_TIME;
	}

	public AuditRegisterBean(int AUDIT_ID, int ACTION_ID, int SENT_REQUEST_ID,
			int SILC_USER_ID, String AUDIT_DESC, Date AUDIT_DATE_TIME,
			int CANCEL_REQUEST_ID, int GET_STATUS_REQUEST_ID,
			String WARRANT_PROCEDURE_NUMBER) {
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

	public int getAUDIT_ID() {
		return AUDIT_ID;

	}

	public void setAUDIT_ID(int AUDIT_ID) {
		this.AUDIT_ID = AUDIT_ID;
	}

	public int getACTION_ID() {
		return ACTION_ID;

	}

	public void setACTION_ID(int ACTION_ID) {
		this.ACTION_ID = ACTION_ID;
	}

	public int getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;

	}

	public void setSENT_REQUEST_ID(int SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public int getSILC_USER_ID() {
		return SILC_USER_ID;

	}

	public void setSILC_USER_ID(int SILC_USER_ID) {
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

	public int getCANCEL_REQUEST_ID() {
		return CANCEL_REQUEST_ID;

	}

	public void setCANCEL_REQUEST_ID(int CANCEL_REQUEST_ID) {
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
	}

	public int getGET_STATUS_REQUEST_ID() {
		return GET_STATUS_REQUEST_ID;

	}

	public void setGET_STATUS_REQUEST_ID(int GET_STATUS_REQUEST_ID) {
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
		if (this.getGET_STATUS_REQUEST_ID() != Object
				.getGET_STATUS_REQUEST_ID()) {
			return false;
		}
		if (!this.getWARRANT_PROCEDURE_NUMBER().equals(
				Object.getWARRANT_PROCEDURE_NUMBER())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AUDIT_ID = Utiles.getParameterInt(req,
					"AUDIT_ID" + Utiles.esNulo(sufix), 0);
			ACTION_ID = Utiles.getParameterInt(req,
					"ACTION_ID" + Utiles.esNulo(sufix), 0);
			SENT_REQUEST_ID = Utiles.getParameterInt(req, "SENT_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			SILC_USER_ID = Utiles.getParameterInt(req,
					"SILC_USER_ID" + Utiles.esNulo(sufix), 0);
			AUDIT_DESC = Utiles.getParameter(req,
					"AUDIT_DESC" + Utiles.esNulo(sufix));
			AUDIT_DATE_TIME = Utiles.getParameterDate(req, "AUDIT_DATE_TIME"
					+ Utiles.esNulo(sufix));
			CANCEL_REQUEST_ID = Utiles.getParameterInt(req, "CANCEL_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			GET_STATUS_REQUEST_ID = Utiles.getParameterInt(req,
					"GET_STATUS_REQUEST_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_PROCEDURE_NUMBER = Utiles.getParameter(req,
					"WARRANT_PROCEDURE_NUMBER" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
