package customDaos;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;

public class CustomLoaderHi1DAO extends AbstractDAO {

	
	public CustomLoaderHi1DAO(String dbConnection) {
		super(dbConnection);
	}
	public static final String TABLA = "HI1_REQUEST_GRID_VIEW";
	public static final String ALIAS = "hi1_request_grid_view";
	public static final String PK_COLUMN_NAME ="HI1_REQUEST_PK_ID";

	private static final long serialVersionUID = 1L;
	private int hi1RequestPkId;
	
	private int HI1_REQUEST_PK_ID;
	private String LIID;
	private int HI1_PRIORITY_ID;
	private int HI1_REQUEST_TYPE_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_VALUE;
	private int NETWORK_ID;
	private int INTERCEPTION_MODE_ID;
	private int DELIVERY_AUDIO_TYPE_ID;
	private String START_DATE;
	private String END_DATE; 
	private String START_HOUR; 
	private String END_HOUR;
	private int CSP_ID;
	private String COUNTRY_ID;
	private String COMMENTS_TO_ADMIN;
	private String CSP_MESSAGE;
	private int LI_LIID_FORMAT_ID;
	private String FINAL_LIID;
	private String NIV;
	
	public String getSelectHi1Request(int hi1RequestPkId){
		this.hi1RequestPkId = hi1RequestPkId;
		
		String select = "select " +
				"HI1_REQUEST_GRID_VIEW.LIID, HI1_REQUEST_GRID_VIEW.HI1_PRIORITY_ID, HI1_REQUEST_GRID_VIEW.HI1_REQUEST_TYPE_ID, HI1_REQUEST_GRID_VIEW.CSP_ID, " +
				"HI1_REQUEST_GRID_VIEW.INPUT_FIELD_TYPE_ID, HI1_REQUEST_GRID_VIEW.INPUT_FIELD_VALUE, HI1_REQUEST_GRID_VIEW.NETWORK_ID, " +
				"HI1_REQUEST_GRID_VIEW.INTERCEPTION_MODE_ID, HI1_REQUEST_GRID_VIEW.DELIVERY_AUDIO_TYPE_ID, HI1_REQUEST_GRID_VIEW.START_DATE, " +
				"HI1_REQUEST_GRID_VIEW.END_DATE, HI1_REQUEST_GRID_VIEW.START_HOUR, HI1_REQUEST_GRID_VIEW.END_HOUR, HI1_INPUT_FIELD_TELEPHONY.COUNTRY_ID, " +
				"HI1_REQUESTS.COMMENTS_TO_ADMIN, HI1_REQUESTS.CSP_MESSAGE, HI1_REQUEST_GRID_VIEW.INTERCEPTION_CRITERIA_ID, " +
				"HI1_REQUEST_GRID_VIEW.FINAL_LIID, HI1_REQUEST_GRID_VIEW.LI_LIID_FORMAT_ID, HI1_REQUEST_GRID_VIEW.NIV " +
				"from HI1_REQUEST_GRID_VIEW " +
				"left outer join HI1_REQUESTS on HI1_REQUESTS.HI1_REQUEST_PK_ID = HI1_REQUEST_GRID_VIEW.HI1_REQUEST_PK_ID " +
				"left outer join HI1_INPUT_FIELD_TELEPHONY on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.hi1_input_field_telephony_id " +
				"where HI1_REQUEST_GRID_VIEW.HI1_REQUEST_PK_ID=:hi1RequestPkId ";
		
		return select;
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
	public String getTabla() {
		// TODO Auto-generated method stub
		return TABLA;
	}

	@Override
	public String getAlias() {
		// TODO Auto-generated method stub
		return ALIAS;
	}

	@Override
	public String getPkColumnName() {
		// TODO Auto-generated method stub
		return PK_COLUMN_NAME;
	}

	@Override
	public Object toBean() throws RdhiDAOException {
		// TODO Auto-generated method stub
		return null;
	}

	public int getHi1RequestPkId() {
		return hi1RequestPkId;
	}

	public void setHi1RequestPkId(int hi1RequestPkId) {
		this.hi1RequestPkId = hi1RequestPkId;
	}

	public int getHI1_REQUEST_PK_ID() {
		return HI1_REQUEST_PK_ID;
	}

	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID) {
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
	}

	public String getLIID() {
		return LIID;
	}

	public void setLIID(String lIID) {
		LIID = lIID;
	}

	public int getHI1_PRIORITY_ID() {
		return HI1_PRIORITY_ID;
	}

	public void setHI1_PRIORITY_ID(int hI1_PRIORITY_ID) {
		HI1_PRIORITY_ID = hI1_PRIORITY_ID;
	}

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}

	public void setHI1_REQUEST_TYPE_ID(int hI1_REQUEST_TYPE_ID) {
		HI1_REQUEST_TYPE_ID = hI1_REQUEST_TYPE_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int iNPUT_FIELD_TYPE_ID) {
		INPUT_FIELD_TYPE_ID = iNPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}

	public int getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(int nETWORK_ID) {
		NETWORK_ID = nETWORK_ID;
	}

	public int getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;
	}

	public void setINTERCEPTION_MODE_ID(int iNTERCEPTION_MODE_ID) {
		INTERCEPTION_MODE_ID = iNTERCEPTION_MODE_ID;
	}

	public int getDELIVERY_AUDIO_TYPE_ID() {
		return DELIVERY_AUDIO_TYPE_ID;
	}

	public void setDELIVERY_AUDIO_TYPE_ID(int dELIVERY_AUDIO_TYPE_ID) {
		DELIVERY_AUDIO_TYPE_ID = dELIVERY_AUDIO_TYPE_ID;
	}

	public String getSTART_DATE() {
		return START_DATE;
	}

	public void setSTART_DATE(String sTART_DATE) {
		START_DATE = sTART_DATE;
	}

	public String getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(String eND_DATE) {
		END_DATE = eND_DATE;
	}

	public String getSTART_HOUR() {
		return START_HOUR;
	}

	public void setSTART_HOUR(String sTART_HOUR) {
		START_HOUR = sTART_HOUR;
	}

	public String getEND_HOUR() {
		return END_HOUR;
	}

	public void setEND_HOUR(String eND_HOUR) {
		END_HOUR = eND_HOUR;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public String getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(String cOUNTRY_ID) {
		COUNTRY_ID = cOUNTRY_ID;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return COMMENTS_TO_ADMIN;
	}

	public void setCOMMENTS_TO_ADMIN(String cOMMENTS_TO_ADMIN) {
		COMMENTS_TO_ADMIN = cOMMENTS_TO_ADMIN;
	}

	public String getCSP_MESSAGE() {
		return CSP_MESSAGE;
	}

	public void setCSP_MESSAGE(String cSP_MESSAGE) {
		CSP_MESSAGE = cSP_MESSAGE;
	}
	
	public int getLI_LIID_FORMAT_ID() {
		return LI_LIID_FORMAT_ID;
	}

	public void setLI_LIID_FORMAT_ID(int lI_LIID_FORMAT_ID) {
		LI_LIID_FORMAT_ID = lI_LIID_FORMAT_ID;
	}

	public String getFINAL_LIID() {
		return FINAL_LIID;
	}

	public void setFINAL_LIID(String fINAL_LIID) {
		FINAL_LIID = fINAL_LIID;
	}

	public String getNIV() {
		return NIV;
	}

	public void setNIV(String nIV) {
		NIV = nIV;
	}	
}
