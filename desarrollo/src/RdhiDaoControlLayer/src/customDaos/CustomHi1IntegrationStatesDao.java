package customDaos;

import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class CustomHi1IntegrationStatesDao extends AbstractDAO {

	private static final long serialVersionUID = 1L;
	
	public static final String TABLA = "HI1_INTEGRATION_MESSAGES";
	public static final String ALIAS = "hi1_integration_messages";
	
	public CustomHi1IntegrationStatesDao() {
		super(DBConstants.DB_CONNECTION_RDHI);
		
		// TODO Auto-generated constructor stub
	}
	private int REQUEST_INTEGRATION_ID;
	
	public String countByHi1RequestPkId(){
		String query="select count(*) from " + ALIAS + " where REQUEST_INTEGRATION_ID=:REQUEST_INTEGRATION_ID";
		
		return query;
	}
	public String selectByHi1RequestPkId(){
		String query="select * from " + ALIAS + " where REQUEST_INTEGRATION_ID=:REQUEST_INTEGRATION_ID";
		
		return query;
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

	public int getREQUEST_INTEGRATION_ID() {
		return REQUEST_INTEGRATION_ID;
	}

	public void setREQUEST_INTEGRATION_ID(int rEQUEST_INTEGRATION_ID) {
		REQUEST_INTEGRATION_ID = rEQUEST_INTEGRATION_ID;
	}

}
