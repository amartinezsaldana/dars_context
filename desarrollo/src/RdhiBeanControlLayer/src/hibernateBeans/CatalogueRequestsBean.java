// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CatalogueRequestsBean {

	private int CR_ID;
	private int CATALOGUE_REQUEST_ID;
	private String CATALOGUE_REQUEST_VALUE;
	private String CATALOGUE_REQUEST_SHOW;
	private int IN_FIELD_TYPE_ID;
	private String CATALOGUE_REQUEST_DESC;
	private int SERVICE_ID;
	private String SERVICE_BLOCK_ID;
	private int DATA_CATEGORY_ID;
	private int QUERY_TYPE_ID;
	private int REQ_FIELD_TYPE_ID;
	private int REQ_RSP_DATA_TYPE_ID;
	private String CR_PREALTA;

	public CatalogueRequestsBean() {
	}

	public CatalogueRequestsBean(int CR_ID, int CATALOGUE_REQUEST_ID,
			String CATALOGUE_REQUEST_VALUE) {
		this.CR_ID = CR_ID;
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
	}

	public CatalogueRequestsBean(int CR_ID, int CATALOGUE_REQUEST_ID,
			String CATALOGUE_REQUEST_VALUE, String CATALOGUE_REQUEST_SHOW,
			int IN_FIELD_TYPE_ID, String CATALOGUE_REQUEST_DESC,
			int SERVICE_ID, String SERVICE_BLOCK_ID, int DATA_CATEGORY_ID,
			int QUERY_TYPE_ID, int REQ_FIELD_TYPE_ID, int REQ_RSP_DATA_TYPE_ID,
			String CR_PREALTA) {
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

	public int getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getCATALOGUE_REQUEST_ID() {
		return CATALOGUE_REQUEST_ID;

	}

	public void setCATALOGUE_REQUEST_ID(int CATALOGUE_REQUEST_ID) {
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

	public int getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;

	}

	public void setIN_FIELD_TYPE_ID(int IN_FIELD_TYPE_ID) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
	}

	public String getCATALOGUE_REQUEST_DESC() {
		return Utiles.esNulo(CATALOGUE_REQUEST_DESC);

	}

	public void setCATALOGUE_REQUEST_DESC(String CATALOGUE_REQUEST_DESC) {
		this.CATALOGUE_REQUEST_DESC = CATALOGUE_REQUEST_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;

	}

	public void setSERVICE_ID(int SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);

	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public int getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;

	}

	public void setDATA_CATEGORY_ID(int DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public int getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;

	}

	public void setQUERY_TYPE_ID(int QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public int getREQ_FIELD_TYPE_ID() {
		return REQ_FIELD_TYPE_ID;

	}

	public void setREQ_FIELD_TYPE_ID(int REQ_FIELD_TYPE_ID) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
	}

	public int getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;

	}

	public void setREQ_RSP_DATA_TYPE_ID(int REQ_RSP_DATA_TYPE_ID) {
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
		if (!this.getCATALOGUE_REQUEST_VALUE().equals(
				Object.getCATALOGUE_REQUEST_VALUE())) {
			return false;
		}
		if (!this.getCATALOGUE_REQUEST_SHOW().equals(
				Object.getCATALOGUE_REQUEST_SHOW())) {
			return false;
		}
		if (this.getIN_FIELD_TYPE_ID() != Object.getIN_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getCATALOGUE_REQUEST_DESC().equals(
				Object.getCATALOGUE_REQUEST_DESC())) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			CR_ID = Utiles.getParameterInt(req, "CR_ID" + Utiles.esNulo(sufix),
					0);
			CATALOGUE_REQUEST_ID = Utiles.getParameterInt(req,
					"CATALOGUE_REQUEST_ID" + Utiles.esNulo(sufix), 0);
			CATALOGUE_REQUEST_VALUE = Utiles.getParameter(req,
					"CATALOGUE_REQUEST_VALUE" + Utiles.esNulo(sufix));
			CATALOGUE_REQUEST_SHOW = Utiles.getParameter(req,
					"CATALOGUE_REQUEST_SHOW" + Utiles.esNulo(sufix));
			IN_FIELD_TYPE_ID = Utiles.getParameterInt(req, "IN_FIELD_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			CATALOGUE_REQUEST_DESC = Utiles.getParameter(req,
					"CATALOGUE_REQUEST_DESC" + Utiles.esNulo(sufix));
			SERVICE_ID = Utiles.getParameterInt(req,
					"SERVICE_ID" + Utiles.esNulo(sufix), 0);
			SERVICE_BLOCK_ID = Utiles.getParameter(req, "SERVICE_BLOCK_ID"
					+ Utiles.esNulo(sufix));
			DATA_CATEGORY_ID = Utiles.getParameterInt(req, "DATA_CATEGORY_ID"
					+ Utiles.esNulo(sufix), 0);
			QUERY_TYPE_ID = Utiles.getParameterInt(req, "QUERY_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			REQ_FIELD_TYPE_ID = Utiles.getParameterInt(req, "REQ_FIELD_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			REQ_RSP_DATA_TYPE_ID = Utiles.getParameterInt(req,
					"REQ_RSP_DATA_TYPE_ID" + Utiles.esNulo(sufix), 0);
			CR_PREALTA = Utiles.getParameter(req,
					"CR_PREALTA" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
