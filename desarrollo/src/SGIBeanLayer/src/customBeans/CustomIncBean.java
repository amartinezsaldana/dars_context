package customBeans;

import hibernateBeans.IncidencesBean;

/**
 * Bean utilizado para la carga de datos del formulario de incidencias a partir de los datos existentes en BBDD
 * Se formara un json con el nombre de los atributos del bean que se corresponderan con el nombre de los campos 
 * del formulario a cargar.
 * @author DARS
 *
 */
public class CustomIncBean extends IncidencesBean{

	private String INC_COMMENTS;
	private String INC_REJECT_COMMENTS;
	private String INC_CLOSE_COMMENTS;
	private String CREATION_HOUR;
	private String INC_REJECT_DATE;
	private String INC_CLOSE_DATE;

	private int INC_REJECT_ATTACH_ID;
	private int INC_CLOSE_ATTACH_ID;

	private String INC_REJECT_FILE;
	private String INC_CLOSE_FILE;
	
	private String INC_TYPE_SHOW;
	private int INC_COURT_ID;
	private int INC_ILC_ID;
	private String INC_ILC_NUMBER;
	private int INC_REQ_ID;
	private String INC_REQ_NUMBER;
	private String INC_PROCEDURE_NUMBER;
	private int INC_PROCEDURE_TYPE;
	private int INC_CSP_ID;
	private int INC_LEA_ID;

	public String getINC_COMMENTS() {
		return INC_COMMENTS;
	}

	public void setINC_COMMENTS(String iNC_COMMENTS) {
		INC_COMMENTS = iNC_COMMENTS;
	}

	public String getINC_REJECT_COMMENTS() {
		return INC_REJECT_COMMENTS;
	}

	public void setINC_REJECT_COMMENTS(String iNC_REJECT_COMMENTS) {
		INC_REJECT_COMMENTS = iNC_REJECT_COMMENTS;
	}

	public String getINC_CLOSE_COMMENTS() {
		return INC_CLOSE_COMMENTS;
	}

	public void setINC_CLOSE_COMMENTS(String iNC_CLOSE_COMMENTS) {
		INC_CLOSE_COMMENTS = iNC_CLOSE_COMMENTS;
	}

	public String getINC_REJECT_DATE() {
		return INC_REJECT_DATE;
	}

	public void setINC_REJECT_DATE(String iNC_REJECT_DATE) {
		INC_REJECT_DATE = iNC_REJECT_DATE;
	}

	public String getINC_CLOSE_DATE() {
		return INC_CLOSE_DATE;
	}

	public void setINC_CLOSE_DATE(String iNC_CLOSE_DATE) {
		INC_CLOSE_DATE = iNC_CLOSE_DATE;
	}
	
	public int getINC_REJECT_ATTACH_ID() {
		return INC_REJECT_ATTACH_ID;
	}

	public void setINC_REJECT_ATTACH_ID(int iNC_REJECT_ATTACH_ID) {
		INC_REJECT_ATTACH_ID = iNC_REJECT_ATTACH_ID;
	}

	public int getINC_CLOSE_ATTACH_ID() {
		return INC_CLOSE_ATTACH_ID;
	}

	public void setINC_CLOSE_ATTACH_ID(int iNC_CLOSE_ATTACH_ID) {
		INC_CLOSE_ATTACH_ID = iNC_CLOSE_ATTACH_ID;
	}
	
	public String getINC_REJECT_FILE() {
		return INC_REJECT_FILE;
	}

	public void setINC_REJECT_FILE(String iNC_REJECT_FILE) {
		INC_REJECT_FILE = iNC_REJECT_FILE;
	}

	public String getINC_CLOSE_FILE() {
		return INC_CLOSE_FILE;
	}

	public void setINC_CLOSE_FILE(String iNC_CLOSE_FILE) {
		INC_CLOSE_FILE = iNC_CLOSE_FILE;
	}

	public String getCREATION_HOUR() {
		return CREATION_HOUR;
	}

	public void setCREATION_HOUR(String cREATION_HOUR) {
		CREATION_HOUR = cREATION_HOUR;
	}

	public String getINC_TYPE_SHOW() {
		return INC_TYPE_SHOW;
	}

	public void setINC_TYPE_SHOW(String iNC_TYPE_SHOW) {
		INC_TYPE_SHOW = iNC_TYPE_SHOW;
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
