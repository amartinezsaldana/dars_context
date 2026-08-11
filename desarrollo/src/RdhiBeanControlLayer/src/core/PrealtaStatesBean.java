// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class PrealtaStatesBean {

	private long PREALTA_STATE_ID;
	private String PREALTA_STATE_NAME;

	public PrealtaStatesBean() {
	}

	public PrealtaStatesBean(long PREALTA_STATE_ID, String PREALTA_STATE_NAME) {
		this.PREALTA_STATE_ID = PREALTA_STATE_ID;
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public long getPREALTA_STATE_ID() {
		return PREALTA_STATE_ID;

	}

	public void setPREALTA_STATE_ID(long PREALTA_STATE_ID) {
		this.PREALTA_STATE_ID = PREALTA_STATE_ID;
	}

	public String getPREALTA_STATE_NAME() {
		return Utiles.esNulo(PREALTA_STATE_NAME);

	}

	public void setPREALTA_STATE_NAME(String PREALTA_STATE_NAME) {
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public boolean compare(PrealtaStatesBean Object) throws Exception {
		if (this.getPREALTA_STATE_ID() != Object.getPREALTA_STATE_ID()) {
			return false;
		}
		if (!this.getPREALTA_STATE_NAME().equals(Object.getPREALTA_STATE_NAME())) {
			return false;
		}
		return true;
	}

}
