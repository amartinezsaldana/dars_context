// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc008HistActionTypesBean {

	private long LC008_ID;
	private String LC008_ACTION_DESC;

	public Lc008HistActionTypesBean() {
	}

	public Lc008HistActionTypesBean(long LC008_ID) {
		this.LC008_ID = LC008_ID;
	}

	public Lc008HistActionTypesBean(long LC008_ID, String LC008_ACTION_DESC) {
		this.LC008_ID = LC008_ID;
		this.LC008_ACTION_DESC = LC008_ACTION_DESC;
	}

	public long getLC008_ID() {
		return LC008_ID;

	}

	public void setLC008_ID(long LC008_ID) {
		this.LC008_ID = LC008_ID;
	}

	public String getLC008_ACTION_DESC() {
		return Utiles.esNulo(LC008_ACTION_DESC);

	}

	public void setLC008_ACTION_DESC(String LC008_ACTION_DESC) {
		this.LC008_ACTION_DESC = LC008_ACTION_DESC;
	}

	public boolean compare(Lc008HistActionTypesBean Object) throws Exception {
		if (this.getLC008_ID() != Object.getLC008_ID()) {
			return false;
		}
		if (!this.getLC008_ACTION_DESC().equals(Object.getLC008_ACTION_DESC())) {
			return false;
		}
		return true;
	}

}
