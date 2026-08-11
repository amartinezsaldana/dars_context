package customDaos;

import hibernateDaos.WarrantAttachmentsDAO;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.BDproxyRDHI;

import oracle.jdbc.OracleTypes;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomWarrantAttachmentsDAO extends WarrantAttachmentsDAO {
	
	public static final String TABLA = "WARRANT_ATTACHMENTS";
	public static final String ALIAS = "warrant_attachments";
	
	public CustomWarrantAttachmentsDAO() {
	}
	

	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del id
	 * 
	 * @param alias
	 * @return
	 */
	public String getSelectById(int id)
	{
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".WARRANT_ATTACHMENT_ID=" + id + "";
		return select;
	}
	/**
	 * Consulta para actualizar la localizacion del fichero de mandamiento judicial.
	 * @param warraAttachmentPath
	 * @param id
	 * @return
	 */
	public String updateWarrantAttachmentPathById(String warraAttachmentPath, int id) {
		String update = "UPDATE " + ALIAS + " SET " + ALIAS + ".WARRANT_ATTACHMENT_PATH = \'"+warraAttachmentPath+"\' where " + ALIAS + ".WARRANT_ATTACHMENT_ID=" + id + "";
		return update;
	}
	
	public int updateWarrantAttachmentPath(String warraAttachmentPath, int id) throws RdhiManagerException {
		int count = 0;
		Connection con = null;
		PreparedStatement pst = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(updateWarrantAttachmentPathById(warraAttachmentPath,id));
			synchronized (this) {
				count = pst.executeUpdate();
			}
		} catch (SQLException e) {
			logError.errorLog(CustomWarrantAttachmentsDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomWarrantAttachmentsDAO: " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			logError.errorLog(CustomWarrantAttachmentsDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomWarrantAttachmentsDAO:: " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			if(pst != null) {
				try {
					pst.close();
				} catch (SQLException e) {
					logError.errorLog(CustomWarrantAttachmentsDAO.class,
							"Excepcion " + e.getClass().getName() + " en clase  CustomWarrantAttachmentsDAO:: " + e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
			
			if(con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					logError.errorLog(CustomWarrantAttachmentsDAO.class,
							"Excepcion " + e.getClass().getName() + " en clase  CustomWarrantAttachmentsDAO:: " + e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
		return count;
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
   


