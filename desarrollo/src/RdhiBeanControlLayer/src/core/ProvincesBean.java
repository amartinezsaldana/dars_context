// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class ProvincesBean {

	private long PROVINCE_ID;
	private String PROVINCE_NAME;
	private long COUNTRY_ID;
	private String PROVINCE_CODE;

	public ProvincesBean() {
	}

	public ProvincesBean(long PROVINCE_ID, String PROVINCE_NAME, long COUNTRY_ID, String PROVINCE_CODE) {
		this.PROVINCE_ID = PROVINCE_ID;
		this.PROVINCE_NAME = PROVINCE_NAME;
		this.COUNTRY_ID = COUNTRY_ID;
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public long getPROVINCE_ID() {
		return PROVINCE_ID;

	}

	public void setPROVINCE_ID(long PROVINCE_ID) {
		this.PROVINCE_ID = PROVINCE_ID;
	}

	public String getPROVINCE_NAME() {
		return Utiles.esNulo(PROVINCE_NAME);

	}

	public void setPROVINCE_NAME(String PROVINCE_NAME) {
		this.PROVINCE_NAME = PROVINCE_NAME;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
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

}
