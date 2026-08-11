package customDaos;

import hibernateDaos.CacheUserGroupsDAO;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import utilities.Utiles;

import exceptions.RdhiDAOException;

public class CustomCacheUserGroupsDAO extends CacheUserGroupsDAO {
	public CustomCacheUserGroupsDAO(){}
	
	public void insertUserGroupList(String userName, String groupList) throws RdhiDAOException, SQLException, IOException{
		Connection con = null;
		CallableStatement callableStatement = null;

		Utiles.log.infoLog("Ejecutando el procedimiento UPDATE_USER_GROUP_LIST...");
		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String roleActionPermCall = "{call UPDATE_USER_GROUP_LIST(?,?)}";
		InputStream  inputStream = null;

		try {
			inputStream = new ByteArrayInputStream(groupList.getBytes());
			if(con==null){
				con = getBDP().getConnection(0);
            }
			
			callableStatement = con.prepareCall(roleActionPermCall);
			
			callableStatement.setString(1, userName);
			callableStatement.setBinaryStream(2, inputStream, groupList.getBytes().length);
			
			Utiles.log.infoLog("Llamada al procedimiento");
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		} finally {
			SQLException exception1 = null;
			SQLException exception2 = null;
			IOException exception3 = null;
			
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					logError.errorLog(this.getClass(), e.getMessage(), e);
					exception1 = e;

				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					logError.errorLog(this.getClass(), e.getMessage(), e);
					exception2 = e;
				}
			}
			
			if(inputStream != null) {
				try {
					inputStream.close();
				} catch (IOException e) {
					logError.errorLog(this.getClass(), e.getMessage(), e);
					exception3 = e;
				}
			}
			
			if(exception1 != null) {
				throw exception1;
			}
			if(exception2 != null) {
				throw exception2;
			}
			if(exception3 != null) {
				throw exception3;
			}
		}
	}
	
	public String getSelectFromUserName(String userName){
		String sql = "select * from CACHE_USER_GROUPS where CACHE_USER_GROUPS.CACHE_USER_NAME = '"+userName+"'";
		Utiles.log.infoLog("getSelectFromUserName()" + sql);
		
		return sql;
	}
}
