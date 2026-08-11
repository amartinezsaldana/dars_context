// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1PrioritiesBean {

	private long HI1_PRIORITY_ID;
	private String HI1_PRIORITY_DESC;

	public Hi1PrioritiesBean() {
	}

	public Hi1PrioritiesBean(long HI1_PRIORITY_ID) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
	}

	public Hi1PrioritiesBean(long HI1_PRIORITY_ID, String HI1_PRIORITY_DESC) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
		this.HI1_PRIORITY_DESC = HI1_PRIORITY_DESC;
	}

	public long getHI1_PRIORITY_ID() {
		return HI1_PRIORITY_ID;

	}

	public void setHI1_PRIORITY_ID(long HI1_PRIORITY_ID) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
	}

	public String getHI1_PRIORITY_DESC() {
		return Utiles.esNulo(HI1_PRIORITY_DESC);

	}

	public void setHI1_PRIORITY_DESC(String HI1_PRIORITY_DESC) {
		this.HI1_PRIORITY_DESC = HI1_PRIORITY_DESC;
	}

	public boolean compare(Hi1PrioritiesBean Object) throws Exception {
		if (this.getHI1_PRIORITY_ID() != Object.getHI1_PRIORITY_ID()) {
			return false;
		}
		if (!this.getHI1_PRIORITY_DESC().equals(Object.getHI1_PRIORITY_DESC())) {
			return false;
		}
		return true;
	}

}
