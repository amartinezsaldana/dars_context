package customBeans;

/**
 * Bean para cargar los datos de una incidencia a partir de los datos de un elemento existente
 * (Peticion HIA, peticionHi1...)
 * @author DARS
 *
 */
public class CustomSgiDataBean {

	private int INC_TYPE;
	private int INC_COURT_ID;
	private int INC_ILC_ID;
	private String INC_ILC_NUMBER;
	private int INC_REQ_ID;
	private String INC_REQ_NUMBER;
	private String INC_PROCEDURE_NUMBER;
	private int INC_PROCEDURE_TYPE;
	private int INC_CSP_ID;
	private int INC_LEA_ID;

	public int getINC_TYPE() {
		return INC_TYPE;
	}

	public void setINC_TYPE(int iNC_TYPE) {
		INC_TYPE = iNC_TYPE;
	}

	public int getINC_COURT_ID() {
		return INC_COURT_ID;
	}

	public void setINC_COURT_ID(int iNC_COURT_ID) {
		INC_COURT_ID = iNC_COURT_ID;
	}

	public int getINC_ILC_ID() {
		return INC_ILC_ID;
	}

	public void setINC_ILC_ID(int iNC_ILC_ID) {
		INC_ILC_ID = iNC_ILC_ID;
	}

	public String getINC_ILC_NUMBER() {
		return INC_ILC_NUMBER;
	}

	public void setINC_ILC_NUMBER(String iNC_ILC_NUMBER) {
		INC_ILC_NUMBER = iNC_ILC_NUMBER;
	}

	public int getINC_REQ_ID() {
		return INC_REQ_ID;
	}

	public void setINC_REQ_ID(int iNC_REQ_ID) {
		INC_REQ_ID = iNC_REQ_ID;
	}

	public String getINC_REQ_NUMBER() {
		return INC_REQ_NUMBER;
	}

	public void setINC_REQ_NUMBER(String iNC_REQ_NUMBER) {
		INC_REQ_NUMBER = iNC_REQ_NUMBER;
	}

	public String getINC_PROCEDURE_NUMBER() {
		return INC_PROCEDURE_NUMBER;
	}

	public void setINC_PROCEDURE_NUMBER(String iNC_PROCEDURE_NUMBER) {
		INC_PROCEDURE_NUMBER = iNC_PROCEDURE_NUMBER;
	}

	public int getINC_PROCEDURE_TYPE() {
		return INC_PROCEDURE_TYPE;
	}

	public void setINC_PROCEDURE_TYPE(int iNC_PROCEDURE_TYPE) {
		INC_PROCEDURE_TYPE = iNC_PROCEDURE_TYPE;
	}

	public int getINC_CSP_ID() {
		return INC_CSP_ID;
	}

	public void setINC_CSP_ID(int iNC_CSP_ID) {
		INC_CSP_ID = iNC_CSP_ID;
	}

	public int getINC_LEA_ID() {
		return INC_LEA_ID;
	}

	public void setINC_LEA_ID(int iNC_LEA_ID) {
		INC_LEA_ID = iNC_LEA_ID;
	}
	
}
