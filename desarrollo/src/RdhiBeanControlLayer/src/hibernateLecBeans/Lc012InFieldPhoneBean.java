// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc012InFieldPhoneBean {

	private long LC012_LC019_ID;
	private long LC012_COUNTRY_ID;
	private String LC012_PHONE_NUMBER;

	public Lc012InFieldPhoneBean() {
	}

	public Lc012InFieldPhoneBean(long LC012_LC019_ID, long LC012_COUNTRY_ID) {
		this.LC012_LC019_ID = LC012_LC019_ID;
		this.LC012_COUNTRY_ID = LC012_COUNTRY_ID;
	}

	public Lc012InFieldPhoneBean(long LC012_LC019_ID, long LC012_COUNTRY_ID, String LC012_PHONE_NUMBER) {
		this.LC012_LC019_ID = LC012_LC019_ID;
		this.LC012_COUNTRY_ID = LC012_COUNTRY_ID;
		this.LC012_PHONE_NUMBER = LC012_PHONE_NUMBER;
	}

	public long getLC012_LC019_ID() {
		return LC012_LC019_ID;

	}

	public void setLC012_LC019_ID(long LC012_LC019_ID) {
		this.LC012_LC019_ID = LC012_LC019_ID;
	}

	public long getLC012_COUNTRY_ID() {
		return LC012_COUNTRY_ID;

	}

	public void setLC012_COUNTRY_ID(long LC012_COUNTRY_ID) {
		this.LC012_COUNTRY_ID = LC012_COUNTRY_ID;
	}

	public String getLC012_PHONE_NUMBER() {
		return Utiles.esNulo(LC012_PHONE_NUMBER);

	}

	public void setLC012_PHONE_NUMBER(String LC012_PHONE_NUMBER) {
		this.LC012_PHONE_NUMBER = LC012_PHONE_NUMBER;
	}

	public boolean compare(Lc012InFieldPhoneBean Object) throws Exception {
		if (this.getLC012_LC019_ID() != Object.getLC012_LC019_ID()) {
			return false;
		}
		if (this.getLC012_COUNTRY_ID() != Object.getLC012_COUNTRY_ID()) {
			return false;
		}
		if (!this.getLC012_PHONE_NUMBER().equals(Object.getLC012_PHONE_NUMBER())) {
			return false;
		}
		return true;
	}

}
