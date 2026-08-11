// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class WarrantStatesBean {

	private long WARRANT_STATE_ID;
	private String WARRANT_STATE_NAME;
	private String WARRANT_STATE_DESC;

	public WarrantStatesBean() {
	}

	public WarrantStatesBean(long WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public WarrantStatesBean(long WARRANT_STATE_ID, String WARRANT_STATE_NAME, String WARRANT_STATE_DESC) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
		this.WARRANT_STATE_NAME = WARRANT_STATE_NAME;
		this.WARRANT_STATE_DESC = WARRANT_STATE_DESC;
	}

	public long getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;

	}

	public void setWARRANT_STATE_ID(long WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public String getWARRANT_STATE_NAME() {
		return Utiles.esNulo(WARRANT_STATE_NAME);

	}

	public void setWARRANT_STATE_NAME(String WARRANT_STATE_NAME) {
		this.WARRANT_STATE_NAME = WARRANT_STATE_NAME;
	}

	public String getWARRANT_STATE_DESC() {
		return Utiles.esNulo(WARRANT_STATE_DESC);

	}

	public void setWARRANT_STATE_DESC(String WARRANT_STATE_DESC) {
		this.WARRANT_STATE_DESC = WARRANT_STATE_DESC;
	}

	public boolean compare(WarrantStatesBean Object) throws Exception {
		if (this.getWARRANT_STATE_ID() != Object.getWARRANT_STATE_ID()) {
			return false;
		}
		if (!this.getWARRANT_STATE_NAME().equals(Object.getWARRANT_STATE_NAME())) {
			return false;
		}
		if (!this.getWARRANT_STATE_DESC().equals(Object.getWARRANT_STATE_DESC())) {
			return false;
		}
		return true;
	}

}
