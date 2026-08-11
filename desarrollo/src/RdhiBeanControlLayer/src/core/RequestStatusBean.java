// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class RequestStatusBean {

	private long REQUEST_STATUS_ID;
	private String REQUEST_STATUS_NAME;
	private String REQUEST_STATUS_SHOW;

	public RequestStatusBean() {
	}

	public RequestStatusBean(long REQUEST_STATUS_ID, String REQUEST_STATUS_NAME) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
	}

	public RequestStatusBean(long REQUEST_STATUS_ID, String REQUEST_STATUS_NAME, String REQUEST_STATUS_SHOW) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
		this.REQUEST_STATUS_SHOW = REQUEST_STATUS_SHOW;
	}

	public long getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;

	}

	public void setREQUEST_STATUS_ID(long REQUEST_STATUS_ID) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public String getREQUEST_STATUS_NAME() {
		return Utiles.esNulo(REQUEST_STATUS_NAME);

	}

	public void setREQUEST_STATUS_NAME(String REQUEST_STATUS_NAME) {
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
	}

	public String getREQUEST_STATUS_SHOW() {
		return Utiles.esNulo(REQUEST_STATUS_SHOW);

	}

	public void setREQUEST_STATUS_SHOW(String REQUEST_STATUS_SHOW) {
		this.REQUEST_STATUS_SHOW = REQUEST_STATUS_SHOW;
	}

	public boolean compare(RequestStatusBean Object) throws Exception {
		if (this.getREQUEST_STATUS_ID() != Object.getREQUEST_STATUS_ID()) {
			return false;
		}
		if (!this.getREQUEST_STATUS_NAME().equals(Object.getREQUEST_STATUS_NAME())) {
			return false;
		}
		if (!this.getREQUEST_STATUS_SHOW().equals(Object.getREQUEST_STATUS_SHOW())) {
			return false;
		}
		return true;
	}

}
