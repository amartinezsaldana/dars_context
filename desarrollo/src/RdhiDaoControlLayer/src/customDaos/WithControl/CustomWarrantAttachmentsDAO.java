package customDaos.WithControl;


import hibernateRspWithControlDaos.WarrantAttachmentsDAO;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.OracleTypes;
import exceptions.RdhiDAOException;

public class CustomWarrantAttachmentsDAO extends WarrantAttachmentsDAO {
	
	public CustomWarrantAttachmentsDAO() {
		
	}
	
	/**
	 * Método que inserta en la tabla WARRANT_ATTACHMENTS (debido a la columna de tipo BLOB es necesario particularizarlo)
	 * @return
	 */
	public int insertWarrantAttachments(String fileContent, String fileName) throws RdhiDAOException
    {
		boolean cerrarConexion=false;
        Connection con = null;
        int rdhiId = 0;
        String fileNameWithoutPath = fileName.substring(fileName.lastIndexOf("\\")+1);

        try
        {
            con = this.BDP.getConnection(rdhiId);
            cerrarConexion=true;    
            InputStream inputStream = null;
            try
            {
            	inputStream = new ByteArrayInputStream(fileContent.getBytes());
            	String sql = "BEGIN INSERT INTO WARRANT_ATTACHMENTS Values (?,?,?) returning WARRANT_ATTACHMENT_ID into ?; END;";
	            log.infoLog("Consulta a Ejecutar -- "+sql);
	            
	             CallableStatement cs = con.prepareCall(sql);	 
	             
	             cs.setInt(1, 0);
	             cs.setBinaryStream(2, inputStream, fileContent.getBytes().length);
	             cs.setString(3, fileNameWithoutPath);
	             cs.registerOutParameter(4, OracleTypes.NUMBER);
	             
                try
                {             
                	cs.execute();                                
		            int id = cs.getInt(4);
		            log.infoLog("ID OBTENIDO -- "+id);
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

            	if(inputStream != null) {
            		inputStream.close();
            	}
            }

        }
        catch (Exception e)
        {
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException(
					"Error al obtener datos de WarrantAttachmentsBean");
		}
    }
 }