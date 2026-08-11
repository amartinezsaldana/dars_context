// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1CatalogueRequestsBean {

	private int HI1_CATALOGUE_REQUEST_ID;
	private String CR_VALUE;
	private String CR_SHOW;
	private int HI1_FILE_TYPE_ID;
	private int INPUT_FIELD_TYPE_ID;
	private int INTERCEPTION_CRITERIA_ID;

	public Hi1CatalogueRequestsBean() {
	}

	public Hi1CatalogueRequestsBean(int HI1_CATALOGUE_REQUEST_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
	}

	public Hi1CatalogueRequestsBean(int HI1_CATALOGUE_REQUEST_ID,
			String CR_VALUE, String CR_SHOW, int HI1_FILE_TYPE_ID,
			int INPUT_FIELD_TYPE_ID, int INTERCEPTION_CRITERIA_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
		this.CR_VALUE = CR_VALUE;
		this.CR_SHOW = CR_SHOW;
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public int getHI1_CATALOGUE_REQUEST_ID() {
		return HI1_CATALOGUE_REQUEST_ID;

	}

	public void setHI1_CATALOGUE_REQUEST_ID(int HI1_CATALOGUE_REQUEST_ID) {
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

	public int getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;

	}

	public void setHI1_FILE_TYPE_ID(int HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;

	}

	public void setINTERCEPTION_CRITERIA_ID(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public boolean compare(Hi1CatalogueRequestsBean Object) throws Exception {
		if (this.getHI1_CATALOGUE_REQUEST_ID() != Object
				.getHI1_CATALOGUE_REQUEST_ID()) {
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
		if (this.getINTERCEPTION_CRITERIA_ID() != Object
				.getINTERCEPTION_CRITERIA_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI1_CATALOGUE_REQUEST_ID = Utiles.getParameterInt(req,
					"HI1_CATALOGUE_REQUEST_ID" + Utiles.esNulo(sufix), 0);
			CR_VALUE = Utiles.getParameter(req,
					"CR_VALUE" + Utiles.esNulo(sufix));
			CR_SHOW = Utiles
					.getParameter(req, "CR_SHOW" + Utiles.esNulo(sufix));
			HI1_FILE_TYPE_ID = Utiles.getParameterInt(req, "HI1_FILE_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			INTERCEPTION_CRITERIA_ID = Utiles.getParameterInt(req,
					"INTERCEPTION_CRITERIA_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
