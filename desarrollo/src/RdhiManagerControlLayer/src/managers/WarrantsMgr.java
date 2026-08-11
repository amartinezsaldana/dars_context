package managers;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.DBConstants;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.manager.AbstractMgr;
import customBeans.CustomLoaderHi1GridBean;
import customBeans.CustomLoaderWarrantBean;
import customBeans.CustomWarrantsBean;
import customBeans.CustomWarrantsCountBean;
import customDaos.CustomDataHeadersDAO;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomLoaderHi1GridDAO;
import customDaos.CustomLoaderWarrantDAO;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomWarrantsCountDAO;
import customDaos.CustomWarrantsDAO;
import dao.BDproxyRDHI;
import exceptions.ParamRequestException;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;

/**
 * 
 * Manager encargado de operaciones sobre la tabla WARRANTS
 *
 */
public class WarrantsMgr extends AbstractMgr {

	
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
	public int insertWarrant(int warrantId, String warrantIdXml, String warrantCreationDate, int procedureTypeId, String procedureTypeNumber, 
			int numContainedRequests, String numRefInterna, int diligenciaPreviaId, int courtId, int cspId ,int warrantAttachmentId, 
			String originalWarrantDate, int warrantStateId, int warrantRequestTypeId, int leaId, String warrantDocumentDate, int warrantRootId) throws RdhiManagerException, RdhiDAOException {
		
		int warrantIdAux = 0;
		String editingUser = "";
		try 
		{  	
			//Insertamos el Warrant en BD
			WarrantsDAO warrantsDAO = new WarrantsDAO(0, warrantId, warrantIdXml, warrantCreationDate, procedureTypeId, procedureTypeNumber, numContainedRequests, numRefInterna, diligenciaPreviaId, courtId, editingUser, cspId, warrantAttachmentId, originalWarrantDate, warrantStateId, warrantRequestTypeId, warrantDocumentDate, 0, leaId, warrantRootId);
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

		WarrantsDAO warrantsDAO = new WarrantsDAO();
		//CustomWarrantsDAO customWarrantsDaoAux = new CustomWarrantsDAO();
		DiligenciasPreviasMgr diligPrevMgr = new DiligenciasPreviasMgr();
		String userGroup="";
		try 
		{	
			
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			int diligPreviaId = 0;
			String procedureNumber = Utiles.getParameter(req, "procedureNumber");	
			//Recuperamos la nueva fecha del mandamiento y le damos formato antes de insertar en BBDDD.
			String warrantCreationDate = Utiles.getParameter(req,"warrantCreationDate");
			//String warrantCreationDateFormat = convertidorFecha( warrantCreationDate);
			
			String numRefInterna = Utiles.getParameter(req, "numRefInterna");
			
			warrantsDAO.setWARRANT_PK_ID(warrantPkId);
			warrantsDAO.select(null,0);
			
			//Recuperamos el Id de la diligencia previa para recuperar el grupo del mandamiento.
			int oldDiligPreviaId = warrantsDAO.getDILIG_PREV_ID();
			
			String dilPrevYear = warrantCreationDate.split("/")[2];
			//En lugar de usar el cod grupo del usuario en sesion a la hora de modificar un mandamiento usaremos el mismo codigo de grupo de la diligencia con la que fue creado.
			userGroup = Utiles.getParameter(req, "cod_grupo");
			
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(userGroup);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			
			//Modificamos la diligencia previa existente o añadimos una nueva.
			diligPreviaId = diligPrevMgr.generarDiligenciaPrevia(userGroup, Integer.parseInt(dilPrevYear), Utiles.getParameterInt(req, "procedureTypeId"), procedureNumber, Utiles.getParameterInt(req, "courtId"), ADHNodeId);
			
			//Al editar una peticion inicializamos el editing_user_id
			warrantsDAO.setEDITING_USER_NAME("");
			warrantsDAO.setDILIG_PREV_ID(diligPreviaId);
			warrantsDAO.setWARRANT_CREATION_DATE(Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getFechaConHora()));
			warrantsDAO.setWARRANT_DOCUMENT_DATE(Utiles.formatStringtoGeneralizedTimeRDHI(warrantCreationDate));

			warrantsDAO.setPROCEDURE_TYPE_ID(Utiles.getParameterInt(req, "procedureTypeId"));
			warrantsDAO.setPROCEDURE_NUMBER(procedureNumber);
			if (numRefInterna.isEmpty()){
				numRefInterna = warrantsDAO.getWARRANT_ID_XML();
			}
			warrantsDAO.setNUM_REF_INTERNA(numRefInterna);
			warrantsDAO.setWARRANT_ATTACHMENT_ID(Utiles.getParameterInt(req, "warrantAttachmentId"));
			warrantsDAO.setCOURT_ID(Utiles.getParameterInt(req, "courtId"));
			warrantsDAO.setCSP_ID(Utiles.getParameterInt(req, "cspId"));
			
			warrantsDAO.update(null, 0);
			
			infoLog(warrantsDAO.getUpdate());
			//Devolucion del WARRANT_PK_ID para que se visualice en el formulario como seleccionado.
			//Actualizamos la diligencia previa de todas las peticiones asociadas al mandamiento.
			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			sentReqMgr.updateRequestsDiligPrev(oldDiligPreviaId, warrantPkId);
			warrantsMgr.updateHi1DiligPrev(oldDiligPreviaId, warrantPkId);
			
			sentReqMgr.updateRequestsCodGrupo(userGroup, warrantPkId, ADHNodeId);
			
			//Actualizamos el fichero de mandamiento de las peticiones relacionadas de HIA
			warrantsMgr.updateRequestsWarrantAttachment(warrantPkId, warrantsDAO.getWARRANT_ATTACHMENT_ID());
			
			return warrantsDAO.getWARRANT_PK_ID();
			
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
			
			//Cargamos el numero de peticiones realizadas para el mandamiento en estado confirmadas y/o enviadas a CSP
			queryRequest = warrantsDAO.getSelectForNumRequestsConfirmed(cwb.getWARRANT_PK_ID());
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
	 * Metodo para obtener el numero de peticiones generadas para el mandamiento y el numero de peticiones totales
	 * 
	 * @param warrantId Id del mandamiento
	 * @return
	 */
	public CustomWarrantsBean getNumRequestsByWarrantId(int warrantId) throws RdhiManagerException
	{
		CustomWarrantsBean cwb = new CustomWarrantsBean();
		try 
		{	
			//Cargamos el numero de peticiones realizadas para el mandamiento en estado confirmadas y/o enviadas a CSP
			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();
			String queryRequest = warrantsDAO.getSelectForNumRequestsConfirmed(warrantId);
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
	 * Metodo para copair las peticiones de un mandamiento a la ruta final (FTP)
	 * Este metodo se usara en el caso en el que se modifique el numero de peticiones de un mandamiento y se deje igual al número de peticiones ya creadas  
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean copyWarrantsXmlRequests(HttpServletRequest req) throws RdhiManagerException
	{
		boolean requestsCopied = true;
		
		try 
		{
			//obtener path para los ficheros
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(Utiles.getParameterInt(req, "WARRANT_ID"));
			warrantsDAO.select(null,0);
			
			XmlGenerationMgr xmlGM = new XmlGenerationMgr();
			xmlGM.moveRelatedXmlsRequestMsg(warrantsDAO.getWARRANT_ID_XML());
		} 
		catch (RdhiNoPropertyFoundException e) 
		{
			requestsCopied = false;
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			requestsCopied = false;
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}			
		
		return requestsCopied;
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
	 * Metodo para obtener warrant a partir del request number de una peticion del catalogo
	 *  
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public WarrantsDAO getWarrantFromRequestNumber(String requestNumber) throws RdhiManagerException
	{
		WarrantsDAO warrantsDao = new WarrantsDAO();
		
		try {
			DataHeadersMgr dhMgr = new DataHeadersMgr();
			CustomDataHeadersDAO customDataHeadersDAO = dhMgr.getDataHeaderByReqNum(requestNumber); 
			
			warrantsDao.setWARRANT_PK_ID(customDataHeadersDAO.getWARRANT_ID());
			warrantsDao.select(null, 0);
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return warrantsDao;
	}
	
	/**
	 * Método para calcular el numero de peticiones en las que debemos incrementar un determinado mandamiento
	 * si fuese necesario.
	 *  
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public Map<String, Object> getNumRequestsToIncrement(HttpServletRequest req) throws RdhiManagerException{
		
		int actualRequestsNum = 0;
		int newRequestsNum =0;
		int maxContainedRequests=0;
		int requestIncrement=0;
		
		int warrantId = 0;
		Map<String, Object> resultadoValidacion = new HashMap<String, Object>();
		
		try
		{			
			//Recuperamos los parámetros que hemos pasado desde ajax.
			String requestNumber = Utiles.getParameter(req, "requestNumberFromGrid");
			newRequestsNum = Utiles.getParameterInt(req, "numRecordsFromGrid");
			
			WarrantsDAO warrantDao = new WarrantsDAO();
			CustomWarrantsDAO custWarrantDao = new CustomWarrantsDAO();
			
			warrantDao = this.getWarrantFromRequestNumber(requestNumber);

			//Obtenemos el número de peticiones realizadas para el mandamiento.
			String queryRequest = custWarrantDao.getSelectForNumRequestsDone(warrantDao.getWARRANT_PK_ID());
			CustomWarrantsBean custWarrantBean = (CustomWarrantsBean) custWarrantDao.getBeanObject(queryRequest, 0);
			actualRequestsNum = custWarrantBean.getNUM_REQUESTS_DONE();
			//Obtenemos el número máximo de peticiones que pueden crearse para el mandamiento.
			maxContainedRequests = warrantDao.getNUM_CONTAINED_REQUESTS();
			
			warrantId = warrantDao.getWARRANT_ID();
			resultadoValidacion.put("warrantId", warrantId);
			
			//Validamos si será necesario incrementar el numero de peticiones del mandamiento o no.
			if( actualRequestsNum + newRequestsNum >= maxContainedRequests){
				requestIncrement = (actualRequestsNum + newRequestsNum) - maxContainedRequests;
			}	

			resultadoValidacion.put("requestIncrement", requestIncrement);
			resultadoValidacion.put("newNumContainedReq",maxContainedRequests+ requestIncrement);
			
		}catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}		
			
		return resultadoValidacion;
	}
	
	/**
	 * Método para actualizar el numero de peticiones máximas del mandamiento.
	 * 
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void updateWarrantContainedRequestNum(HttpServletRequest req) throws RdhiManagerException{
				
		CustomWarrantsBean warrBean= new CustomWarrantsBean();
		
		try{			
		
		CustomWarrantsDAO customWarrantDao = new CustomWarrantsDAO();		
		customWarrantDao.setWARRANT_ID(Integer.parseInt(Utiles.getParameter(req, "warranIdToUpdate")));
		customWarrantDao.setNUM_CONTAINED_REQUESTS(Integer.parseInt(Utiles.getParameter(req, "newNumContainedRequest")));
		
		String updateQuery = customWarrantDao.getContainedRequestsUpdateQuery();
		warrBean = (CustomWarrantsBean) customWarrantDao.getBeanObject(updateQuery, 0);
				
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Funcion que nos dira si el mandamiento ha llegado a su limite maximo de peticiones con el cambio de valor
	 * 
	 * @param rdm
	 * @return
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	public boolean isLastWarrantPetition(String warrantId,int total_num) throws RdhiManagerException{
		infoLog("-- Comprobando si es la ultima peticion del mandamiento: "+ warrantId + ", para un total_num de "+ total_num);
		boolean ret= false;
		try{
			if(warrantId != null){
				//obtenemos el numero de peticiones generadas y totales
				//Obtenemos warrant a partir de warrant_id_xml
				WarrantsMgr warrantsMgr = new WarrantsMgr();
				//Obtenemos los datos del mandamiento

				CustomWarrantsBean cwb;
				cwb = warrantsMgr.getNumRequestsByWarrantId(Integer.parseInt(warrantId));


				if (total_num == cwb.getNUM_REQUESTS_DONE())
				{
					infoLog("-- Es la ultima peticion del mandamiento, copiamos XML desde pendientes a DMZ y a enviados");
					ret = true;
				}else{
					infoLog("-- No es la ultima peticion del mandamiento");	
				}
			}else{
				errorLog("-- NeedSendPetitionsServlet : Error intentando obtener el id del mandamiento",new RdhiException("Error intentando obtener el id del mandamiento"));
			}
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally{
			return ret;
		}
	}
	
	
	
	/**
	 * Funcion que nos dira si el mandamiento ha llegado a su limite maximo de peticiones
	 * 
	 * @param rdm
	 * @return
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	public boolean isLastWarrantPetition(String warrantId) throws RdhiCopyFileException, RdhiManagerException{
		infoLog("-- Comprobando si es la ultima peticion del mandamiento: "+ warrantId);
		
		
		if(warrantId != null){
			//obtenemos el numero de peticiones generadas y totales
			//Obtenemos warrant a partir de warrant_id_xml
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			//Obtenemos los datos del mandamiento
			
			CustomWarrantsBean cwb = warrantsMgr.getNumRequests(warrantId);
			
			if (cwb.getNUM_CONTAINED_REQUESTS() == cwb.getNUM_REQUESTS_DONE())
			{
				infoLog("-- Es la ultima peticion del mandamiento, copiamos XML desde pendientes a DMZ y a enviados");
				return true;
			}else{
				infoLog("-- No es la ultima peticion del mandamiento");	
			}
		}else{
			errorLog("-- Error intentando obtener el id del mandamiento, la cadena no contiene el caracter _",new RdhiCopyFileException("Error intentando obtener el id del mandamiento, la cadena no contiene el caracter _"));
			throw new RdhiCopyFileException("Error intentando obtener el id del mandamiento, la cadena no contiene el caracter _");
		}
		
		return false;
	}
	
	/**
	 * Metodo para obtener el numero de peticiones generadas para el mandamiento y el numero de peticiones totales
	 * 
	 * @param warrantId Id del mandamiento
	 * @return
	 */
	public boolean checkWarrantNumRequest(int warrantPkId) throws RdhiManagerException
	{
		boolean warrantAvailable = true;
		int totalWarrantRequests;
		int actualWarrantRequets;
		try 
		{	
			//Cargamos el numero de peticiones realizadas para el mandamiento en estado confirmadas y/o enviadas a CSP
			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();
			CustomWarrantsDAO warrantsDAOAux = new CustomWarrantsDAO();
			warrantsDAOAux.setWARRANT_PK_ID(warrantPkId);
			
			String queryRequest = warrantsDAO.getSelectForNumRequestsDone(warrantPkId);
			CustomWarrantsBean cwbForRequestDone = (CustomWarrantsBean) warrantsDAO.getBeanObject(queryRequest, 0);
			warrantsDAOAux.select(null, 0);
			totalWarrantRequests = warrantsDAOAux.getNUM_CONTAINED_REQUESTS();
			actualWarrantRequets = cwbForRequestDone.getNUM_REQUESTS_DONE();
			
			if(totalWarrantRequests == actualWarrantRequets){
				warrantAvailable = false;
			}
			
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al comprobar el numero de peticiones. Por favor, pongase en contacto con el equipo de soporte.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return warrantAvailable;
	}
	
	
	/**
	 * Método que comprueba si ha cambiado la diligencia previa y actualiza el id de la diligencia previa de 
	 * las peticiones correspondientes.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void updateHi1DiligPrev(int diligPrevId, int warrantId) throws RdhiManagerException{
		
		CustomHi1RequestsDAO custHi1Dao = new CustomHi1RequestsDAO();
		WarrantsDAO warrantDao = new WarrantsDAO();
		String query;
		
		try {
			
			warrantDao.setWARRANT_PK_ID(warrantId);
			warrantDao.select(null, 0);
			
			//Se comprueba si ha cambiado la diligencia previa.
			if(diligPrevId!= warrantDao.getDILIG_PREV_ID()){
				query = custHi1Dao.getQueryUpdateHi1RequestsDiligPrev(warrantDao.getDILIG_PREV_ID(), warrantId); 
				
				Hi1RequestsDAO hi1Req = new Hi1RequestsDAO();
				//Ejecutamos la query para actualizar todos los registros.
				hi1Req.getBeanObject(query, 0);				
			}
			
			
		}catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método que pasa la fecha de formato XXXX-XX-XX a XX/XX/XXXX
	 * @param date
	 * @return
	 * @throws RdhiManagerException
	 */
	public String convertidorFecha(String date) throws RdhiManagerException {
			
			String date1 = null;
			
			try
			{
				
				String p1 = date.substring(0,10);
				String p2 = p1.replace("-", "/");
				String[] p3 = p2.split("/");
		
				date1 = p3[2]+"/"+p3[1]+"/"+p3[0];
		
				
			} catch (Exception e) {		
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());		
			}
			return date1;
	
	}
	
	/**
	 * Método para incrementar la columna NUM_CONTAINED_REQUESTS de WARRANTS
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void updateNumContainedRequestFromWarrantModule (HttpServletRequest req) throws RdhiManagerException {
		
		try {
			
			int warrantId = Utiles.getParameterInt(req, "warrantId");
			int numRecords = Utiles.getParameterInt(req, "numRecords");

			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantId);
			warrantsDAO.select(null, 0);
			
			int newNumContainedRequests = warrantsDAO.getNUM_CONTAINED_REQUESTS() + numRecords;
			
			warrantsDAO.setNUM_CONTAINED_REQUESTS(newNumContainedRequests);
			warrantsDAO.update(null, 0);
				
			
		} catch(Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		
		}
		
	}
	
	/**
	 * Método que decrementa la columna del NUM_CONTAINED_REQUESTS de la tabla WARRANTS
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void decreaseNumContainedRequests (HttpServletRequest req) throws RdhiManagerException {
		
		try {
			
			int warrantId = Utiles.getParameterInt(req, "warrantId");
			int numRecords = Utiles.getParameterInt(req, "jsonLength");

			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantId);
			warrantsDAO.select(null, 0);
			
			int newNumContainedRequests = warrantsDAO.getNUM_CONTAINED_REQUESTS() - numRecords;
			
			warrantsDAO.setNUM_CONTAINED_REQUESTS(newNumContainedRequests);
			warrantsDAO.update(null, 0);
				
			
		} catch(Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		
		}
		
	}
	
	/**
	 * Método para reducir el número de peticiones de un mandamiento.
	 * @param warrantId
	 * @param decrement
	 * @throws RdhiManagerException
	 */
	public void decreaseNumContainedRequests (int warrantPkId, int decrement) throws RdhiManagerException {
		
		try {			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantPkId);
			warrantsDAO.select(null,0);
			
			int newNumContainedRequests = warrantsDAO.getNUM_CONTAINED_REQUESTS() - decrement;			
			warrantsDAO.setNUM_CONTAINED_REQUESTS(newNumContainedRequests);
			warrantsDAO.update(null, 0);				
			
		} catch(Exception e) {			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());		
		}
		
	}
	
	/**
	 * Método utilizado para comprobar el estado de las peticiones
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int checkPetitionsState(int warrantPkId,boolean canConfirmPetitionCD,boolean canConfirmPetitionILC) throws RdhiManagerException {
		
		int num = 0;
		
		try {
			
			CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
			String query;
			//Utilizaremos queries diferentes en base al rol del usuario
			//CD
			if(canConfirmPetitionCD) {
				query = customWarrantsDAO.checkPetitionsStateHIAForAdmin(warrantPkId);		
			}else {
				query = customWarrantsDAO.checkPetitionsStateHIANotAdmin(warrantPkId);		
			}
			
			Vector beans = customWarrantsDAO.getVectorBeans(query, 0);		
			int numHia = beans.size();
			
			//ILC
			String query2;
			if(canConfirmPetitionILC) {
				query2 = customWarrantsDAO.checkPetitionsStateHi1ForAdmin(warrantPkId);
			}else {
				query2 = customWarrantsDAO.checkPetitionsStateHi1NotAdmin(warrantPkId);
			}
			Vector beansHi1 = customWarrantsDAO.getVectorBeans(query2, 0);
			int numHi1 = beansHi1.size();
			
			num = numHia + numHi1;
			
		} catch(Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		
		}
		
		return num;
		
	}
	
	/**
	 * Método encargado de marcar todas las peticiones (tanto HiA como Hi1) que tienen el mismo mandamiento y la misma operadora que la petición
	 * que hemos seleccionado en el grid.
	 * Devolveremos un hashmap con el valor del mandamiento y de la opertadora para los que se han actualizado las peticiones en BBDD. 
	 * @param requestNumber
	 * @return 
	 */
	public String markRequestOriginalWarrant(int warrantPkId) throws RdhiManagerException{
		
		String response = null;
		
		try {
			
			WarrantsDAO warrantsDao = new WarrantsDAO();
				
			Date fechaRecepcionOriginal = new Date();
			//formateamos la fecha
			String fechaRecepcionOriginalString = Utiles.formatDatetoGeneralizedTimeRDHI(fechaRecepcionOriginal);
			/*Desde HIA pasaremos la cadena requestNumber HI1 como cadena vacia.*/
			warrantsDao.setWARRANT_PK_ID(warrantPkId);
			warrantsDao.select(null,0);
			
			warrantsDao.setORIGINAL_WARRANT_DATE(fechaRecepcionOriginalString);
			warrantsDao.update(null, 0);
			
			response = fechaRecepcionOriginalString;
		
		}
		catch(Exception e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return response;		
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
	 * Método que actualizará en BBDD el EDITING_USER_NAME las peticiones que haya editado el usuario conectado
	 * para restaurarlas a vacio.
	 * @param userName
	 * @throws RdhiManagerException
	 */
	public void cleanEditingUserData(String userName)throws RdhiManagerException{
		
		try{
			CustomWarrantsDAO custWarDao = new CustomWarrantsDAO();
			String query = custWarDao.updateEditUserOnExitQuery(userName);
			custWarDao.executeParamQuery(0, query);
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Método que actualiza la columna WARRANT_STATE_ID de la tabla de WARRANTS
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public int updateWarrantStateId (HttpServletRequest req) throws RdhiManagerException {
		
		int warrantPkId = 0;
		
		try {
			
			warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			int stateId = Utiles.getParameterInt(req, "stateId");
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantPkId);
			warrantsDAO.select(null, 0);
			
			warrantsDAO.setWARRANT_STATE_ID(stateId);
			warrantsDAO.update(null, 0);
			
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return warrantPkId;
		
	}
	/**
	 * Metodo que devuelve los datos de un mandamiento a partir del pkId
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getWarrantFromPK_ID(HttpServletRequest req) throws RdhiManagerException{
		
		CustomLoaderWarrantBean bean = new CustomLoaderWarrantBean();
		String responseMgr = null;
		
		try {
			//Recogemos los parametros del grid
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			CustomLoaderWarrantDAO loaderWarrantDAO = new CustomLoaderWarrantDAO(DBConstants.DB_CONNECTION_RDHI);
			String query = loaderWarrantDAO.getSelectWarrant(warrantPkId);
			
			bean = (CustomLoaderWarrantBean) loaderWarrantDAO.selectObjectFromDAO(query, bean);
			
			responseMgr = ObjectSerializer.BeanToJSON(bean);
						
			
		} catch (ParamRequestException e)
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
	
	/**
	 * Método para cargar todas las altas existentes para un warrand dado de BBDD.
	 * A partir de la lista de ids recibidas como parámetro.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String LoadHi1GridCopyRequest(HttpServletRequest req) throws RdhiManagerException{

		String response="";
		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		try{
			CustomLoaderHi1GridDAO customLoaderDAO = new CustomLoaderHi1GridDAO(DBConstants.DB_CONNECTION_RDHI);	
			CustomLoaderHi1GridBean custhi1DuplBean = new CustomLoaderHi1GridBean();
			//Precargamos los filtros
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);

			//añadimos filtros para las peticiones cerradas y cerradas temporal
			listaFiltros.add(new FilterObject("HI_STATE_ID", ""+Constants.DRAFT, "NUMERIC", "!=",":HI_STATE_ID1", customLoaderDAO.getTabla(), customLoaderDAO.getAlias(),"",null));
			listaFiltros.add(new FilterObject("HI_STATE_ID", ""+Constants.EDITING, "NUMERIC", "!=",":HI_STATE_ID2", customLoaderDAO.getTabla(), customLoaderDAO.getAlias(),"",null));
			listaFiltros.add(new FilterObject("HI_STATE_ID", ""+Constants.REJECTED, "NUMERIC", "!=",":HI_STATE_ID3", customLoaderDAO.getTabla(), customLoaderDAO.getAlias(),"",null));
			listaFiltros.add(new FilterObject("HI_STATE_ID", ""+Constants.CLOSED, "NUMERIC", "!=",":HI_STATE_ID4", customLoaderDAO.getTabla(), customLoaderDAO.getAlias(),"",null));
			listaFiltros.add(new FilterObject("HI_STATE_ID", ""+Constants.CLOSED_EXPIRATION, "NUMERIC", "!=",":HI_STATE_ID5", customLoaderDAO.getTabla(), customLoaderDAO.getAlias(),"",null));
//			listaFiltros.add(new FilterObject("HI1_ROOT_ID", ""+Constants.CLOSED_EXPIRATION, "NUMERIC", "=","0", customLoaderDAO.getTabla(), customLoaderDAO.getAlias(),"",null));
//			listaFiltros.add(new FilterObject("HI1_ROOT_ID", ""+Constants.CLOSED_EXPIRATION, "NUMERIC", "=","HI1_REQUEST_PK_ID", customLoaderDAO.getTabla(), customLoaderDAO.getAlias(),"",null));
//			HI1_REQUEST_GRID_VIEW.HI1_ROOT_ID = 0 OR HI1_REQUEST_GRID_VIEW.HI1_ROOT_ID = HI1_REQUEST_GRID_VIEW.HI1_REQUEST_PK_ID
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			//Obtenemos la cadena a comparar con los datos de la BBDD.
			//Cargamos la query con los filtros
			String query = customLoaderDAO.getFilterQueryString(customLoaderDAO.getSelectGrid(), listaFiltros, ordenation, null, null); //ordenation el primer null
			beans = customLoaderDAO.selectItemsFromDDBB(query, custhi1DuplBean, customLoaderDAO.getHashMap());

			infoLog("getSelectGrid: "+query);
			//Recuperamos el numero de registros
			String queryNumReg = customLoaderDAO.getFilterQueryString(customLoaderDAO.getCountQuery(), listaFiltros, null, null, null);			
			numReg = customLoaderDAO.executeSelectCount(queryNumReg, customLoaderDAO.getHashMap());

			response = ObjectSerializer.getJsonStore("registros", beans,numReg);

			return response;

		}catch(RdhiDAOException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Metodo que devuelve un warrantsBean a partir del warranPkId
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public WarrantsBean getWarrantBeanByWarrantPkId(int warrantPkId) throws RdhiManagerException{
		
		try {

			WarrantsDAO warrantsDao = new WarrantsDAO();
			warrantsDao.setWARRANT_PK_ID(warrantPkId);
			warrantsDao.select(null, 0);
			WarrantsBean warrantBean = warrantsDao.toBean();
						
			return warrantBean;
		} 
		catch(RdhiDAOException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	
	/**
	 * Método para obtener un warrantDao con los datos cargados a partir de su ID en la BBDD
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public WarrantsDAO getLoadedWarrantDao(int warrantPkId) throws RdhiManagerException{
		try {
			WarrantsDAO warrantsDao = new WarrantsDAO();
			warrantsDao.setWARRANT_PK_ID(warrantPkId);
			warrantsDao.select(null, 0);
			
			return warrantsDao;
		}
		catch(RdhiDAOException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para realizar el borrado lógico de un mandamiento.
	 * @param warrantPkId
	 * @throws RdhiManagerException
	 */
	public void deleteWarrant(int warrantPkId)throws RdhiManagerException{
		try {
			WarrantsDAO warrantsDao = getLoadedWarrantDao(warrantPkId);
			warrantsDao.setIS_DELETED(1);
			warrantsDao.update(null, 0);
		}
		catch(RdhiDAOException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para recuperar las peticiones de un mandamiento.
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getWarrantRequests(int warrantPkId) throws RdhiManagerException{
		try {			

			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getRequestFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			return bean.getCOUNT_HI1()+bean.getCOUNT_HIA();
		}
		catch(RdhiDAOException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	public void updateRequestsWarrantAttachment(int warrantPkId, int warrantAttchId) throws Exception{
		try {
			SentRequestsDAO srDao = new SentRequestsDAO();
			CustomSentRequestsDAO custSrDao = new CustomSentRequestsDAO();
			
			String queryDR = custSrDao.updateRequestWarrantAttQuery(warrantPkId, warrantAttchId);			
					
			//Ejecutamos la query para actualizar todos los registros.
			srDao.getBeanObject(queryDR, 0);
		}catch(Exception e){
			throw new Exception(e.getMessage());
		}
	}
	
	
	/**
	 * Metodo que actualiza el WarrantStateId de un Mandamiento a partir de su pkId
	 * 
	 * @param warrantPkId
	 * @param warrantStateId
	 * @return
	 * @throws Exception
	 */
	public int updateWarrantStateIdByWarrantPkId (int warrantPkId, int warrantStateId) throws Exception {	
		try {
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantPkId);
			warrantsDAO.select(null, 0);
			
			warrantsDAO.setWARRANT_STATE_ID(warrantStateId);
			warrantsDAO.update(null, 0);
			
		}
		catch(Exception e) {
			throw e;
		}
		
		return warrantPkId;	
	}
}