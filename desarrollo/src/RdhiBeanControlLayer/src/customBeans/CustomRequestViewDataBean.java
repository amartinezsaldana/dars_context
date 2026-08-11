package customBeans;

public class CustomRequestViewDataBean {

	private String REQUEST_NUMBER;
	private int WARRANT_ID;
	private int COURT_ID;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private int CSP_ID;
	private String CREATION_DATE;
	private int CATALOGUE_REQUEST_ID;
	private int INPUT_FIELD_TYPE;
	private String DATO_APORTADO;
	private String STATUS;

	/*ATRIBUTO PARA COMPARAR LA FECHA DE LAS PETICIONES ABIERTAS EN BBDD*/
	private String OPEN_COMPARE_DATE;
	/*ATRIBUTO PARA COMPARAR LA FECHA DE LAS PETICIONES DUPLICADAS CERRADAS EN BBDD*/
	private String CLOSE_COMPARE_DATE;

	//Atributos para la carga de datos del grid de duplicados
	private String WARRANT_NUMBER;
	private String WARRANT_DOCUMENT_DATE;
	private String REQ_START_DATE;
	private String REQ_END_DATE;
	private String CR_DESCRIPTION;
	private String INPUT_FIELD_SHOW;
	private String CSP_DESC;
	private int FLOW_STATE;
	private String FLOW_STATE_SHOW;
	private String PROVINCE;
	private String COURT;
	private String TOWN;
	private String USER_NAME;

	public String getREQUEST_NUMBER() {
		return REQUEST_NUMBER;
	}

	public void setREQUEST_NUMBER(String rEQUEST_NUMBER) {
		REQUEST_NUMBER = rEQUEST_NUMBER;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(int wARRANT_ID) {
		WARRANT_ID = wARRANT_ID;
	}

	public int getCOURT_ID() {
		return COURT_ID;
	}

	public void setCOURT_ID(int cOURT_ID) {
		COURT_ID = cOURT_ID;
	}

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}

