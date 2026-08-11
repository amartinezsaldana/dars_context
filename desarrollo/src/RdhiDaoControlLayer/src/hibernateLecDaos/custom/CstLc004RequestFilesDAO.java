package hibernateLecDaos.custom;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

public class CstLc004RequestFilesDAO extends AbstractDAO{
	
	public static final String TABLA = "LC004_REQUEST_FILES";
	public static final String ALIAS = "lc004_request_files";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC004_LC003_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}
	
	private long LC004_LC003_ID;
	private long LC004_FC002_ID;
	private String LC004_FILE_NAME;
	private String LC004_FILE_PATH;
	private long LC004_FC001_ID;
	private long LC004_CO001_ID;
	
	public CstLc004RequestFilesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}
	
	public CstLc004RequestFilesDAO(String dbConnection) {
		super(dbConnection);
	}
	
	public long getLC004_LC003_ID() {
		return LC004_LC003_ID;
	}

	public void setLC004_LC003_ID(long lC004_LC003_ID) {
		LC004_LC003_ID = lC004_LC003_ID;
	}

	public long getLC004_FC002_ID() {
		return LC004_FC002_ID;
	}

	public void setLC004_FC002_ID(long lC004_FC002_ID) {
		LC004_FC002_ID = lC004_FC002_ID;
	}

	public String getLC004_FILE_NAME() {
		return LC004_FILE_NAME;
	}

	public void setLC004_FILE_NAME(String lC004_FILE_NAME) {
		LC004_FILE_NAME = lC004_FILE_NAME;
	}

	public String getLC004_FILE_PATH() {
		return LC004_FILE_PATH;
	}

	public void setLC004_FILE_PATH(String lC004_FILE_PATH) {
		LC004_FILE_PATH = lC004_FILE_PATH;
	}

	public long getLC004_FC001_ID() {
		return LC004_FC001_ID;
	}

	public void setLC004_FC001_ID(long lC004_FC001_ID) {
		LC004_FC001_ID = lC004_FC001_ID;
	}

	public long getLC004_CO001_ID() {
		return LC004_CO001_ID;
	}

	public void setLC004_CO001_ID(long lC004_CO001_ID) {
		LC004_CO001_ID = lC004_CO001_ID;
	}

	@Override
	public String getUpdate() {
		update = "UPDATE " + TABLA + " SET "
				+ "LC004_FILE_NAME = :LC004_FILE_NAME, "
				+ "LC004_FILE_PATH = :LC004_FILE_PATH, "
				+ "LC004_FC001_ID = :LC004_FC001_ID, "
				+ "LC004_CO001_ID = :LC004_CO001_ID "
				+ "WHERE LC004_LC003_ID = :LC004_LC003_ID AND LC004_FC002_ID = :LC004_FC002_ID";
		return update;
	}

	@Override
	public String getInsert() {
		insert = "INSERT INTO " + TABLA + " (LC004_LC003_ID, LC004_FC002_ID, LC004_FILE_NAME, LC004_FILE_PATH, LC004_FC001_ID, LC004_CO001_ID) VALUES "
				+ "(:LC004_LC003_ID, :LC004_FC002_ID, :LC004_FILE_NAME, :LC004_FILE_PATH, :LC004_FC001_ID, :LC004_CO001_ID)";
		return insert;
	}

	@Override
	public String getSelect() {
		select = "SELECT * FROM " + TABLA + " WHERE LC004_LC003_ID = :LC004_LC003_ID AND LC004_FC002_ID = :LC004_FC002_ID";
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
	
	/**
	 * Metodo que devuelve la query para obtener la informacion de los ficheros de una peticion a partir de su LC003_ID
	 * @return
	 */
	public String getSelectFileDataByLc003Id() {
		select = "SELECT * FROM " + TABLA + " WHERE LC004_LC003_ID = :P_LC003_ID";
		return select;
	}
}
