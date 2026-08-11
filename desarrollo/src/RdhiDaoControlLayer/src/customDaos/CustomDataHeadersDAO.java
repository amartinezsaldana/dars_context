package customDaos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import utilities.constants.Constants;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import hibernateDaos.DataHeadersDAO;

public class CustomDataHeadersDAO extends DataHeadersDAO {
	public static final String TABLA = "DATA_HEADERS";
	public static final String ALIAS = "data_headers";

	/**
	 * Metodo que devuelve la query necesaria para obtener un objeto de esta clase a partir del REQUEST_NUMBER.
	 * La condicion WARRANT_ID != 0 se aNade para obtener peticiones que no sean de cancel ni getStatus, de las que puede haber varias 
	 * 
	 * @param reqNumber
	 * @return
	 */
	public String getSelectFromReqNumber(String reqNumber)
	{
		select = "select * from "+TABLA+" inner join SENT_REQUESTS ON "+TABLA+".data_header_id=SENT_REQUESTS.data_header_id where DATA_HEADERS.REQUEST_NUMBER='"+reqNumber+"' and WARRANT_ID != 0 AND SENT_REQUESTS.is_deleted = 0";
		return select;
	}
	
	/**
	 * Metodo que devuelve la query necesaria para obtener un objeto de esta clase a partir del REQUEST_NUMBER.
	 * La condicion WARRANT_ID = 0 se aNade para obtener peticiones de cancel y getStatus 
	 * 
	 * @param reqNumber
	 * @param timeStamp timeStamp de la cabecera que se usa para obtner el dataHeader de la peticion en concreto
	 * @return
	 */
	public String getSelectForOtherRequestsFromReqNumber(String reqNumber, String timeStamp)
	{
		select = "select * from "+TABLA+" where REQUEST_NUMBER='"+reqNumber+"' and WARRANT_ID = 0 and TIMESTAMP LIKE ('%"+timeStamp+"%')";			
		return select;
	}
	
	/**
	 * Metodo que devuelve la query necesaria para obtener un objeto de esta clase a partir del REQUEST_NUMBER.
	 * Ordenado por PK de forma descendente.
	 * La condicion WARRANT_ID = 0 se aNade para obtener peticiones de cancel y getStatus 
	 * 
	 * @param reqNumber
	 * @return
	 */
	public String getSelectForOtherRequestsFromReqNumber(String reqNumber)
	{
		select = "select * from "+TABLA+" where REQUEST_NUMBER='"+reqNumber+"' and WARRANT_ID = 0 ORDER BY DATA_HEADER_ID DESC";			
		return select;
	}
	
	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		return super.getDelete();
	}
	
	/**
	 * Método para rucuperar los dataHeader cuyo request number se correspondan con la cadena pasada como parámetro.
	 * @param cadenaLike
	 * @return select
	 */
	public String getSelectFroReqNumberWithoutIdNum(String cadenaLike){
		//Cadena que usaremos como valor del like en el select.
		select = "SELECT * FROM "+ TABLA +" WHERE REQUEST_NUMBER LIKE "+cadenaLike +" ORDER BY REQUEST_NUMBER DESC";
		return select;
	}
	
	
	/**
	 * Metodo que devuelve la query para obtener los datos de la tabla DATA_HEADERS a partir del REQUEST_PK_ID de una peticion
	 * 
	 * @param requestPkId
	 * @return
	 */
	public String getSelectDataHeaderFromRequestPkId(int requestPkId) {
		select = "SELECT * FROM "+TABLA+ 
				 " LEFT JOIN SENT_REQUESTS ON "+TABLA+".REQUEST_NUMBER = SENT_REQUESTS.REQUEST_NUMBER"+ 
				 " WHERE SENT_REQUESTS.SENT_REQUEST_PK_ID = "+requestPkId;
		
		return select;
	}
	
	/**
	 * Método que se encarga de ejecutar el procedimiento almacenado definido en BBDD que generará el REQUEST_NUMBER 
	 * de una petición e insertar el nuevo DATA_HEADER con el dato obtenido.
	 * 
	 * @param rdhiId
	 * @param lastRequestNumber
	 * @return
	 * @throws SQLException
	 */	 
	public int executeProcedureInsertDataHeader(int rdhiId, String lastRequestNumber) throws RdhiDAOException, SQLException,RdhiManagerException {
		
		int dataHeaderId = 0;
		Connection con = null;
		CallableStatement callableStatement = null;

		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String insertDataheaderCall = Constants.PROC_INSERT_DATA_HEADER;

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			callableStatement = con.prepareCall(insertDataheaderCall);

			callableStatement.setInt("P_COUNTRY_ID", this.getCOUNTRY_ID());
			callableStatement.setInt("P_CSP_ID", this.getCSP_ID());
			callableStatement.setString("P_CREATION_TIMESTAMP", this.getTIMESTAMP());
			callableStatement.setInt("P_WARRANT_ID", this.getWARRANT_ID());
			callableStatement.setString("P_REQUEST_NUMBER_STR", lastRequestNumber);
			callableStatement.registerOutParameter("P_DATA_HEADER_ID", java.sql.Types.NUMERIC);
			
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			dataHeaderId = callableStatement.getInt("P_DATA_HEADER_ID");
			
			return dataHeaderId;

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
	
	
	/**
	 * Método que se encarga de ejecutar el procedimiento almacenado definido en BBDD que generará el REQUEST_NUMBER 
	 * de una petición e insertar el nuevo DATA_HEADER con el dato obtenido.
	 * 
	 * @param rdhiId
	 * @param lastRequestNumber
	 * @return
	 * @throws SQLException
	 * @throws RdhiManagerException 
	 */	 
	public String executeProcedureUpdateDataHeader(int rdhiId, String lastRequestNumber) throws RdhiDAOException, SQLException,RdhiManagerException {
		
		Connection con = null;
		CallableStatement callableStatement = null;
		String newRequestNumber = null;
		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String updateDataheaderCall = Constants.PROC_UPDATE_DATA_HEADER;

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			callableStatement = con.prepareCall(updateDataheaderCall);

			callableStatement.setInt("P_COUNTRY_ID", this.getCOUNTRY_ID());
			callableStatement.setInt("P_CSP_ID", this.getCSP_ID());
			callableStatement.setString("P_CREATION_TIMESTAMP", this.getTIMESTAMP());
			callableStatement.setInt("P_WARRANT_ID", this.getWARRANT_ID());
			callableStatement.setString("P_REQUEST_NUMBER_STR", lastRequestNumber);
			callableStatement.setInt("P_DATA_HEADER", this.getDATA_HEADER_ID());
			callableStatement.registerOutParameter("P_UPDATED_R_NUMBER", java.sql.Types.VARCHAR);
			
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			newRequestNumber = callableStatement.getString("P_UPDATED_R_NUMBER");
			return newRequestNumber;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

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
				throw ex1;
			}
			if(ex2 != null) {
				logError.errorLog(this.getClass(), ex2.getMessage(), ex2);
				throw ex2;
			}
		}
	}
}
