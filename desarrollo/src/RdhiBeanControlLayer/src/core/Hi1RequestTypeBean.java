// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1RequestTypeBean {

	private long HI1_REQUEST_TYPE_ID;
	private String HI1_REQUEST_TYPE_NAME;
	private long HI1_REQUEST_TYPE_ENABLE;

	public Hi1RequestTypeBean() {
	}

	public Hi1RequestTypeBean(long HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public Hi1RequestTypeBean(long HI1_REQUEST_TYPE_ID, String HI1_REQUEST_TYPE_NAME, long HI1_REQUEST_TYPE_ENABLE) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
		this.HI1_REQUEST_TYPE_NAME = HI1_REQUEST_TYPE_NAME;
		this.HI1_REQUEST_TYPE_ENABLE = HI1_REQUEST_TYPE_ENABLE;
	}

	public long getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;

	}

	public void setHI1_REQUEST_TYPE_ID(long HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public String getHI1_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(HI1_REQUEST_TYPE_NAME);

	}

	public void setHI1_REQUEST_TYPE_NAME(String HI1_REQUEST_TYPE_NAME) {
		this.HI1_REQUEST_TYPE_NAME = HI1_REQUEST_TYPE_NAME;
	}

	public long getHI1_REQUEST_TYPE_ENABLE() {
		return HI1_REQUEST_TYPE_ENABLE;

	}

	public void setHI1_REQUEST_TYPE_ENABLE(long HI1_REQUEST_TYPE_ENABLE) {
		this.HI1_REQUEST_TYPE_ENABLE = HI1_REQUEST_TYPE_ENABLE;
	}

	public boolean compare(Hi1RequestTypeBean Object) throws Exception {
		if (this.getHI1_REQUEST_TYPE_ID() != Object.getHI1_REQUEST_TYPE_ID()) {
			return false;
		}
		if (!this.getHI1_REQUEST_TYPE_NAME().equals(Object.getHI1_REQUEST_TYPE_NAME())) {
			return false;
		}
		if (this.getHI1_REQUEST_TYPE_ENABLE() != Object.getHI1_REQUEST_TYPE_ENABLE()) {
			return false;
		}
		return true;
	}

}
