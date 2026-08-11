package hibernateDaos.custom;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

public class CstLi500RequestFilesDAO extends AbstractDAO{
	
	public static final String TABLA = "LI500_REQUEST_FILES";
	public static final String ALIAS = "LI500_request_files";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LI500_HI1_REQUEST_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}
	
	private long LI500_HI1_REQUEST_PK_ID;
	private long LI500_FC002_ID;
	private String LI500_FILE_NAME;
	private String LI500_FILE_PATH;
	private long LI500_FC001_ID;
	private long LI500_CO001_ID;
	
	public CstLi500RequestFilesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}
	
	public CstLi500RequestFilesDAO(String dbConnection) {
		super(dbConnection);
	}
	

	public long getLI500_HI1_REQUEST_PK_ID() {
		return LI500_HI1_REQUEST_PK_ID;
	}

	public void setLI500_HI1_REQUEST_PK_ID(long lI500_HI1_REQUEST_PK_ID) {
		LI500_HI1_REQUEST_PK_ID = lI500_HI1_REQUEST_PK_ID;
	}

	public long getLI500_FC002_ID() {
		return LI500_FC002_ID;
	}

	public void setLI500_FC002_ID(long lI500_FC002_ID) {
		LI500_FC002_ID = lI500_FC002_ID;
	}

	public String getLI500_FILE_NAME() {
		return LI500_FILE_NAME;
	}

	public void setLI500_FILE_NAME(String lI500_FILE_NAME) {
		LI500_FILE_NAME = lI500_FILE_NAME;
	}

	public String getLI500_FILE_PATH() {
		return LI500_FILE_PATH;
	}

	public void setLI500_FILE_PATH(String lI500_FILE_PATH) {
		LI500_FILE_PATH = lI500_FILE_PATH;
	}

	public long getLI500_FC001_ID() {
		return LI500_FC001_ID;
	}

	public void setLI500_FC001_ID(long lI500_FC001_ID) {
		LI500_FC001_ID = lI500_FC001_ID;
	}

	public long getLI500_CO001_ID() {
		return LI500_CO001_ID;
	}

	public void setLI500_CO001_ID(long lI500_CO001_ID) {
		LI500_CO001_ID = lI500_CO001_ID;
	}

	public static String getPrimaryKeyColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	
	@Override
	public String getUpdate() {
		update = "UPDATE " + TABLA + " SET "
				+ "LI500_FILE_NAME = :LI500_FILE_NAME, "
				+ "LI500_FILE_PATH = :LI500_FILE_PATH, "
				+ "LI500_FC001_ID = :LI500_FC001_ID, "
				+ "LI500_CO001_ID = :LI500_CO001_ID "
				+ "WHERE LI500_HI1_REQUEST_PK_ID = :LI500_HI1_REQUEST_PK_ID AND LI500_FC002_ID = :LI500_FC002_ID";
		return update;
	}

	@Override
	public String getInsert() {
		insert = "INSERT INTO " + TABLA + " (LI500_HI1_REQUEST_PK_ID, LI500_FC002_ID, LI500_FILE_NAME, LI500_FILE_PATH, LI500_FC001_ID, LI500_CO001_ID) VALUES "
				+ "(:LI500_HI1_REQUEST_PK_ID, :LI500_FC002_ID, :LI500_FILE_NAME, :LI500_FILE_PATH, :LI500_FC001_ID, :LI500_CO001_ID)";
		return insert;
	}

	@Override
	public String getSelect() {
		select = "SELECT * FROM " + TABLA + " WHERE LI500_HI1_REQUEST_PK_ID = :LI500_HI1_REQUEST_PK_ID AND LI500_FC002_ID = :LI500_FC002_ID";
		return select;
	}

	@Override
	public String getDelete() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object toBean() throws RdhiDAOException {
		// TODO Auto-generated method stub
		return null;
	}
}
