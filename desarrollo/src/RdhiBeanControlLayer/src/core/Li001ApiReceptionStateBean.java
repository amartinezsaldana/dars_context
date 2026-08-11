// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Li001ApiReceptionStateBean {

	private long LI001_ID;
	private String LI001_STATE_DESC;

	public Li001ApiReceptionStateBean() {
	}

	public Li001ApiReceptionStateBean(long LI001_ID, String LI001_STATE_DESC) {
		this.LI001_ID = LI001_ID;
		this.LI001_STATE_DESC = LI001_STATE_DESC;
	}

	public long getLI001_ID() {
		return LI001_ID;

	}

	public void setLI001_ID(long LI001_ID) {
		this.LI001_ID = LI001_ID;
	}

	public String getLI001_STATE_DESC() {
		return Utiles.esNulo(LI001_STATE_DESC);

	}

	public void setLI001_STATE_DESC(String LI001_STATE_DESC) {
		this.LI001_STATE_DESC = LI001_STATE_DESC;
	}

	public boolean compare(Li001ApiReceptionStateBean Object) throws Exception {
		if (this.getLI001_ID() != Object.getLI001_ID()) {
			return false;
		}
		if (!this.getLI001_STATE_DESC().equals(Object.getLI001_STATE_DESC())) {
			return false;
		}
		return true;
	}

}
