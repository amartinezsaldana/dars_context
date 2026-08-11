package customDaos;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

public class CustomAQDAO extends AbstractDAO{

	public CustomAQDAO(String dbConnection) {
		super(dbConnection);
	}

	public CustomAQDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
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
		return null;
	}

	@Override
	public String getAlias() {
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

	
	/**
	 * Metodo que devuelve la query para obtener la cantidad de registros en una tabla de colas
	 * @return
	 */
	public String getSelectCountRegFromAQTable(String AQTableName) {
		select = "SELECT COUNT(*) FROM " + AQTableName;
		return select;
	}
	
}
