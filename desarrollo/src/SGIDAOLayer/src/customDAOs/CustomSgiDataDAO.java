package customDAOs;

import java.sql.ResultSet;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;

//CustomDAO para recuperar datos de diferentes tablas de la BBDD para la creacion inicial de una incidencia.
public class CustomSgiDataDAO extends AbstractDAO {

	public String query;
	
	private String INC_COD_GRUPO;
	private String INC_COD_USER;
	private String INC_CONTACT_PHONE;
	private String INC_CONTACT_MAIL;
	private int INC_TYPE;
	private String INC_COMMENTS;
	private int INC_COURT_ID;
	private int INC_ILC_ID;
	private String INC_ILC_NUMBER;
	private int INC_REQ_ID;
	private String INC_REQ_NUMBER;
	private String INC_PROCEDURE_NUMBER;
	private int INC_PROCEDURE_TYPE;
	private int INC_CSP_ID;
	private int INC_LEA_ID;
	
	public CustomSgiDataDAO(String connectionString){
		super(connectionString);
	}

	public String getINC_COD_GRUPO() {
		return INC_COD_GRUPO;
	}

	public void setINC_COD_GRUPO(String iNC_COD_GRUPO) {
		INC_COD_GRUPO = iNC_COD_GRUPO;
	}

	public String getINC_COD_USER() {
		return INC_COD_USER;
	}

	public void setINC_COD_USER(String iNC_COD_USER) {
		INC_COD_USER = iNC_COD_USER;
	}

	public String getINC_CONTACT_PHONE() {
		return INC_CONTACT_PHONE;
	}

	public void setINC_CONTACT_PHONE(String iNC_CONTACT_PHONE) {
		INC_CONTACT_PHONE = iNC_CONTACT_PHONE;
	}

	public String getINC_CONTACT_MAIL() {
		return INC_CONTACT_MAIL;
	}

	public void setINC_CONTACT_MAIL(String iNC_CONTACT_MAIL) {
		INC_CONTACT_MAIL = iNC_CONTACT_MAIL;
	}

	public int getINC_TYPE() {
		return INC_TYPE;
	}

	public void setINC_TYPE(int iNC_TYPE) {
		INC_TYPE = iNC_TYPE;
	}

	public String getINC_COMMENTS() {
		return INC_COMMENTS;
	}

	public void setINC_COMMENTS(String iNC_COMMENTS) {
		INC_COMMENTS = iNC_COMMENTS;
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

	/**
	 * Metodo que devuelve la query para recuperar los datos de una peticion HIA para usar en la 
	 * creación de una nueva incidencia.
	 * @param sendReqId
	 * @return
	 */
	public String getQueryHiaRequestData(int sendReqId){
		query = "SELECT SENT_REQUEST_PK_ID AS INC_REQ_ID, " +
				"SENT_REQUESTS.REQUEST_NUMBER AS INC_REQ_NUMBER, " +
				//"SENT_REQUESTS.LEA_ID AS INC_LEA_ID, " +
				"WARRANTS.CSP_ID AS INC_CSP_ID, " +
				"WARRANTS.LEA_ID AS INC_LEA_ID, " +
				"WARRANTS.COURT_ID AS INC_COURT_ID, " +
				"WARRANTS.PROCEDURE_TYPE_ID AS INC_PROCEDURE_TYPE, "+ 
				"WARRANTS.PROCEDURE_NUMBER AS INC_PROCEDURE_NUMBER "+ 
				"FROM SENT_REQUESTS " +
				"JOIN DATA_HEADERS " + 
				"ON SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID "+
				"JOIN WARRANTS "+
				"ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID "+ 
				"WHERE SENT_REQUESTS.SENT_REQUEST_PK_ID = :ITEM_ID";

		return query;
	}
	
	/**
	 * Metodo que devuelve la query para recuperar los datos de una peticion HI1 para usar en la 
	 * creación de una nueva incidencia.
	 * @param hiReqId
	 * @return
	 */
	public String getQueryHi1RequestData(int hiReqId){
		query = "SELECT HI1_REQUEST_PK_ID AS INC_ILC_ID, "+
				"HI1_REQUESTS.LIID          AS INC_ILC_NUMBER, "+
				"WARRANTS.CSP_ID AS INC_CSP_ID, "+
				"WARRANTS.LEA_ID AS INC_LEA_ID, "+
				"WARRANTS.COURT_ID AS INC_COURT_ID, "+
				"WARRANTS.PROCEDURE_TYPE_ID AS INC_PROCEDURE_TYPE, "+
				"WARRANTS.PROCEDURE_NUMBER AS INC_PROCEDURE_NUMBER "+
				"FROM HI1_REQUESTS "+
				"JOIN WARRANTS "+
				"ON HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID "+
				"WHERE HI1_REQUESTS.HI1_REQUEST_PK_ID = :ITEM_ID";
		return query;	
	}
	
	/** No es necesario implementar la funcionalidad de estos metodos, pero deben ser añadidos a la clase 
	 * por extender de la clase AbstractDAO*/

	@Override
	public String getUpdate() {
		return null;
	}

	@Override
	public String getInsert() {
		return null;
	}

	@Override
	public String getSelect() {
		return null;
	}

	@Override
	public String getDelete() {
		return null;
	}

	@Override
	public String getTabla() {
		return null;
	}

	@Override
	public String getAlias() {
		return null;
	}

	@Override
	public String getPkColumnName() {
		return null;
	}

	@Override
	public Object toBean() throws RdhiDAOException {
		return null;
	}
}
