package customDaos.WithControl;

import hibernateRspWithControlDaos.GeneratedExcelsDAO;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;

import oracle.jdbc.OracleTypes;
import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CustomGeneratedExcelsDAO extends GeneratedExcelsDAO {
	
	public static final String TABLA = "GENERATED_EXCELS";
	public static final String ALIAS = "generated_excels";
	
	public CustomGeneratedExcelsDAO() {
	}
	
	
	/**
	 * Método que inserta en la tabla GENERATED_EXCELS (debido a la columna de tipo BLOB es necesario particularizarlo)
	 * @return
	 */
	public int insertGeneratedExcel(byte[] fileContent, String fileName, int responseId) throws RdhiDAOException
    {
		boolean cerrarConexion=false;
        Connection con = null;
        int rdhiId = 0;

        try
        {

            con = this.BDP.getConnection(rdhiId);
            cerrarConexion=true;    
            String fileNameWithoutPath = fileName.substring(fileName.lastIndexOf("\\")+1);
            InputStream inputStream = null;
            try
            {

	        	inputStream = new ByteArrayInputStream(fileContent);
	        	String sql = "BEGIN INSERT INTO GENERATED_EXCELS Values (?,?,?,?,?,?) returning GENERATED_EXCEL_ID into ?; END;";
	            log.infoLog("Consulta a Ejecutar -- "+sql);
	            
	            CallableStatement cs = con.prepareCall(sql);	 
	             
	            cs.setInt(1, 0);
	            cs.setString(2, fileNameWithoutPath+".xls");
	            
	            //Fecha
	            cs.setString(3, Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
	             
	            cs.setBinaryStream(4, inputStream, fileContent.length);
	            cs.setInt(5,responseId);
	            cs.setString(6, String.valueOf(fileContent.length));
	            cs.registerOutParameter(7, OracleTypes.NUMBER);
                try
                {             
                	cs.execute();     
		            int id = cs.getInt(7);
		            log.infoLog("ID DEL EXCEL INSERTADO -- "+id);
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
            	if(null != inputStream) {
            		inputStream.close();
            	}
            	if (cerrarConexion) this.BDP.closeConnection(con);
            }
        }
        catch (Exception e)
        {
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException(
					"Error insertando excel generado");
		}
    }
	
	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en funcion del RESPONSE_ID
	 */
	public String getExcelIdsFromResponseId() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_ID='"
				+ this.getRESPONSE_ID() + "'";
		return select;
	}
 }