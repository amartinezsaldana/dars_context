// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1InputFieldTelephonyBean {

	private int HI1_INPUT_FIELD_TELEPHONY_ID;
	private int COUNTRY_ID;
	private String INPUT_FIELD_TELEPHONY_VALUE;
	private int INTERCEPTION_CRITERIA_ID;

	public Hi1InputFieldTelephonyBean() {
	}

	public Hi1InputFieldTelephonyBean(int HI1_INPUT_FIELD_TELEPHONY_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public Hi1InputFieldTelephonyBean(int HI1_INPUT_FIELD_TELEPHONY_ID,
			int COUNTRY_ID, String INPUT_FIELD_TELEPHONY_VALUE,
			int INTERCEPTION_CRITERIA_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.INPUT_FIELD_TELEPHONY_VALUE = INPUT_FIELD_TELEPHONY_VALUE;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public int getHI1_INPUT_FIELD_TELEPHONY_ID() {
		return HI1_INPUT_FIELD_TELEPHONY_ID;

	}

	public void setHI1_INPUT_FIELD_TELEPHONY_ID(int HI1_INPUT_FIELD_TELEPHONY_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getINPUT_FIELD_TELEPHONY_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TELEPHONY_VALUE);

	}

	public void setINPUT_FIELD_TELEPHONY_VALUE(
			String INPUT_FIELD_TELEPHONY_VALUE) {
		this.INPUT_FIELD_TELEPHONY_VALUE = INPUT_FIELD_TELEPHONY_VALUE;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;

	}

	public void setINTERCEPTION_CRITERIA_ID(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public boolean compare(Hi1InputFieldTelephonyBean Object) throws Exception {
		if (this.getHI1_INPUT_FIELD_TELEPHONY_ID() != Object
				.getHI1_INPUT_FIELD_TELEPHONY_ID()) {
			return false;
		}
		if (this.getCOUNTRY_ID() != Object.getCOUNTRY_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_TELEPHONY_VALUE().equals(
				Object.getINPUT_FIELD_TELEPHONY_VALUE())) {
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
			HI1_INPUT_FIELD_TELEPHONY_ID = Utiles.getParameterInt(req,
					"HI1_INPUT_FIELD_TELEPHONY_ID" + Utiles.esNulo(sufix), 0);
			COUNTRY_ID = Utiles.getParameterInt(req,
					"COUNTRY_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TELEPHONY_VALUE = Utiles.getParameter(req,
					"INPUT_FIELD_TELEPHONY_VALUE" + Utiles.esNulo(sufix));
			INTERCEPTION_CRITERIA_ID = Utiles.getParameterInt(req,
					"INTERCEPTION_CRITERIA_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
