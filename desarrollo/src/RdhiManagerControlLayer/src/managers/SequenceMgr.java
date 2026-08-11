package managers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dao.BDproxyRDHI_RSP;
import exceptions.RdhiManagerException;
import utilities.Log4jGenerator;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class SequenceMgr extends AbstractMgr{
	/**
	 * Metodo que devuelve el IdNum de la ultima peticion insertada en Base de Datos, que está en una secuencia.
	 * @return el valor de la secuencia pasada como parametro
	 * @throws RdhiManagerException
	 */
	public int obtainNextValIdNumFromSequence(String etsiPetitionSequenceName) throws RdhiManagerException {
			Utiles.log.infoLog("Se recoge el valor actual de la secuencia "+etsiPetitionSequenceName);
			long lastOne = 0;
			ResultSet rs = null;
			Connection con = null;
			PreparedStatement pst = null;
	        BDproxyRDHI_RSP BDP = new BDproxyRDHI_RSP();
			try {
				con = BDP.getConnection(0);
				pst = con.prepareStatement("SELECT last_number FROM user_sequences WHERE sequence_name = '" + etsiPetitionSequenceName +"'");
				synchronized( this ) {
					   rs = pst.executeQuery();
					   if(rs.next()){
					     lastOne = rs.getLong(1);
						}else {
							new Log4jGenerator().infoErrorLog("Excepcion en clase FilePendingResultsMgr: No se puede recoger el valor de la secuencia " + etsiPetitionSequenceName);
							throw new RdhiManagerException("Excepcion en clase FilePendingResultsMgr: No se puede recoger el valor de la secuencia" + etsiPetitionSequenceName);
						}	
				}
			} catch (SQLException e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
			}
			catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
			}finally {
				String exMsg = "";
				
				try { if (rs != null) rs.close(); } catch (Exception e) {
					errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
					exMsg=e.getMessage();
				}
	            try { if (pst != null) pst.close(); } catch (Exception e) {
	            	errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
	            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
	            }
	            try { if (con != null) con.close(); } catch (Exception e) {
	            	errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
	            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
	            }
	            
	            if(!exMsg.isEmpty()){
	            	throw new RdhiManagerException(exMsg);
	            }
			}
			return (int)lastOne;
		}
}
