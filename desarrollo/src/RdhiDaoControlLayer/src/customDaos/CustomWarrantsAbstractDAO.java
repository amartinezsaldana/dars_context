package customDaos;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

public class CustomWarrantsAbstractDAO extends AbstractDAO {

	public CustomWarrantsAbstractDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
		// TODO Auto-generated constructor stub
	}
	
	public CustomWarrantsAbstractDAO(String dbConnection) {
		super(dbConnection);
		// TODO Auto-generated constructor stub
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final String TABLA = "WARRANTS";
	public static final String ALIAS = "warrants";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int WARRANT_PK_ID;
	private int WARRANT_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private int NUM_CONTAINED_REQUESTS;
	private String NUM_REF_INTERNA;
	private int DILIG_PREV_ID;
	private int COURT_ID;
	private String EDITING_USER_NAME;
	private int CSP_ID;
	private int WARRANT_ATTACHMENT_ID;
	private String ORIGINAL_WARRANT_DATE;
	private int WARRANT_STATE_ID;
	private int WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_DOCUMENT_DATE;
	private int IS_DELETED;
	private int LEA_ID;
	private int WARRANT_ROOT_ID;
	
	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;
	}

	public void setWARRANT_PK_ID(int wARRANT_PK_ID) {
		WARRANT_PK_ID = wARRANT_PK_ID;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(int wARRANT_ID) {
		WARRANT_ID = wARRANT_ID;
	}

	public String getWARRANT_ID_XML() {
		return WARRANT_ID_XML;
	}

	public void setWARRANT_ID_XML(String wARRANT_ID_XML) {
		WARRANT_ID_XML = wARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return WARRANT_CREATION_DATE;
	}

	public void setWARRANT_CREATION_DATE(String wARRANT_CREATION_DATE) {
		WARRANT_CREATION_DATE = wARRANT_CREATION_DATE;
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

	public int getNUM_CONTAINED_REQUESTS() {
		return NUM_CONTAINED_REQUESTS;
	}

	public void setNUM_CONTAINED_REQUESTS(int nUM_CONTAINED_REQUESTS) {
		NUM_CONTAINED_REQUESTS = nUM_CONTAINED_REQUESTS;
	}

	public String getNUM_REF_INTERNA() {
		return NUM_REF_INTERNA;
	}

	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA) {
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int dILIG_PREV_ID) {
		DILIG_PREV_ID = dILIG_PREV_ID;
	}

	public int getCOURT_ID() {
		return COURT_ID;
	}

	public void setCOURT_ID(int cOURT_ID) {
		COURT_ID = cOURT_ID;
	}

	public String getEDITING_USER_NAME() {
		return EDITING_USER_NAME;
	}

	public void setEDITING_USER_NAME(String eDITING_USER_NAME) {
		EDITING_USER_NAME = eDITING_USER_NAME;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID) {
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}

	public String getORIGINAL_WARRANT_DATE() {
		return ORIGINAL_WARRANT_DATE;
	}

	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE) {
		ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}

	public int getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;
	}

	public void setWARRANT_STATE_ID(int wARRANT_STATE_ID) {
		WARRANT_STATE_ID = wARRANT_STATE_ID;
	}

	public int getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;
	}

	public void setWARRANT_REQUEST_TYPE_ID(int wARRANT_REQUEST_TYPE_ID) {
		WARRANT_REQUEST_TYPE_ID = wARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}

	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int iS_DELETED) {
		IS_DELETED = iS_DELETED;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int lEA_ID) {
		LEA_ID = lEA_ID;
	}

	public int getWARRANT_ROOT_ID() {
		return WARRANT_ROOT_ID;
	}

	public void setWARRANT_ROOT_ID(int wARRANT_ROOT_ID) {
		WARRANT_ROOT_ID = wARRANT_ROOT_ID;
	}

	@Override
	public String getUpdate() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getInsert() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getSelect() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getDelete() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getPkColumnName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object toBean() throws RdhiDAOException {
		// TODO Auto-generated method stub
		return null;
	}

	public String getLogicDeleteWarrantsByRootId(){
		
		String query = "UPDATE " + ALIAS + " SET IS_DELETED = 1 WHERE WARRANT_ROOT_ID =:WARRANT_ROOT_ID AND WARRANT_PK_ID !=:WARRANT_ROOT_ID ";
		
		return query;
		
	}
	
	/**
	 * Devolvemos la query para realizar un borrado de los mandamientos generados para peticiones hijas
	 * @return
	 */
	public String getDeleteWarrantChildsRollback(String hi1ReqList){
		String query = " DELETE FROM WARRANTS " + 
				" where WARRANT_PK_ID IN ( " + 
				" select WARRANTS.WARRANT_PK_ID FROM WARRANTS join HI1_REQUESTS ON WARRANTS.WARRANT_PK_ID =  HI1_REQUESTS.WARRANT_ID " + 
				" WHERE HI1_ROOT_ID IN ("+hi1ReqList+") AND HI1_REQUEST_PK_ID != HI1_ROOT_ID AND CO001_PROCESS_ID = 0 " + 
				" AND (WARRANTS.WARRANT_ROOT_ID != WARRANTS.WARRANT_PK_ID AND WARRANTS.WARRANT_ROOT_ID != 0) )";
		return query;
	}
}
