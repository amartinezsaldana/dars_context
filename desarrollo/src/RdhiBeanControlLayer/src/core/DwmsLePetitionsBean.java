// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class DwmsLePetitionsBean {

	private long LEP_ID;
	private long LEP_LE_PK_ID;
	private long LEP_SENT_REQUEST_PK_ID;

	public DwmsLePetitionsBean() {
	}

	public DwmsLePetitionsBean(long LEP_ID, long LEP_LE_PK_ID, long LEP_SENT_REQUEST_PK_ID) {
		this.LEP_ID = LEP_ID;
		this.LEP_LE_PK_ID = LEP_LE_PK_ID;
		this.LEP_SENT_REQUEST_PK_ID = LEP_SENT_REQUEST_PK_ID;
	}

	public long getLEP_ID() {
		return LEP_ID;

	}

	public void setLEP_ID(long LEP_ID) {
		this.LEP_ID = LEP_ID;
	}

	public long getLEP_LE_PK_ID() {
		return LEP_LE_PK_ID;

	}

	public void setLEP_LE_PK_ID(long LEP_LE_PK_ID) {
		this.LEP_LE_PK_ID = LEP_LE_PK_ID;
	}

	public long getLEP_SENT_REQUEST_PK_ID() {
		return LEP_SENT_REQUEST_PK_ID;

	}

	public void setLEP_SENT_REQUEST_PK_ID(long LEP_SENT_REQUEST_PK_ID) {
		this.LEP_SENT_REQUEST_PK_ID = LEP_SENT_REQUEST_PK_ID;
	}

	public boolean compare(DwmsLePetitionsBean Object) throws Exception {
		if (this.getLEP_ID() != Object.getLEP_ID()) {
			return false;
		}
		if (this.getLEP_LE_PK_ID() != Object.getLEP_LE_PK_ID()) {
			return false;
		}
		if (this.getLEP_SENT_REQUEST_PK_ID() != Object.getLEP_SENT_REQUEST_PK_ID()) {
			return false;
		}
		return true;
	}

}
