package customDaos;

import hibernateDaos.Hi1RequestsOriginalBckDAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import utilities.constants.Constants;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomHi1OriginalRequestDAO extends Hi1RequestsOriginalBckDAO {

	private static final long serialVersionUID = 1L;

	public void executeProcedureInsertHi1OriginalRequests(int rdhiId, int hi1PkId) throws RdhiDAOException, SQLException, RdhiManagerException {
			
			Connection con = null;
			CallableStatement callableStatement = null;
	
			//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
			String insertHi1RequestsCall = Constants.INSERT_HI1_REQUESTS_ORIGINAL_BCK;
	
			try {
				if(con==null){
					con = getBDP().getConnection(rdhiId);
	            }
							
				callableStatement = con.prepareCall(insertHi1RequestsCall);
				//Definir todas las columnas correspondientes a la tabla HI1_REQUESTS
				callableStatement.setInt("P_HI1_REQUEST_ID", hi1PkId);
				//Ejcutamos el procedimiento almacenado
				callableStatement.execute();
	
	
			} catch (SQLException sqlE) {
	
				logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
				throw new RdhiManagerException(sqlE.getMessage());
	
			} finally {
				SQLException sqlException1 = null;
				SQLException sqlException2 = null;
				if (callableStatement != null) {
					try {
						callableStatement.close();
					} catch (SQLException e) {
						sqlException1 = e;
					}
				}
	
				if (con != null) {
					try {
						con.close();
					} catch (SQLException e) {
						sqlException2 = e;
					}
				}
				if(sqlException1 != null) {
					logError.errorLog(this.getClass(), sqlException1.getMessage(), sqlException1);
					throw sqlException1;
				}
				if(sqlException2 != null) {
					logError.errorLog(this.getClass(), sqlException2.getMessage(), sqlException2);
					throw sqlException2;
				}
			}
		}
	
	public void executeProcedureRejectHi1OriginalRequests(int rdhiId, int hi1PkId) throws RdhiDAOException, SQLException, RdhiManagerException {
		
		Connection con = null;
		CallableStatement callableStatement = null;

		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String insertHi1RequestsCall = Constants.ROLLBACK_MODIFY_BY_REFUSED;

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
						
			callableStatement = con.prepareCall(insertHi1RequestsCall);
			//Definir todas las columnas correspondientes a la tabla HI1_REQUESTS
			callableStatement.setInt("P_HI1_REQUEST_ID", hi1PkId);
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();


		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} finally {
			SQLException sqlException1 = null;
			SQLException sqlException2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					sqlException1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					sqlException2 = e;
				}
			}
			if(sqlException1 != null) {
				logError.errorLog(this.getClass(), sqlException1.getMessage(), sqlException1);
				throw sqlException1;
			}
			if(sqlException2 != null) {
				logError.errorLog(this.getClass(), sqlException2.getMessage(), sqlException2);
				throw sqlException2;
			}
		}
	}
}
