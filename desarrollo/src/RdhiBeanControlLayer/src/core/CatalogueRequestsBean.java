// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class CatalogueRequestsBean {

	private long CR_ID;
	private long CATALOGUE_REQUEST_ID;
	private String CATALOGUE_REQUEST_VALUE;
	private String CATALOGUE_REQUEST_SHOW;
	private long IN_FIELD_TYPE_ID;
	private String CATALOGUE_REQUEST_DESC;
	private long SERVICE_ID;
	private String SERVICE_BLOCK_ID;
	private long DATA_CATEGORY_ID;
	private long QUERY_TYPE_ID;
	private long REQ_FIELD_TYPE_ID;
	private long REQ_RSP_DATA_TYPE_ID;
	private String CR_PREALTA;

	public CatalogueRequestsBean() {
	}

	public CatalogueRequestsBean(long CR_ID, long CATALOGUE_REQUEST_ID, String CATALOGUE_REQUEST_VALUE) {
		this.CR_ID = CR_ID;
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
	}

	public CatalogueRequestsBean(long CR_ID, long CATALOGUE_REQUEST_ID, String CATALOGUE_REQUEST_VALUE,
			String CATALOGUE_REQUEST_SHOW, long IN_FIELD_TYPE_ID, String CATALOGUE_REQUEST_DESC, long SERVICE_ID,
			String SERVICE_BLOCK_ID, long DATA_CATEGORY_ID, long QUERY_TYPE_ID, long REQ_FIELD_TYPE_ID,
			long REQ_RSP_DATA_TYPE_ID, String CR_PREALTA) {
		this.CR_ID = CR_ID;
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
		this.CATALOGUE_REQUEST_SHOW = CATALOGUE_REQUEST_SHOW;
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.CATALOGUE_REQUEST_DESC = CATALOGUE_REQUEST_DESC;
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
		this.CR_PREALTA = CR_PREALTA;
	}

	public long getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getCATALOGUE_REQUEST_ID() {
		return CATALOGUE_REQUEST_ID;

	}

	public void setCATALOGUE_REQUEST_ID(long CATALOGUE_REQUEST_ID) {
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
	}

	public String getCATALOGUE_REQUEST_VALUE() {
		return Utiles.esNulo(CATALOGUE_REQUEST_VALUE);

	}

	public void setCATALOGUE_REQUEST_VALUE(String CATALOGUE_REQUEST_VALUE) {
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
	}

	public String getCATALOGUE_REQUEST_SHOW() {
		return Utiles.esNulo(CATALOGUE_REQUEST_SHOW);

	}

	public void setCATALOGUE_REQUEST_SHOW(String CATALOGUE_REQUEST_SHOW) {
		this.CATALOGUE_REQUEST_SHOW = CATALOGUE_REQUEST_SHOW;
	}

	public long getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;

	}

	public void setIN_FIELD_TYPE_ID(long IN_FIELD_TYPE_ID) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
	}

	public String getCATALOGUE_REQUEST_DESC() {
		return Utiles.esNulo(CATALOGUE_REQUEST_DESC);

	}

	public void setCATALOGUE_REQUEST_DESC(String CATALOGUE_REQUEST_DESC) {
		this.CATALOGUE_REQUEST_DESC = CATALOGUE_REQUEST_DESC;
	}

	public long getSERVICE_ID() {
		return SERVICE_ID;

	}

	public void setSERVICE_ID(long SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);

	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public long getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;

	}

	public void setDATA_CATEGORY_ID(long DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public long getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;

	}

	public void setQUERY_TYPE_ID(long QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public long getREQ_FIELD_TYPE_ID() {
		return REQ_FIELD_TYPE_ID;

	}

	public void setREQ_FIELD_TYPE_ID(long REQ_FIELD_TYPE_ID) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
	}

	public long getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;

	}

	public void setREQ_RSP_DATA_TYPE_ID(long REQ_RSP_DATA_TYPE_ID) {
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
	}

	public String getCR_PREALTA() {
		return Utiles.esNulo(CR_PREALTA);

	}

	public void setCR_PREALTA(String CR_PREALTA) {
		this.CR_PREALTA = CR_PREALTA;
	}

	public boolean compare(CatalogueRequestsBean Object) throws Exception {
		if (this.getCR_ID() != Object.getCR_ID()) {
			return false;
		}
		if (this.getCATALOGUE_REQUEST_ID() != Object.getCATALOGUE_REQUEST_ID()) {
			return false;
		}
		if (!this.getCATALOGUE_REQUEST_VALUE().equals(Object.getCATALOGUE_REQUEST_VALUE())) {
			return false;
		}
		if (!this.getCATALOGUE_REQUEST_SHOW().equals(Object.getCATALOGUE_REQUEST_SHOW())) {
			return false;
		}
		if (this.getIN_FIELD_TYPE_ID() != Object.getIN_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getCATALOGUE_REQUEST_DESC().equals(Object.getCATALOGUE_REQUEST_DESC())) {
			return false;
		}
		if (this.getSERVICE_ID() != Object.getSERVICE_ID()) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_ID().equals(Object.getSERVICE_BLOCK_ID())) {
			return false;
		}
		if (this.getDATA_CATEGORY_ID() != Object.getDATA_CATEGORY_ID()) {
			return false;
		}
		if (this.getQUERY_TYPE_ID() != Object.getQUERY_TYPE_ID()) {
			return false;
		}
		if (this.getREQ_FIELD_TYPE_ID() != Object.getREQ_FIELD_TYPE_ID()) {
			return false;
		}
		if (this.getREQ_RSP_DATA_TYPE_ID() != Object.getREQ_RSP_DATA_TYPE_ID()) {
			return false;
		}
		if (!this.getCR_PREALTA().equals(Object.getCR_PREALTA())) {
			return false;
		}
		return true;
	}

}
