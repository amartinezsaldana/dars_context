// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InputFieldPaymentsBean {

	private int INPUT_FIELD_PAYMENT_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_PAYMENT_METHOD_NUM;
	private String INPUT_FIELD_PAYMENT_AMOUNT;
	private String INPUT_FIELD_PAYMENT_DATE;

	public InputFieldPaymentsBean() {
	}

	public InputFieldPaymentsBean(int INPUT_FIELD_PAYMENT_ID,
			int INPUT_FIELD_TYPE_ID, String INPUT_FIELD_PAYMENT_METHOD_NUM,
			String INPUT_FIELD_PAYMENT_AMOUNT, String INPUT_FIELD_PAYMENT_DATE) {
		this.INPUT_FIELD_PAYMENT_ID = INPUT_FIELD_PAYMENT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_PAYMENT_METHOD_NUM = INPUT_FIELD_PAYMENT_METHOD_NUM;
		this.INPUT_FIELD_PAYMENT_AMOUNT = INPUT_FIELD_PAYMENT_AMOUNT;
		this.INPUT_FIELD_PAYMENT_DATE = INPUT_FIELD_PAYMENT_DATE;
	}

	public int getINPUT_FIELD_PAYMENT_ID() {
		return INPUT_FIELD_PAYMENT_ID;

	}

	public void setINPUT_FIELD_PAYMENT_ID(int INPUT_FIELD_PAYMENT_ID) {
		this.INPUT_FIELD_PAYMENT_ID = INPUT_FIELD_PAYMENT_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_PAYMENT_METHOD_NUM() {
		return Utiles.esNulo(INPUT_FIELD_PAYMENT_METHOD_NUM);

	}

	public void setINPUT_FIELD_PAYMENT_METHOD_NUM(
			String INPUT_FIELD_PAYMENT_METHOD_NUM) {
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
		if (this.getINPUT_FIELD_PAYMENT_ID() != Object
				.getINPUT_FIELD_PAYMENT_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_PAYMENT_METHOD_NUM().equals(
				Object.getINPUT_FIELD_PAYMENT_METHOD_NUM())) {
			return false;
		}
		if (!this.getINPUT_FIELD_PAYMENT_AMOUNT().equals(
				Object.getINPUT_FIELD_PAYMENT_AMOUNT())) {
			return false;
		}
		if (!this.getINPUT_FIELD_PAYMENT_DATE().equals(
				Object.getINPUT_FIELD_PAYMENT_DATE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INPUT_FIELD_PAYMENT_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_PAYMENT_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_PAYMENT_METHOD_NUM = Utiles.getParameter(req,
					"INPUT_FIELD_PAYMENT_METHOD_NUM" + Utiles.esNulo(sufix));
			INPUT_FIELD_PAYMENT_AMOUNT = Utiles.getParameter(req,
					"INPUT_FIELD_PAYMENT_AMOUNT" + Utiles.esNulo(sufix));
			INPUT_FIELD_PAYMENT_DATE = Utiles.getParameter(req,
					"INPUT_FIELD_PAYMENT_DATE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
