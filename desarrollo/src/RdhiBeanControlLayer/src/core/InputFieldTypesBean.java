// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldTypesBean {

	private long IN_FIELD_TYPE_ID;
	private String IN_FIELD_TYPE_VALUE;
	private String IN_FIELD_TYPE_SHOW;
	private String IN_FIELD_TYPE_DESC;
	private String IN_FIELD_TYPE_PREALTA;

	public InputFieldTypesBean() {
	}

	public InputFieldTypesBean(long IN_FIELD_TYPE_ID, String IN_FIELD_TYPE_VALUE) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	}

	public InputFieldTypesBean(long IN_FIELD_TYPE_ID, String IN_FIELD_TYPE_VALUE, String IN_FIELD_TYPE_SHOW,
			String IN_FIELD_TYPE_DESC, String IN_FIELD_TYPE_PREALTA) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
		this.IN_FIELD_TYPE_SHOW = IN_FIELD_TYPE_SHOW;
		this.IN_FIELD_TYPE_DESC = IN_FIELD_TYPE_DESC;
		this.IN_FIELD_TYPE_PREALTA = IN_FIELD_TYPE_PREALTA;
	}

	public long getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;

	}

	public void setIN_FIELD_TYPE_ID(long IN_FIELD_TYPE_ID) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
	}

	public String getIN_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(IN_FIELD_TYPE_VALUE);

	}

	public void setIN_FIELD_TYPE_VALUE(String IN_FIELD_TYPE_VALUE) {
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	}

	public String getIN_FIELD_TYPE_SHOW() {
		return Utiles.esNulo(IN_FIELD_TYPE_SHOW);

	}

	public void setIN_FIELD_TYPE_SHOW(String IN_FIELD_TYPE_SHOW) {
		this.IN_FIELD_TYPE_SHOW = IN_FIELD_TYPE_SHOW;
	}

	public String getIN_FIELD_TYPE_DESC() {
		return Utiles.esNulo(IN_FIELD_TYPE_DESC);

	}

	public void setIN_FIELD_TYPE_DESC(String IN_FIELD_TYPE_DESC) {
		this.IN_FIELD_TYPE_DESC = IN_FIELD_TYPE_DESC;
	}

	public String getIN_FIELD_TYPE_PREALTA() {
		return Utiles.esNulo(IN_FIELD_TYPE_PREALTA);

	}

	public void setIN_FIELD_TYPE_PREALTA(String IN_FIELD_TYPE_PREALTA) {
		this.IN_FIELD_TYPE_PREALTA = IN_FIELD_TYPE_PREALTA;
	}

	public boolean compare(InputFieldTypesBean Object) throws Exception {
		if (this.getIN_FIELD_TYPE_ID() != Object.getIN_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getIN_FIELD_TYPE_VALUE().equals(Object.getIN_FIELD_TYPE_VALUE())) {
			return false;
		}
		if (!this.getIN_FIELD_TYPE_SHOW().equals(Object.getIN_FIELD_TYPE_SHOW())) {
			return false;
		}
		if (!this.getIN_FIELD_TYPE_DESC().equals(Object.getIN_FIELD_TYPE_DESC())) {
			return false;
		}
		if (!this.getIN_FIELD_TYPE_PREALTA().equals(Object.getIN_FIELD_TYPE_PREALTA())) {
			return false;
		}
		return true;
	}

}
