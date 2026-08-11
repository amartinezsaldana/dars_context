// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class RequestFieldTypesBean {

	private long REQ_FIELD_TYPE_ID;
	private String REQ_FIELD_TYPE_VALUE;
	private String REQ_FIELD_TYPE_SHOW;
	private String REQ_FIELD_TYPE_DESC;

	public RequestFieldTypesBean() {
	}

	public RequestFieldTypesBean(long REQ_FIELD_TYPE_ID, String REQ_FIELD_TYPE_VALUE) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
	}

	public RequestFieldTypesBean(long REQ_FIELD_TYPE_ID, String REQ_FIELD_TYPE_VALUE, String REQ_FIELD_TYPE_SHOW,
			String REQ_FIELD_TYPE_DESC) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
		this.REQ_FIELD_TYPE_SHOW = REQ_FIELD_TYPE_SHOW;
		this.REQ_FIELD_TYPE_DESC = REQ_FIELD_TYPE_DESC;
	}

	public long getREQ_FIELD_TYPE_ID() {
		return REQ_FIELD_TYPE_ID;

	}

	public void setREQ_FIELD_TYPE_ID(long REQ_FIELD_TYPE_ID) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
	}

	public String getREQ_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(REQ_FIELD_TYPE_VALUE);

	}

	public void setREQ_FIELD_TYPE_VALUE(String REQ_FIELD_TYPE_VALUE) {
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
	}

	public String getREQ_FIELD_TYPE_SHOW() {
		return Utiles.esNulo(REQ_FIELD_TYPE_SHOW);

	}

	public void setREQ_FIELD_TYPE_SHOW(String REQ_FIELD_TYPE_SHOW) {
		this.REQ_FIELD_TYPE_SHOW = REQ_FIELD_TYPE_SHOW;
	}

	public String getREQ_FIELD_TYPE_DESC() {
		return Utiles.esNulo(REQ_FIELD_TYPE_DESC);

	}

	public void setREQ_FIELD_TYPE_DESC(String REQ_FIELD_TYPE_DESC) {
		this.REQ_FIELD_TYPE_DESC = REQ_FIELD_TYPE_DESC;
	}

	public boolean compare(RequestFieldTypesBean Object) throws Exception {
		if (this.getREQ_FIELD_TYPE_ID() != Object.getREQ_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getREQ_FIELD_TYPE_VALUE().equals(Object.getREQ_FIELD_TYPE_VALUE())) {
			return false;
		}
		if (!this.getREQ_FIELD_TYPE_SHOW().equals(Object.getREQ_FIELD_TYPE_SHOW())) {
			return false;
		}
		if (!this.getREQ_FIELD_TYPE_DESC().equals(Object.getREQ_FIELD_TYPE_DESC())) {
			return false;
		}
		return true;
	}

}
