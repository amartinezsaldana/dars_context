package request.beans;

import java.io.Serializable;

public class ResponseBean implements Serializable{
	//Indica si se ha generado correctamente la peticion (OK) o no (KO)
	String response;
	String msgResponse;
	
	public ResponseBean() {
		super();
	}

	public ResponseBean(String response, String msgResponse) {
		super();
		this.response = response;
		this.msgResponse = msgResponse;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	public String getMsgResponse() {
		return msgResponse;
	}

	public void setMsgResponse(String msgResponse) {
		this.msgResponse = msgResponse;
	}
}