	public void setPROCEDURE_TYPE_ID(int pROCEDURE_TYPE_ID) {
		PROCEDURE_TYPE_ID = pROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}

	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER) {
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public String getCREATION_DATE() {
		return CREATION_DATE;
	}

	public void setCREATION_DATE(String cREATION_DATE) {
		CREATION_DATE = cREATION_DATE;
	}

	public int getINPUT_FIELD_TYPE() {
		return INPUT_FIELD_TYPE;
	}

	public void setINPUT_FIELD_TYPE(int iNPUT_FIELD_TYPE) {
		INPUT_FIELD_TYPE = iNPUT_FIELD_TYPE;
	}

	public String getDATO_APORTADO() {
		return DATO_APORTADO;
	}

	public void setDATO_APORTADO(String dATO_APORTADO) {
		DATO_APORTADO = dATO_APORTADO;
	}

	public int getCATALOGUE_REQUEST_ID() {
		return CATALOGUE_REQUEST_ID;
	}

	public void setCATALOGUE_REQUEST_ID(int cATALOGUE_REQUEST_ID) {
		CATALOGUE_REQUEST_ID = cATALOGUE_REQUEST_ID;
	}

	public String getOPEN_COMPARE_DATE() {
		return OPEN_COMPARE_DATE;
	}

	public void setOPEN_COMPARE_DATE(String oPEN_COMPARE_DATE) {
		OPEN_COMPARE_DATE = oPEN_COMPARE_DATE;
	}

	public String getCLOSE_COMPARE_DATE() {
		return CLOSE_COMPARE_DATE;
	}

	public void setCLOSE_COMPARE_DATE(String cLOSE_COMPARE_DATE) {
		CLOSE_COMPARE_DATE = cLOSE_COMPARE_DATE;
	}

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	//Atributos para la carga del grid de duplicados
	public String getWARRANT_NUMBER() {
		return WARRANT_NUMBER;
	}

	public void setWARRANT_NUMBER(String wARRANT_NUMBER) {
		WARRANT_NUMBER = wARRANT_NUMBER;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}

	public String getREQ_START_DATE() {
		return REQ_START_DATE;
	}

	public void setREQ_START_DATE(String rEQ_START_DATE) {
		REQ_START_DATE = rEQ_START_DATE;
	}

	public String getREQ_END_DATE() {
		return REQ_END_DATE;
	}

	public void setREQ_END_DATE(String rEQ_END_DATE) {
		REQ_END_DATE = rEQ_END_DATE;
	}

	public String getCR_DESCRIPTION() {
		return CR_DESCRIPTION;
	}

	public void setCR_DESCRIPTION(String cR_DESCRIPTION) {
		CR_DESCRIPTION = cR_DESCRIPTION;
	}

	public String getINPUT_FIELD_SHOW() {
		return INPUT_FIELD_SHOW;
	}

	public void setINPUT_FIELD_SHOW(String iNPUT_FIELD_SHOW) {
		INPUT_FIELD_SHOW = iNPUT_FIELD_SHOW;
	}

	public String getCSP_DESC() {
		return CSP_DESC;
	}

	public void setCSP_DESC(String cSP_DESC) {
		CSP_DESC = cSP_DESC;
	}

	public int getFLOW_STATE() {
		return FLOW_STATE;
	}

	public void setFLOW_STATE(int fLOW_STATE) {
		FLOW_STATE = fLOW_STATE;
	}

	public String getFLOW_STATE_SHOW() {
		return FLOW_STATE_SHOW;
	}

	public void setFLOW_STATE_SHOW(String fLOW_STATE_SHOW) {
		FLOW_STATE_SHOW = fLOW_STATE_SHOW;
	}

	public String getPROVINCE() {
		return PROVINCE;
	}

	public void setPROVINCE(String pROVINCE) {
		PROVINCE = pROVINCE;
	}

	public String getCOURT() {
		return COURT;
	}

	public void setCOURT(String cOURT) {
		COURT = cOURT;
	}

	public String getTOWN() {
		return TOWN;
	}

	public void setTOWN(String tOWN) {
		TOWN = tOWN;
	}

	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}

	public boolean compare(CustomRequestViewDataBean Object) throws Exception {
		if (this.getREQUEST_NUMBER().equalsIgnoreCase( Object.getREQUEST_NUMBER())) {
			return false;
		}
		if (this.getWARRANT_ID() != Object.getWARRANT_ID()) {
			return false;
		}
		if (this.getCOURT_ID() != Object.getCOURT_ID()) {
			return false;
		}
		if (this.getPROCEDURE_TYPE_ID() != Object.getPROCEDURE_TYPE_ID()) {
			return false;
		}
		if (this.getPROCEDURE_NUMBER().equalsIgnoreCase(Object.getPROCEDURE_NUMBER()) ) {
			return false;
		}
		if (this.getCSP_ID() != Object.getCSP_ID()) {
			return false;
		}
		if (this.getCREATION_DATE().equalsIgnoreCase(Object.getCREATION_DATE()) ) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE() != Object.getINPUT_FIELD_TYPE()) {
			return false;
		}
		if (this.getDATO_APORTADO().equalsIgnoreCase( Object.getDATO_APORTADO()) ) {
			return false;
		}
		if (this.getCATALOGUE_REQUEST_ID() != Object.getCATALOGUE_REQUEST_ID()) {
			return false;
		}
		if (this.getOPEN_COMPARE_DATE().equalsIgnoreCase( Object.getOPEN_COMPARE_DATE()) ) {
			return false;
		}
		if (this.getCLOSE_COMPARE_DATE().equalsIgnoreCase( Object.getCLOSE_COMPARE_DATE()) ) {
			return false;
		}
		if (this.getSTATUS() != Object.getSTATUS()) {
			return false;
		}
		return true;
	}
}
