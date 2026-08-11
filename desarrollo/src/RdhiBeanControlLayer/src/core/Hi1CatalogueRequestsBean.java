// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1CatalogueRequestsBean {

	private long HI1_CATALOGUE_REQUEST_ID;
	private String CR_VALUE;
	private String CR_SHOW;
	private long HI1_FILE_TYPE_ID;
	private long INPUT_FIELD_TYPE_ID;
	private long INTERCEPTION_CRITERIA_ID;

	public Hi1CatalogueRequestsBean() {
	}

	public Hi1CatalogueRequestsBean(long HI1_CATALOGUE_REQUEST_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
	}

	public Hi1CatalogueRequestsBean(long HI1_CATALOGUE_REQUEST_ID, String CR_VALUE, String CR_SHOW,
			long HI1_FILE_TYPE_ID, long INPUT_FIELD_TYPE_ID, long INTERCEPTION_CRITERIA_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
		this.CR_VALUE = CR_VALUE;
		this.CR_SHOW = CR_SHOW;
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public long getHI1_CATALOGUE_REQUEST_ID() {
		return HI1_CATALOGUE_REQUEST_ID;

	}

	public void setHI1_CATALOGUE_REQUEST_ID(long HI1_CATALOGUE_REQUEST_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
	}

	public String getCR_VALUE() {
		return Utiles.esNulo(CR_VALUE);

	}

	public void setCR_VALUE(String CR_VALUE) {
		this.CR_VALUE = CR_VALUE;
	}

	public String getCR_SHOW() {
		return Utiles.esNulo(CR_SHOW);

	}

	public void setCR_SHOW(String CR_SHOW) {
		this.CR_SHOW = CR_SHOW;
	}

	public long getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;

	}

	public void setHI1_FILE_TYPE_ID(long HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public long getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;

	}

	public void setINTERCEPTION_CRITERIA_ID(long INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public boolean compare(Hi1CatalogueRequestsBean Object) throws Exception {
		if (this.getHI1_CATALOGUE_REQUEST_ID() != Object.getHI1_CATALOGUE_REQUEST_ID()) {
			return false;
		}
		if (!this.getCR_VALUE().equals(Object.getCR_VALUE())) {
			return false;
		}
		if (!this.getCR_SHOW().equals(Object.getCR_SHOW())) {
			return false;
		}
		if (this.getHI1_FILE_TYPE_ID() != Object.getHI1_FILE_TYPE_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (this.getINTERCEPTION_CRITERIA_ID() != Object.getINTERCEPTION_CRITERIA_ID()) {
			return false;
		}
		return true;
	}

}
