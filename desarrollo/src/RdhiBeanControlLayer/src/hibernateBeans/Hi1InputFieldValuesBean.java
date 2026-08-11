// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1InputFieldValuesBean {

	private int INPUT_FIELD_ID;
	private String INPUT_FIELD_VALUE;
	private int INTERCEPTION_CRITERIA_ID;

	public Hi1InputFieldValuesBean() {
	}

	public Hi1InputFieldValuesBean(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public Hi1InputFieldValuesBean(int INPUT_FIELD_ID,
			String INPUT_FIELD_VALUE, int INTERCEPTION_CRITERIA_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;

	}

	public void setINPUT_FIELD_ID(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_VALUE);

	}

	public void setINPUT_FIELD_VALUE(String INPUT_FIELD_VALUE) {
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;

	}

	public void setINTERCEPTION_CRITERIA_ID(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public boolean compare(Hi1InputFieldValuesBean Object) throws Exception {
		if (this.getINPUT_FIELD_ID() != Object.getINPUT_FIELD_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_VALUE().equals(Object.getINPUT_FIELD_VALUE())) {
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
			INPUT_FIELD_ID = Utiles.getParameterInt(req, "INPUT_FIELD_ID"
					+ Utiles.esNulo(sufix), 0);
			INPUT_FIELD_VALUE = Utiles.getParameter(req, "INPUT_FIELD_VALUE"
					+ Utiles.esNulo(sufix));
			INTERCEPTION_CRITERIA_ID = Utiles.getParameterInt(req,
					"INTERCEPTION_CRITERIA_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
