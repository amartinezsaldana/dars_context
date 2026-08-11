// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1NetworkTypesBean {

	private long NETWORK_ID;
	private String NETWORK_DESC;
	private String NETWORK_SHOW;

	public Hi1NetworkTypesBean() {
	}

	public Hi1NetworkTypesBean(long NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public Hi1NetworkTypesBean(long NETWORK_ID, String NETWORK_DESC, String NETWORK_SHOW) {
		this.NETWORK_ID = NETWORK_ID;
		this.NETWORK_DESC = NETWORK_DESC;
		this.NETWORK_SHOW = NETWORK_SHOW;
	}

	public long getNETWORK_ID() {
		return NETWORK_ID;

	}

	public void setNETWORK_ID(long NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public String getNETWORK_DESC() {
		return Utiles.esNulo(NETWORK_DESC);

	}

	public void setNETWORK_DESC(String NETWORK_DESC) {
		this.NETWORK_DESC = NETWORK_DESC;
	}

	public String getNETWORK_SHOW() {
		return Utiles.esNulo(NETWORK_SHOW);

	}

	public void setNETWORK_SHOW(String NETWORK_SHOW) {
		this.NETWORK_SHOW = NETWORK_SHOW;
	}

	public boolean compare(Hi1NetworkTypesBean Object) throws Exception {
		if (this.getNETWORK_ID() != Object.getNETWORK_ID()) {
			return false;
		}
		if (!this.getNETWORK_DESC().equals(Object.getNETWORK_DESC())) {
			return false;
		}
		if (!this.getNETWORK_SHOW().equals(Object.getNETWORK_SHOW())) {
			return false;
		}
		return true;
	}

}
