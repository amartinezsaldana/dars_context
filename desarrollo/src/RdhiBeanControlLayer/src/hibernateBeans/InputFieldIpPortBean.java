// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InputFieldIpPortBean {

	private int INPUT_FIELD_IP_PORT_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String IP_V4_BINARY_ADD;
	private String IP_V6_BINARY_ADD;
	private String IP_TEXT_ADD;
	private int PORT_NUMBER;

	public InputFieldIpPortBean() {
	}

	public InputFieldIpPortBean(int INPUT_FIELD_IP_PORT_ID,
			int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldIpPortBean(int INPUT_FIELD_IP_PORT_ID,
			int INPUT_FIELD_TYPE_ID, String IP_V4_BINARY_ADD,
			String IP_V6_BINARY_ADD, String IP_TEXT_ADD, int PORT_NUMBER) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.IP_V4_BINARY_ADD = IP_V4_BINARY_ADD;
		this.IP_V6_BINARY_ADD = IP_V6_BINARY_ADD;
		this.IP_TEXT_ADD = IP_TEXT_ADD;
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public int getINPUT_FIELD_IP_PORT_ID() {
		return INPUT_FIELD_IP_PORT_ID;

	}

	public void setINPUT_FIELD_IP_PORT_ID(int INPUT_FIELD_IP_PORT_ID) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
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

	public int getPORT_NUMBER() {
		return PORT_NUMBER;

	}

	public void setPORT_NUMBER(int PORT_NUMBER) {
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public boolean compare(InputFieldIpPortBean Object) throws Exception {
		if (this.getINPUT_FIELD_IP_PORT_ID() != Object
				.getINPUT_FIELD_IP_PORT_ID()) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INPUT_FIELD_IP_PORT_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_IP_PORT_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			IP_V4_BINARY_ADD = Utiles.getParameter(req, "IP_V4_BINARY_ADD"
					+ Utiles.esNulo(sufix));
			IP_V6_BINARY_ADD = Utiles.getParameter(req, "IP_V6_BINARY_ADD"
					+ Utiles.esNulo(sufix));
			IP_TEXT_ADD = Utiles.getParameter(req,
					"IP_TEXT_ADD" + Utiles.esNulo(sufix));
			PORT_NUMBER = Utiles.getParameterInt(req,
					"PORT_NUMBER" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
