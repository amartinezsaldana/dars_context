// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Fc004FileGenModesBeanID {

	private long FC004_FC001_ID;
	private long FC004_FC002_ID;
	private long FC004_FC005_ID;

	public Fc004FileGenModesBeanID() {
	}

	public Fc004FileGenModesBeanID(long FC004_FC001_ID, long FC004_FC002_ID, long FC004_FC005_ID) {
		this.FC004_FC001_ID = FC004_FC001_ID;
		this.FC004_FC002_ID = FC004_FC002_ID;
		this.FC004_FC005_ID = FC004_FC005_ID;
	}

	public long getFC004_FC001_ID() {
		return FC004_FC001_ID;

	}

	public void setFC004_FC001_ID(long FC004_FC001_ID) {
		this.FC004_FC001_ID = FC004_FC001_ID;
	}

	public long getFC004_FC002_ID() {
		return FC004_FC002_ID;

	}

	public void setFC004_FC002_ID(long FC004_FC002_ID) {
		this.FC004_FC002_ID = FC004_FC002_ID;
	}

	public long getFC004_FC005_ID() {
		return FC004_FC005_ID;

	}

	public void setFC004_FC005_ID(long FC004_FC005_ID) {
		this.FC004_FC005_ID = FC004_FC005_ID;
	}

	public boolean compare(Fc004FileGenModesBeanID Object) throws Exception {
		if (this.getFC004_FC001_ID() != Object.getFC004_FC001_ID()) {
			return false;
		}
		if (this.getFC004_FC002_ID() != Object.getFC004_FC002_ID()) {
			return false;
		}
		if (this.getFC004_FC005_ID() != Object.getFC004_FC005_ID()) {
			return false;
		}
		return true;
	}

}
