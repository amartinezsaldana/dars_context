// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InputFieldTypesBean {

	private int IN_FIELD_TYPE_ID;
	private String IN_FIELD_TYPE_VALUE;
	private String IN_FIELD_TYPE_SHOW;
	private String IN_FIELD_TYPE_DESC;
	private String IN_FIELD_TYPE_PREALTA;

	public InputFieldTypesBean() {
	}

	public InputFieldTypesBean(int IN_FIELD_TYPE_ID, String IN_FIELD_TYPE_VALUE) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	}

	public InputFieldTypesBean(int IN_FIELD_TYPE_ID,
			String IN_FIELD_TYPE_VALUE, String IN_FIELD_TYPE_SHOW,
			String IN_FIELD_TYPE_DESC, String IN_FIELD_TYPE_PREALTA) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
		this.IN_FIELD_TYPE_SHOW = IN_FIELD_TYPE_SHOW;
		this.IN_FIELD_TYPE_DESC = IN_FIELD_TYPE_DESC;
		this.IN_FIELD_TYPE_PREALTA = IN_FIELD_TYPE_PREALTA;
	}

	public int getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;

	}

	public void setIN_FIELD_TYPE_ID(int IN_FIELD_TYPE_ID) {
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
		if (!this.getIN_FIELD_TYPE_VALUE().equals(
				Object.getIN_FIELD_TYPE_VALUE())) {
			return false;
		}
		if (!this.getIN_FIELD_TYPE_SHOW()
				.equals(Object.getIN_FIELD_TYPE_SHOW())) {
			return false;
		}
		if (!this.getIN_FIELD_TYPE_DESC()
				.equals(Object.getIN_FIELD_TYPE_DESC())) {
			return false;
		}
		if (!this.getIN_FIELD_TYPE_PREALTA().equals(
				Object.getIN_FIELD_TYPE_PREALTA())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			IN_FIELD_TYPE_ID = Utiles.getParameterInt(req, "IN_FIELD_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			IN_FIELD_TYPE_VALUE = Utiles.getParameter(req,
					"IN_FIELD_TYPE_VALUE" + Utiles.esNulo(sufix));
			IN_FIELD_TYPE_SHOW = Utiles.getParameter(req, "IN_FIELD_TYPE_SHOW"
					+ Utiles.esNulo(sufix));
			IN_FIELD_TYPE_DESC = Utiles.getParameter(req, "IN_FIELD_TYPE_DESC"
					+ Utiles.esNulo(sufix));
			IN_FIELD_TYPE_PREALTA = Utiles.getParameter(req,
					"IN_FIELD_TYPE_PREALTA" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
