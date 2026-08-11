// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc023InFieldAddressBean {

	private long LC023_LC019_ID;
	private String LC023_FLAT_NUMBER;
	private String LC023_BUILDING_NAME;
	private String LC023_BUILDING_NUMBER;
	private String LC023_STREET_NAME;
	private String LC023_PO_BOX;
	private String LC023_POSTAL_CODE;
	private String LC023_PROVINCE_CODE;
	private String LC023_TOWN_CODE;
	private String LC023_COUNTRY_CODE;

	public Lc023InFieldAddressBean() {
	}

	public Lc023InFieldAddressBean(long LC023_LC019_ID) {
		this.LC023_LC019_ID = LC023_LC019_ID;
	}

	public Lc023InFieldAddressBean(long LC023_LC019_ID, String LC023_FLAT_NUMBER, String LC023_BUILDING_NAME,
			String LC023_BUILDING_NUMBER, String LC023_STREET_NAME, String LC023_PO_BOX, String LC023_POSTAL_CODE,
			String LC023_PROVINCE_CODE, String LC023_TOWN_CODE, String LC023_COUNTRY_CODE) {
		this.LC023_LC019_ID = LC023_LC019_ID;
		this.LC023_FLAT_NUMBER = LC023_FLAT_NUMBER;
		this.LC023_BUILDING_NAME = LC023_BUILDING_NAME;
		this.LC023_BUILDING_NUMBER = LC023_BUILDING_NUMBER;
		this.LC023_STREET_NAME = LC023_STREET_NAME;
		this.LC023_PO_BOX = LC023_PO_BOX;
		this.LC023_POSTAL_CODE = LC023_POSTAL_CODE;
		this.LC023_PROVINCE_CODE = LC023_PROVINCE_CODE;
		this.LC023_TOWN_CODE = LC023_TOWN_CODE;
		this.LC023_COUNTRY_CODE = LC023_COUNTRY_CODE;
	}

	public long getLC023_LC019_ID() {
		return LC023_LC019_ID;

	}

	public void setLC023_LC019_ID(long LC023_LC019_ID) {
		this.LC023_LC019_ID = LC023_LC019_ID;
	}

	public String getLC023_FLAT_NUMBER() {
		return Utiles.esNulo(LC023_FLAT_NUMBER);

	}

	public void setLC023_FLAT_NUMBER(String LC023_FLAT_NUMBER) {
		this.LC023_FLAT_NUMBER = LC023_FLAT_NUMBER;
	}

	public String getLC023_BUILDING_NAME() {
		return Utiles.esNulo(LC023_BUILDING_NAME);

	}

	public void setLC023_BUILDING_NAME(String LC023_BUILDING_NAME) {
		this.LC023_BUILDING_NAME = LC023_BUILDING_NAME;
	}

	public String getLC023_BUILDING_NUMBER() {
		return Utiles.esNulo(LC023_BUILDING_NUMBER);

	}

	public void setLC023_BUILDING_NUMBER(String LC023_BUILDING_NUMBER) {
		this.LC023_BUILDING_NUMBER = LC023_BUILDING_NUMBER;
	}

	public String getLC023_STREET_NAME() {
		return Utiles.esNulo(LC023_STREET_NAME);

	}

	public void setLC023_STREET_NAME(String LC023_STREET_NAME) {
		this.LC023_STREET_NAME = LC023_STREET_NAME;
	}

	public String getLC023_PO_BOX() {
		return Utiles.esNulo(LC023_PO_BOX);

	}

	public void setLC023_PO_BOX(String LC023_PO_BOX) {
		this.LC023_PO_BOX = LC023_PO_BOX;
	}

	public String getLC023_POSTAL_CODE() {
		return Utiles.esNulo(LC023_POSTAL_CODE);

	}

	public void setLC023_POSTAL_CODE(String LC023_POSTAL_CODE) {
		this.LC023_POSTAL_CODE = LC023_POSTAL_CODE;
	}

	public String getLC023_PROVINCE_CODE() {
		return Utiles.esNulo(LC023_PROVINCE_CODE);

	}

	public void setLC023_PROVINCE_CODE(String LC023_PROVINCE_CODE) {
		this.LC023_PROVINCE_CODE = LC023_PROVINCE_CODE;
	}

	public String getLC023_TOWN_CODE() {
		return Utiles.esNulo(LC023_TOWN_CODE);

	}

	public void setLC023_TOWN_CODE(String LC023_TOWN_CODE) {
		this.LC023_TOWN_CODE = LC023_TOWN_CODE;
	}

	public String getLC023_COUNTRY_CODE() {
		return Utiles.esNulo(LC023_COUNTRY_CODE);

	}

	public void setLC023_COUNTRY_CODE(String LC023_COUNTRY_CODE) {
		this.LC023_COUNTRY_CODE = LC023_COUNTRY_CODE;
	}

	public boolean compare(Lc023InFieldAddressBean Object) throws Exception {
		if (this.getLC023_LC019_ID() != Object.getLC023_LC019_ID()) {
			return false;
		}
		if (!this.getLC023_FLAT_NUMBER().equals(Object.getLC023_FLAT_NUMBER())) {
			return false;
		}
		if (!this.getLC023_BUILDING_NAME().equals(Object.getLC023_BUILDING_NAME())) {
			return false;
		}
		if (!this.getLC023_BUILDING_NUMBER().equals(Object.getLC023_BUILDING_NUMBER())) {
			return false;
		}
		if (!this.getLC023_STREET_NAME().equals(Object.getLC023_STREET_NAME())) {
			return false;
		}
		if (!this.getLC023_PO_BOX().equals(Object.getLC023_PO_BOX())) {
			return false;
		}
		if (!this.getLC023_POSTAL_CODE().equals(Object.getLC023_POSTAL_CODE())) {
			return false;
		}
		if (!this.getLC023_PROVINCE_CODE().equals(Object.getLC023_PROVINCE_CODE())) {
			return false;
		}
		if (!this.getLC023_TOWN_CODE().equals(Object.getLC023_TOWN_CODE())) {
			return false;
		}
		if (!this.getLC023_COUNTRY_CODE().equals(Object.getLC023_COUNTRY_CODE())) {
			return false;
		}
		return true;
	}

}
