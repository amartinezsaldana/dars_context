// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class PrioritiesBean {

	private long PRIORITY_ID;
	private String PRIORITY_DESC;
	private String PRIORITY_CODE_XML;

	public PrioritiesBean() {
	}

	public PrioritiesBean(long PRIORITY_ID, String PRIORITY_DESC, String PRIORITY_CODE_XML) {
		this.PRIORITY_ID = PRIORITY_ID;
		this.PRIORITY_DESC = PRIORITY_DESC;
		this.PRIORITY_CODE_XML = PRIORITY_CODE_XML;
	}

	public long getPRIORITY_ID() {
		return PRIORITY_ID;

	}

	public void setPRIORITY_ID(long PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public String getPRIORITY_DESC() {
		return Utiles.esNulo(PRIORITY_DESC);

	}

	public void setPRIORITY_DESC(String PRIORITY_DESC) {
		this.PRIORITY_DESC = PRIORITY_DESC;
	}

	public String getPRIORITY_CODE_XML() {
		return Utiles.esNulo(PRIORITY_CODE_XML);

	}

	public void setPRIORITY_CODE_XML(String PRIORITY_CODE_XML) {
		this.PRIORITY_CODE_XML = PRIORITY_CODE_XML;
	}

	public boolean compare(PrioritiesBean Object) throws Exception {
		if (this.getPRIORITY_ID() != Object.getPRIORITY_ID()) {
			return false;
		}
		if (!this.getPRIORITY_DESC().equals(Object.getPRIORITY_DESC())) {
			return false;
		}
		if (!this.getPRIORITY_CODE_XML().equals(Object.getPRIORITY_CODE_XML())) {
			return false;
		}
		return true;
	}

}
