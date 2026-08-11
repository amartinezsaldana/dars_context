package hibernateLecDaos.custom;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

public class CstFc004FileGenModesDAO extends AbstractDAO{

	public static final String TABLA = "FC004_FILE_GEN_MODES";
	public static final String ALIAS = "fc004_file_gen_modes";

	public static final String PRIMARY_KEY_COLUMN_NAME = "FC004_FC002_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	
	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}
	
	private long FC004_FC002_ID;
	private long FC004_FC001_ID;
	private long FC004_CSP_INFO_VALUE;
	private long FC004_FC005_ID;
	
	public CstFc004FileGenModesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}
	
	public CstFc004FileGenModesDAO(String dbConnection) {
		super(dbConnection);
	}	
	
	
	public long getFC004_FC002_ID() {
		return FC004_FC002_ID;
	}

	public void setFC004_FC002_ID(long fC004_FC002_ID) {
		FC004_FC002_ID = fC004_FC002_ID;
	}


	public long getFC004_FC001_ID() {
		return FC004_FC001_ID;
	}

	public void setFC004_FC001_ID(long fC004_FC001_ID) {
		FC004_FC001_ID = fC004_FC001_ID;
	}

	public long getFC004_CSP_INFO_VALUE() {
		return FC004_CSP_INFO_VALUE;
	}

	public void setFC004_CSP_INFO_VALUE(long fC004_CSP_INFO_VALUE) {
		FC004_CSP_INFO_VALUE = fC004_CSP_INFO_VALUE;
	}

	public long getFC004_FC005_ID() {
		return FC004_FC005_ID;
	}

	public void setFC004_FC005_ID(long fC004_FC005_ID) {
		FC004_FC005_ID = fC004_FC005_ID;
	}


	@Override
	public String getUpdate() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getInsert() {
		insert = "INSERT INTO " + TABLA + " (FC004_FC002_ID, FC004_FC001_ID, FC004_CSP_INFO_VALUE, FC004_FC005_ID) VALUES "
				+ "(:FC004_FC002_ID, :FC004_FC001_ID, :FC004_CSP_INFO_VALUE, :FC004_FC005_ID)";
		return insert;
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
		// TODO Auto-generated method stub
		return null;
	}
	
	
	/**
	 * Metodo que devuelve la query para obtener los modos de generacion de un fichero a partir de un FC001_ID con una configuracion extra especifica
	 * @return
	 */
	public String getSelectFileGenModesByFc001IdWithExtraConfig() {
		select = "SELECT * FROM " + TABLA + " WHERE FC004_FC001_ID = :P_FC001_ID AND FC004_FC005_ID = :P_FC005_ID";
		return select;
	}
}
