// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldPaymentsBean {

	private long INPUT_FIELD_PAYMENT_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_PAYMENT_METHOD_NUM;
	private String INPUT_FIELD_PAYMENT_AMOUNT;
	private String INPUT_FIELD_PAYMENT_DATE;

	public InputFieldPaymentsBean() {
	}

	public InputFieldPaymentsBean(long INPUT_FIELD_PAYMENT_ID, long INPUT_FIELD_TYPE_ID,
			String INPUT_FIELD_PAYMENT_METHOD_NUM, String INPUT_FIELD_PAYMENT_AMOUNT, String INPUT_FIELD_PAYMENT_DATE) {
		this.INPUT_FIELD_PAYMENT_ID = INPUT_FIELD_PAYMENT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_PAYMENT_METHOD_NUM = INPUT_FIELD_PAYMENT_METHOD_NUM;
		this.INPUT_FIELD_PAYMENT_AMOUNT = INPUT_FIELD_PAYMENT_AMOUNT;
		this.INPUT_FIELD_PAYMENT_DATE = INPUT_FIELD_PAYMENT_DATE;
	}

	public long getINPUT_FIELD_PAYMENT_ID() {
		return INPUT_FIELD_PAYMENT_ID;

	}

	public void setINPUT_FIELD_PAYMENT_ID(long INPUT_FIELD_PAYMENT_ID) {
		this.INPUT_FIELD_PAYMENT_ID = INPUT_FIELD_PAYMENT_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_PAYMENT_METHOD_NUM() {
		return Utiles.esNulo(INPUT_FIELD_PAYMENT_METHOD_NUM);

	}

	public void setINPUT_FIELD_PAYMENT_METHOD_NUM(String INPUT_FIELD_PAYMENT_METHOD_NUM) {
		this.INPUT_FIELD_PAYMENT_METHOD_NUM = INPUT_FIELD_PAYMENT_METHOD_NUM;
	}

	public String getINPUT_FIELD_PAYMENT_AMOUNT() {
		return Utiles.esNulo(INPUT_FIELD_PAYMENT_AMOUNT);

	}

	public void setINPUT_FIELD_PAYMENT_AMOUNT(String INPUT_FIELD_PAYMENT_AMOUNT) {
		this.INPUT_FIELD_PAYMENT_AMOUNT = INPUT_FIELD_PAYMENT_AMOUNT;
	}

	public String getINPUT_FIELD_PAYMENT_DATE() {
		return Utiles.esNulo(INPUT_FIELD_PAYMENT_DATE);

	}

	public void setINPUT_FIELD_PAYMENT_DATE(String INPUT_FIELD_PAYMENT_DATE) {
		this.INPUT_FIELD_PAYMENT_DATE = INPUT_FIELD_PAYMENT_DATE;
	}

	public boolean compare(InputFieldPaymentsBean Object) throws Exception {
		if (this.getINPUT_FIELD_PAYMENT_ID() != Object.getINPUT_FIELD_PAYMENT_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_PAYMENT_METHOD_NUM().equals(Object.getINPUT_FIELD_PAYMENT_METHOD_NUM())) {
			return false;
		}
		if (!this.getINPUT_FIELD_PAYMENT_AMOUNT().equals(Object.getINPUT_FIELD_PAYMENT_AMOUNT())) {
			return false;
		}
		if (!this.getINPUT_FIELD_PAYMENT_DATE().equals(Object.getINPUT_FIELD_PAYMENT_DATE())) {
			return false;
		}
		return true;
	}

}
