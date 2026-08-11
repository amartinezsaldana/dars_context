// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Co002ServicesBean {

	private long CO002_ID;
	private String CO002_NAME;

	public Co002ServicesBean() {
	}

	public Co002ServicesBean(long CO002_ID, String CO002_NAME) {
		this.CO002_ID = CO002_ID;
		this.CO002_NAME = CO002_NAME;
	}

	public long getCO002_ID() {
		return CO002_ID;

	}

	public void setCO002_ID(long CO002_ID) {
		this.CO002_ID = CO002_ID;
	}

	public String getCO002_NAME() {
		return Utiles.esNulo(CO002_NAME);

	}

	public void setCO002_NAME(String CO002_NAME) {
		this.CO002_NAME = CO002_NAME;
	}

	public boolean compare(Co002ServicesBean Object) throws Exception {
		if (this.getCO002_ID() != Object.getCO002_ID()) {
			return false;
		}
		if (!this.getCO002_NAME().equals(Object.getCO002_NAME())) {
			return false;
		}
		return true;
	}

}
