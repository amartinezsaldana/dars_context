package customDaos;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;

public class CustomLoaderHi1GridDAO extends AbstractDAO {

	public CustomLoaderHi1GridDAO(String dbConnection) {
		super(dbConnection);
	}
//	private int warrantPkId;
	private static final long serialVersionUID = 1L;
	
	public static final String TABLA = "HI1_REQUEST_GRID_VIEW";
	public static final String ALIAS = "hi1_request_grid_view";
	public static final String PK_COLUMN_NAME ="WARRANT_ID";
	
	private int HI1_REQUEST_PK_ID;
	private String FINAL_LIID;
	private int LI_LIID_FORMAT_ID;
	private String READABLE_COD_GRUPO;
	private String CSP_SHOW;
	private int HI1_FILE_TYPE_ID;
	private String HI1_FILE_TYPE_DESC;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_TYPE_VALUE;
	private int HI1_REQUEST_TYPE_ID;
	private String HI1_REQUEST_TYPE_NAME;
	private String INPUT_FIELD_VALUE;
	private int INTERCEPTION_CRITERIA_ID;
	private String CREATION_DATE;
	private String PETITION_TYPE;
	private String COD_GRUPO;
	private int HI1_ROOT_ID;
	
	public String getSelectGrid(){
		String select = 
		"select HI1_REQUEST_PK_ID, FINAL_LIID, LI_LIID_FORMAT_ID, READABLE_COD_GRUPO, CSP_SHOW, "+
		"HI1_FILE_TYPE_ID, HI1_FILE_TYPE_DESC, INPUT_FIELD_TYPE_ID, "+
		"INPUT_FIELD_TYPE_VALUE, HI1_REQUEST_TYPE_NAME, HI1_REQUEST_TYPE_ID, "+
		"INPUT_FIELD_VALUE, INTERCEPTION_CRITERIA_ID, CREATION_DATE, ('ILC') PETITION_TYPE, COD_GRUPO , HI1_ROOT_ID "+
		"from " + TABLA + " ";
		
		return select;
	}
	
	public String getCountQuery(){
		String select = 
		"select count(HI1_REQUEST_PK_ID)"+
		"from " + TABLA + " ";
		
		return select;
	}
	
	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PK_COLUMN_NAME;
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
	public Object toBean() throws RdhiDAOException {
		
		return null;
	}
	public int getHI1_REQUEST_PK_ID() {
		return HI1_REQUEST_PK_ID;
	}
	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID) {
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
	}	
	public String getFINAL_LIID() {
		return FINAL_LIID;
	}
	public void setFINAL_LIID(String fINAL_LIID) {
		FINAL_LIID = fINAL_LIID;
	}
	public int getLI_LIID_FORMAT_ID() {
		return LI_LIID_FORMAT_ID;
	}
	public void setLI_LIID_FORMAT_ID(int lI_LIID_FORMAT_ID) {
		LI_LIID_FORMAT_ID = lI_LIID_FORMAT_ID;
	}
	public String getREADABLE_COD_GRUPO() {
		return READABLE_COD_GRUPO;
	}
	public void setREADABLE_COD_GRUPO(String rEADABLE_COD_GRUPO) {
		READABLE_COD_GRUPO = rEADABLE_COD_GRUPO;
	}
	public String getCSP_SHOW() {
		return CSP_SHOW;
	}
	public void setCSP_SHOW(String cSP_SHOW) {
		CSP_SHOW = cSP_SHOW;
	}
	public int getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;
	}
	public void setHI1_FILE_TYPE_ID(int hI1_FILE_TYPE_ID) {
		HI1_FILE_TYPE_ID = hI1_FILE_TYPE_ID;
	}
	public String getHI1_FILE_TYPE_DESC() {
		return HI1_FILE_TYPE_DESC;
	}
	public void setHI1_FILE_TYPE_DESC(String hI1_FILE_TYPE_DESC) {
		HI1_FILE_TYPE_DESC = hI1_FILE_TYPE_DESC;
	}
	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}
	public void setINPUT_FIELD_TYPE_ID(int iNPUT_FIELD_TYPE_ID) {
		INPUT_FIELD_TYPE_ID = iNPUT_FIELD_TYPE_ID;
	}
	public String getINPUT_FIELD_TYPE_VALUE() {
		return INPUT_FIELD_TYPE_VALUE;
	}
	public void setINPUT_FIELD_TYPE_VALUE(String iNPUT_FIELD_TYPE_VALUE) {
		INPUT_FIELD_TYPE_VALUE = iNPUT_FIELD_TYPE_VALUE;
	}
	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}
	public void setHI1_REQUEST_TYPE_ID(int hI1_REQUEST_TYPE_ID) {
		HI1_REQUEST_TYPE_ID = hI1_REQUEST_TYPE_ID;
	}
	public String getHI1_REQUEST_TYPE_NAME() {
		return HI1_REQUEST_TYPE_NAME;
	}
	public void setHI1_REQUEST_TYPE_NAME(String hI1_REQUEST_TYPE_NAME) {
		HI1_REQUEST_TYPE_NAME = hI1_REQUEST_TYPE_NAME;
	}
	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}
	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}
	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}
	public void setINTERCEPTION_CRITERIA_ID(int iNTERCEPTION_CRITERIA_ID) {
		INTERCEPTION_CRITERIA_ID = iNTERCEPTION_CRITERIA_ID;
	}
	public String getCREATION_DATE() {
		return CREATION_DATE;
	}
	public void setCREATION_DATE(String cREATION_DATE) {
		CREATION_DATE = cREATION_DATE;
	}
	public String getPETITION_TYPE() {
		return PETITION_TYPE;
	}
	public void setPETITION_TYPE(String pETITION_TYPE) {
		PETITION_TYPE = pETITION_TYPE;
	}

	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public int getHI1_ROOT_ID() {
		return HI1_ROOT_ID;
	}

	public void setHI1_ROOT_ID(int hI1_ROOT_ID) {
		HI1_ROOT_ID = hI1_ROOT_ID;
	}

}
