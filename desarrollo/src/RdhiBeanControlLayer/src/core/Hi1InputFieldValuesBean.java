// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1InputFieldValuesBean {

	private long INPUT_FIELD_ID;
	private String INPUT_FIELD_VALUE;
	private long INTERCEPTION_CRITERIA_ID;

	public Hi1InputFieldValuesBean() {
	}

	public Hi1InputFieldValuesBean(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public Hi1InputFieldValuesBean(long INPUT_FIELD_ID, String INPUT_FIELD_VALUE, long INTERCEPTION_CRITERIA_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;

	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_VALUE);

	}

	public void setINPUT_FIELD_VALUE(String INPUT_FIELD_VALUE) {
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
	}

	public long getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;

	}

	public void setINTERCEPTION_CRITERIA_ID(long INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public boolean compare(Hi1InputFieldValuesBean Object) throws Exception {
		if (this.getINPUT_FIELD_ID() != Object.getINPUT_FIELD_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_VALUE().equals(Object.getINPUT_FIELD_VALUE())) {
			return false;
		}
		if (this.getINTERCEPTION_CRITERIA_ID() != Object.getINTERCEPTION_CRITERIA_ID()) {
			return false;
		}
		return true;
	}

}
