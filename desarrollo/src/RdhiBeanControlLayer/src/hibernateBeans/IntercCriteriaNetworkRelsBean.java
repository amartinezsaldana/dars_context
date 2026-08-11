// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IntercCriteriaNetworkRelsBean {

	private int INTERC_CRIT_NET_RELS_ID;
	private int NETWORK_ID;
	private int INTERC_CRIT_ID;

	public IntercCriteriaNetworkRelsBean() {
	}

	public IntercCriteriaNetworkRelsBean(int INTERC_CRIT_NET_RELS_ID,
			int NETWORK_ID, int INTERC_CRIT_ID) {
		this.INTERC_CRIT_NET_RELS_ID = INTERC_CRIT_NET_RELS_ID;
		this.NETWORK_ID = NETWORK_ID;
		this.INTERC_CRIT_ID = INTERC_CRIT_ID;
	}

	public int getINTERC_CRIT_NET_RELS_ID() {
		return INTERC_CRIT_NET_RELS_ID;

	}

	public void setINTERC_CRIT_NET_RELS_ID(int INTERC_CRIT_NET_RELS_ID) {
		this.INTERC_CRIT_NET_RELS_ID = INTERC_CRIT_NET_RELS_ID;
	}

	public int getNETWORK_ID() {
		return NETWORK_ID;

	}

	public void setNETWORK_ID(int NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public int getINTERC_CRIT_ID() {
		return INTERC_CRIT_ID;

	}

	public void setINTERC_CRIT_ID(int INTERC_CRIT_ID) {
		this.INTERC_CRIT_ID = INTERC_CRIT_ID;
	}

	public boolean compare(IntercCriteriaNetworkRelsBean Object)
			throws Exception {
		if (this.getINTERC_CRIT_NET_RELS_ID() != Object
				.getINTERC_CRIT_NET_RELS_ID()) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INTERC_CRIT_NET_RELS_ID = Utiles.getParameterInt(req,
					"INTERC_CRIT_NET_RELS_ID" + Utiles.esNulo(sufix), 0);
			NETWORK_ID = Utiles.getParameterInt(req,
					"NETWORK_ID" + Utiles.esNulo(sufix), 0);
			INTERC_CRIT_ID = Utiles.getParameterInt(req, "INTERC_CRIT_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
