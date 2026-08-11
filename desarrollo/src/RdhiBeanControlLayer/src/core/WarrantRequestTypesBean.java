// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class WarrantRequestTypesBean {

	private long WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_REQUEST_TYPE_NAME;
	private String WARRANT_REQUEST_TYPE_DESC;

	public WarrantRequestTypesBean() {
	}

	public WarrantRequestTypesBean(long WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public WarrantRequestTypesBean(long WARRANT_REQUEST_TYPE_ID, String WARRANT_REQUEST_TYPE_NAME,
			String WARRANT_REQUEST_TYPE_DESC) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
		this.WARRANT_REQUEST_TYPE_NAME = WARRANT_REQUEST_TYPE_NAME;
		this.WARRANT_REQUEST_TYPE_DESC = WARRANT_REQUEST_TYPE_DESC;
	}

	public long getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;

	}

	public void setWARRANT_REQUEST_TYPE_ID(long WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(WARRANT_REQUEST_TYPE_NAME);

	}

	public void setWARRANT_REQUEST_TYPE_NAME(String WARRANT_REQUEST_TYPE_NAME) {
		this.WARRANT_REQUEST_TYPE_NAME = WARRANT_REQUEST_TYPE_NAME;
	}

	public String getWARRANT_REQUEST_TYPE_DESC() {
		return Utiles.esNulo(WARRANT_REQUEST_TYPE_DESC);

	}

	public void setWARRANT_REQUEST_TYPE_DESC(String WARRANT_REQUEST_TYPE_DESC) {
		this.WARRANT_REQUEST_TYPE_DESC = WARRANT_REQUEST_TYPE_DESC;
	}

	public boolean compare(WarrantRequestTypesBean Object) throws Exception {
		if (this.getWARRANT_REQUEST_TYPE_ID() != Object.getWARRANT_REQUEST_TYPE_ID()) {
			return false;
		}
		if (!this.getWARRANT_REQUEST_TYPE_NAME().equals(Object.getWARRANT_REQUEST_TYPE_NAME())) {
			return false;
		}
		if (!this.getWARRANT_REQUEST_TYPE_DESC().equals(Object.getWARRANT_REQUEST_TYPE_DESC())) {
			return false;
		}
		return true;
	}

}
