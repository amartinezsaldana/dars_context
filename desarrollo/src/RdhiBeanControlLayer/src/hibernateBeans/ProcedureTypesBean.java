// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ProcedureTypesBean {

	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_TYPE_DESC;
	private String PROCEDURE_TYPE_SHOW;
	private String PROCEDURE_TYPES_INITIALS;

	public ProcedureTypesBean() {
	}

	public ProcedureTypesBean(int PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
	}

	public ProcedureTypesBean(int PROCEDURE_TYPE_ID,
			String PROCEDURE_TYPE_DESC, String PROCEDURE_TYPE_SHOW,
			String PROCEDURE_TYPES_INITIALS) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
		this.PROCEDURE_TYPES_INITIALS = PROCEDURE_TYPES_INITIALS;
	}

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;

	}

	public void setPROCEDURE_TYPE_ID(int PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_TYPE_DESC() {
		return Utiles.esNulo(PROCEDURE_TYPE_DESC);

	}

	public void setPROCEDURE_TYPE_DESC(String PROCEDURE_TYPE_DESC) {
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
	}

	public String getPROCEDURE_TYPE_SHOW() {
		return Utiles.esNulo(PROCEDURE_TYPE_SHOW);

	}

	public void setPROCEDURE_TYPE_SHOW(String PROCEDURE_TYPE_SHOW) {
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
	}

	public String getPROCEDURE_TYPES_INITIALS() {
		return Utiles.esNulo(PROCEDURE_TYPES_INITIALS);

	}

	public void setPROCEDURE_TYPES_INITIALS(String PROCEDURE_TYPES_INITIALS) {
		this.PROCEDURE_TYPES_INITIALS = PROCEDURE_TYPES_INITIALS;
	}

	public boolean compare(ProcedureTypesBean Object) throws Exception {
		if (this.getPROCEDURE_TYPE_ID() != Object.getPROCEDURE_TYPE_ID()) {
			return false;
		}
		if (!this.getPROCEDURE_TYPE_DESC().equals(
				Object.getPROCEDURE_TYPE_DESC())) {
			return false;
		}
		if (!this.getPROCEDURE_TYPE_SHOW().equals(
				Object.getPROCEDURE_TYPE_SHOW())) {
			return false;
		}
		if (!this.getPROCEDURE_TYPES_INITIALS().equals(
				Object.getPROCEDURE_TYPES_INITIALS())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			PROCEDURE_TYPE_ID = Utiles.getParameterInt(req, "PROCEDURE_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			PROCEDURE_TYPE_DESC = Utiles.getParameter(req,
					"PROCEDURE_TYPE_DESC" + Utiles.esNulo(sufix));
			PROCEDURE_TYPE_SHOW = Utiles.getParameter(req,
					"PROCEDURE_TYPE_SHOW" + Utiles.esNulo(sufix));
			PROCEDURE_TYPES_INITIALS = Utiles.getParameter(req,
					"PROCEDURE_TYPES_INITIALS" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
