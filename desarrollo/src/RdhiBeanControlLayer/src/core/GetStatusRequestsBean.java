// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class GetStatusRequestsBean {

	private long GET_STATUS_REQUEST_ID;
	private String RD_HEADER_ID;
	private long DATA_HEADER_ID;
	private long SENT_REQUEST_ID;
	private long REQUEST_STATUS_ID;

	public GetStatusRequestsBean() {
	}

	public GetStatusRequestsBean(long GET_STATUS_REQUEST_ID, String RD_HEADER_ID, long DATA_HEADER_ID,
			long SENT_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public GetStatusRequestsBean(long GET_STATUS_REQUEST_ID, String RD_HEADER_ID, long DATA_HEADER_ID,
			long SENT_REQUEST_ID, long REQUEST_STATUS_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public long getGET_STATUS_REQUEST_ID() {
		return GET_STATUS_REQUEST_ID;

	}

	public void setGET_STATUS_REQUEST_ID(long GET_STATUS_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
	}

	public String getRD_HEADER_ID() {
		return Utiles.esNulo(RD_HEADER_ID);

	}

	public void setRD_HEADER_ID(String RD_HEADER_ID) {
		this.RD_HEADER_ID = RD_HEADER_ID;
	}

	public long getDATA_HEADER_ID() {
		return DATA_HEADER_ID;

	}

	public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public long getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;

	}

	public void setSENT_REQUEST_ID(long SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public long getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;

	}

	public void setREQUEST_STATUS_ID(long REQUEST_STATUS_ID) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public boolean compare(GetStatusRequestsBean Object) throws Exception {
		if (this.getGET_STATUS_REQUEST_ID() != Object.getGET_STATUS_REQUEST_ID()) {
			return false;
		}
		if (!this.getRD_HEADER_ID().equals(Object.getRD_HEADER_ID())) {
			return false;
		}
		if (this.getDATA_HEADER_ID() != Object.getDATA_HEADER_ID()) {
			return false;
		}
		if (this.getSENT_REQUEST_ID() != Object.getSENT_REQUEST_ID()) {
			return false;
		}
		if (this.getREQUEST_STATUS_ID() != Object.getREQUEST_STATUS_ID()) {
			return false;
		}
		return true;
	}

}
