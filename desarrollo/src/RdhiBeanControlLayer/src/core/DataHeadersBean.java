// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class DataHeadersBean {

	private long DATA_HEADER_ID;
	private String TIMESTAMP;
	private long COUNTRY_ID;
	private String REQUEST_NUMBER;
	private long CSP_ID;
	private long WARRANT_ID;

	public DataHeadersBean() {
	}

	public DataHeadersBean(long DATA_HEADER_ID, long COUNTRY_ID, long CSP_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.CSP_ID = CSP_ID;
	}

	public DataHeadersBean(long DATA_HEADER_ID, long COUNTRY_ID, String REQUEST_NUMBER, long CSP_ID, long WARRANT_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.REQUEST_NUMBER = REQUEST_NUMBER;
		this.CSP_ID = CSP_ID;
		this.WARRANT_ID = WARRANT_ID;
	}

	public long getDATA_HEADER_ID() {
		return DATA_HEADER_ID;

	}

	public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public String getTIMESTAMP() {
		return Utiles.esNulo(TIMESTAMP);

	}

	public void setTIMESTAMP(String TIMESTAMP) {
		this.TIMESTAMP = TIMESTAMP;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getREQUEST_NUMBER() {
		return Utiles.esNulo(REQUEST_NUMBER);

	}

	public void setREQUEST_NUMBER(String REQUEST_NUMBER) {
		this.REQUEST_NUMBER = REQUEST_NUMBER;
	}

	public long getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getWARRANT_ID() {
		return WARRANT_ID;

	}

	public void setWARRANT_ID(long WARRANT_ID) {
		this.WARRANT_ID = WARRANT_ID;
	}

	public boolean compare(DataHeadersBean Object) throws Exception {
		if (this.getDATA_HEADER_ID() != Object.getDATA_HEADER_ID()) {
			return false;
		}
		if (!this.getTIMESTAMP().equals(Object.getTIMESTAMP())) {
			return false;
		}
		if (this.getCOUNTRY_ID() != Object.getCOUNTRY_ID()) {
			return false;
		}
		if (!this.getREQUEST_NUMBER().equals(Object.getREQUEST_NUMBER())) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (this.getWARRANT_ID() != Object.getWARRANT_ID()) {
			return false;
		}
		return true;
	}

}
