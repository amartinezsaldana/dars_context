// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class DataCategoriesBean {

	private long DATA_CATEGORY_ID;
	private String DATA_CATEGORY_VALUE;
	private String DATA_CATEGORY_SHOW;
	private String DATA_CATEGORY_DESC;

	public DataCategoriesBean() {
	}

	public DataCategoriesBean(long DATA_CATEGORY_ID, String DATA_CATEGORY_VALUE, String DATA_CATEGORY_SHOW) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
	}

	public DataCategoriesBean(long DATA_CATEGORY_ID, String DATA_CATEGORY_VALUE, String DATA_CATEGORY_SHOW,
			String DATA_CATEGORY_DESC) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
		this.DATA_CATEGORY_DESC = DATA_CATEGORY_DESC;
	}

	public long getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;

	}

	public void setDATA_CATEGORY_ID(long DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public String getDATA_CATEGORY_VALUE() {
		return Utiles.esNulo(DATA_CATEGORY_VALUE);

	}

	public void setDATA_CATEGORY_VALUE(String DATA_CATEGORY_VALUE) {
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
	}

	public String getDATA_CATEGORY_SHOW() {
		return Utiles.esNulo(DATA_CATEGORY_SHOW);

	}

	public void setDATA_CATEGORY_SHOW(String DATA_CATEGORY_SHOW) {
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
	}

	public String getDATA_CATEGORY_DESC() {
		return Utiles.esNulo(DATA_CATEGORY_DESC);

	}

	public void setDATA_CATEGORY_DESC(String DATA_CATEGORY_DESC) {
		this.DATA_CATEGORY_DESC = DATA_CATEGORY_DESC;
	}

	public boolean compare(DataCategoriesBean Object) throws Exception {
		if (this.getDATA_CATEGORY_ID() != Object.getDATA_CATEGORY_ID()) {
			return false;
		}
		if (!this.getDATA_CATEGORY_VALUE().equals(Object.getDATA_CATEGORY_VALUE())) {
			return false;
		}
		if (!this.getDATA_CATEGORY_SHOW().equals(Object.getDATA_CATEGORY_SHOW())) {
			return false;
		}
		if (!this.getDATA_CATEGORY_DESC().equals(Object.getDATA_CATEGORY_DESC())) {
			return false;
		}
		return true;
	}

}
