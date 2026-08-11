package customDaos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import utilities.Utiles;

import dao.BDproxyRDHI;
import exceptions.RdhiManagerException;
import hibernateDaos.AdditionalAttachmentsDAO;

public class CustomAdditionalAttachmentDAO extends AdditionalAttachmentsDAO {
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del id
	 * 
	 * @param alias
	 * @return
	 */
	public String getSelectById(int id)
	{
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".ADDITIONAL_ATTACHMENT_ID=" + id + "";
		return select;
	}
	
	public int updateAdditionalAttachmentPath(String additionalAttachmentPath, int id) throws RdhiManagerException {
		int count = 0;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(updateAdditionalAttachmentPathById(additionalAttachmentPath,id));
			synchronized (this) {
				count = pst.executeUpdate();
			}
		} catch (SQLException e) {
			logError.errorLog(CustomAdditionalAttachmentDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomAdditionalAttachmentDAO: " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			logError.errorLog(CustomAdditionalAttachmentDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomAdditionalAttachmentDAO:: " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	Utiles.logError.errorLog(CustomAdditionalAttachmentDAO.class,"Excepcion "+e.getClass().getName()+" en clase CustomAdditionalAttachmentDAO: "+e.getMessage(),e);
            	exMsg = exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	Utiles.logError.errorLog(CustomAdditionalAttachmentDAO.class,"Excepcion "+e.getClass().getName()+" en clase CustomAdditionalAttachmentDAO: "+e.getMessage(),e);
            	exMsg = exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
		}
		return count;
	}
	/**
	 * Consulta para actualizar la localizacion del fichero de informacion adicional.
	 * @param warraAttachmentPath
	 * @param id
	 * @return
	 */
	public String updateAdditionalAttachmentPathById(String additionalAttachmentPath, int id) {
		String update = "UPDATE " + ALIAS + " SET " + ALIAS + ".ADDITIONAL_ATTACHMENT_PATH = \'"+additionalAttachmentPath+"\' where " + ALIAS + ".ADDITIONAL_ATTACHMENT_ID=" + id + "";
		return update;
	}
}