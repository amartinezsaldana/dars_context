package request.beans;

import java.io.Serializable;

public class GetStatusRequestBean implements Serializable{
	DataHeaderBean dataHeader;
	
	public GetStatusRequestBean() {
	}

	public GetStatusRequestBean(DataHeaderBean dataHeader) {
		this.dataHeader = dataHeader;
	}

	public DataHeaderBean getDataHeader() {
		return dataHeader;
	}

	public void setDataHeader(DataHeaderBean dataHeader) {
		this.dataHeader = dataHeader;
	}
}
