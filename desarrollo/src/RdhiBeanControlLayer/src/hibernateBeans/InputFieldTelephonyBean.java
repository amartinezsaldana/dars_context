// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InputFieldTelephonyBean {

	private int INPUT_FIELD_TELEPHONY_ID;
	private int INPUT_FIELD_TYPE_ID;
	private int COUNTRY_ID;
	private String INPUT_FIELD_NUMBER;

	public InputFieldTelephonyBean() {
	}

	public InputFieldTelephonyBean(int INPUT_FIELD_TELEPHONY_ID,
			int INPUT_FIELD_TYPE_ID, int COUNTRY_ID, String INPUT_FIELD_NUMBER) {
		this.INPUT_FIELD_TELEPHONY_ID = INPUT_FIELD_TELEPHONY_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.INPUT_FIELD_NUMBER = INPUT_FIELD_NUMBER;
	}

	public int getINPUT_FIELD_TELEPHONY_ID() {
		return INPUT_FIELD_TELEPHONY_ID;

	}

	public void setINPUT_FIELD_TELEPHONY_ID(int INPUT_FIELD_TELEPHONY_ID) {
		this.INPUT_FIELD_TELEPHONY_ID = INPUT_FIELD_TELEPHONY_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getINPUT_FIELD_NUMBER() {
		return Utiles.esNulo(INPUT_FIELD_NUMBER);

	}

	public void setINPUT_FIELD_NUMBER(String INPUT_FIELD_NUMBER) {
		this.INPUT_FIELD_NUMBER = INPUT_FIELD_NUMBER;
	}

	public boolean compare(InputFieldTelephonyBean Object) throws Exception {
		if (this.getINPUT_FIELD_TELEPHONY_ID() != Object
				.getINPUT_FIELD_TELEPHONY_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (this.getCOUNTRY_ID() != Object.getCOUNTRY_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_NUMBER()
				.equals(Object.getINPUT_FIELD_NUMBER())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INPUT_FIELD_TELEPHONY_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TELEPHONY_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			COUNTRY_ID = Utiles.getParameterInt(req,
					"COUNTRY_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_NUMBER = Utiles.getParameter(req, "INPUT_FIELD_NUMBER"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
