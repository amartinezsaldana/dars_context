// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc014InFieldIpPortBean {

	private long LC014_LC019_ID;
	private String LC014_IP_V4_BINARY_ADD;
	private String LC014_IP_V6_BINARY_ADD;
	private String LC014_IP_TEXT_ADD;
	private long LC014_PORT_NUMBER;
	private long LC014_LC020_ID;

	public Lc014InFieldIpPortBean() {
	}

	public Lc014InFieldIpPortBean(long LC014_LC019_ID, long LC014_LC020_ID) {
		this.LC014_LC019_ID = LC014_LC019_ID;
		this.LC014_LC020_ID = LC014_LC020_ID;
	}

	public Lc014InFieldIpPortBean(long LC014_LC019_ID, String LC014_IP_V4_BINARY_ADD, String LC014_IP_V6_BINARY_ADD,
			String LC014_IP_TEXT_ADD, long LC014_PORT_NUMBER, long LC014_LC020_ID) {
		this.LC014_LC019_ID = LC014_LC019_ID;
		this.LC014_IP_V4_BINARY_ADD = LC014_IP_V4_BINARY_ADD;
		this.LC014_IP_V6_BINARY_ADD = LC014_IP_V6_BINARY_ADD;
		this.LC014_IP_TEXT_ADD = LC014_IP_TEXT_ADD;
		this.LC014_PORT_NUMBER = LC014_PORT_NUMBER;
		this.LC014_LC020_ID = LC014_LC020_ID;
	}

	public long getLC014_LC019_ID() {
		return LC014_LC019_ID;

	}

	public void setLC014_LC019_ID(long LC014_LC019_ID) {
		this.LC014_LC019_ID = LC014_LC019_ID;
	}

	public String getLC014_IP_V4_BINARY_ADD() {
		return Utiles.esNulo(LC014_IP_V4_BINARY_ADD);

	}

	public void setLC014_IP_V4_BINARY_ADD(String LC014_IP_V4_BINARY_ADD) {
		this.LC014_IP_V4_BINARY_ADD = LC014_IP_V4_BINARY_ADD;
	}

	public String getLC014_IP_V6_BINARY_ADD() {
		return Utiles.esNulo(LC014_IP_V6_BINARY_ADD);

	}

	public void setLC014_IP_V6_BINARY_ADD(String LC014_IP_V6_BINARY_ADD) {
		this.LC014_IP_V6_BINARY_ADD = LC014_IP_V6_BINARY_ADD;
	}

	public String getLC014_IP_TEXT_ADD() {
		return Utiles.esNulo(LC014_IP_TEXT_ADD);

	}

	public void setLC014_IP_TEXT_ADD(String LC014_IP_TEXT_ADD) {
		this.LC014_IP_TEXT_ADD = LC014_IP_TEXT_ADD;
	}

	public long getLC014_PORT_NUMBER() {
		return LC014_PORT_NUMBER;

	}

	public void setLC014_PORT_NUMBER(long LC014_PORT_NUMBER) {
		this.LC014_PORT_NUMBER = LC014_PORT_NUMBER;
	}

	public long getLC014_LC020_ID() {
		return LC014_LC020_ID;

	}

	public void setLC014_LC020_ID(long LC014_LC020_ID) {
		this.LC014_LC020_ID = LC014_LC020_ID;
	}

	public boolean compare(Lc014InFieldIpPortBean Object) throws Exception {
		if (this.getLC014_LC019_ID() != Object.getLC014_LC019_ID()) {
			return false;
		}
		if (!this.getLC014_IP_V4_BINARY_ADD().equals(Object.getLC014_IP_V4_BINARY_ADD())) {
			return false;
		}
		if (!this.getLC014_IP_V6_BINARY_ADD().equals(Object.getLC014_IP_V6_BINARY_ADD())) {
			return false;
		}
		if (!this.getLC014_IP_TEXT_ADD().equals(Object.getLC014_IP_TEXT_ADD())) {
			return false;
		}
		if (this.getLC014_PORT_NUMBER() != Object.getLC014_PORT_NUMBER()) {
			return false;
		}
		if (this.getLC014_LC020_ID() != Object.getLC014_LC020_ID()) {
			return false;
		}
		return true;
	}

}
