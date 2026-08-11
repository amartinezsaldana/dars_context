// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldsBean {

	private long INPUT_FIELD_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_VALUE;
	private String FIELD_TYPE_DESC;

	public InputFieldsBean() {
	}

	public InputFieldsBean(long INPUT_FIELD_ID, long INPUT_FIELD_TYPE_ID, String INPUT_FIELD_VALUE,
			String FIELD_TYPE_DESC) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
		this.FIELD_TYPE_DESC = FIELD_TYPE_DESC;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;

	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_VALUE);

	}

	public void setINPUT_FIELD_VALUE(String INPUT_FIELD_VALUE) {
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
	}

	public String getFIELD_TYPE_DESC() {
		return Utiles.esNulo(FIELD_TYPE_DESC);

	}

	public void setFIELD_TYPE_DESC(String FIELD_TYPE_DESC) {
		this.FIELD_TYPE_DESC = FIELD_TYPE_DESC;
	}

	public boolean compare(InputFieldsBean Object) throws Exception {
		if (this.getINPUT_FIELD_ID() != Object.getINPUT_FIELD_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_VALUE().equals(Object.getINPUT_FIELD_VALUE())) {
			return false;
		}
		if (!this.getFIELD_TYPE_DESC().equals(Object.getFIELD_TYPE_DESC())) {
			return false;
		}
		return true;
	}

}
