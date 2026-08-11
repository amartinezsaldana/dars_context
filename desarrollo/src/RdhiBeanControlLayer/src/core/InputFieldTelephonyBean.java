// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldTelephonyBean {

	private long INPUT_FIELD_TELEPHONY_ID;
	private long INPUT_FIELD_TYPE_ID;
	private long COUNTRY_ID;
	private String INPUT_FIELD_NUMBER;

	public InputFieldTelephonyBean() {
	}

	public InputFieldTelephonyBean(long INPUT_FIELD_TELEPHONY_ID, long INPUT_FIELD_TYPE_ID, long COUNTRY_ID,
			String INPUT_FIELD_NUMBER) {
		this.INPUT_FIELD_TELEPHONY_ID = INPUT_FIELD_TELEPHONY_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.INPUT_FIELD_NUMBER = INPUT_FIELD_NUMBER;
	}

	public long getINPUT_FIELD_TELEPHONY_ID() {
		return INPUT_FIELD_TELEPHONY_ID;

	}

	public void setINPUT_FIELD_TELEPHONY_ID(long INPUT_FIELD_TELEPHONY_ID) {
		this.INPUT_FIELD_TELEPHONY_ID = INPUT_FIELD_TELEPHONY_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;

	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getINPUT_FIELD_NUMBER() {
		return Utiles.esNulo(INPUT_FIELD_NUMBER);

	}

	public void setINPUT_FIELD_NUMBER(String INPUT_FIELD_NUMBER) {
		this.INPUT_FIELD_NUMBER = INPUT_FIELD_NUMBER;
	}

	public boolean compare(InputFieldTelephonyBean Object) throws Exception {
		if (this.getINPUT_FIELD_TELEPHONY_ID() != Object.getINPUT_FIELD_TELEPHONY_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (this.getCOUNTRY_ID() != Object.getCOUNTRY_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_NUMBER().equals(Object.getINPUT_FIELD_NUMBER())) {
			return false;
		}
		return true;
	}

}
