package managers.hi1;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import managers.ADDBMgr;

import org.apache.commons.lang.StringUtils;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import customBeans.CustomWarrantsBean;
import customBeans.CustomWarrantsDataBean;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomWarrantsDAO;
import customDaos.CustomWarrantsDataDAO;
import dao.BDproxyRDHI;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;


/**
 * 
 * Manager encargado de operaciones sobre la tabla WARRANTS
 *
 */
public class Hi1WarrantsMgr extends AbstractMgr {
	
	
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
	public int insertWarrant(int warrantId, String warrantIdXml, String warrantCreationDate, String warrantDocumentDate, int procedureTypeId, String procedureTypeNumber, int numContainedRequests, String numRefInterna, int diligenciaPreviaId, int courtId, String originalWarrantDate, int warrantRootId) throws RdhiManagerException, RdhiDAOException {
		
		int warrantIdAux = 0;
		String editingUser = "";
		try 
		{  	
			//Insertamos el Warrant en BD
			WarrantsDAO warrantsDAO = new WarrantsDAO(0, warrantId, warrantIdXml, warrantCreationDate, procedureTypeId, procedureTypeNumber, numContainedRequests, numRefInterna, diligenciaPreviaId, courtId, editingUser, 0, 0, originalWarrantDate, 0, 0, warrantDocumentDate, 0, 0, warrantRootId);
			warrantIdAux = warrantsDAO.insert(null, 0);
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

		return warrantIdAux;
	}

	//No se utiliza este método ¿?
//	/**
//	 * Metodo que se encargar de realizar la busqueda para cargar 
//	 * el combo correspondiente
//	 * 
//	 * @param req
//	 * @return
//	 */
//	public String loadWarrants(HttpServletRequest req) throws RdhiManagerException{
//		Vector beans = new Vector();
//		int numReg = 0;
//		String responseMgr = null;
//		String queryRequest = null;
//		int warrantIdToFilter=0;
//		ADUsersBean userB = new ADUsersBean();
//		try 
//		{
//			userB = UserSessionMgr.getUserBean(req);
//			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();
//			if(null!= req.getParameter("warrantFilterId") &&  !req.getParameter("warrantFilterId").isEmpty()){
//				warrantIdToFilter = Integer.parseInt(req.getParameter("warrantFilterId"));
//			}				
//			//Recuperamos todos los mandamientos de los grupos que puede ver el usuario
//			CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
//			String groupList = cacheUserGroupsMgr.getUserGroupList(userB.getUSER_NAME());
//			queryRequest = warrantsDAO.getWarrantByAdminSuperGroup(groupList, warrantIdToFilter);
//			//FIXME para superAdmin?
//			//queryRequest = warrantsDAO.getSelectAllWarrant();
//			
//			//Cargar los valores desde la base de datos
//			beans = warrantsDAO.getVectorBeans(queryRequest, 0);			
//			
//			numReg = beans.size();
//						
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
//				
//		} 
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiDAOException e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		
//		return responseMgr;
//	}
	
	/**
	 * Metodo que se encargar de recuperar todos los datos del mandamiento en función del PK_ID
	 * 
	 * @param req
	 * @return
	 */
	public String loadWarrantByPkId(HttpServletRequest req) throws RdhiManagerException{

		String responseMgr = null;
		String queryRequest = null;
		try 
		{
			int warrantPkId = Utiles.getParameterInt(req,"warrant_pk_id", 0);
			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();
			if(warrantPkId!=0){
				warrantsDAO.setWARRANT_PK_ID(warrantPkId);
				warrantsDAO.select(null, 0);
			}else{
				throw new RdhiManagerException("Se ha producido un error con el parámetro warrant_pk_id en la llamada al servlet" );
			}
			
			CustomWarrantsBean cusBean = warrantsDAO.toBean();
			queryRequest = warrantsDAO.getSelectForNumRequestsDone(cusBean.getWARRANT_PK_ID());
			CustomWarrantsBean cwb = (CustomWarrantsBean) warrantsDAO.getBeanObject(queryRequest, 0);
			if (cwb != null){
				cusBean.setNUM_REQUESTS_DONE(cwb.getNUM_REQUESTS_DONE());
			}		
			responseMgr =ObjectSerializer.BeanToJSON(cusBean);
				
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
	 * Metodo para actualizar los datos de un mandamiento
	 * @throws RdhiManagerException
	 */
	public int updateWarrant(HttpServletRequest req) throws RdhiManagerException
	{	

		CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
		Hi1DiligenciasPreviasMgr diligPrevMgr = new Hi1DiligenciasPreviasMgr();
		String userGroup="";
		try 
		{	
			
			String procedureNumber = Utiles.getParameter(req,"PROCEDURE_NUMBER");	
			String numRefInterna = Utiles.getParameter(req,"NUM_REF_INTERNA");
			//Recuperamos la nueva fecha del mandamiento y le damos formato antes de insertar en BBDDD.
			String warrantCreationDate = Utiles.getParameter(req,"WARRANT_CREATION_DATE");
			String warrantCreationDateFormat = Utiles.formatStringtoGeneralizedTimeRDHI( warrantCreationDate);
			
			customWarrantsDAO.setWARRANT_PK_ID(Utiles.getParameterInt(req, "WARRANT_ID"));
			customWarrantsDAO.select(null,0);
			
			//Recuperamos el Id de la diligencia previa para recuperar el grupo del mandamiento.
			int diligPreviaId = customWarrantsDAO.getDILIG_PREV_ID();
			
			String dilPrevYear = warrantCreationDate.split("/")[2].substring(0, 4);
			//En lugar de usar el cod grupo del usuario en sesion a la hora de modificar un mandamiento usaremos el mismo codigo de grupo de la diligencia con la que fue creado.
			userGroup = diligPrevMgr.getDiligenciaCodGrupo(diligPreviaId);
			
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(userGroup);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			
			//Modificamos la diligencia previa existente o añadimos una nueva.
			diligPreviaId = diligPrevMgr.generarDiligenciaPrevia(userGroup, Integer.parseInt(dilPrevYear), Utiles.getParameterInt(req, "PROCEDURE_TYPE_ID"), procedureNumber, Utiles.getParameterInt(req, "COURT_ID"), ADHNodeId);
			
			//Al editar una peticion inicializamos el editing_user_id
			customWarrantsDAO.setEDITING_USER_NAME("");
			customWarrantsDAO.setDILIG_PREV_ID(diligPreviaId);
			customWarrantsDAO.setWARRANT_CREATION_DATE(warrantCreationDateFormat);
			customWarrantsDAO.setPROCEDURE_TYPE_ID(Utiles.getParameterInt(req, "PROCEDURE_TYPE_ID"));
			customWarrantsDAO.setPROCEDURE_NUMBER(procedureNumber);
			customWarrantsDAO.setNUM_REF_INTERNA(numRefInterna);
			customWarrantsDAO.setCOURT_ID(Utiles.getParameterInt(req, "COURT_ID"));
			
			customWarrantsDAO.update(null, 0);
			
			infoLog(customWarrantsDAO.getUpdate());
			//Devolucion del WARRANT_PK_ID para que se visualice en el formulario como seleccionado.
			return customWarrantsDAO.getWARRANT_PK_ID();
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo para obtener el numero de peticiones generadas para el mandamiento y el numero de peticiones totales
	 * 
	 * @param warrantId Id del mandamiento
	 * @return
	 */
	public CustomWarrantsBean getNumRequests(String warrantIdXml) throws RdhiManagerException
	{
		CustomWarrantsBean cwb = new CustomWarrantsBean();
		try 
		{
			//Cargamos los datos de la tabla warrants
			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();			
			String queryRequest = warrantsDAO.getSelectFromIdXml(warrantIdXml);
			cwb = (CustomWarrantsBean) warrantsDAO.getBeanObject(queryRequest, 0);
			
			//Cargamos el numero de peticiones realizadas para el mandamiento
			queryRequest = warrantsDAO.getSelectForNumRequestsDone(cwb.getWARRANT_PK_ID());
			CustomWarrantsBean cwbForRequestDone = (CustomWarrantsBean) warrantsDAO.getBeanObject(queryRequest, 0);
			cwb.setNUM_REQUESTS_DONE(cwbForRequestDone.getNUM_REQUESTS_DONE());
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al extraer el numero de peticiones. Por favor, pongase en contacto con el equipo de soporte.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return cwb;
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
			warrantsDAO.getUltimoRegistro(null, 0, "WARRANT_ID");
			
			maxWarrantsId = warrantsDAO.getWARRANT_ID();
						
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
//			PreparedStatement pst = con.prepareStatement("SELECT last_number FROM user_sequences WHERE sequence_name = 'WARRANTS_SEQ'");
			pst = con.prepareStatement("SELECT WARRANTS_SEQ.nextval from dual");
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
	 * Método utilizado para generar un nuevo WARRANT_ID para las peticiones de PRORROGA y CESE
	 * 0003196: Fechas de mandamiento erróneas en prórrogas y ceses
	 */
	
	// *** Este método ya no se utiliza puesto que solo se le llama desde GetNewWarrantIdServlet que esta en desuso por el cambio realizado en el ticket 0004061
	
//	public int getNewWarrantId (int oldWarrantId, String warrantDocumentDate, int warrantAttachmentId, int cspId, int provinceId, int townId, int courtId,
//			String procedureNumber, int procedureTypeId, int diligPrevId, String sistema, String year) throws RdhiManagerException {
//		
//		int newWarrantId = 0;
//		
//		try{
//			
//			WarrantsDAO oldWarrantDao = new WarrantsDAO();
//			oldWarrantDao.setWARRANT_PK_ID(oldWarrantId);
//			oldWarrantDao.select(null, 0);
//			
//			WarrantsDAO newWarrantDao = new WarrantsDAO();
//			newWarrantDao.setCOURT_ID(courtId);
//			
//			newWarrantDao.setDILIG_PREV_ID(diligPrevId);
//			
//			newWarrantDao.setNUM_CONTAINED_REQUESTS(1);
//			newWarrantDao.setWARRANT_ATTACHMENT_ID(warrantAttachmentId);
//			newWarrantDao.setPROCEDURE_NUMBER(procedureNumber);
//			newWarrantDao.setPROCEDURE_TYPE_ID(procedureTypeId);
//			
//			newWarrantDao.setCSP_ID(cspId);
//			
//			String number = StringUtils.leftPad(String.valueOf(this.getNextWarrantsSeq()), 7,"0");
//			newWarrantDao.setWARRANT_ID(Integer.parseInt(number));
//			
//			String oldwarrantIdXml = oldWarrantDao.getWARRANT_ID_XML();
//			//newWarrantDao.setWARRANT_ID_XML(oldwarrantIdXml.substring(0,9)+number);
//			newWarrantDao.setWARRANT_ID_XML(sistema+"_"+year+"_"+number);
//			newWarrantDao.setNUM_REF_INTERNA(oldwarrantIdXml.substring(0,9)+number);
//			
//			//0003196: Fechas de mandamiento erróneas en prórrogas y ceses
//			newWarrantDao.setWARRANT_CREATION_DATE(Utiles.formatStringtoGeneralizedTimeDWMS(Utiles.getFechaConHora()));
//			newWarrantDao.setWARRANT_DOCUMENT_DATE(warrantDocumentDate);
//			
//			/*Añadimos variables para WARRANT_STATE_ID y WARRANT_REQUEST_TYPE_ID*/
//			newWarrantDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_ILC);	
//			newWarrantDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_PENDIENTE);
//			
//			newWarrantDao.setLEA_ID(oldWarrantDao.getLEA_ID());
//			//Solo se insertara
//			newWarrantDao.setWARRANT_ROOT_ID(oldWarrantDao.getWARRANT_ROOT_ID());
//
//			newWarrantId = newWarrantDao.insert(null, 0);	
//			
//		} catch (Exception e){
//			
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//			
//		}
//		
//		return newWarrantId;
//	}
	
	/**
	 * Método que informa al usuario si cuelgan peticiones de ese Mandamiento en estado RECHAZADO tanto HIA como HI1
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean getRejectedRequests (int warrantPkId) throws RdhiManagerException {
	
		boolean rejected = false;
		
		try {
			
			CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			String query = customSentReqDao.getRejectRequests(warrantPkId);
			Vector beansHia = sentReqDao.getVectorBeans(query, 0);
			
			CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			String queryhi1 = customHi1ReqDao.getHi1RequestRejected(warrantPkId);
			Vector beansHi1 = hi1ReqDao.getVectorBeans(queryhi1, 0);
			
			if (beansHi1.size() != 0 || beansHia.size() != 0){
				rejected = true;
			}
			
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return rejected;
	}
	
	/**
	 * Funcion que actualiza el estado de un mandamiento.
	 * Se utilizará para pasar de Tramitado a Pendiente principalmente.
	 * @param warrantPkId
	 * @param warrantStates
	 * @throws RdhiManagerException
	 */
	public void updateWarrantState(int warrantPkId, int warrantStates) throws RdhiManagerException {
		
		try {
			
			WarrantsDAO warrantsDao = new WarrantsDAO();
			warrantsDao.setWARRANT_PK_ID(warrantPkId);
			warrantsDao.select(null,0);
			
			warrantsDao.setWARRANT_STATE_ID(warrantStates);
			warrantsDao.update(null, 0);
			
		}
		catch(Exception e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo utilizado para borrar peticiones Hi1 que provienen de una lista
	 * @param listaIds
	 * @throws RdhiManagerException
	 */
	public String loadWarrantData (HttpServletRequest req) throws RdhiManagerException{

		String responseMgr = null;
		CustomWarrantsDataBean bean = new CustomWarrantsDataBean();	
			
		try {	
			
			//Recogemos los parametros del grid
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			
			//Obtener las peticiones
			CustomWarrantsDataDAO warrantsDataDAO = new CustomWarrantsDataDAO();		// Creamos objeto customDao de los datos a mostrar			
			
			String query = warrantsDataDAO.getSelectWarrantData(warrantPkId);
			
			//Cargar los valores desde la base de datos
			bean = (CustomWarrantsDataBean) warrantsDataDAO.getBeanObject(query, 0);
					
			responseMgr = ObjectSerializer.BeanToJSON(bean);
			
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), "Error en ParamRequest --> " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), "Error en RDHIException --> "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), "Error en Exception --> " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
			
		
		return responseMgr;
	}

	
}