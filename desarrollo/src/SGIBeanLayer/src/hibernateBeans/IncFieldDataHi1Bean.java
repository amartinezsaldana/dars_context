// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IncFieldDataHi1Bean {

	private int HI1_IN_FIELD_DATA_PK_ID;
	private String HI1_REQUEST_NUMBER;
	private int HI1_REQUEST_ID;
	private int CSP_ID;
	private int LEA_ID;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private int COURT_ID;

	public IncFieldDataHi1Bean() {
	}

	public IncFieldDataHi1Bean(int HI1_IN_FIELD_DATA_PK_ID,
			String HI1_REQUEST_NUMBER, int HI1_REQUEST_ID, int CSP_ID,
			int LEA_ID, int PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER,
			int COURT_ID) {
		this.HI1_IN_FIELD_DATA_PK_ID = HI1_IN_FIELD_DATA_PK_ID;
		this.HI1_REQUEST_NUMBER = HI1_REQUEST_NUMBER;
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
		this.CSP_ID = CSP_ID;
		this.LEA_ID = LEA_ID;
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
		this.COURT_ID = COURT_ID;
	}

	public int getHI1_IN_FIELD_DATA_PK_ID() {
		return HI1_IN_FIELD_DATA_PK_ID;

	}

	public void setHI1_IN_FIELD_DATA_PK_ID(int HI1_IN_FIELD_DATA_PK_ID) {
		this.HI1_IN_FIELD_DATA_PK_ID = HI1_IN_FIELD_DATA_PK_ID;
	}

	public String getHI1_REQUEST_NUMBER() {
		return Utiles.esNulo(HI1_REQUEST_NUMBER);

	}

	public void setHI1_REQUEST_NUMBER(String HI1_REQUEST_NUMBER) {
		this.HI1_REQUEST_NUMBER = HI1_REQUEST_NUMBER;
	}

	public int getHI1_REQUEST_ID() {
		return HI1_REQUEST_ID;

	}

	public void setHI1_REQUEST_ID(int HI1_REQUEST_ID) {
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;

	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;

	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;

	}

	public void setPROCEDURE_TYPE_ID(int PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return Utiles.esNulo(PROCEDURE_NUMBER);

	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public int getCOURT_ID() {
		return COURT_ID;

	}

	public void setCOURT_ID(int COURT_ID) {
		this.COURT_ID = COURT_ID;
	}

	public boolean compare(IncFieldDataHi1Bean Object) throws Exception {
		if (this.getHI1_IN_FIELD_DATA_PK_ID() != Object
				.getHI1_IN_FIELD_DATA_PK_ID()) {
			return false;
		}
		if (!this.getHI1_REQUEST_NUMBER()
				.equals(Object.getHI1_REQUEST_NUMBER())) {
			return false;
		}
		if (this.getHI1_REQUEST_ID() != Object.getHI1_REQUEST_ID()) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (this.getLEA_ID() != Object.getLEA_ID()) {
			return false;
		}
		if (this.getPROCEDURE_TYPE_ID() != Object.getPROCEDURE_TYPE_ID()) {
			return false;
		}
		if (!this.getPROCEDURE_NUMBER().equals(Object.getPROCEDURE_NUMBER())) {
			return false;
		}
		if (this.getCOURT_ID() != Object.getCOURT_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI1_IN_FIELD_DATA_PK_ID = Utiles.getParameterInt(req,
					"HI1_IN_FIELD_DATA_PK_ID" + Utiles.esNulo(sufix), 0);
			HI1_REQUEST_NUMBER = Utiles.getParameter(req, "HI1_REQUEST_NUMBER"
					+ Utiles.esNulo(sufix));
			HI1_REQUEST_ID = Utiles.getParameterInt(req, "HI1_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			CSP_ID = Utiles.getParameterInt(req,
					"CSP_ID" + Utiles.esNulo(sufix), 0);
			LEA_ID = Utiles.getParameterInt(req,
					"LEA_ID" + Utiles.esNulo(sufix), 0);
			PROCEDURE_TYPE_ID = Utiles.getParameterInt(req, "PROCEDURE_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			PROCEDURE_NUMBER = Utiles.getParameter(req, "PROCEDURE_NUMBER"
					+ Utiles.esNulo(sufix));
			COURT_ID = Utiles.getParameterInt(req,
					"COURT_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
