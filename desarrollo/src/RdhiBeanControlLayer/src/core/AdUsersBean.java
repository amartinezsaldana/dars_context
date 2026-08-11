// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class AdUsersBean {

	private long AD_USER_PK_ID;
	private String USER_CODE;

	public AdUsersBean() {
	}

	public AdUsersBean(long AD_USER_PK_ID, String USER_CODE) {
		this.AD_USER_PK_ID = AD_USER_PK_ID;
		this.USER_CODE = USER_CODE;
	}

	public long getAD_USER_PK_ID() {
		return AD_USER_PK_ID;

	}

	public void setAD_USER_PK_ID(long AD_USER_PK_ID) {
		this.AD_USER_PK_ID = AD_USER_PK_ID;
	}

	public String getUSER_CODE() {
		return Utiles.esNulo(USER_CODE);

	}

	public void setUSER_CODE(String USER_CODE) {
		this.USER_CODE = USER_CODE;
	}

	public boolean compare(AdUsersBean Object) throws Exception {
		if (this.getAD_USER_PK_ID() != Object.getAD_USER_PK_ID()) {
			return false;
		}
		if (!this.getUSER_CODE().equals(Object.getUSER_CODE())) {
			return false;
		}
		return true;
	}

}
