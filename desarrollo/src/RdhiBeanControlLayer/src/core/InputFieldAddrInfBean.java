// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldAddrInfBean {

	private long INPUT_FIELD_ADD_INF_ID;
	private long INPUT_FIELD_TYPE_ID;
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

	public InputFieldAddrInfBean(long INPUT_FIELD_ADD_INF_ID, long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldAddrInfBean(long INPUT_FIELD_ADD_INF_ID, long INPUT_FIELD_TYPE_ID, String FLAT_NUMBER,
			String BUILDING_NAME, String BUILDING_NUMBER, String STREET_NAME, String PO_BOX, String POSTAL_CODE,
			String PROVINCE_CODE, String TOWN_CODE, String COUNTRY_CODE) {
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

	public long getINPUT_FIELD_ADD_INF_ID() {
		return INPUT_FIELD_ADD_INF_ID;

	}

	public void setINPUT_FIELD_ADD_INF_ID(long INPUT_FIELD_ADD_INF_ID) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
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
		if (this.getINPUT_FIELD_ADD_INF_ID() != Object.getINPUT_FIELD_ADD_INF_ID()) {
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

}
