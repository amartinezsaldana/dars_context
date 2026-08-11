// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Co001ProcessStateBean {

	private long CO001_ID;
	private String CO001_PROCESS_STATE_DESC;

	public Co001ProcessStateBean() {
	}

	public Co001ProcessStateBean(long CO001_ID, String CO001_PROCESS_STATE_DESC) {
		this.CO001_ID = CO001_ID;
		this.CO001_PROCESS_STATE_DESC = CO001_PROCESS_STATE_DESC;
	}

	public long getCO001_ID() {
		return CO001_ID;

	}

	public void setCO001_ID(long CO001_ID) {
		this.CO001_ID = CO001_ID;
	}

	public String getCO001_PROCESS_STATE_DESC() {
		return Utiles.esNulo(CO001_PROCESS_STATE_DESC);

	}

	public void setCO001_PROCESS_STATE_DESC(String CO001_PROCESS_STATE_DESC) {
		this.CO001_PROCESS_STATE_DESC = CO001_PROCESS_STATE_DESC;
	}

	public boolean compare(Co001ProcessStateBean Object) throws Exception {
		if (this.getCO001_ID() != Object.getCO001_ID()) {
			return false;
		}
		if (!this.getCO001_PROCESS_STATE_DESC().equals(Object.getCO001_PROCESS_STATE_DESC())) {
			return false;
		}
		return true;
	}

}
