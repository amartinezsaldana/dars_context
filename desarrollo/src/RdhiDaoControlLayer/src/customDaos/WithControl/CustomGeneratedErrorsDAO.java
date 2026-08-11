package customDaos.WithControl;

import hibernateRspWithControlDaos.GeneratedErrorsDAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;

import oracle.jdbc.OracleTypes;
import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CustomGeneratedErrorsDAO extends GeneratedErrorsDAO {
	
	public static final String TABLA = "GENERATED_ERRORS";
	public static final String ALIAS = "generated_errors";
	
	public CustomGeneratedErrorsDAO() {
	}
	
	
	/**
	 * Método que inserta en la tabla GENERATED_EXCELS (debido a la columna de tipo BLOB es necesario particularizarlo)
	 * @return
	 */
	public int insertGeneratedError(String info , String contactInfo, int errorTypeId, String fileName, int responseId) throws RdhiDAOException
    {
		boolean cerrarConexion=false;
        Connection con = null;
        int rdhiId = 0;

        try
        {

            con = this.BDP.getConnection(rdhiId);
            cerrarConexion=true;    
            try
            {

            	String sql = "BEGIN INSERT INTO GENERATED_ERRORS Values (?,?,?,?,?,?,?) returning GENERATED_ERROR_ID into ?; END;";
	            log.infoLog("Insercion de error en la BBDD de recepcion -- "+sql);
	            
	             CallableStatement cs = con.prepareCall(sql);	 
	             
	             cs.setInt(1, 0);
	             cs.setString(2, info);
	             cs.setString(3, contactInfo);
	             
	             //Fecha
	             cs.setString(4, Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
	             
	             cs.setInt(5,errorTypeId);
	             cs.setString(6, fileName);
	             cs.setInt(7,responseId);
	             cs.registerOutParameter(8, OracleTypes.NUMBER);
                try
                {             
                	cs.execute();     
		            int id = cs.getInt(8);
		            log.infoLog("ID DEL ERROR INSERTADO -- "+id);
		            return id;

                }
                catch(SQLException e)
                {
                	logError.errorLog(this.getClass(), e.getMessage(), e);
                	
                    throw e;
                }
                finally
                {
                	this.BDP.closeStatement(cs);
                }

            }
            catch(SQLException e)
            {
            	logError.errorLog(this.getClass(), e.getMessage(), e);
                throw e;
            }
            finally
            {
            	if (cerrarConexion) this.BDP.closeConnection(con);
            }

        }
        catch (Exception e)
        {
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException(
					"Error insertando un error generado");
        }
    }
}