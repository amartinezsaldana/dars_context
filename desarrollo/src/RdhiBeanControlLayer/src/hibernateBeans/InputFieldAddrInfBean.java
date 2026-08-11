// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InputFieldAddrInfBean {

	private int INPUT_FIELD_ADD_INF_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String FLAT_NUMBER;
	private String BUILDING_NAME;
	private String BUILDING_NUMBER;
	private String STREET_NAME;
	private String PO_BOX;
	private String POSTAL_CODE;
	private String PROVINCE_CODE;
	private String TOWN_CODE;
	private String COUNTRY_CODE;

	public InputFieldAddrInfBean() {
	}

	public InputFieldAddrInfBean(int INPUT_FIELD_ADD_INF_ID,
			int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldAddrInfBean(int INPUT_FIELD_ADD_INF_ID,
			int INPUT_FIELD_TYPE_ID, String FLAT_NUMBER, String BUILDING_NAME,
			String BUILDING_NUMBER, String STREET_NAME, String PO_BOX,
			String POSTAL_CODE, String PROVINCE_CODE, String TOWN_CODE,
			String COUNTRY_CODE) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.FLAT_NUMBER = FLAT_NUMBER;
		this.BUILDING_NAME = BUILDING_NAME;
		this.BUILDING_NUMBER = BUILDING_NUMBER;
		this.STREET_NAME = STREET_NAME;
		this.PO_BOX = PO_BOX;
		this.POSTAL_CODE = POSTAL_CODE;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public int getINPUT_FIELD_ADD_INF_ID() {
		return INPUT_FIELD_ADD_INF_ID;

	}

	public void setINPUT_FIELD_ADD_INF_ID(int INPUT_FIELD_ADD_INF_ID) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getFLAT_NUMBER() {
		return Utiles.esNulo(FLAT_NUMBER);

	}

	public void setFLAT_NUMBER(String FLAT_NUMBER) {
		this.FLAT_NUMBER = FLAT_NUMBER;
	}

	public String getBUILDING_NAME() {
		return Utiles.esNulo(BUILDING_NAME);

	}

	public void setBUILDING_NAME(String BUILDING_NAME) {
		this.BUILDING_NAME = BUILDING_NAME;
	}

	public String getBUILDING_NUMBER() {
		return Utiles.esNulo(BUILDING_NUMBER);

	}

	public void setBUILDING_NUMBER(String BUILDING_NUMBER) {
		this.BUILDING_NUMBER = BUILDING_NUMBER;
	}

	public String getSTREET_NAME() {
		return Utiles.esNulo(STREET_NAME);

	}

	public void setSTREET_NAME(String STREET_NAME) {
		this.STREET_NAME = STREET_NAME;
	}

	public String getPO_BOX() {
		return Utiles.esNulo(PO_BOX);

	}

	public void setPO_BOX(String PO_BOX) {
		this.PO_BOX = PO_BOX;
	}

	public String getPOSTAL_CODE() {
		return Utiles.esNulo(POSTAL_CODE);

	}

	public void setPOSTAL_CODE(String POSTAL_CODE) {
		this.POSTAL_CODE = POSTAL_CODE;
	}

	public String getPROVINCE_CODE() {
		return Utiles.esNulo(PROVINCE_CODE);

	}

	public void setPROVINCE_CODE(String PROVINCE_CODE) {
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public String getTOWN_CODE() {
		return Utiles.esNulo(TOWN_CODE);

	}

	public void setTOWN_CODE(String TOWN_CODE) {
		this.TOWN_CODE = TOWN_CODE;
	}

	public String getCOUNTRY_CODE() {
		return Utiles.esNulo(COUNTRY_CODE);

	}

	public void setCOUNTRY_CODE(String COUNTRY_CODE) {
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public boolean compare(InputFieldAddrInfBean Object) throws Exception {
		if (this.getINPUT_FIELD_ADD_INF_ID() != Object
				.getINPUT_FIELD_ADD_INF_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getFLAT_NUMBER().equals(Object.getFLAT_NUMBER())) {
			return false;
		}
		if (!this.getBUILDING_NAME().equals(Object.getBUILDING_NAME())) {
			return false;
		}
		if (!this.getBUILDING_NUMBER().equals(Object.getBUILDING_NUMBER())) {
			return false;
		}
		if (!this.getSTREET_NAME().equals(Object.getSTREET_NAME())) {
			return false;
		}
		if (!this.getPO_BOX().equals(Object.getPO_BOX())) {
			return false;
		}
		if (!this.getPOSTAL_CODE().equals(Object.getPOSTAL_CODE())) {
			return false;
		}
		if (!this.getPROVINCE_CODE().equals(Object.getPROVINCE_CODE())) {
			return false;
		}
		if (!this.getTOWN_CODE().equals(Object.getTOWN_CODE())) {
			return false;
		}
		if (!this.getCOUNTRY_CODE().equals(Object.getCOUNTRY_CODE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INPUT_FIELD_ADD_INF_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_ADD_INF_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			FLAT_NUMBER = Utiles.getParameter(req,
					"FLAT_NUMBER" + Utiles.esNulo(sufix));
			BUILDING_NAME = Utiles.getParameter(req,
					"BUILDING_NAME" + Utiles.esNulo(sufix));
			BUILDING_NUMBER = Utiles.getParameter(req, "BUILDING_NUMBER"
					+ Utiles.esNulo(sufix));
			STREET_NAME = Utiles.getParameter(req,
					"STREET_NAME" + Utiles.esNulo(sufix));
			PO_BOX = Utiles.getParameter(req, "PO_BOX" + Utiles.esNulo(sufix));
			POSTAL_CODE = Utiles.getParameter(req,
					"POSTAL_CODE" + Utiles.esNulo(sufix));
			PROVINCE_CODE = Utiles.getParameter(req,
					"PROVINCE_CODE" + Utiles.esNulo(sufix));
			TOWN_CODE = Utiles.getParameter(req,
					"TOWN_CODE" + Utiles.esNulo(sufix));
			COUNTRY_CODE = Utiles.getParameter(req,
					"COUNTRY_CODE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
