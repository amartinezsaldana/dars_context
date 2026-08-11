// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Co003ModulesBean {

	private long CO003_ID;
	private long CO003_CO002_ID;
	private String CO003_NAME;

	public Co003ModulesBean() {
	}

	public Co003ModulesBean(long CO003_ID, long CO003_CO002_ID, String CO003_NAME) {
		this.CO003_ID = CO003_ID;
		this.CO003_CO002_ID = CO003_CO002_ID;
		this.CO003_NAME = CO003_NAME;
	}

	public long getCO003_ID() {
		return CO003_ID;

	}

	public void setCO003_ID(long CO003_ID) {
		this.CO003_ID = CO003_ID;
	}

	public long getCO003_CO002_ID() {
		return CO003_CO002_ID;

	}

	public void setCO003_CO002_ID(long CO003_CO002_ID) {
		this.CO003_CO002_ID = CO003_CO002_ID;
	}

	public String getCO003_NAME() {
		return Utiles.esNulo(CO003_NAME);

	}

	public void setCO003_NAME(String CO003_NAME) {
		this.CO003_NAME = CO003_NAME;
	}

	public boolean compare(Co003ModulesBean Object) throws Exception {
		if (this.getCO003_ID() != Object.getCO003_ID()) {
			return false;
		}
		if (this.getCO003_CO002_ID() != Object.getCO003_CO002_ID()) {
			return false;
		}
		if (!this.getCO003_NAME().equals(Object.getCO003_NAME())) {
			return false;
		}
		return true;
	}

}
