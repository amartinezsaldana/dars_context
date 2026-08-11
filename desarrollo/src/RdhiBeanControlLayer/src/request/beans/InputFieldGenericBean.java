package request.beans;

import java.io.Serializable;

public class InputFieldGenericBean  implements Serializable{
	private String fieldValue;

	public InputFieldGenericBean() {
		super();
	}

	public InputFieldGenericBean(String fieldValue) {
		super();
		this.fieldValue = fieldValue;
	}

	public String getFieldValue() {
		return fieldValue;
	}

	public void setFieldValue(String fieldValue) {
		this.fieldValue = fieldValue;
	}
}
