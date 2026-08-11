// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldAuthInfBean {

	private long INPUT_FIELD_AUTH_INF_ID;
	private String INPUT_FIELD_AUTH_INF_DOCUMENT;
	private String INPUT_FIELD_AUTH_INF_TYPE;

	public InputFieldAuthInfBean() {
	}

	public InputFieldAuthInfBean(long INPUT_FIELD_AUTH_INF_ID, String INPUT_FIELD_AUTH_INF_DOCUMENT,
			String INPUT_FIELD_AUTH_INF_TYPE) {
		this.INPUT_FIELD_AUTH_INF_ID = INPUT_FIELD_AUTH_INF_ID;
		this.INPUT_FIELD_AUTH_INF_DOCUMENT = INPUT_FIELD_AUTH_INF_DOCUMENT;
		this.INPUT_FIELD_AUTH_INF_TYPE = INPUT_FIELD_AUTH_INF_TYPE;
	}

	public long getINPUT_FIELD_AUTH_INF_ID() {
		return INPUT_FIELD_AUTH_INF_ID;

	}

	public void setINPUT_FIELD_AUTH_INF_ID(long INPUT_FIELD_AUTH_INF_ID) {
		this.INPUT_FIELD_AUTH_INF_ID = INPUT_FIELD_AUTH_INF_ID;
	}

	public String getINPUT_FIELD_AUTH_INF_DOCUMENT() {
		return Utiles.esNulo(INPUT_FIELD_AUTH_INF_DOCUMENT);

	}

	public void setINPUT_FIELD_AUTH_INF_DOCUMENT(String INPUT_FIELD_AUTH_INF_DOCUMENT) {
		this.INPUT_FIELD_AUTH_INF_DOCUMENT = INPUT_FIELD_AUTH_INF_DOCUMENT;
	}

	public String getINPUT_FIELD_AUTH_INF_TYPE() {
		return Utiles.esNulo(INPUT_FIELD_AUTH_INF_TYPE);

	}

	public void setINPUT_FIELD_AUTH_INF_TYPE(String INPUT_FIELD_AUTH_INF_TYPE) {
		this.INPUT_FIELD_AUTH_INF_TYPE = INPUT_FIELD_AUTH_INF_TYPE;
	}

	public boolean compare(InputFieldAuthInfBean Object) throws Exception {
		if (this.getINPUT_FIELD_AUTH_INF_ID() != Object.getINPUT_FIELD_AUTH_INF_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_AUTH_INF_DOCUMENT().equals(Object.getINPUT_FIELD_AUTH_INF_DOCUMENT())) {
			return false;
		}
		if (!this.getINPUT_FIELD_AUTH_INF_TYPE().equals(Object.getINPUT_FIELD_AUTH_INF_TYPE())) {
			return false;
		}
		return true;
	}

}
