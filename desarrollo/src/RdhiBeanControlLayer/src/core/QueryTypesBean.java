// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class QueryTypesBean {

	private long QUERY_TYPE_ID;
	private String QUERY_TYPE_VALUE;
	private String QUERY_TYPE_SHOW;
	private String QUERY_TYPE_DESC;

	public QueryTypesBean() {
	}

	public QueryTypesBean(long QUERY_TYPE_ID, String QUERY_TYPE_VALUE) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
	}

	public QueryTypesBean(long QUERY_TYPE_ID, String QUERY_TYPE_VALUE, String QUERY_TYPE_SHOW, String QUERY_TYPE_DESC) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
		this.QUERY_TYPE_SHOW = QUERY_TYPE_SHOW;
		this.QUERY_TYPE_DESC = QUERY_TYPE_DESC;
	}

	public long getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;

	}

	public void setQUERY_TYPE_ID(long QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public String getQUERY_TYPE_VALUE() {
		return Utiles.esNulo(QUERY_TYPE_VALUE);

	}

	public void setQUERY_TYPE_VALUE(String QUERY_TYPE_VALUE) {
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
	}

	public String getQUERY_TYPE_SHOW() {
		return Utiles.esNulo(QUERY_TYPE_SHOW);

	}

	public void setQUERY_TYPE_SHOW(String QUERY_TYPE_SHOW) {
		this.QUERY_TYPE_SHOW = QUERY_TYPE_SHOW;
	}

	public String getQUERY_TYPE_DESC() {
		return Utiles.esNulo(QUERY_TYPE_DESC);

	}

	public void setQUERY_TYPE_DESC(String QUERY_TYPE_DESC) {
		this.QUERY_TYPE_DESC = QUERY_TYPE_DESC;
	}

	public boolean compare(QueryTypesBean Object) throws Exception {
		if (this.getQUERY_TYPE_ID() != Object.getQUERY_TYPE_ID()) {
			return false;
		}
		if (!this.getQUERY_TYPE_VALUE().equals(Object.getQUERY_TYPE_VALUE())) {
			return false;
		}
		if (!this.getQUERY_TYPE_SHOW().equals(Object.getQUERY_TYPE_SHOW())) {
			return false;
		}
		if (!this.getQUERY_TYPE_DESC().equals(Object.getQUERY_TYPE_DESC())) {
			return false;
		}
		return true;
	}

}
