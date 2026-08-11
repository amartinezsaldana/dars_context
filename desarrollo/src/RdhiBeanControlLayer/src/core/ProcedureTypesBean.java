// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class ProcedureTypesBean {

	private long PROCEDURE_TYPE_ID;
	private String PROCEDURE_TYPE_DESC;
	private String PROCEDURE_TYPE_SHOW;
	private String PROCEDURE_TYPES_INITIALS;

	public ProcedureTypesBean() {
	}

	public ProcedureTypesBean(long PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
	}

	public ProcedureTypesBean(long PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC, String PROCEDURE_TYPE_SHOW,
			String PROCEDURE_TYPES_INITIALS) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
		this.PROCEDURE_TYPES_INITIALS = PROCEDURE_TYPES_INITIALS;
	}

	public long getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;

	}

	public void setPROCEDURE_TYPE_ID(long PROCEDURE_TYPE_ID) {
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
		if (!this.getPROCEDURE_TYPE_DESC().equals(Object.getPROCEDURE_TYPE_DESC())) {
			return false;
		}
		if (!this.getPROCEDURE_TYPE_SHOW().equals(Object.getPROCEDURE_TYPE_SHOW())) {
			return false;
		}
		if (!this.getPROCEDURE_TYPES_INITIALS().equals(Object.getPROCEDURE_TYPES_INITIALS())) {
			return false;
		}
		return true;
	}

}
