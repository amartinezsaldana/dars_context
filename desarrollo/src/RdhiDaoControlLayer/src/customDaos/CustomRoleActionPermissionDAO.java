package customDaos;

import hibernateDaos.RoleActionPermissionsDAO;

import java.sql.Array;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

import oracle.jdbc.OracleConnection;


import utilities.Utiles;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

@SuppressWarnings("serial")
public class CustomRoleActionPermissionDAO extends RoleActionPermissionsDAO {

	public String getSelectByActionIdRoleId(){
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ACTION_ATTR_NAME='"
				+ this.getACTION_ATTR_NAME()+ "'" + " AND "+ ALIAS + ".ROLE_NAME='" +  this.getROLE_NAME() + "'";
		return select;
	}
	
	public void executeProcedureUpdateRoleActionPermissions(int rdhiId, String roleName, HashMap<String, Integer> accionesUsuario) throws RdhiDAOException, SQLException, RdhiManagerException {
		Connection con = null;
		OracleConnection ocon = null;
		CallableStatement callableStatement = null;

		Utiles.log.infoLog("Ejecutando procedimiento UPDATE_ROLE_ACTION_PERMISSIONS...");
		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String roleActionPermCall = "{call UPDATE_ROLE_ACTION_PERMISSIONS(?,?,?)}";

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			ocon = getBDP().castToOracleConnection(con);
			Utiles.log.debugLog("Creada conexion oracle");
			
			callableStatement = ocon.prepareCall(roleActionPermCall);

			//give you the underlying Connection Object
			Utiles.log.infoLog("Creando arrays para el procedimiento");
			
			//Array de atributos
			String[] actionListNamesArr = new String[accionesUsuario.size()];
			actionListNamesArr = accionesUsuario.keySet().toArray(actionListNamesArr);
			Utiles.log.debugLog("Obtenidos "+ actionListNamesArr.length + " nombres");
			Array arrayIds =  ocon.createOracleArray("STRING_ARRAY", actionListNamesArr);
			Utiles.log.debugLog("Creado array de nombres");
			
			//Array de valores
			Integer[] actionListValuesArr = new Integer[accionesUsuario.size()];
			actionListValuesArr = accionesUsuario.values().toArray(actionListValuesArr);		
			Utiles.log.debugLog("Obtenidos "+ actionListValuesArr.length + " valores");
			Array arrayValues = ocon.createOracleArray("NUMBER_ARRAY", actionListValuesArr);
			Utiles.log.debugLog("Creado array de valores");
			
			callableStatement.setArray(1, arrayIds);
			callableStatement.setArray(2, arrayValues);
			callableStatement.setString(3, roleName);
			
			//Ejcutamos el procedimiento almacenado
			Utiles.log.infoLog("Llamada al procedimiento");
			callableStatement.execute();
		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} catch (Exception e) {

			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());

		} finally {
			SQLException exception1 = null;
			SQLException exception2 = null;
			SQLException exception3 = null;
			
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					exception1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					exception2 = e;
				}
			}
			if(ocon != null){
				try {
					ocon.close();
				} catch (SQLException e) {
					exception3 = e;
				}
			}
			if(exception1 != null) {
				logError.errorLog(this.getClass(), exception1.getMessage(), exception1);
				throw exception1;
			}
			
			if(exception2 != null) {
				logError.errorLog(this.getClass(), exception2.getMessage(), exception2);
				throw exception2;
			}
			
			if(exception3 != null) {
				logError.errorLog(this.getClass(), exception3.getMessage(), exception3);
				throw exception3;
			}
		}
	}
}
