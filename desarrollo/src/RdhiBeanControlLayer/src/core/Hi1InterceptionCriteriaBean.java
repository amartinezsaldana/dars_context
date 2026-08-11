// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1InterceptionCriteriaBean {

	private long INTERCEPTION_CRITERIA_ID;
	private String INTERCEPTION_CRITERIA_DESC;
	private String INPUT_FIELD_TYPE_VALUE;
	private String INPUT_FIELD_TYPE_DESC;
	private long HI1_REQUEST_TYPE_ID;

	public Hi1InterceptionCriteriaBean() {
	}

	public Hi1InterceptionCriteriaBean(long INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public Hi1InterceptionCriteriaBean(long INTERCEPTION_CRITERIA_ID, String INTERCEPTION_CRITERIA_DESC,
			String INPUT_FIELD_TYPE_VALUE, String INPUT_FIELD_TYPE_DESC, long HI1_REQUEST_TYPE_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
		this.INTERCEPTION_CRITERIA_DESC = INTERCEPTION_CRITERIA_DESC;
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public long getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;

	}

	public void setINTERCEPTION_CRITERIA_ID(long INTERCEPTION_CRITERIA_ID) {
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

	public long getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;

	}

	public void setHI1_REQUEST_TYPE_ID(long HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public boolean compare(Hi1InterceptionCriteriaBean Object) throws Exception {
		if (this.getINTERCEPTION_CRITERIA_ID() != Object.getINTERCEPTION_CRITERIA_ID()) {
			return false;
		}
		if (!this.getINTERCEPTION_CRITERIA_DESC().equals(Object.getINTERCEPTION_CRITERIA_DESC())) {
			return false;
		}
		if (!this.getINPUT_FIELD_TYPE_VALUE().equals(Object.getINPUT_FIELD_TYPE_VALUE())) {
			return false;
		}
		if (!this.getINPUT_FIELD_TYPE_DESC().equals(Object.getINPUT_FIELD_TYPE_DESC())) {
			return false;
		}
		if (this.getHI1_REQUEST_TYPE_ID() != Object.getHI1_REQUEST_TYPE_ID()) {
			return false;
		}
		return true;
	}

}
