// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InputFieldsBean {

	private int INPUT_FIELD_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_VALUE;
	private String FIELD_TYPE_DESC;

	public InputFieldsBean() {
	}

	public InputFieldsBean(int INPUT_FIELD_ID, int INPUT_FIELD_TYPE_ID,
			String INPUT_FIELD_VALUE, String FIELD_TYPE_DESC) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
		this.FIELD_TYPE_DESC = FIELD_TYPE_DESC;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;

	}

	public void setINPUT_FIELD_ID(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INPUT_FIELD_ID = Utiles.getParameterInt(req, "INPUT_FIELD_ID"
					+ Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_VALUE = Utiles.getParameter(req, "INPUT_FIELD_VALUE"
					+ Utiles.esNulo(sufix));
			FIELD_TYPE_DESC = Utiles.getParameter(req, "FIELD_TYPE_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
