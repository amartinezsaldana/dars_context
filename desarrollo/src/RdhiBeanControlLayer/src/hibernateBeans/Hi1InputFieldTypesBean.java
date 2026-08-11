// Generated 05-dic-2016 16:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1InputFieldTypesBean {

	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_TYPE_VALUE;
	private String INPUT_FIELD_TYPE_SHOW;
	private String INPUT_FIELD_TYPE_DESC;
	private int INTERCEPTION_CRITERIA;
	private int HI1_REQUEST_TYPE_ID;

	public Hi1InputFieldTypesBean() {
	}

	public Hi1InputFieldTypesBean(int INPUT_FIELD_TYPE_ID,
			String INPUT_FIELD_TYPE_VALUE) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
	}

	public Hi1InputFieldTypesBean(int INPUT_FIELD_TYPE_ID,
			String INPUT_FIELD_TYPE_VALUE, String INPUT_FIELD_TYPE_SHOW,
			String INPUT_FIELD_TYPE_DESC, int INTERCEPTION_CRITERIA,
			int HI1_REQUEST_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
		this.INPUT_FIELD_TYPE_SHOW = INPUT_FIELD_TYPE_SHOW;
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
		this.INTERCEPTION_CRITERIA = INTERCEPTION_CRITERIA;
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_VALUE);

	}

	public void setINPUT_FIELD_TYPE_VALUE(String INPUT_FIELD_TYPE_VALUE) {
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
	}

	public String getINPUT_FIELD_TYPE_SHOW() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_SHOW);

	}

	public void setINPUT_FIELD_TYPE_SHOW(String INPUT_FIELD_TYPE_SHOW) {
		this.INPUT_FIELD_TYPE_SHOW = INPUT_FIELD_TYPE_SHOW;
	}

	public String getINPUT_FIELD_TYPE_DESC() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_DESC);

	}

	public void setINPUT_FIELD_TYPE_DESC(String INPUT_FIELD_TYPE_DESC) {
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
	}

	public int getINTERCEPTION_CRITERIA() {
		return INTERCEPTION_CRITERIA;

	}

	public void setINTERCEPTION_CRITERIA(int INTERCEPTION_CRITERIA) {
		this.INTERCEPTION_CRITERIA = INTERCEPTION_CRITERIA;
	}

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;

	}

	public void setHI1_REQUEST_TYPE_ID(int HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public boolean compare(Hi1InputFieldTypesBean Object) throws Exception {
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_TYPE_VALUE().equals(
				Object.getINPUT_FIELD_TYPE_VALUE())) {
			return false;
		}
		if (!this.getINPUT_FIELD_TYPE_SHOW().equals(
				Object.getINPUT_FIELD_TYPE_SHOW())) {
			return false;
		}
		if (!this.getINPUT_FIELD_TYPE_DESC().equals(
				Object.getINPUT_FIELD_TYPE_DESC())) {
			return false;
		}
		if (this.getINTERCEPTION_CRITERIA() != Object
				.getINTERCEPTION_CRITERIA()) {
			return false;
		}
		if (this.getHI1_REQUEST_TYPE_ID() != Object.getHI1_REQUEST_TYPE_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_VALUE = Utiles.getParameter(req,
					"INPUT_FIELD_TYPE_VALUE" + Utiles.esNulo(sufix));
			INPUT_FIELD_TYPE_SHOW = Utiles.getParameter(req,
					"INPUT_FIELD_TYPE_SHOW" + Utiles.esNulo(sufix));
			INPUT_FIELD_TYPE_DESC = Utiles.getParameter(req,
					"INPUT_FIELD_TYPE_DESC" + Utiles.esNulo(sufix));
			INTERCEPTION_CRITERIA = Utiles.getParameterInt(req,
					"INTERCEPTION_CRITERIA" + Utiles.esNulo(sufix), 0);
			HI1_REQUEST_TYPE_ID = Utiles.getParameterInt(req,
					"HI1_REQUEST_TYPE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
