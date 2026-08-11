// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InputFieldAuthInfBean {

	private int INPUT_FIELD_AUTH_INF_ID;
	private String INPUT_FIELD_AUTH_INF_DOCUMENT;
	private String INPUT_FIELD_AUTH_INF_TYPE;

	public InputFieldAuthInfBean() {
	}

	public InputFieldAuthInfBean(int INPUT_FIELD_AUTH_INF_ID,
			String INPUT_FIELD_AUTH_INF_DOCUMENT,
			String INPUT_FIELD_AUTH_INF_TYPE) {
		this.INPUT_FIELD_AUTH_INF_ID = INPUT_FIELD_AUTH_INF_ID;
		this.INPUT_FIELD_AUTH_INF_DOCUMENT = INPUT_FIELD_AUTH_INF_DOCUMENT;
		this.INPUT_FIELD_AUTH_INF_TYPE = INPUT_FIELD_AUTH_INF_TYPE;
	}

	public int getINPUT_FIELD_AUTH_INF_ID() {
		return INPUT_FIELD_AUTH_INF_ID;

	}

	public void setINPUT_FIELD_AUTH_INF_ID(int INPUT_FIELD_AUTH_INF_ID) {
		this.INPUT_FIELD_AUTH_INF_ID = INPUT_FIELD_AUTH_INF_ID;
	}

	public String getINPUT_FIELD_AUTH_INF_DOCUMENT() {
		return Utiles.esNulo(INPUT_FIELD_AUTH_INF_DOCUMENT);

	}

	public void setINPUT_FIELD_AUTH_INF_DOCUMENT(
			String INPUT_FIELD_AUTH_INF_DOCUMENT) {
		this.INPUT_FIELD_AUTH_INF_DOCUMENT = INPUT_FIELD_AUTH_INF_DOCUMENT;
	}

	public String getINPUT_FIELD_AUTH_INF_TYPE() {
		return Utiles.esNulo(INPUT_FIELD_AUTH_INF_TYPE);

	}

	public void setINPUT_FIELD_AUTH_INF_TYPE(String INPUT_FIELD_AUTH_INF_TYPE) {
		this.INPUT_FIELD_AUTH_INF_TYPE = INPUT_FIELD_AUTH_INF_TYPE;
	}

	public boolean compare(InputFieldAuthInfBean Object) throws Exception {
		if (this.getINPUT_FIELD_AUTH_INF_ID() != Object
				.getINPUT_FIELD_AUTH_INF_ID()) {
			return false;
		}
		if (!this.getINPUT_FIELD_AUTH_INF_DOCUMENT().equals(
				Object.getINPUT_FIELD_AUTH_INF_DOCUMENT())) {
			return false;
		}
		if (!this.getINPUT_FIELD_AUTH_INF_TYPE().equals(
				Object.getINPUT_FIELD_AUTH_INF_TYPE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INPUT_FIELD_AUTH_INF_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_AUTH_INF_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_AUTH_INF_DOCUMENT = Utiles.getParameter(req,
					"INPUT_FIELD_AUTH_INF_DOCUMENT" + Utiles.esNulo(sufix));
			INPUT_FIELD_AUTH_INF_TYPE = Utiles.getParameter(req,
					"INPUT_FIELD_AUTH_INF_TYPE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
