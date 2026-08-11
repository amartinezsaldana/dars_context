package customDaos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import dao.AbstractRdhiDAO;
import exceptions.RdhiDAOException;

@SuppressWarnings("serial")
public class CustomEditingUserControlDAO extends AbstractRdhiDAO {

	
	public String editingUserControl(String queryTable, String editUserCol, String whereCol, String itemId, String usName) throws RdhiDAOException{
		Connection con = null;
		CallableStatement callableStatement = null;
		String editingUser = null;
		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String updateDataheaderCall = "{call GET_EDITING_USER_FROM_ITEM(?,?,?,?,?,?)}";
		
		try {
			if(con==null){
				con = getBDP().getConnection(0);
            }
			callableStatement = con.prepareCall(updateDataheaderCall);

			callableStatement.setString("QUERY_TABLE", queryTable);
			callableStatement.setString("EDIT_USER_COLUMN", editUserCol);
			callableStatement.setString("WHERE_COLUMN", whereCol);
			callableStatement.setString("ITEM_IDENTIFIER", itemId);
			callableStatement.setString("ITEM_NEW_EDIT_USER", usName);
			callableStatement.registerOutParameter("RETURN_EDIT_USER_NAME", java.sql.Types.VARCHAR);
			
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			editingUser = callableStatement.getString("RETURN_EDIT_USER_NAME");
			return editingUser;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiDAOException(sqlE.getMessage());

		} finally {
			SQLException ex1 = null;
			SQLException ex2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					ex1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					ex2 = e;
				}
			}
			if(ex1 != null) {
				logError.errorLog(this.getClass(), ex1.getMessage(), ex1);
				throw new RdhiDAOException(ex1.getMessage());
			}
			if(ex2 != null) {
				logError.errorLog(this.getClass(), ex2.getMessage(), ex2);
				throw new RdhiDAOException(ex2.getMessage());
			}
		}
	}
	
	@Override
	public void load(ResultSet r) throws RdhiDAOException {
	}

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
	public Object toBean() throws RdhiDAOException {
		return null;
	}

}
