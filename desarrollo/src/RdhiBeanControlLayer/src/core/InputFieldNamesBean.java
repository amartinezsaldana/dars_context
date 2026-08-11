// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldNamesBean {

	private long INPUT_FIELD_NAME_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String SALUTATION;
	private String SURNAME;
	private String SURNAME_PREFIX;
	private String SURNAME_SUFIX;
	private String MIDDLE_NAMES;
	private String FIRSTNAME;
	private String SECOND_SURNAME;
	private String SECOND_SURNAME_PREFIX;
	private String SECOND_SURNAME_SUFFIX;

	public InputFieldNamesBean() {
	}

	public InputFieldNamesBean(long INPUT_FIELD_NAME_ID, long INPUT_FIELD_TYPE_ID, String SURNAME, String FIRSTNAME) {
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.SURNAME = SURNAME;
		this.FIRSTNAME = FIRSTNAME;
	}

	public InputFieldNamesBean(long INPUT_FIELD_NAME_ID, long INPUT_FIELD_TYPE_ID, String SALUTATION, String SURNAME,
			String SURNAME_PREFIX, String SURNAME_SUFIX, String MIDDLE_NAMES, String FIRSTNAME, String SECOND_SURNAME,
			String SECOND_SURNAME_PREFIX, String SECOND_SURNAME_SUFFIX) {
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.SALUTATION = SALUTATION;
		this.SURNAME = SURNAME;
		this.SURNAME_PREFIX = SURNAME_PREFIX;
		this.SURNAME_SUFIX = SURNAME_SUFIX;
		this.MIDDLE_NAMES = MIDDLE_NAMES;
		this.FIRSTNAME = FIRSTNAME;
		this.SECOND_SURNAME = SECOND_SURNAME;
		this.SECOND_SURNAME_PREFIX = SECOND_SURNAME_PREFIX;
		this.SECOND_SURNAME_SUFFIX = SECOND_SURNAME_SUFFIX;
	}

	public long getINPUT_FIELD_NAME_ID() {
		return INPUT_FIELD_NAME_ID;

	}

	public void setINPUT_FIELD_NAME_ID(long INPUT_FIELD_NAME_ID) {
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getSALUTATION() {
		return Utiles.esNulo(SALUTATION);

	}

	public void setSALUTATION(String SALUTATION) {
		this.SALUTATION = SALUTATION;
	}

	public String getSURNAME() {
		return Utiles.esNulo(SURNAME);

	}

	public void setSURNAME(String SURNAME) {
		this.SURNAME = SURNAME;
	}

	public String getSURNAME_PREFIX() {
		return Utiles.esNulo(SURNAME_PREFIX);

	}

	public void setSURNAME_PREFIX(String SURNAME_PREFIX) {
		this.SURNAME_PREFIX = SURNAME_PREFIX;
	}

	public String getSURNAME_SUFIX() {
		return Utiles.esNulo(SURNAME_SUFIX);

	}

	public void setSURNAME_SUFIX(String SURNAME_SUFIX) {
		this.SURNAME_SUFIX = SURNAME_SUFIX;
	}

	public String getMIDDLE_NAMES() {
		return Utiles.esNulo(MIDDLE_NAMES);

	}

	public void setMIDDLE_NAMES(String MIDDLE_NAMES) {
		this.MIDDLE_NAMES = MIDDLE_NAMES;
	}

	public String getFIRSTNAME() {
		return Utiles.esNulo(FIRSTNAME);

	}

	public void setFIRSTNAME(String FIRSTNAME) {
		this.FIRSTNAME = FIRSTNAME;
	}

	public String getSECOND_SURNAME() {
		return Utiles.esNulo(SECOND_SURNAME);

	}

	public void setSECOND_SURNAME(String SECOND_SURNAME) {
		this.SECOND_SURNAME = SECOND_SURNAME;
	}

	public String getSECOND_SURNAME_PREFIX() {
		return Utiles.esNulo(SECOND_SURNAME_PREFIX);

	}

	public void setSECOND_SURNAME_PREFIX(String SECOND_SURNAME_PREFIX) {
		this.SECOND_SURNAME_PREFIX = SECOND_SURNAME_PREFIX;
	}

	public String getSECOND_SURNAME_SUFFIX() {
		return Utiles.esNulo(SECOND_SURNAME_SUFFIX);

	}

	public void setSECOND_SURNAME_SUFFIX(String SECOND_SURNAME_SUFFIX) {
		this.SECOND_SURNAME_SUFFIX = SECOND_SURNAME_SUFFIX;
	}

	public boolean compare(InputFieldNamesBean Object) throws Exception {
		if (this.getINPUT_FIELD_NAME_ID() != Object.getINPUT_FIELD_NAME_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getSALUTATION().equals(Object.getSALUTATION())) {
			return false;
		}
		if (!this.getSURNAME().equals(Object.getSURNAME())) {
			return false;
		}
		if (!this.getSURNAME_PREFIX().equals(Object.getSURNAME_PREFIX())) {
			return false;
		}
		if (!this.getSURNAME_SUFIX().equals(Object.getSURNAME_SUFIX())) {
			return false;
		}
		if (!this.getMIDDLE_NAMES().equals(Object.getMIDDLE_NAMES())) {
			return false;
		}
		if (!this.getFIRSTNAME().equals(Object.getFIRSTNAME())) {
			return false;
		}
		if (!this.getSECOND_SURNAME().equals(Object.getSECOND_SURNAME())) {
			return false;
		}
		if (!this.getSECOND_SURNAME_PREFIX().equals(Object.getSECOND_SURNAME_PREFIX())) {
			return false;
		}
		if (!this.getSECOND_SURNAME_SUFFIX().equals(Object.getSECOND_SURNAME_SUFFIX())) {
			return false;
		}
		return true;
	}

}
