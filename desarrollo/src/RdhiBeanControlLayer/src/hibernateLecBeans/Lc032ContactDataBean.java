// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc032ContactDataBean {

	private long LC032_LC003_ID;
	private String LC032_CONTACT_PHONE;
	private String LC032_CONTACT_EMAIL;

	public Lc032ContactDataBean() {
	}

	public Lc032ContactDataBean(long LC032_LC003_ID) {
		this.LC032_LC003_ID = LC032_LC003_ID;
	}

	public Lc032ContactDataBean(long LC032_LC003_ID, String LC032_CONTACT_PHONE, String LC032_CONTACT_EMAIL) {
		this.LC032_LC003_ID = LC032_LC003_ID;
		this.LC032_CONTACT_PHONE = LC032_CONTACT_PHONE;
		this.LC032_CONTACT_EMAIL = LC032_CONTACT_EMAIL;
	}

	public long getLC032_LC003_ID() {
		return LC032_LC003_ID;

	}

	public void setLC032_LC003_ID(long LC032_LC003_ID) {
		this.LC032_LC003_ID = LC032_LC003_ID;
	}

	public String getLC032_CONTACT_PHONE() {
		return Utiles.esNulo(LC032_CONTACT_PHONE);

	}

	public void setLC032_CONTACT_PHONE(String LC032_CONTACT_PHONE) {
		this.LC032_CONTACT_PHONE = LC032_CONTACT_PHONE;
	}

	public String getLC032_CONTACT_EMAIL() {
		return Utiles.esNulo(LC032_CONTACT_EMAIL);

	}

	public void setLC032_CONTACT_EMAIL(String LC032_CONTACT_EMAIL) {
		this.LC032_CONTACT_EMAIL = LC032_CONTACT_EMAIL;
	}

	public boolean compare(Lc032ContactDataBean Object) throws Exception {
		if (this.getLC032_LC003_ID() != Object.getLC032_LC003_ID()) {
			return false;
		}
		if (!this.getLC032_CONTACT_PHONE().equals(Object.getLC032_CONTACT_PHONE())) {
			return false;
		}
		if (!this.getLC032_CONTACT_EMAIL().equals(Object.getLC032_CONTACT_EMAIL())) {
			return false;
		}
		return true;
	}

}
