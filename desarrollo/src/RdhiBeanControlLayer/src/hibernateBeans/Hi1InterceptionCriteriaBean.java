// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1InterceptionCriteriaBean {

	private int INTERCEPTION_CRITERIA_ID;
	private String INTERCEPTION_CRITERIA_DESC;
	private String INPUT_FIELD_TYPE_VALUE;
	private String INPUT_FIELD_TYPE_DESC;
	private int HI1_REQUEST_TYPE_ID;

	public Hi1InterceptionCriteriaBean() {
	}

	public Hi1InterceptionCriteriaBean(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public Hi1InterceptionCriteriaBean(int INTERCEPTION_CRITERIA_ID,
			String INTERCEPTION_CRITERIA_DESC, String INPUT_FIELD_TYPE_VALUE,
			String INPUT_FIELD_TYPE_DESC, int HI1_REQUEST_TYPE_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
		this.INTERCEPTION_CRITERIA_DESC = INTERCEPTION_CRITERIA_DESC;
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;

	}

	public void setINTERCEPTION_CRITERIA_ID(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public String getINTERCEPTION_CRITERIA_DESC() {
		return Utiles.esNulo(INTERCEPTION_CRITERIA_DESC);

	}

	public void setINTERCEPTION_CRITERIA_DESC(String INTERCEPTION_CRITERIA_DESC) {
		this.INTERCEPTION_CRITERIA_DESC = INTERCEPTION_CRITERIA_DESC;
	}

	public String getINPUT_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_VALUE);

	}

	public void setINPUT_FIELD_TYPE_VALUE(String INPUT_FIELD_TYPE_VALUE) {
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
	}

	public String getINPUT_FIELD_TYPE_DESC() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_DESC);

	}

	public void setINPUT_FIELD_TYPE_DESC(String INPUT_FIELD_TYPE_DESC) {
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
	}

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;

	}

	public void setHI1_REQUEST_TYPE_ID(int HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public boolean compare(Hi1InterceptionCriteriaBean Object) throws Exception {
		if (this.getINTERCEPTION_CRITERIA_ID() != Object
				.getINTERCEPTION_CRITERIA_ID()) {
			return false;
		}
		if (!this.getINTERCEPTION_CRITERIA_DESC().equals(
				Object.getINTERCEPTION_CRITERIA_DESC())) {
			return false;
		}
		if (!this.getINPUT_FIELD_TYPE_VALUE().equals(
				Object.getINPUT_FIELD_TYPE_VALUE())) {
			return false;
		}
		if (!this.getINPUT_FIELD_TYPE_DESC().equals(
				Object.getINPUT_FIELD_TYPE_DESC())) {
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
			INTERCEPTION_CRITERIA_ID = Utiles.getParameterInt(req,
					"INTERCEPTION_CRITERIA_ID" + Utiles.esNulo(sufix), 0);
			INTERCEPTION_CRITERIA_DESC = Utiles.getParameter(req,
					"INTERCEPTION_CRITERIA_DESC" + Utiles.esNulo(sufix));
			INPUT_FIELD_TYPE_VALUE = Utiles.getParameter(req,
					"INPUT_FIELD_TYPE_VALUE" + Utiles.esNulo(sufix));
			INPUT_FIELD_TYPE_DESC = Utiles.getParameter(req,
					"INPUT_FIELD_TYPE_DESC" + Utiles.esNulo(sufix));
			HI1_REQUEST_TYPE_ID = Utiles.getParameterInt(req,
					"HI1_REQUEST_TYPE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
