// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class PrealtaRequestStatesBean {

	private long PREALTA_REQUEST_STATE_ID;
	private String PREALTA_REQUEST_STATE_NAME;

	public PrealtaRequestStatesBean() {
	}

	public PrealtaRequestStatesBean(long PREALTA_REQUEST_STATE_ID) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
	}

	public PrealtaRequestStatesBean(long PREALTA_REQUEST_STATE_ID, String PREALTA_REQUEST_STATE_NAME) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
		this.PREALTA_REQUEST_STATE_NAME = PREALTA_REQUEST_STATE_NAME;
	}

	public long getPREALTA_REQUEST_STATE_ID() {
		return PREALTA_REQUEST_STATE_ID;

	}

	public void setPREALTA_REQUEST_STATE_ID(long PREALTA_REQUEST_STATE_ID) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
	}

	public String getPREALTA_REQUEST_STATE_NAME() {
		return Utiles.esNulo(PREALTA_REQUEST_STATE_NAME);

	}

	public void setPREALTA_REQUEST_STATE_NAME(String PREALTA_REQUEST_STATE_NAME) {
		this.PREALTA_REQUEST_STATE_NAME = PREALTA_REQUEST_STATE_NAME;
	}

	public boolean compare(PrealtaRequestStatesBean Object) throws Exception {
		if (this.getPREALTA_REQUEST_STATE_ID() != Object.getPREALTA_REQUEST_STATE_ID()) {
			return false;
		}
		if (!this.getPREALTA_REQUEST_STATE_NAME().equals(Object.getPREALTA_REQUEST_STATE_NAME())) {
			return false;
		}
		return true;
	}

}
