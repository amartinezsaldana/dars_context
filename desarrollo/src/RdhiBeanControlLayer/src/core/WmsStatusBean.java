// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class WmsStatusBean {

	private long WMS_STATUS_ID;
	private String WMS_STATUS_VALUE;
	private String WMS_STATUS_SHOW;
	private String WMS_STATUS_DESC;

	public WmsStatusBean() {
	}

	public WmsStatusBean(long WMS_STATUS_ID, String WMS_STATUS_VALUE, String WMS_STATUS_SHOW) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
	}

	public WmsStatusBean(long WMS_STATUS_ID, String WMS_STATUS_VALUE, String WMS_STATUS_SHOW, String WMS_STATUS_DESC) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
		this.WMS_STATUS_DESC = WMS_STATUS_DESC;
	}

	public long getWMS_STATUS_ID() {
		return WMS_STATUS_ID;

	}

	public void setWMS_STATUS_ID(long WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getWMS_STATUS_VALUE() {
		return Utiles.esNulo(WMS_STATUS_VALUE);

	}

	public void setWMS_STATUS_VALUE(String WMS_STATUS_VALUE) {
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
	}

	public String getWMS_STATUS_SHOW() {
		return Utiles.esNulo(WMS_STATUS_SHOW);

	}

	public void setWMS_STATUS_SHOW(String WMS_STATUS_SHOW) {
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
	}

	public String getWMS_STATUS_DESC() {
		return Utiles.esNulo(WMS_STATUS_DESC);

	}

	public void setWMS_STATUS_DESC(String WMS_STATUS_DESC) {
		this.WMS_STATUS_DESC = WMS_STATUS_DESC;
	}

	public boolean compare(WmsStatusBean Object) throws Exception {
		if (this.getWMS_STATUS_ID() != Object.getWMS_STATUS_ID()) {
			return false;
		}
		if (!this.getWMS_STATUS_VALUE().equals(Object.getWMS_STATUS_VALUE())) {
			return false;
		}
		if (!this.getWMS_STATUS_SHOW().equals(Object.getWMS_STATUS_SHOW())) {
			return false;
		}
		if (!this.getWMS_STATUS_DESC().equals(Object.getWMS_STATUS_DESC())) {
			return false;
		}
		return true;
	}

}
