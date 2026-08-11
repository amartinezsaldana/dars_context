// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class McStatusBean {

	private long MC_STATUS_ID;
	private String MC_STATUS_VALUE;
	private String MC_STATUS_SHOW;
	private String MC_STATUS_DESC;

	public McStatusBean() {
	}

	public McStatusBean(long MC_STATUS_ID, String MC_STATUS_VALUE, String MC_STATUS_SHOW) {
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
	}

	public McStatusBean(long MC_STATUS_ID, String MC_STATUS_VALUE, String MC_STATUS_SHOW, String MC_STATUS_DESC) {
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
		this.MC_STATUS_DESC = MC_STATUS_DESC;
	}

	public long getMC_STATUS_ID() {
		return MC_STATUS_ID;

	}

	public void setMC_STATUS_ID(long MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public String getMC_STATUS_VALUE() {
		return Utiles.esNulo(MC_STATUS_VALUE);

	}

	public void setMC_STATUS_VALUE(String MC_STATUS_VALUE) {
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
	}

	public String getMC_STATUS_SHOW() {
		return Utiles.esNulo(MC_STATUS_SHOW);

	}

	public void setMC_STATUS_SHOW(String MC_STATUS_SHOW) {
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
	}

	public String getMC_STATUS_DESC() {
		return Utiles.esNulo(MC_STATUS_DESC);

	}

	public void setMC_STATUS_DESC(String MC_STATUS_DESC) {
		this.MC_STATUS_DESC = MC_STATUS_DESC;
	}

	public boolean compare(McStatusBean Object) throws Exception {
		if (this.getMC_STATUS_ID() != Object.getMC_STATUS_ID()) {
			return false;
		}
		if (!this.getMC_STATUS_VALUE().equals(Object.getMC_STATUS_VALUE())) {
			return false;
		}
		if (!this.getMC_STATUS_SHOW().equals(Object.getMC_STATUS_SHOW())) {
			return false;
		}
		if (!this.getMC_STATUS_DESC().equals(Object.getMC_STATUS_DESC())) {
			return false;
		}
		return true;
	}

}
