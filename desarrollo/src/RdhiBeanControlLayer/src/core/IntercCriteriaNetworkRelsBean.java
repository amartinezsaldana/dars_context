// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class IntercCriteriaNetworkRelsBean {

	private long INTERC_CRIT_NET_RELS_ID;
	private long NETWORK_ID;
	private long INTERC_CRIT_ID;

	public IntercCriteriaNetworkRelsBean() {
	}

	public IntercCriteriaNetworkRelsBean(long INTERC_CRIT_NET_RELS_ID, long NETWORK_ID, long INTERC_CRIT_ID) {
		this.INTERC_CRIT_NET_RELS_ID = INTERC_CRIT_NET_RELS_ID;
		this.NETWORK_ID = NETWORK_ID;
		this.INTERC_CRIT_ID = INTERC_CRIT_ID;
	}

	public long getINTERC_CRIT_NET_RELS_ID() {
		return INTERC_CRIT_NET_RELS_ID;

	}

	public void setINTERC_CRIT_NET_RELS_ID(long INTERC_CRIT_NET_RELS_ID) {
		this.INTERC_CRIT_NET_RELS_ID = INTERC_CRIT_NET_RELS_ID;
	}

	public long getNETWORK_ID() {
		return NETWORK_ID;

	}

	public void setNETWORK_ID(long NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public long getINTERC_CRIT_ID() {
		return INTERC_CRIT_ID;

	}

	public void setINTERC_CRIT_ID(long INTERC_CRIT_ID) {
		this.INTERC_CRIT_ID = INTERC_CRIT_ID;
	}

	public boolean compare(IntercCriteriaNetworkRelsBean Object) throws Exception {
		if (this.getINTERC_CRIT_NET_RELS_ID() != Object.getINTERC_CRIT_NET_RELS_ID()) {
			return false;
		}
		if (this.getNETWORK_ID() != Object.getNETWORK_ID()) {
			return false;
		}
		if (this.getINTERC_CRIT_ID() != Object.getINTERC_CRIT_ID()) {
			return false;
		}
		return true;
	}

}
