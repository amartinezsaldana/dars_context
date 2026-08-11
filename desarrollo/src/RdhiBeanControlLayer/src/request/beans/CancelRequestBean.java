package request.beans;

import java.io.Serializable;

public class CancelRequestBean implements Serializable{
	DataHeaderBean dataHeader;
	
	public CancelRequestBean() {
	}

	public CancelRequestBean(String requestNumber, DataHeaderBean dataheader) {
		this.dataHeader = dataheader;
	}

	
	public DataHeaderBean getDataHeader() {
		return dataHeader;
	}

	public void setDataHeader(DataHeaderBean dataheader) {
		this.dataHeader = dataheader;
	}
}
