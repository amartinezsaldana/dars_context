// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

import java.util.Date;

//import util.Utiles;
import utilities.Utiles;

public class AccessLogBean {

	private long ACCESS_LOG_ID;
	private long SILC_USER_ID;
	private String ACCESS_IP;
	private Date ACCESS_DATE_TIME;

	public AccessLogBean() {
	}

	public AccessLogBean(long ACCESS_LOG_ID, long SILC_USER_ID, Date ACCESS_DATE_TIME) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public AccessLogBean(long ACCESS_LOG_ID, long SILC_USER_ID, String ACCESS_IP, Date ACCESS_DATE_TIME) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.ACCESS_IP = ACCESS_IP;
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public long getACCESS_LOG_ID() {
		return ACCESS_LOG_ID;

	}

	public void setACCESS_LOG_ID(long ACCESS_LOG_ID) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
	}

	public long getSILC_USER_ID() {
		return SILC_USER_ID;

	}

	public void setSILC_USER_ID(long SILC_USER_ID) {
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

}
