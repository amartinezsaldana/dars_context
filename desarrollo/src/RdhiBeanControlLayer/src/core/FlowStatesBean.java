// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class FlowStatesBean {

	private long FLOW_STATE_ID;
	private String FLOW_STATE_SHOW;
	private String FLOW_STATE_DESC;

	public FlowStatesBean() {
	}

	public FlowStatesBean(long FLOW_STATE_ID, String FLOW_STATE_SHOW) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
	}

	public FlowStatesBean(long FLOW_STATE_ID, String FLOW_STATE_SHOW, String FLOW_STATE_DESC) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
		this.FLOW_STATE_DESC = FLOW_STATE_DESC;
	}

	public long getFLOW_STATE_ID() {
		return FLOW_STATE_ID;

	}

	public void setFLOW_STATE_ID(long FLOW_STATE_ID) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
	}

	public String getFLOW_STATE_SHOW() {
		return Utiles.esNulo(FLOW_STATE_SHOW);

	}

	public void setFLOW_STATE_SHOW(String FLOW_STATE_SHOW) {
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
	}

	public String getFLOW_STATE_DESC() {
		return Utiles.esNulo(FLOW_STATE_DESC);

	}

	public void setFLOW_STATE_DESC(String FLOW_STATE_DESC) {
		this.FLOW_STATE_DESC = FLOW_STATE_DESC;
	}

	public boolean compare(FlowStatesBean Object) throws Exception {
		if (this.getFLOW_STATE_ID() != Object.getFLOW_STATE_ID()) {
			return false;
		}
		if (!this.getFLOW_STATE_SHOW().equals(Object.getFLOW_STATE_SHOW())) {
			return false;
		}
		if (!this.getFLOW_STATE_DESC().equals(Object.getFLOW_STATE_DESC())) {
			return false;
		}
		return true;
	}

}
