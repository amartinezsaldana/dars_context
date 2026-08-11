// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc020IpTypesBean {

	private long LC020_ID;
	private long LC020_TYPE_DESC;

	public Lc020IpTypesBean() {
	}

	public Lc020IpTypesBean(long LC020_ID) {
		this.LC020_ID = LC020_ID;
	}

	public Lc020IpTypesBean(long LC020_ID, long LC020_TYPE_DESC) {
		this.LC020_ID = LC020_ID;
		this.LC020_TYPE_DESC = LC020_TYPE_DESC;
	}

	public long getLC020_ID() {
		return LC020_ID;

	}

	public void setLC020_ID(long LC020_ID) {
		this.LC020_ID = LC020_ID;
	}

	public long getLC020_TYPE_DESC() {
		return LC020_TYPE_DESC;

	}

	public void setLC020_TYPE_DESC(long LC020_TYPE_DESC) {
		this.LC020_TYPE_DESC = LC020_TYPE_DESC;
	}

	public boolean compare(Lc020IpTypesBean Object) throws Exception {
		if (this.getLC020_ID() != Object.getLC020_ID()) {
			return false;
		}
		if (this.getLC020_TYPE_DESC() != Object.getLC020_TYPE_DESC()) {
			return false;
		}
		return true;
	}

}
