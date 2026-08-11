// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ProvincesBean {

	private int PROVINCE_ID;
	private String PROVINCE_NAME;
	private int COUNTRY_ID;
	private String PROVINCE_CODE;

	public ProvincesBean() {
	}

	public ProvincesBean(int PROVINCE_ID, String PROVINCE_NAME, int COUNTRY_ID,
			String PROVINCE_CODE) {
		this.PROVINCE_ID = PROVINCE_ID;
		this.PROVINCE_NAME = PROVINCE_NAME;
		this.COUNTRY_ID = COUNTRY_ID;
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public int getPROVINCE_ID() {
		return PROVINCE_ID;

	}

	public void setPROVINCE_ID(int PROVINCE_ID) {
		this.PROVINCE_ID = PROVINCE_ID;
	}

	public String getPROVINCE_NAME() {
		return Utiles.esNulo(PROVINCE_NAME);

	}

	public void setPROVINCE_NAME(String PROVINCE_NAME) {
		this.PROVINCE_NAME = PROVINCE_NAME;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getPROVINCE_CODE() {
		return Utiles.esNulo(PROVINCE_CODE);

	}

	public void setPROVINCE_CODE(String PROVINCE_CODE) {
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public boolean compare(ProvincesBean Object) throws Exception {
		if (this.getPROVINCE_ID() != Object.getPROVINCE_ID()) {
			return false;
		}
		if (!this.getPROVINCE_NAME().equals(Object.getPROVINCE_NAME())) {
			return false;
		}
		if (this.getCOUNTRY_ID() != Object.getCOUNTRY_ID()) {
			return false;
		}
		if (!this.getPROVINCE_CODE().equals(Object.getPROVINCE_CODE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			PROVINCE_ID = Utiles.getParameterInt(req,
					"PROVINCE_ID" + Utiles.esNulo(sufix), 0);
			PROVINCE_NAME = Utiles.getParameter(req,
					"PROVINCE_NAME" + Utiles.esNulo(sufix));
			COUNTRY_ID = Utiles.getParameterInt(req,
					"COUNTRY_ID" + Utiles.esNulo(sufix), 0);
			PROVINCE_CODE = Utiles.getParameter(req,
					"PROVINCE_CODE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
