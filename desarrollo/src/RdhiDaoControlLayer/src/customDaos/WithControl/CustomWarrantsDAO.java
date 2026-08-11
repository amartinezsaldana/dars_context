package customDaos.WithControl;

import hibernateRspWithControlDaos.WarrantsDAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Vector;

import exceptions.RdhiDAOException;

import utilities.FiltroRDHI;
import utilities.constants.Constants;

/**
 * DAO para obtener toda la informacion de un mandamiento de la base de datos
 * 
 * @author DARS
 *
 */
public class CustomWarrantsDAO extends WarrantsDAO {
	
	public CustomWarrantsDAO() {
	}
	
	/**
	 * Método para obtener la query para cargar los datos de los mandamientos
	 * 
	 * @return
	 */
	public String getSelectForWarrants(Vector<FiltroRDHI> filtros) {
		select = "select "+TABLA+".*, WARRANT_ATTACHMENTS.WARRANT_FILENAME from "+TABLA+" inner join WARRANT_ATTACHMENTS on WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID = "+TABLA+".WARRANT_ATTACHMENT_ID";
		
		if(filtros!=null && !filtros.isEmpty())
			select+= getFiltro(filtros);
			
		log.infoLog("getSelectForWarrants(): "+select);
		return select;
	}
	
	/**
	 * Metodo para obtener la query para cargar un mandamiento por warrantIdXml
	 * @return
	 */
	public String getSelectFromIdXml(String warrantIdXml)
	{
		String query = "SELECT * from "+TABLA+" WHERE "+TABLA+".WARRANT_ID_XML = '"+warrantIdXml+"'";
		
		log.infoLog("getSelectFromIdXml(): "+query);
		return query;
	}
	
	/**
	 * Metodo para obtener la query que consultara el numero de peticiones realizadas y totales de un mandamiento 
	 * 
	 * @param warrantId Id del mandamiento del que se va a contar el numero de peticiones realizadas
	 * @return
	 */
	public String getSelectForNumRequestsDone(int warrantId)
	{
		String query = "SELECT count(DATA_HEADERS.DATA_HEADER_ID) AS NUM_REQUESTS_DONE from DATA_HEADERS WHERE DATA_HEADERS.WARRANT_ID = '"+warrantId+"'";
		
		log.infoLog("getSelectForNumRequestsDone(): "+query);
		return query;
	}
	
	
	/**
	 * Método para insertar en BBDD los datos del warrant obtenidos en la respuesta usando un procedimiento almacenado de SQL.
	 * @param warrantIdXml
	 * @param warrantCreationDate
	 * @param warrantAttachmentId
	 * @param procedureTypeId
	 * @param procedureTypeNumber
	 * @return
	 * @throws RdhiDAOException
	 * @throws SQLException
	 * @throws RdhiDAOException
	 */
	public int executeProcedureInsertRspWarrant(String warrantIdXml,String warrantCreationDate, int warrantAttachmentId, int procedureTypeId, String procedureTypeNumber) throws RdhiDAOException, SQLException, RdhiDAOException {
		
		int warrantPkId = 0;
		Connection con = null;
		CallableStatement callableStatement = null;

		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String insertRspWarrant = Constants.PROC_INSERT_RSP_WARRANT;

		try {
			if(con==null){
				con = getBDP().getConnection(0);
            }
			callableStatement = con.prepareCall(insertRspWarrant);

			callableStatement.setString("P_WARRANT_ID_XML", warrantIdXml);
			callableStatement.setString("P_CREATION_DATE", warrantCreationDate);
			callableStatement.setInt("P_WARRANT_ATTACH_ID", warrantAttachmentId);
			callableStatement.setInt("P_PROCEDURE_TYPE_ID", procedureTypeId);
			callableStatement.setString("P_PROCEDURE_NUMBER", procedureTypeNumber);
			callableStatement.registerOutParameter("P_WARRANT_ID", java.sql.Types.NUMERIC);
			
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			warrantPkId = callableStatement.getInt("P_WARRANT_ID");
			return warrantPkId;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiDAOException(sqlE.getMessage());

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