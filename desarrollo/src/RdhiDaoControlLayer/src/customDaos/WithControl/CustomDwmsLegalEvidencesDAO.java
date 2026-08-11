package customDaos.WithControl;

import hibernateBeans.AdUsersBean;
import hibernateDaos.DwmsLegalEvidencesDAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import adBeans.ADUsersBean;

import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import dao.BDproxyRDHI;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomDwmsLegalEvidencesDAO extends DwmsLegalEvidencesDAO{
	
	/**
	 * Metodo que consulta la BBDD para comprobar si hay evidencias pendientes.
	 * @return
	 */
	public String getSelectPendingLegalEvidences()
	{
		select = "select * from "+TABLA+" where LE_STATE_ID = 1";			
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
	public int executeProcedureLatestPendingLe() throws RdhiDAOException, SQLException, RdhiManagerException {
		
		int le_pk_id = 0;
		Connection con = null;
		CallableStatement callableStatement = null;

		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String getLatestPendingLE = Constants.PROC_GET_LATEST_PENDING_LE;

		try {
			con = getBDP().getConnection(0);
			
			callableStatement = con.prepareCall(getLatestPendingLE);
			callableStatement.setInt("P_LE_PK_ID", -1);
			callableStatement.registerOutParameter("P_LE_PK_ID", java.sql.Types.NUMERIC);

			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			le_pk_id = callableStatement.getInt("P_LE_PK_ID");

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} finally {
			SQLException exceptionClose1 = null;
			SQLException exceptionClose2 = null;
			//No lanzamos la excepcion hasta haber intentado cerrar las dos conexiones.
			if (callableStatement != null) {
				try {
					callableStatement.close();
				}catch(SQLException e){
					logError.errorLog(this.getClass(), e.getMessage(), e);
					exceptionClose1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				}catch(SQLException e){
					logError.errorLog(this.getClass(), e.getMessage(), e);
					exceptionClose2 = e;
				}
			}
			if(exceptionClose1 != null) {
				throw new RdhiManagerException(exceptionClose1.getMessage());
			}
			if(exceptionClose2 != null) {
				throw new RdhiManagerException(exceptionClose2.getMessage());
			}
		}
		return le_pk_id;

	}
	
	public String getNextDleId()
	{
		select = "SELECT DWMS_LEGAL_EVIDENCES_SEQ.nextval from dual";
		return select;
	}
	
	public int obtainNextValIdNum(String query) throws RdhiManagerException {
		long lastOne = 0;
		long limiteSecuencia = 999999;

		ResultSet rs = null;
		PreparedStatement pst = null;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(query);
			synchronized( this ) {
			   rs = pst.executeQuery();
			   if(rs.next()){
				 lastOne = rs.getInt(1);
				 //Controlamos el limite de la secuencia para no superarlo		 
				 if (lastOne > limiteSecuencia)
					 lastOne = 1;
				}else {
					new Log4jGenerator().infoErrorLog("Excepcion en clase CustomDwmsLegalEvidencesDAO: No se puede recoger el valor de DWMS_LEGAL_EVIDENCES_SEQ");
					throw new RdhiManagerException("Excepcion en clase CustomDwmsLegalEvidencesDAO: No se puede recoger el valor de DWMS_LEGAL_EVIDENCES_SEQ");
				}	
			}
		} catch (SQLException e) {
			logError.errorLog(CustomDwmsLegalEvidencesDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomDwmsLegalEvidencesDAO: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			logError.errorLog(CustomDwmsLegalEvidencesDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomDwmsLegalEvidencesDAO:: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
			try { if (rs != null) rs.close(); } catch (Exception e) {
				logError.errorLog(CustomDwmsLegalEvidencesDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomDwmsLegalEvidencesDAO: "+e.getMessage(),e);
				exMsg=e.getMessage();
			}
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomDwmsLegalEvidencesDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomDwmsLegalEvidencesDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomDwmsLegalEvidencesDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomDwmsLegalEvidencesDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
		}
		return (int)lastOne;
	}
	
	/**
	 * Método para obtener la query para contar el numero de peticiones, teniendo en cuenta los filtros que se quieren aplicar
	 * 
	 * @return
	 */
	public String getSelectCountDleForGrid(Vector<FiltroRDHI> filtros,  ADUsersBean user, AdUsersBean dbUser ) {
		
		select = "select "+ALIAS+".* FROM ( SELECT DISTINCT "+ALIAS+".* "+" FROM "+TABLA+" "+ALIAS
				+ " INNER JOIN DWMS_LE_PETITIONS ON DWMS_LEGAL_EVIDENCES.LE_PK_ID = DWMS_LE_PETITIONS.LEP_LE_PK_ID "
				+ " LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"' "  
				+ " AND DWMS_LE_PETITIONS.LEP_SENT_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id " 
				+ " AND USER_REQ_PERMISSIONS.module_req_id = "+AuditConstants.HIA_MODULE;

		select +=" LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = " +dbUser.getAD_USER_PK_ID() ;
		
		select += " WHERE ( ";
		select += " AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL AND ";
		select+= " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"') "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") "
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME ='"+user.getUSER_NAME()+"' AND USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") ) )" + ALIAS;

		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= " where 1=1 ";
			select+= getFiltro(filtros);
		}
		
		select = "SELECT COUNT(*) FROM (" + select + ")";
		
		
		
		log.infoLog("getSelectCountDleForGrid(): "+select);
		return select;
	}
	
	/**
	 * Método para obtener la query para cargar los datos de dle para mostrarlas en el grid
	 * 
	 * @return
	 */
public String getSelectDleForGrid(int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, ADUsersBean user, AdUsersBean dbUser ) {

		select = "select "+ALIAS+".* FROM ( SELECT DISTINCT "+ALIAS+".* "+" FROM "+TABLA+" "+ALIAS
				+ " INNER JOIN DWMS_LE_PETITIONS ON DWMS_LEGAL_EVIDENCES.LE_PK_ID = DWMS_LE_PETITIONS.LEP_LE_PK_ID "
				+ " LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"' "  
				+ " AND DWMS_LE_PETITIONS.LEP_SENT_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id " 
				+ " AND USER_REQ_PERMISSIONS.module_req_id = "+AuditConstants.HIA_MODULE;
		
		select +=" LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = " +dbUser.getAD_USER_PK_ID() ;
		
		select += " WHERE ( ";
		select += " AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL AND ";	
		select+= " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"') "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") "
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME ='"+user.getUSER_NAME()+"' AND USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") ) ";        
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se añade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		if(inicio >= 0 && numRegistros > 0 && !sort.isEmpty() && !dir.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += ") ";
			select+= ALIAS + " ) ";
		}
		
		//terminamos el select para la paginacion
			select += "where seqnum > "+inicio+" AND seqnum <= "+numRegistros;

		
		log.infoLog("getSelectDleForGrid(): "+select);
		return select;
	}

}
