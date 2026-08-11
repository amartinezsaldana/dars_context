// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldIpPortBean {

	private long INPUT_FIELD_IP_PORT_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String IP_V4_BINARY_ADD;
	private String IP_V6_BINARY_ADD;
	private String IP_TEXT_ADD;
	private long PORT_NUMBER;

	public InputFieldIpPortBean() {
	}

	public InputFieldIpPortBean(long INPUT_FIELD_IP_PORT_ID, long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldIpPortBean(long INPUT_FIELD_IP_PORT_ID, long INPUT_FIELD_TYPE_ID, String IP_V4_BINARY_ADD,
			String IP_V6_BINARY_ADD, String IP_TEXT_ADD, long PORT_NUMBER) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.IP_V4_BINARY_ADD = IP_V4_BINARY_ADD;
		this.IP_V6_BINARY_ADD = IP_V6_BINARY_ADD;
		this.IP_TEXT_ADD = IP_TEXT_ADD;
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public long getINPUT_FIELD_IP_PORT_ID() {
		return INPUT_FIELD_IP_PORT_ID;

	}

	public void setINPUT_FIELD_IP_PORT_ID(long INPUT_FIELD_IP_PORT_ID) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getIP_V4_BINARY_ADD() {
		return Utiles.esNulo(IP_V4_BINARY_ADD);

	}

	public void setIP_V4_BINARY_ADD(String IP_V4_BINARY_ADD) {
		this.IP_V4_BINARY_ADD = IP_V4_BINARY_ADD;
	}

	public String getIP_V6_BINARY_ADD() {
		return Utiles.esNulo(IP_V6_BINARY_ADD);

	}

	public void setIP_V6_BINARY_ADD(String IP_V6_BINARY_ADD) {
		this.IP_V6_BINARY_ADD = IP_V6_BINARY_ADD;
	}

	public String getIP_TEXT_ADD() {
		return Utiles.esNulo(IP_TEXT_ADD);

	}

	public void setIP_TEXT_ADD(String IP_TEXT_ADD) {
		this.IP_TEXT_ADD = IP_TEXT_ADD;
	}

	public long getPORT_NUMBER() {
		return PORT_NUMBER;

	}

	public void setPORT_NUMBER(long PORT_NUMBER) {
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public boolean compare(InputFieldIpPortBean Object) throws Exception {
		if (this.getINPUT_FIELD_IP_PORT_ID() != Object.getINPUT_FIELD_IP_PORT_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getIP_V4_BINARY_ADD().equals(Object.getIP_V4_BINARY_ADD())) {
			return false;
		}
		if (!this.getIP_V6_BINARY_ADD().equals(Object.getIP_V6_BINARY_ADD())) {
			return false;
		}
		if (!this.getIP_TEXT_ADD().equals(Object.getIP_TEXT_ADD())) {
			return false;
		}
		if (this.getPORT_NUMBER() != Object.getPORT_NUMBER()) {
			return false;
		}
		return true;
	}

}
