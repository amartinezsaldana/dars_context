package managers.Reception.WithControl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.WithControl.CustomWarrantsDAO;
import dao.BDproxyRDHI;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.RDHWarrant;
import generatedClasses.RetainedDataHeader;
import hibernateRspWithControlBeans.WarrantsBean;
import hibernateRspWithControlDaos.WarrantsDAO;
import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

/**
 * 
 * Manager encargado de operaciones sobre la tabla WARRANTS
 *
 */
public class WarrantsWithControlMgr extends AbstractMgr {

	/**
	 * Metodo que se encarga de insertar un nuevo registro de warrant en la tabla WARRANTS
	 * @param warrantIdXml
	 * @param warrantCreationDate
	 * @param warrantAttachmentId
	 * @param procedureTypeId
	 * @param procedureTypeNumber
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiDAOException 
	 */
	public int insertWarrant(String warrantIdXml, String warrantCreationDate, int warrantAttachmentId, int procedureTypeId, String procedureTypeNumber) throws RdhiManagerException, RdhiDAOException {
		
		try 
		{  	
			//Insertamos el Warrant en BD
			WarrantsDAO warrantsDAO = new WarrantsDAO(0, warrantIdXml, warrantCreationDate, warrantAttachmentId, procedureTypeId, procedureTypeNumber);
			return warrantsDAO.insert(null, 0);
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiDAOException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo que se encarga de insertar un nuevo registro de warrant en la tabla WARRANTS usando un procedimiento almacenado
	 * @param warrantIdXml
	 * @param warrantCreationDate
	 * @param warrantAttachmentId
	 * @param procedureTypeId
	 * @param procedureTypeNumber
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiDAOException 
	 */
	public int insertWarrantUsingProcedure(String warrantIdXml, String warrantCreationDate, int warrantAttachmentId, int procedureTypeId, String procedureTypeNumber) throws RdhiManagerException, RdhiDAOException {
		
		try 
		{  	
			//Insertamos el Warrant en BD
			/*WarrantsDAO warrantsDAO = new WarrantsDAO(0, warrantIdXml, warrantCreationDate, warrantAttachmentId, procedureTypeId, procedureTypeNumber);
			return warrantsDAO.insert(null, 0);*/
			CustomWarrantsDAO customWarrantDao = new CustomWarrantsDAO();
			
			return  customWarrantDao.executeProcedureInsertRspWarrant(warrantIdXml, warrantCreationDate, warrantAttachmentId, procedureTypeId, procedureTypeNumber);
			
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiDAOException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 */
	public String loadWarrants(HttpServletRequest req) throws RdhiManagerException{
		Vector beans = new Vector();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, warrantsDAO.getTabla());
			//Obtener query
			String queryRequest = warrantsDAO.getSelectForWarrants(filtros);
			//Cargar los valores desde la base de datos
			beans = warrantsDAO.getVectorBeans(queryRequest, 0);	
			
			//Cargar el numero de peticiones realizadas de cada mandamiento
			for (int i = 0; i < beans.size(); ++i)
			{
				WarrantsBean b = (WarrantsBean)beans.get(i);
				queryRequest = warrantsDAO.getSelectForNumRequestsDone(b.getWARRANT_PK_ID());
				WarrantsBean cwb = (WarrantsBean) warrantsDAO.getBeanObject(queryRequest, 0);
			}
			
			numReg = beans.size();
						
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return responseMgr;
	}
	
	/**
	 * Metodo que devuelve el mayor WARRANT_ID de la BBDD (Usamos esto para generar el IDNUM del REQUESTNUMBER)
	 * @return
	 * @throws RdhiManagerException
	 */
	public int obtainMaxWarrantsId() throws RdhiManagerException {
		
		int maxWarrantsId = 0;
	
		try 
		{
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.getUltimoRegistro(null, 0, "WARRANT_PK_ID");
			
			maxWarrantsId = warrantsDAO.getWARRANT_PK_ID();
						
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return maxWarrantsId;
	}
	/**
	 * Metodo que recoje el ultimo WARRANTS_SEQ
	 * @param conn
	 * @return
	 * @throws RdhiManagerException
	 */
	public long getNextWarrantsSeq() throws RdhiManagerException {
		long lastOne = 0;
		ResultSet rs = null;
		Connection con = null;
        BDproxyRDHI BDP = new BDproxyRDHI();
        PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement("SELECT last_number FROM user_sequences WHERE sequence_name = 'WARRANTS_SEQ'");
			synchronized( this ) {
				   rs = pst.executeQuery();
				   if(rs.next()){
				     lastOne = rs.getLong(1);
				     //Controlamos el limite de la secuencia para no superarlo
				     //Si se modifica el valor maximo de la secuencia WARRANTS_SEQ hay que modificarlo aqui tambien
				     if (lastOne > 9999999)
				    	 lastOne = 1;
					}else {
						infoErrorLog("Excepcion en clase WarrantsMgr: No se puede recoger el valor de WARRANTS_SEQ");
						throw new RdhiManagerException("Excepcion en clase WarrantsMgr: No se puede recoger el valor de WARRANTS_SEQ");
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
		return lastOne;
	}
	
	/**
	 * Metodo para obtener warrant a partir del WARRANT_ID_XML
	 *  
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public int obtainWarrantPkIdByWarrantIdXML(String warrantIdXml) throws RdhiManagerException
	{
		CustomWarrantsDAO warrantsDao = new CustomWarrantsDAO();
		WarrantsBean cwb = new WarrantsBean();
		try {
			String queryRequest = warrantsDao.getSelectFromIdXml(warrantIdXml);
			warrantsDao.setWARRANT_ID_XML(warrantIdXml);
			cwb = (WarrantsBean) warrantsDao.getBeanObject(queryRequest, 0);
			if(cwb == null) {
				return -1;
			}
		} catch (Exception e) {
			return -1;
		}
	
		return cwb.getWARRANT_PK_ID();
	}
	/**
	 * Metodo que nos permite insertar un Warrant en la BBDD de Recepcion tras realizar el Unmarshall.
	 * @param retainedDataHeader
	 * @return
	 * @throws RdhiDAOException 
	 * @throws RdhiManagerException 
	 */
	public int insertWarrantWithRetainedHeader(RetainedDataHeader retainedDataHeader) throws RdhiManagerException {
		
		RDHWarrant rdhWarrant = retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant() == null ? null : retainedDataHeader.getNationalHeaderParameters().getRDHWarrant();
		
		if(rdhWarrant == null) {
			return -1;
		}else {
			//Obtendremos el Procedure Type Id por medio del ProcedureType.
			String procedureType   = (retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getCourtInformation() == null || retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhProcedureType() == null ? null : retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhProcedureType());
			managers.Reception.WithControl.ProcedureTypesWithControlMgr procedure = new managers.Reception.WithControl.ProcedureTypesWithControlMgr();
			
			String warrantId = (retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhWarrantID() == null ? null : retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhWarrantID());
			int procedureTypeId = 0;
			try {
				procedureTypeId = procedure.getProcedureTypeIdByDescription(procedureType);
			} catch (RdhiDAOException e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
			}
			String creationDate = (retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhCreationDate() == null ? null : retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhCreationDate());
			String procedureNumber = (retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getCourtInformation() == null || retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhProcedureType() == null ? null : retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhProcedureNumber());
			int resultadoInsercion = -1;
			
			try {
				//TODO pendiente de pruebas en entorno PRE/PRO
				//Insercion en la tabla de WARRANTS.
				//resultadoInsercion = insertWarrant(warrantId, creationDate, 0, procedureTypeId, procedureNumber);
				resultadoInsercion = insertWarrantUsingProcedure(warrantId, creationDate, 0, procedureTypeId, procedureNumber);

				
			} catch (RdhiManagerException e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
			} catch (RdhiDAOException e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
			}
			return resultadoInsercion;
		}
	}
}