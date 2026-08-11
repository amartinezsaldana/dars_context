package customDaos.WithControl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dao.BDproxyRDHI;
import exceptions.RdhiManagerException;
import hibernateDaos.CspsDAO;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;

public class CustomCspsDAO extends CspsDAO {
	
	public CustomCspsDAO() {
		
	}

	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del CSP_ALIAS
	 * 
	 * @param alias
	 * @return
	 */
	public String getSelectFromAlias(String alias)
	{
		//select = "select * from "+TABLA+" where CSP_ALIAS='"+alias+"'";
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CSP_ALIAS='" + alias + "'";
		return select;
	}
	
	public String getSelectFromCspID(String csp_id)
	{
		select = "Select CSP_ALIAS from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CSP_ID='" + csp_id + "'";
		return select;
	}
	
	public String getServiceAndInput(String service_id, String input_id) {
		select = "Select * from CATALOGUE_REQUESTS WHERE SERVICE_ID = '" + service_id + "' AND IN_FIELD_TYPE_ID = '" + input_id + "'";
		return select;
	}

	public String getSelectCspShow(String csp_id)
	{
		select = "Select CSP_SHOW from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CSP_ID='" + csp_id + "'";
		return select;
	}
	
	public String checkServiceAndInput(String service_id, String input_id) throws RdhiManagerException {
		String row;
		
		ResultSet rs = null;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(getServiceAndInput(service_id, input_id));
			synchronized( this ) {
			   rs = pst.executeQuery();
			   if(rs.next()){
				 row = rs.getString(1);
				 //Controlamos el limite de la secuencia para no superarlo		 
				}else {
					row = null;
				}	
			}
		} catch (SQLException e) {
			logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO:: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
			try { if (rs != null) rs.close(); } catch (Exception e) {
				logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
				exMsg=e.getMessage();
			}
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
            
		}
		return row;
	}
	
	public String getAliasWithCSP_ID(String csp_id) throws RdhiManagerException {
		String alias;
		
		ResultSet rs = null;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(getSelectFromCspID(csp_id));
			synchronized( this ) {
			   rs = pst.executeQuery();
			   if(rs.next()){
				 alias = rs.getString(1);
				 //Controlamos el limite de la secuencia para no superarlo		 
				}else {
					log.infoErrorLog("Excepcion en clase CustomCspsDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
					throw new RdhiManagerException("Excepcion en clase CustomCspsDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
				}	
			}
		} catch (SQLException e) {
			new Log4jGeneratorError().errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			new Log4jGeneratorError().errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO:: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
			try { if (rs != null) rs.close(); } catch (Exception e) {
				logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
				exMsg=e.getMessage();
			}
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
		}
		return alias;
	}
	
	
	//Cargar CSP 
	
	public String getCsp_Show(String csp_id) throws RdhiManagerException {
		String csp_show;
		
		ResultSet rs = null;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(getSelectCspShow(csp_id));
			synchronized( this ) {
			   rs = pst.executeQuery();
			   if(rs.next()){
				   csp_show = rs.getString(1);
				 //Controlamos el limite de la secuencia para no superarlo		 
								     			
				}else {
					log.infoErrorLog("Excepcion en clase CustomCspsDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
					throw new RdhiManagerException("Excepcion en clase CustomCspsDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
				}	
			}
		} catch (SQLException e) {
			new Log4jGeneratorError().errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			new Log4jGeneratorError().errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO:: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
			try { if (rs != null) rs.close(); } catch (Exception e) {
				logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
				exMsg=e.getMessage();
			}
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomCspsDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomCspsDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
		}
		return csp_show;
	}
}