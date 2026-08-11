// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc009CatalogueBean {

	private long LC009_ID;
	private long LC009_CATALOG_TYPE_ID;
	private String LC009_CATALOG_VALUE;
	private String LC009_CATALOG_SHOW;
	private String LC009_CATALOG_DESC;
	private long LC009_IN_FIELD_TYP_ID;
	private long LC009_SERVICE_ID;
	private long LC009_SERVICE_BLOCK_ID;
	private long LC009_DATA_CATEGORY_ID;
	private long LC009_QUERY_TYPE_ID;
	private long LC009_REQ_FIELD_TYPE_ID;
	private long LC009_REQ_RSP_DATA_TYPE_ID;
	private String LC009_CATALOGUE_CODE;

	public Lc009CatalogueBean() {
	}

	public Lc009CatalogueBean(long LC009_ID, long LC009_CATALOG_TYPE_ID) {
		this.LC009_ID = LC009_ID;
		this.LC009_CATALOG_TYPE_ID = LC009_CATALOG_TYPE_ID;
	}

	public Lc009CatalogueBean(long LC009_ID, long LC009_CATALOG_TYPE_ID, String LC009_CATALOG_VALUE,
			String LC009_CATALOG_SHOW, String LC009_CATALOG_DESC, long LC009_IN_FIELD_TYP_ID, long LC009_SERVICE_ID,
			long LC009_SERVICE_BLOCK_ID, long LC009_DATA_CATEGORY_ID, long LC009_QUERY_TYPE_ID,
			long LC009_REQ_FIELD_TYPE_ID, long LC009_REQ_RSP_DATA_TYPE_ID, String LC009_CATALOGUE_CODE) {
		this.LC009_ID = LC009_ID;
		this.LC009_CATALOG_TYPE_ID = LC009_CATALOG_TYPE_ID;
		this.LC009_CATALOG_VALUE = LC009_CATALOG_VALUE;
		this.LC009_CATALOG_SHOW = LC009_CATALOG_SHOW;
		this.LC009_CATALOG_DESC = LC009_CATALOG_DESC;
		this.LC009_IN_FIELD_TYP_ID = LC009_IN_FIELD_TYP_ID;
		this.LC009_SERVICE_ID = LC009_SERVICE_ID;
		this.LC009_SERVICE_BLOCK_ID = LC009_SERVICE_BLOCK_ID;
		this.LC009_DATA_CATEGORY_ID = LC009_DATA_CATEGORY_ID;
		this.LC009_QUERY_TYPE_ID = LC009_QUERY_TYPE_ID;
		this.LC009_REQ_FIELD_TYPE_ID = LC009_REQ_FIELD_TYPE_ID;
		this.LC009_REQ_RSP_DATA_TYPE_ID = LC009_REQ_RSP_DATA_TYPE_ID;
		this.LC009_CATALOGUE_CODE = LC009_CATALOGUE_CODE;
	}

	public long getLC009_ID() {
		return LC009_ID;

	}

	public void setLC009_ID(long LC009_ID) {
		this.LC009_ID = LC009_ID;
	}

	public long getLC009_CATALOG_TYPE_ID() {
		return LC009_CATALOG_TYPE_ID;

	}

	public void setLC009_CATALOG_TYPE_ID(long LC009_CATALOG_TYPE_ID) {
		this.LC009_CATALOG_TYPE_ID = LC009_CATALOG_TYPE_ID;
	}

	public String getLC009_CATALOG_VALUE() {
		return Utiles.esNulo(LC009_CATALOG_VALUE);

	}

	public void setLC009_CATALOG_VALUE(String LC009_CATALOG_VALUE) {
		this.LC009_CATALOG_VALUE = LC009_CATALOG_VALUE;
	}

	public String getLC009_CATALOG_SHOW() {
		return Utiles.esNulo(LC009_CATALOG_SHOW);

	}

	public void setLC009_CATALOG_SHOW(String LC009_CATALOG_SHOW) {
		this.LC009_CATALOG_SHOW = LC009_CATALOG_SHOW;
	}

	public String getLC009_CATALOG_DESC() {
		return Utiles.esNulo(LC009_CATALOG_DESC);

	}

	public void setLC009_CATALOG_DESC(String LC009_CATALOG_DESC) {
		this.LC009_CATALOG_DESC = LC009_CATALOG_DESC;
	}

	public long getLC009_IN_FIELD_TYP_ID() {
		return LC009_IN_FIELD_TYP_ID;

	}

	public void setLC009_IN_FIELD_TYP_ID(long LC009_IN_FIELD_TYP_ID) {
		this.LC009_IN_FIELD_TYP_ID = LC009_IN_FIELD_TYP_ID;
	}

	public long getLC009_SERVICE_ID() {
		return LC009_SERVICE_ID;

	}

	public void setLC009_SERVICE_ID(long LC009_SERVICE_ID) {
		this.LC009_SERVICE_ID = LC009_SERVICE_ID;
	}

	public long getLC009_SERVICE_BLOCK_ID() {
		return LC009_SERVICE_BLOCK_ID;

	}

	public void setLC009_SERVICE_BLOCK_ID(long LC009_SERVICE_BLOCK_ID) {
		this.LC009_SERVICE_BLOCK_ID = LC009_SERVICE_BLOCK_ID;
	}

	public long getLC009_DATA_CATEGORY_ID() {
		return LC009_DATA_CATEGORY_ID;

	}

	public void setLC009_DATA_CATEGORY_ID(long LC009_DATA_CATEGORY_ID) {
		this.LC009_DATA_CATEGORY_ID = LC009_DATA_CATEGORY_ID;
	}

	public long getLC009_QUERY_TYPE_ID() {
		return LC009_QUERY_TYPE_ID;

	}

	public void setLC009_QUERY_TYPE_ID(long LC009_QUERY_TYPE_ID) {
		this.LC009_QUERY_TYPE_ID = LC009_QUERY_TYPE_ID;
	}

	public long getLC009_REQ_FIELD_TYPE_ID() {
		return LC009_REQ_FIELD_TYPE_ID;

	}

	public void setLC009_REQ_FIELD_TYPE_ID(long LC009_REQ_FIELD_TYPE_ID) {
		this.LC009_REQ_FIELD_TYPE_ID = LC009_REQ_FIELD_TYPE_ID;
	}

	public long getLC009_REQ_RSP_DATA_TYPE_ID() {
		return LC009_REQ_RSP_DATA_TYPE_ID;

	}

	public void setLC009_REQ_RSP_DATA_TYPE_ID(long LC009_REQ_RSP_DATA_TYPE_ID) {
		this.LC009_REQ_RSP_DATA_TYPE_ID = LC009_REQ_RSP_DATA_TYPE_ID;
	}

	public String getLC009_CATALOGUE_CODE() {
		return Utiles.esNulo(LC009_CATALOGUE_CODE);

	}

	public void setLC009_CATALOGUE_CODE(String LC009_CATALOGUE_CODE) {
		this.LC009_CATALOGUE_CODE = LC009_CATALOGUE_CODE;
	}

	public boolean compare(Lc009CatalogueBean Object) throws Exception {
		if (this.getLC009_ID() != Object.getLC009_ID()) {
			return false;
		}
		if (this.getLC009_CATALOG_TYPE_ID() != Object.getLC009_CATALOG_TYPE_ID()) {
			return false;
		}
		if (!this.getLC009_CATALOG_VALUE().equals(Object.getLC009_CATALOG_VALUE())) {
			return false;
		}
		if (!this.getLC009_CATALOG_SHOW().equals(Object.getLC009_CATALOG_SHOW())) {
			return false;
		}
		if (!this.getLC009_CATALOG_DESC().equals(Object.getLC009_CATALOG_DESC())) {
			return false;
		}
		if (this.getLC009_IN_FIELD_TYP_ID() != Object.getLC009_IN_FIELD_TYP_ID()) {
			return false;
		}
		if (this.getLC009_SERVICE_ID() != Object.getLC009_SERVICE_ID()) {
			return false;
		}
		if (this.getLC009_SERVICE_BLOCK_ID() != Object.getLC009_SERVICE_BLOCK_ID()) {
			return false;
		}
		if (this.getLC009_DATA_CATEGORY_ID() != Object.getLC009_DATA_CATEGORY_ID()) {
			return false;
		}
		if (this.getLC009_QUERY_TYPE_ID() != Object.getLC009_QUERY_TYPE_ID()) {
			return false;
		}
		if (this.getLC009_REQ_FIELD_TYPE_ID() != Object.getLC009_REQ_FIELD_TYPE_ID()) {
			return false;
		}
		if (this.getLC009_REQ_RSP_DATA_TYPE_ID() != Object.getLC009_REQ_RSP_DATA_TYPE_ID()) {
			return false;
		}
		if (!this.getLC009_CATALOGUE_CODE().equals(Object.getLC009_CATALOGUE_CODE())) {
			return false;
		}
		return true;
	}

}
