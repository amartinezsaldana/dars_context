// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class DataHeadersBean {

	private int DATA_HEADER_ID;
	private String TIMESTAMP;
	private int COUNTRY_ID;
	private String REQUEST_NUMBER;
	private int CSP_ID;
	private int WARRANT_ID;

	public DataHeadersBean() {
	}

	public DataHeadersBean(int DATA_HEADER_ID, int COUNTRY_ID, int CSP_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.CSP_ID = CSP_ID;
	}

	public DataHeadersBean(int DATA_HEADER_ID, int COUNTRY_ID,
			String REQUEST_NUMBER, int CSP_ID, int WARRANT_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.REQUEST_NUMBER = REQUEST_NUMBER;
		this.CSP_ID = CSP_ID;
		this.WARRANT_ID = WARRANT_ID;
	}

	public int getDATA_HEADER_ID() {
		return DATA_HEADER_ID;

	}

	public void setDATA_HEADER_ID(int DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public String getTIMESTAMP() {
		return Utiles.esNulo(TIMESTAMP);

	}

	public void setTIMESTAMP(String TIMESTAMP) {
		this.TIMESTAMP = TIMESTAMP;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getREQUEST_NUMBER() {
		return Utiles.esNulo(REQUEST_NUMBER);

	}

	public void setREQUEST_NUMBER(String REQUEST_NUMBER) {
		this.REQUEST_NUMBER = REQUEST_NUMBER;
	}

	public int getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;

	}

	public void setWARRANT_ID(int WARRANT_ID) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			DATA_HEADER_ID = Utiles.getParameterInt(req, "DATA_HEADER_ID"
					+ Utiles.esNulo(sufix), 0);
			TIMESTAMP = Utiles.getParameter(req,
					"TIMESTAMP" + Utiles.esNulo(sufix));
			COUNTRY_ID = Utiles.getParameterInt(req,
					"COUNTRY_ID" + Utiles.esNulo(sufix), 0);
			REQUEST_NUMBER = Utiles.getParameter(req,
					"REQUEST_NUMBER" + Utiles.esNulo(sufix));
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_ID = Utiles.getParameterInt(req,
					"WARRANT_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
