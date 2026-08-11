// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CountriesBean {

	private int COUNTRY_ID;
	private String COUNTRY_CODE;
	private String COUNTRY_NAME;
	private String PHONE_CODE;

	public CountriesBean() {
	}

	public CountriesBean(int COUNTRY_ID, String COUNTRY_CODE,
			String COUNTRY_NAME) {
		this.COUNTRY_ID = COUNTRY_ID;
		this.COUNTRY_CODE = COUNTRY_CODE;
		this.COUNTRY_NAME = COUNTRY_NAME;
	}

	public CountriesBean(int COUNTRY_ID, String COUNTRY_CODE,
			String COUNTRY_NAME, String PHONE_CODE) {
		this.COUNTRY_ID = COUNTRY_ID;
		this.COUNTRY_CODE = COUNTRY_CODE;
		this.COUNTRY_NAME = COUNTRY_NAME;
		this.PHONE_CODE = PHONE_CODE;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getCOUNTRY_CODE() {
		return Utiles.esNulo(COUNTRY_CODE);

	}

	public void setCOUNTRY_CODE(String COUNTRY_CODE) {
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public String getCOUNTRY_NAME() {
		return Utiles.esNulo(COUNTRY_NAME);

	}

	public void setCOUNTRY_NAME(String COUNTRY_NAME) {
		this.COUNTRY_NAME = COUNTRY_NAME;
	}

	public String getPHONE_CODE() {
		return Utiles.esNulo(PHONE_CODE);

	}

	public void setPHONE_CODE(String PHONE_CODE) {
		this.PHONE_CODE = PHONE_CODE;
	}

	public boolean compare(CountriesBean Object) throws Exception {
		if (this.getCOUNTRY_ID() != Object.getCOUNTRY_ID()) {
			return false;
		}
		if (!this.getCOUNTRY_CODE().equals(Object.getCOUNTRY_CODE())) {
			return false;
		}
		if (!this.getCOUNTRY_NAME().equals(Object.getCOUNTRY_NAME())) {
			return false;
		}
		if (!this.getPHONE_CODE().equals(Object.getPHONE_CODE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			COUNTRY_ID = Utiles.getParameterInt(req,
					"COUNTRY_ID" + Utiles.esNulo(sufix), 0);
			COUNTRY_CODE = Utiles.getParameter(req,
					"COUNTRY_CODE" + Utiles.esNulo(sufix));
			COUNTRY_NAME = Utiles.getParameter(req,
					"COUNTRY_NAME" + Utiles.esNulo(sufix));
			PHONE_CODE = Utiles.getParameter(req,
					"PHONE_CODE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
