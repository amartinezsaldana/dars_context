// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1InputFieldTelephonyBean {

	private long HI1_INPUT_FIELD_TELEPHONY_ID;
	private long COUNTRY_ID;
	private String INPUT_FIELD_TELEPHONY_VALUE;
	private long INTERCEPTION_CRITERIA_ID;

	public Hi1InputFieldTelephonyBean() {
	}

	public Hi1InputFieldTelephonyBean(long HI1_INPUT_FIELD_TELEPHONY_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public Hi1InputFieldTelephonyBean(long HI1_INPUT_FIELD_TELEPHONY_ID, long COUNTRY_ID,
			String INPUT_FIELD_TELEPHONY_VALUE, long INTERCEPTION_CRITERIA_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.INPUT_FIELD_TELEPHONY_VALUE = INPUT_FIELD_TELEPHONY_VALUE;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public long getHI1_INPUT_FIELD_TELEPHONY_ID() {
		return HI1_INPUT_FIELD_TELEPHONY_ID;

	}

	public void setHI1_INPUT_FIELD_TELEPHONY_ID(long HI1_INPUT_FIELD_TELEPHONY_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getINPUT_FIELD_TELEPHONY_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TELEPHONY_VALUE);

	}

	public void setINPUT_FIELD_TELEPHONY_VALUE(String INPUT_FIELD_TELEPHONY_VALUE) {
		this.INPUT_FIELD_TELEPHONY_VALUE = INPUT_FIELD_TELEPHONY_VALUE;
	}

	public long getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;

	}

	public void setINTERCEPTION_CRITERIA_ID(long INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public boolean compare(Hi1InputFieldTelephonyBean Object) throws Exception {
		if (this.getHI1_INPUT_FIELD_TELEPHONY_ID() != Object.getHI1_INPUT_FIELD_TELEPHONY_ID()) {
			return false;
		}
		if (this.getCOUNTRY_ID() != Object.getCOUNTRY_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_TELEPHONY_VALUE().equals(Object.getINPUT_FIELD_TELEPHONY_VALUE())) {
			return false;
		}
		if (this.getINTERCEPTION_CRITERIA_ID() != Object.getINTERCEPTION_CRITERIA_ID()) {
			return false;
		}
		return true;
	}

}
