// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AccessLogBean {

	private int ACCESS_LOG_ID;
	private int SILC_USER_ID;
	private String ACCESS_IP;
	private Date ACCESS_DATE_TIME;

	public AccessLogBean() {
	}

	public AccessLogBean(int ACCESS_LOG_ID, int SILC_USER_ID,
			Date ACCESS_DATE_TIME) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public AccessLogBean(int ACCESS_LOG_ID, int SILC_USER_ID, String ACCESS_IP,
			Date ACCESS_DATE_TIME) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.ACCESS_IP = ACCESS_IP;
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public int getACCESS_LOG_ID() {
		return ACCESS_LOG_ID;

	}

	public void setACCESS_LOG_ID(int ACCESS_LOG_ID) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
	}

	public int getSILC_USER_ID() {
		return SILC_USER_ID;

	}

	public void setSILC_USER_ID(int SILC_USER_ID) {
		this.SILC_USER_ID = SILC_USER_ID;
	}

	public String getACCESS_IP() {
		return Utiles.esNulo(ACCESS_IP);

	}

	public void setACCESS_IP(String ACCESS_IP) {
		this.ACCESS_IP = ACCESS_IP;
	}

	public Date getACCESS_DATE_TIME() {
		return ACCESS_DATE_TIME;

	}

	public void setACCESS_DATE_TIME(Date ACCESS_DATE_TIME) {
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public boolean compare(AccessLogBean Object) throws Exception {
		if (this.getACCESS_LOG_ID() != Object.getACCESS_LOG_ID()) {
			return false;
		}
		if (this.getSILC_USER_ID() != Object.getSILC_USER_ID()) {
			return false;
		}
		if (!this.getACCESS_IP().equals(Object.getACCESS_IP())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ACCESS_LOG_ID = Utiles.getParameterInt(req, "ACCESS_LOG_ID"
					+ Utiles.esNulo(sufix), 0);
			SILC_USER_ID = Utiles.getParameterInt(req,
					"SILC_USER_ID" + Utiles.esNulo(sufix), 0);
			ACCESS_IP = Utiles.getParameter(req,
					"ACCESS_IP" + Utiles.esNulo(sufix));
			ACCESS_DATE_TIME = Utiles.getParameterDate(req, "ACCESS_DATE_TIME"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
