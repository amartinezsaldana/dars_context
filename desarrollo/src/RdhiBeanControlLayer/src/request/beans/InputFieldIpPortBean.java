package request.beans;

import java.io.Serializable;

public class InputFieldIpPortBean implements Serializable{
	private String ip;
	private int port;
	
	public InputFieldIpPortBean() {
		super();
	}

	public InputFieldIpPortBean(String ip, int port) {
		super();
		this.ip = ip;
		this.port = port;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public int getPort() {
		return port;
	}

	public void setPort(int port) {
		this.port = port;
	}
	
}
