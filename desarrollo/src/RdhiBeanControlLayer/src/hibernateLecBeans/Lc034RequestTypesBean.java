// Generated 13-nov-2019 17:38:28 by Hibernate Tools 4.0.1.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc034RequestTypesBean {

	private long LC034_ID;
	private String LC034_REQUEST_TYPE_NAME;
	private String LC034_REQUEST_TYPE_DESC;

	public Lc034RequestTypesBean() {
	}

	public Lc034RequestTypesBean(long LC034_ID) {
		this.LC034_ID = LC034_ID;
	}

	public Lc034RequestTypesBean(long LC034_ID, String LC034_REQUEST_TYPE_NAME, String LC034_REQUEST_TYPE_DESC) {
		this.LC034_ID = LC034_ID;
		this.LC034_REQUEST_TYPE_NAME = LC034_REQUEST_TYPE_NAME;
		this.LC034_REQUEST_TYPE_DESC = LC034_REQUEST_TYPE_DESC;
	}

	public long getLC034_ID() {
		return LC034_ID;

	}

	public void setLC034_ID(long LC034_ID) {
		this.LC034_ID = LC034_ID;
	}

	public String getLC034_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(LC034_REQUEST_TYPE_NAME);

	}

	public void setLC034_REQUEST_TYPE_NAME(String LC034_REQUEST_TYPE_NAME) {
		this.LC034_REQUEST_TYPE_NAME = LC034_REQUEST_TYPE_NAME;
	}

	public String getLC034_REQUEST_TYPE_DESC() {
		return Utiles.esNulo(LC034_REQUEST_TYPE_DESC);

	}

	public void setLC034_REQUEST_TYPE_DESC(String LC034_REQUEST_TYPE_DESC) {
		this.LC034_REQUEST_TYPE_DESC = LC034_REQUEST_TYPE_DESC;
	}

	public boolean compare(Lc034RequestTypesBean Object) throws Exception {
		if (this.getLC034_ID() != Object.getLC034_ID()) {
			return false;
		}
		if (!this.getLC034_REQUEST_TYPE_NAME().equals(Object.getLC034_REQUEST_TYPE_NAME())) {
			return false;
		}
		if (!this.getLC034_REQUEST_TYPE_DESC().equals(Object.getLC034_REQUEST_TYPE_DESC())) {
			return false;
		}
		return true;
	}

}
