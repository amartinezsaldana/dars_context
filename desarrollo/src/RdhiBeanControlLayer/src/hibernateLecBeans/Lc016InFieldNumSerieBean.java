// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc016InFieldNumSerieBean {

	private long LC016_LC019_ID;
	private String LC016_DEVICE_ID_TYPE;
	private String LC016_PHONE_DEVICE_ID;
	private String LC016_SUBSCRIBER_ID;
	private String LC016_NATIONAL_PHONE_DEVICE;

	public Lc016InFieldNumSerieBean() {
	}

	public Lc016InFieldNumSerieBean(long LC016_LC019_ID, String LC016_PHONE_DEVICE_ID) {
		this.LC016_LC019_ID = LC016_LC019_ID;
		this.LC016_PHONE_DEVICE_ID = LC016_PHONE_DEVICE_ID;
	}

	public Lc016InFieldNumSerieBean(long LC016_LC019_ID, String LC016_DEVICE_ID_TYPE, String LC016_PHONE_DEVICE_ID,
			String LC016_SUBSCRIBER_ID, String LC016_NATIONAL_PHONE_DEVICE) {
		this.LC016_LC019_ID = LC016_LC019_ID;
		this.LC016_DEVICE_ID_TYPE = LC016_DEVICE_ID_TYPE;
		this.LC016_PHONE_DEVICE_ID = LC016_PHONE_DEVICE_ID;
		this.LC016_SUBSCRIBER_ID = LC016_SUBSCRIBER_ID;
		this.LC016_NATIONAL_PHONE_DEVICE = LC016_NATIONAL_PHONE_DEVICE;
	}

	public long getLC016_LC019_ID() {
		return LC016_LC019_ID;

	}

	public void setLC016_LC019_ID(long LC016_LC019_ID) {
		this.LC016_LC019_ID = LC016_LC019_ID;
	}

	public String getLC016_DEVICE_ID_TYPE() {
		return Utiles.esNulo(LC016_DEVICE_ID_TYPE);

	}

	public void setLC016_DEVICE_ID_TYPE(String LC016_DEVICE_ID_TYPE) {
		this.LC016_DEVICE_ID_TYPE = LC016_DEVICE_ID_TYPE;
	}

	public String getLC016_PHONE_DEVICE_ID() {
		return Utiles.esNulo(LC016_PHONE_DEVICE_ID);

	}

	public void setLC016_PHONE_DEVICE_ID(String LC016_PHONE_DEVICE_ID) {
		this.LC016_PHONE_DEVICE_ID = LC016_PHONE_DEVICE_ID;
	}

	public String getLC016_SUBSCRIBER_ID() {
		return Utiles.esNulo(LC016_SUBSCRIBER_ID);

	}

	public void setLC016_SUBSCRIBER_ID(String LC016_SUBSCRIBER_ID) {
		this.LC016_SUBSCRIBER_ID = LC016_SUBSCRIBER_ID;
	}

	public String getLC016_NATIONAL_PHONE_DEVICE() {
		return Utiles.esNulo(LC016_NATIONAL_PHONE_DEVICE);

	}

	public void setLC016_NATIONAL_PHONE_DEVICE(String LC016_NATIONAL_PHONE_DEVICE) {
		this.LC016_NATIONAL_PHONE_DEVICE = LC016_NATIONAL_PHONE_DEVICE;
	}

	public boolean compare(Lc016InFieldNumSerieBean Object) throws Exception {
		if (this.getLC016_LC019_ID() != Object.getLC016_LC019_ID()) {
			return false;
		}
		if (!this.getLC016_DEVICE_ID_TYPE().equals(Object.getLC016_DEVICE_ID_TYPE())) {
			return false;
		}
		if (!this.getLC016_PHONE_DEVICE_ID().equals(Object.getLC016_PHONE_DEVICE_ID())) {
			return false;
		}
		if (!this.getLC016_SUBSCRIBER_ID().equals(Object.getLC016_SUBSCRIBER_ID())) {
			return false;
		}
		if (!this.getLC016_NATIONAL_PHONE_DEVICE().equals(Object.getLC016_NATIONAL_PHONE_DEVICE())) {
			return false;
		}
		return true;
	}

}
