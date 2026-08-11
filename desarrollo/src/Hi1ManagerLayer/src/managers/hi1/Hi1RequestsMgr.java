package managers.hi1;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.FilenameUtils;

import customDaos.CustomCspsDAO;
import customDaos.CustomHi1RequestAbstractDAO;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomLeasDAO;
import customDaos.CustomLi500RequestFilesDAO;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomWarrantsAbstractDAO;
import customDaos.CustomWarrantsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import hibernateBeans.CspImplementsCspCasesBean;
import hibernateBeans.CspsBean;
import hibernateBeans.Hi1RequestsBean;
import hibernateBeans.LeasBean;
import hibernateBeans.Li500RequestFilesBean;
import hibernateBeans.custom.CstLi500RequestFilesBean;
import hibernateDaos.CspsDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.HiRejectionsDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantAttachmentsDAO;
import hibernateDaos.WarrantsDAO;
import hibernateDaos.custom.CstLi500RequestFilesDAO;
import managers.HistoricalFlowStateMgr;
import managers.SFIAqMgr;
import managers.UserSessionMgr;
import managers.UsersHiMgr;
import net.sf.json.JSONArray;
import utilities.DBConfigObject;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.ApiConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.SFIConstants;
import utilities.manager.AbstractMgr;

/**
 * Manager encargado de operaciones sobre tabla RDHI.HI1_REQUESTS
 */
public class Hi1RequestsMgr extends AbstractMgr {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	/**
	 * Metodo que inserta en la tabla HI1_REQUESTS la peticion de ALTA correspondiente al hi1SentRequestsBean
	 * @param sentRequestsBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertHi1Request(int hi1RequestId, String startDate, String endDate, String connectedUserName, int priorityId, int warrantId, int cspId, 
			int inputFieldId, String userRoleName, String commentsToCsp, String codGrupo, int diligPrevId, int intercModeId, int hi1FileTypeId, 
			int networkId, String commentsToAdmin, int deliveryAudioTypeId, String blob, int crId, int ADHNodeId, int hi1RootId, int hi1LiidFormat, String hi1ManualLiid, String niv) throws RdhiManagerException {
		
		int hi1RequestPkId = 0;
		String liid = null;
		String requestId = null;
		String finalLiid = null;
		
		try 
		{
				infoLog("-- Procedemos a insertar los datos del Hi1RequestDAO en BBDD...");
				
				CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();	
				
				customHi1ReqDao.setHI1_REQUEST_ID(hi1RequestId);
				customHi1ReqDao.setSTART_DATE(startDate);
				customHi1ReqDao.setEND_DATE(endDate);
				customHi1ReqDao.setUSER_NAME(connectedUserName);
				customHi1ReqDao.setCREATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
				customHi1ReqDao.setPRIORITY_ID(priorityId);
				customHi1ReqDao.setWARRANT_ID(warrantId);
				customHi1ReqDao.setCSP_ID(cspId);
				customHi1ReqDao.setINPUT_FIELD_ID(inputFieldId);
				// ###ILCMULTIPLEAPI###
				customHi1ReqDao.setHI1_ROOT_ID(hi1RootId);
				customHi1ReqDao.setROOT_MONITORING_STATE(0);
				customHi1ReqDao.setROOT_RECEPTION_STATE(0);
				customHi1ReqDao.setCO001_PROCESS_ID(0);
//				/*Si el usuario es administrador, la petición creada pasará a estado confirmado directamente.*/				
				if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, userRoleName)){
					customHi1ReqDao.setHI_STATE_ID(Constants.CONFIRMED); 
				}else{
					customHi1ReqDao.setHI_STATE_ID(Constants.SENT_TO_ADMIN);  //Estado inicial en RDHI (enviada)
				}
				customHi1ReqDao.setCOD_GRUPO(codGrupo);
				customHi1ReqDao.setDILIG_PREV_ID(diligPrevId);
				customHi1ReqDao.setINTERCEPTION_MODE_ID(intercModeId);
				customHi1ReqDao.setHI1_FILE_TYPE_ID(hi1FileTypeId);
				customHi1ReqDao.setNETWORK_ID(networkId);
				customHi1ReqDao.setCOMMENTS_TO_ADMIN(commentsToAdmin);
				customHi1ReqDao.setCSP_MESSAGE(commentsToCsp);
				customHi1ReqDao.setDELIVERY_AUDIO_TYPE_ID(deliveryAudioTypeId);
				customHi1ReqDao.setSOURCE_SYSTEM_ID(Integer.valueOf(Utiles.readConfig("system_source", "DwmsConfig")));
				customHi1ReqDao.setCR_ID(crId);
				customHi1ReqDao.setFLAG_CLOSER(0);
				
				//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
				customHi1ReqDao.setAD_H_NODE_ID(ADHNodeId);
				
				/*ticket:0002915 - Si la peticion es de GAITA a priori la crearemos con estados OK, para poder generar ceses y prorrogas*/
				String config = Utiles.readConfig(Constants.API_CONFIGURATION_HI1, "DWMSConfig");
				if(!Boolean.valueOf(config)){
					customHi1ReqDao.setCSP_STATUS_ID(ApiConstants.CSP_STATUS_OK);
					customHi1ReqDao.setMC_STATUS_ID(ApiConstants.MC_STATUS_OK);
					customHi1ReqDao.setWMS_STATUS_ID(ApiConstants.WMS_STATUS_OK);
				}
				
				WarrantsDAO warrantsDAO = new WarrantsDAO();
				warrantsDAO.setWARRANT_PK_ID(warrantId);
				warrantsDAO.select(null, 0);
				
				LeasDAO leasDAO = new LeasDAO();
				leasDAO.setLEA_ID(warrantsDAO.getLEA_ID());
				leasDAO.select(null, 0);
				
				String leaAlias = leasDAO.getLEA_ALIAS();
				
				customHi1ReqDao.setLEA_ID(warrantsDAO.getLEA_ID());
				
				SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
				String date = sdf.format(new Date());
				
				CspsDAO cspsDao = new CspsDAO();
				cspsDao.setCSP_ID(cspId);
				cspsDao.select(null, 0);
				
				String cspAlias = cspsDao.getCSP_ALIAS();
				
//				//Comprobamos si la operadora es una OMV para poner el valor del CSP_STATUS a OK por defecto //ticket 0003847								
//				if(cspsDao != null && cspsDao.getCSP_STANDARD_HI1()==0){
//					customHi1ReqDao.setCSP_STATUS_ID(ApiConstants.CSP_STATUS_OK);
//				}
//				/***********/
				
				liid = getLastLiid(leaAlias, cspAlias, date);
				requestId = getLastRequestId(leaAlias, cspAlias, date);
				
				customHi1ReqDao.setNIV(niv);
										
				hi1RequestPkId = customHi1ReqDao.executeProcedureInsertHi1Requests(0, liid, requestId, blob);
				
				//Dependiendo del formato de LIID seleccionado se inserta el valor correspondiente en el campo FINAL_LIID
				//Primero recuperamos el LIID generado para la peticion que se acaba de crear
				Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
				hi1ReqDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
				hi1ReqDao.select(null, 0);
				
				//Insertamos los campos LI_LIID_FORMAT_ID y FINAL_LIID aparte
				insertLiidFormatAndFinalLiid(hi1LiidFormat, hi1ManualLiid, hi1ReqDao.getLIID(), hi1RequestPkId);
				
				/*Generamos el fichero de historico*/
				generateHistoricalFile(hi1RequestPkId, hi1FileTypeId);			
						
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
		
		return hi1RequestPkId;
	}
	
	/**
	 * Método que devolvera la cadena request_number y en lugar de idNum se usará '%%' para pasarlo como parametro al procedure encargado de
	 * generar el request number
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getLastLiid(String organizacion, String cspAlias, String date) throws RdhiManagerException{
		
		String lastRequestNumCheck = "";
		try {
			
			//Cadena que utilizaremos para formar la query que buscará los request number similares salvo en el idNum.
			lastRequestNumCheck = organizacion+"_"+cspAlias+"_%%_"+date;
			
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return lastRequestNumCheck;
	}
	
	/**
	 * Método por el que obtenemos el REQUEST_ID necesario para enviar en el XML del API
	 * @param liid
	 * @param hi1RequestPkId
	 * @return
	 * @throws Exception
	 */
	public String getLastRequestId(String organizacion, String cspAlias, String date) throws Exception {
		
		String lastRequestId = "";
		
		try {
			
			//Cadena que utilizaremos para formar la query que buscará los REQUEST_ID similares salvo en el idNum.
			lastRequestId = organizacion+"_"+cspAlias+"_D"+"_L%%_"+date;
			
		}
		catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return lastRequestId;
	}
	
	/**
	 * Método donde se obtiene el HI1_REQUEST_ID
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getHi1RequestId() throws RdhiManagerException {
		
		int hi1RequestId = 0;
		
		try {
			
			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
			String query = customHi1RequestsDAO.getSelectFromHi1RequestId();
			
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			hi1RequestsDAO.getBean(null, query, 0);
			hi1RequestId = hi1RequestsDAO.getHI1_REQUEST_ID()+1;
			
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return hi1RequestId;
	}
	
	/**
	 * Método que se obtiene la lista de Mandamientos segun el warrantId
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	
	public ArrayList<Object> getHi1SentRequestsByWarrantId(HttpServletRequest req) throws RdhiManagerException{
		
		CustomHi1RequestsDAO customHi1RequestsDao = new CustomHi1RequestsDAO();
		Hi1RequestsDAO hi1RequestDao = new Hi1RequestsDAO();
		Vector<?> beansHi1Request = new Vector<Object>();
		ArrayList<Object> hi1RequestList = new ArrayList<Object>();
		//Condición que añadimos a la query para recuperar las peticiones que hayan sido generadas.
		String stateFilterQuery = " AND HI1_REQUESTS.HI_STATE_ID IN("+ Constants.CONFIRMED +","+ Constants.SENT_TO_CSP + ")";
		try 
		{	
			int warrantPkId = Utiles.getParameterInt(req, "WARRANT_PK_ID", 0);

			String query = customHi1RequestsDao.getSelectFromWarrantPkId(warrantPkId);
			query = query + stateFilterQuery;
			
			beansHi1Request = hi1RequestDao.getVectorBeans(query, 0);
		
			hi1RequestList = new ArrayList<Object>(Arrays.asList(beansHi1Request.toArray()));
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
		
		return hi1RequestList;
		
	}
		
	/**
	 * Método que se obtiene la lista de Mandamientos segun el warrantId
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	
	public ArrayList<Object> getHiASentRequestsByWarrantId(HttpServletRequest req) throws RdhiManagerException{
		
		CustomSentRequestsDAO customSentRequestsDao = new CustomSentRequestsDAO();
		SentRequestsDAO sentRequestDao = new SentRequestsDAO();
		Vector<?> beansSentRequest = new Vector<Object>();
		ArrayList<Object> SentRequestList = new ArrayList<Object>();
		//Condición que añadimos a la query para recuperar las peticiones que hayan sido generadas.
		String stateFilterQuery = " AND SENT_REQUESTS.RDHI_STATE IN("+ Constants.CONFIRMED +","+ Constants.SENT_TO_CSP + ")";
		try 
		{	
			int warrantPkId = Utiles.getParameterInt(req, "WARRANT_PK_ID", 0);

			String query = customSentRequestsDao.getSelectFromWarrantPkId(warrantPkId);
			query = query + stateFilterQuery;
			
			beansSentRequest = sentRequestDao.getVectorBeans(query, 0);
		
			SentRequestList = new ArrayList<Object>(Arrays.asList(beansSentRequest.toArray()));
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
		
		return SentRequestList;
		
	}
	
	/**
	 * Metodo con el que obtenemos el Request_number de una peticion a partir de su SENT_REQUEST_PK_ID.
	 * @param sentRequestPk
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getLiidByHi1RequestIdPk(int hi1RequestPkId) throws RdhiManagerException {
		//Objeto para obtener la query para cargar la peticion con el sentRequestPk.
		CustomHi1RequestsDAO customHi1SentRequestsDAO = new CustomHi1RequestsDAO();
		//Objeto que va a contener la informacion de la peticion
		Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
		
		try 
		{	
			customHi1SentRequestsDAO.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			String querySentRequest = customHi1SentRequestsDAO.getSelectFromRequestPkIdForAudit(hi1RequestPkId);
			hi1RequestsDAO.getBean(null, querySentRequest, 0);
			return hi1RequestsDAO.getLIID();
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
	}
	
	/**
	 * Metodo para eliminar una peticion identificada por el Hi1_REQUEST_PK_ID de la base de datos
	 * 
	 * @param Hi1_REQUEST_PK_ID
	 */
	public void deleteHi1RequestFromDB(int hi1RequestPkId) throws RdhiManagerException
	{
		
		try 
		{		
			CustomHi1RequestsDAO custHi1RequestsDAO = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			String updateQuery = custHi1RequestsDAO.getUpdateAfterPetitionIsDeletedByPkId(hi1RequestPkId);
			hi1RequestsDAO.getBeanObject(updateQuery, 0);
			
			/*Vamos a realizar la actualizacion del Mandamiento Judicial cuando se elimina una peticion*/
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1ReqDao.select(null, 0);
			
			/*Modificamos WARRANT_REQ_TYPE*/
			Hi1WarrantModuleMgr hi1WarrantModuleMgr = new Hi1WarrantModuleMgr();
			hi1WarrantModuleMgr.updateWarrantRequestTypeId(hi1ReqDao.getWARRANT_ID());
			
			/*Modificamos WARRANT_STATE*/
			hi1WarrantModuleMgr.updateWarrantStateFromDelete(hi1ReqDao.getWARRANT_ID());
			
			if( hi1ReqDao.getHI1_ROOT_ID() != 0 ){
				/** ILC MULTI ENVIO borrado de hijas **/
				CustomHi1RequestAbstractDAO customHi1ReqAbsDao = new CustomHi1RequestAbstractDAO();
				customHi1ReqAbsDao.setHI1_ROOT_ID(hi1RequestPkId);
				String childLogicDeleteQuery = customHi1ReqAbsDao.getLogicDeleteChildByRootId();
				customHi1ReqAbsDao.executeUpdateDDBB(childLogicDeleteQuery);
				
				CustomWarrantsAbstractDAO customWarrantAbsDao = new CustomWarrantsAbstractDAO();
				customWarrantAbsDao.setWARRANT_ROOT_ID(hi1ReqDao.getWARRANT_ID());
				String childWarrantsLogicDeleteQuery = customWarrantAbsDao.getLogicDeleteWarrantsByRootId();
				customWarrantAbsDao.executeUpdateDDBB(childWarrantsLogicDeleteQuery);
			}
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Método que devuelve el hi1PkId mediante el requestId
	 * @param requestId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getHi1RequestPkIdByRequestId(String requestId) throws RdhiManagerException{
		
		infoLog("Obteniendo el id para la petición "+requestId);
		//Objeto para obtener la query para cargar la peticion con el sentRequestPk.
		CustomHi1RequestsDAO hi1RequestsDAO = new CustomHi1RequestsDAO();
		//Objeto que va a contener la informacion de la peticion
		Hi1RequestsDAO hi1DAO = new Hi1RequestsDAO();
		
		try 
		{	
			String query = hi1RequestsDAO.getSelectFromApiRequestId(requestId);
			hi1DAO.getBean(null, query, 0);
			
			return hi1DAO.getHI1_REQUEST_PK_ID();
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
	}
				
	/**
	 * Obtenemos el HI1_REQUEST_PK_ID segun el HI1_REQUEST_NUMBER
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getHi1PkIdAltaByLiid(String liid) throws RdhiManagerException {		
		
		//Objeto para obtener la query para cargar la peticion con el hi1RequestId.
		CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
		//Objeto que va a contener la informacion de la peticion
		Hi1RequestsDAO hi1ReqDAO = new Hi1RequestsDAO();
		try 
		{	
			customHi1RequestsDAO.setLIID(liid);
			String querySentRequest = customHi1RequestsDAO.getSelectAltaFromLiid(liid);
			hi1ReqDAO.getBean(null, querySentRequest, 0);
			
			return hi1ReqDAO.getHI1_REQUEST_PK_ID();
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
				
	}
	
	/**
	 * Actualizamos estado (HI_STATE_ID) de HI1_REQUESTS
	 * @param sentRequestId
	 * @param newRdhiState
	 * @param editingUserId
	 * @throws RdhiManagerException
	 */
	public void updateHi1State(int hi1RequestPkId, int newHi1State) throws RdhiManagerException
	{	
		
		CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
		Hi1OmvsMgr hi1OmvsMgr = new Hi1OmvsMgr();
		 
		try 
		{		
			String updateQuery;
	        String query = customHi1ReqDao.updateHi1State(hi1RequestPkId, newHi1State);
	        customHi1ReqDao.getBeanObject(query, 0);	
	        
	        int cspId;
	        
	        // Se agrega que cuando el administrador confirma una petición (hi1_state = 5) se pone el csp_status_id a OK
	        // ticket 4908
	        if (newHi1State == Constants.CONFIRMED || newHi1State == Constants.SENT_TO_CSP) {
		        
	        	cspId = this.getCspIdByPkId(hi1RequestPkId);
	        	
		        //Comprobamos si la operadora es una OMV para poner el valor del CSP_STATUS a OK por defecto //ticket 0003847								
				if(hi1OmvsMgr.checkCspIsOmvHi1(cspId)){
					updateQuery = customHi1ReqDao.updateCspStatusId(ApiConstants.CSP_STATUS_OK, hi1RequestPkId);
					customHi1ReqDao.getBeanObject(updateQuery, 0);
				}
				/***********/
	        }
	        
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	public int getCspIdByPkId(int hi1RequestPkId) {
		int cspId = 0;
		try {
			
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1ReqDao.select(null, 0);
			cspId = hi1ReqDao.getCSP_ID();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return cspId;
	}
	
	/**
	 * Actualizamos estado (HI_STATE_ID) de HI1_REQUESTS
	 * @param sentRequestId
	 * @param newRdhiState
	 * @param editingUserId
	 * @throws RdhiManagerException
	 */
	public void updateHi1StateFromEdit (int hi1RequestId, int hi1State,String editingUserName) throws RdhiManagerException
	{	
		try 
		{	
			
	        CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
	        String query = customHi1ReqDao.updateHi1StateFromEdit(hi1RequestId, hi1State, editingUserName);
	        customHi1ReqDao.getBeanObject(query, 0);

		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo para rechazar una peticion
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void rejectHi1Request(HttpServletRequest req) throws RdhiManagerException{
		
		Hi1RequestsDAO hi1RequestDao = new Hi1RequestsDAO();
		HiRejectionsDAO hiRejectDao = new HiRejectionsDAO();
		
		try{
		
			int hi1ReqPkId = Utiles.getParameterInt(req, "hi1RequestPkId");
			String rejectCause = Utiles.getParameter(req, "rejectCause");
			
			hi1RequestDao.setHI1_REQUEST_PK_ID(hi1ReqPkId);
			hi1RequestDao.select(null, 0);
			
			//Eliminamos los espacios sobrantes y sustituimos los espacios entre palabras por un único espacio.
			rejectCause = rejectCause.trim().replaceAll("\\s+", " ");

			CustomHi1RequestsDAO cusHi1ReqDao = new CustomHi1RequestsDAO();
			String update = cusHi1ReqDao.updateRejectedHi1Request(hi1ReqPkId, rejectCause);
			cusHi1ReqDao.getBeanObject(update, 0);
			
			//Si no hay problemas al hacer el update, insertamos el comentario en el historico de rechazos.
			hiRejectDao.setCREATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			hiRejectDao.setHI_REQUEST_ID(hi1ReqPkId);
			hiRejectDao.setHI_USER_NAME(UserSessionMgr.getUserName(req));
			hiRejectDao.setREJECTION_CAUSE(rejectCause);
			//Actualmente solo insertamos los rechazos de las peticiones del modulo RDHI
			hiRejectDao.setMODULE_ID(AuditConstants.HI1_MODULE);
			//insertamos el comentario en el historico de rechazos.
			hiRejectDao.insert(null, 0);
			
			WarrantsDAO warrantsDao = new WarrantsDAO();
			warrantsDao.setWARRANT_PK_ID(hi1RequestDao.getWARRANT_ID());
			warrantsDao.select(null, 0);
			
			warrantsDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_PTE_POR_RECHAZO);
			warrantsDao.update(null, 0);
//			0002922: Error en el control de errores al confirmar una peticion HIA
			try{
				new HistoricalFlowStateMgr().updateHistoricalStatusForHi1ByUserAction(hi1ReqPkId, ADConstants.ACC_ROL_MJ_RECHAZAR_PET_ILC, "", UserSessionMgr.getUserName(req), AuditConstants.HI1_MODULE, hi1RequestDao.getHI1_FILE_TYPE_ID());
			}catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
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
	 * Método para borrar las peticiones de Hi1 insertadas, depues de haberse generado algun fallo (rollback)
	 * @param req
	 * @throws RdhiManagerException
	 */
	public JSONArray deletHi1RequestsFromRollback(HttpServletRequest req)throws RdhiManagerException{

		JSONArray json = new JSONArray();
		
		try {

			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			WarrantsDAO warrDao = new WarrantsDAO();
			FileUtilities fUtilities = new FileUtilities();
			
			/*Al hacer el rollback de HI1, hay que borrar
			 * 1. Los input Fields de los diferentes tipos de datos
			 * 2. Borrar las diferentes peticiones que se han creado en HI1_REQUESTS
			 * 3. Borrar el archivo del Mandamiento Judicial
			 * 4. Borrado del Mandamiento Judicial
			 **/
			
			String[] source = Utiles.getParameterValues(req, "jsonArray");
			if(null!=source && !source.toString().isEmpty()){
	
				for(String hi1RequestPkId : source) {
					
					json.add(hi1RequestPkId);
					
					hi1ReqDao.setHI1_REQUEST_PK_ID(Integer.parseInt(hi1RequestPkId));
					hi1ReqDao.select(null, 0);
					
					/*1. Borrado de los inputFields*/
					Hi1CatalogueRequestsMgr hi1CatReqMgr = new Hi1CatalogueRequestsMgr();
					hi1CatReqMgr.deleteHi1InputField(Integer.parseInt(hi1RequestPkId));
					
					/*2. Borrado de las peticiones en HI1_REQUESTS*/
					Hi1RequestsMgr hi1RequestsMgr = new Hi1RequestsMgr();
					hi1RequestsMgr.deleteHi1RequestsFromList(Integer.parseInt(hi1RequestPkId));
		
					warrDao.setWARRANT_PK_ID(hi1ReqDao.getWARRANT_ID());
					warrDao.select(null, 0);
					
					Hi1WarrantModuleMgr hi1WarrantModuleMgr = new Hi1WarrantModuleMgr();
					int count_hia = hi1WarrantModuleMgr.getHiARequestsFromWarrants(hi1ReqDao.getWARRANT_ID());
					int count_hi1 = hi1WarrantModuleMgr.getHi1RequestsFromWarrants(hi1ReqDao.getWARRANT_ID());
					if (count_hia + count_hi1 == 0){

						/*3. Borrado del archivo del Mandamiento*/
						if (warrDao.getWARRANT_ATTACHMENT_ID() != 0){
							WarrantAttachmentsDAO warrantAttachDao = new WarrantAttachmentsDAO();
							warrantAttachDao.setWARRANT_ATTACHMENT_ID(warrDao.getWARRANT_ATTACHMENT_ID());
							//recuperamos los datos del adjunto del mandamiento
							warrantAttachDao.select(null, 0);
							//Borramos el fichero adjunto del mandamiento
							fUtilities.deleteLocalFile(warrantAttachDao.getWARRANT_ATTACHMENT_PATH(), warrantAttachDao.getWARRANT_FILENAME());
							//Borramos el adjunto del mandamiento de BBDD
							warrantAttachDao.delete(null,0);
						}
						
						/*4. Borrado del Mandamiento*/
						warrDao.delete(null, 0);
					
					}
					
				}

		
			}
		
		} catch(Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		
		}
		
		return json;
	}
	
	/**
	 * Metodo utilizado para borrar peticiones Hi1 que provienen de una lista
	 * @param listaIds
	 * @throws RdhiManagerException
	 */
	public void deleteHi1RequestsFromList(int hi1ReqPkId) throws RdhiManagerException{

		try {

			CustomHi1RequestsDAO customHi1Req = new CustomHi1RequestsDAO();
			String query = customHi1Req.getDeleteQueryFromHi1Requests(hi1ReqPkId);
			customHi1Req.executeParamQuery(0, query);
			
		} catch (Exception e) {
			
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
			
		}
	}
	
	/**
	 * Método en el que se actualiza el FILE_PATH mediante el HI1_REQUEST_NUMBER
	 * @param hi1ReqNumber
	 * @param filePath
	 * @param fileName
	 * @param hi1Type
	 * @throws RdhiManagerException
	 */
	public static void updateHi1RequesPathByRequestId(String filePath, String fileName, String requestId) throws RdhiManagerException {
		try 
		{		
			CustomHi1RequestsDAO custHi1ReqDao = new CustomHi1RequestsDAO();
	
			String updateQuery= custHi1ReqDao.getUpdatePathByRequestId(filePath, fileName, requestId);
			custHi1ReqDao.executeParamQuery(0, updateQuery);
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(Hi1RequestsMgr.class, e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(Hi1RequestsMgr.class, "Error al actualizar la ruta de la peticion.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(Hi1RequestsMgr.class, e.getMessage(), e);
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
			CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
			String query = customHi1ReqDao.updateEditUserOnExitQuery(userName);
			customHi1ReqDao.executeParamQuery(0, query);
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
	 * Método que genera el fichero de Historico para las peticiones de HI1
	 * Se realiza en una funcion aparte debido a que necesitamos el LIID y solo lo obtenemos del procedimiento de insercion en BBDD 
	 * por lo que tiene que realizarse a parte.
	 * @param hi1RequestPkId
	 * @throws Exception
	 */
	public void generateHistoricalFile (int hi1RequestPkId, int hi1FileTypeId) throws Exception {
		
		HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
		String userAction = null;
		
		try {
			
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1ReqDao.select(null, 0);
			
			if (hi1FileTypeId == Hi1Constants.HI1_FILE_TYPE_REQUEST_CODE){
				 userAction = ADConstants.ACC_ROL_ILC_CREAR;
			} else if (hi1FileTypeId == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE) {
				userAction = ADConstants.ACC_ROL_ILC_CREAR_PRORROGA;
			} else if (hi1FileTypeId == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE) {
				userAction = ADConstants.ACC_ROL_ILC_CREAR_CESE;
			}
			
			/*Generamos un nuevo fichero de historico.Tenemos que generar el fichero del historico una vez que introduzcamos la peticion en BBDD*/
			hFlowMgr.createHistoricalFSByUserAction(hi1RequestPkId, userAction, AuditConstants.HI1_MODULE, "", hi1ReqDao.getLIID(), hi1ReqDao.getUSER_NAME());
			
		} catch (RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			//throw new RdhiManagerException(e.getMessage());
		}

		
	}
	
	
	public int updateHi1Requests(Hi1RequestsDAO hi1ReqDao) throws Exception {
		
		int hi1PkId = 0;
		CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
		
		try {
			
			customHi1ReqDao.setHI1_REQUEST_PK_ID(hi1ReqDao.getHI1_REQUEST_PK_ID());
			customHi1ReqDao.setHI1_REQUEST_ID(hi1ReqDao.getHI1_REQUEST_ID());
			customHi1ReqDao.setSTART_DATE(hi1ReqDao.getSTART_DATE());
			customHi1ReqDao.setEND_DATE(hi1ReqDao.getEND_DATE());
			customHi1ReqDao.setUSER_NAME(hi1ReqDao.getUSER_NAME());
			customHi1ReqDao.setCREATION_DATE(hi1ReqDao.getCREATION_DATE());
			customHi1ReqDao.setPRIORITY_ID(hi1ReqDao.getPRIORITY_ID());
			customHi1ReqDao.setWARRANT_ID(hi1ReqDao.getWARRANT_ID());
			customHi1ReqDao.setCSP_ID(hi1ReqDao.getCSP_ID());
			customHi1ReqDao.setINPUT_FIELD_ID(hi1ReqDao.getINPUT_FIELD_ID());
			customHi1ReqDao.setCONTACT_INFO(hi1ReqDao.getCONTACT_INFO());
			customHi1ReqDao.setHI_STATE_ID(hi1ReqDao.getHI_STATE_ID());
			customHi1ReqDao.setREJECTION_CAUSE(hi1ReqDao.getREJECTION_CAUSE());
			customHi1ReqDao.setCOD_GRUPO(hi1ReqDao.getCOD_GRUPO());
			customHi1ReqDao.setDILIG_PREV_ID(hi1ReqDao.getDILIG_PREV_ID());
			customHi1ReqDao.setEDITING_USER_NAME(hi1ReqDao.getEDITING_USER_NAME());
			customHi1ReqDao.setMODIFICATION_DATE(hi1ReqDao.getMODIFICATION_DATE());
			customHi1ReqDao.setINTERCEPTION_MODE_ID(hi1ReqDao.getINTERCEPTION_MODE_ID());
			customHi1ReqDao.setHI1_FILE_TYPE_ID(hi1ReqDao.getHI1_FILE_TYPE_ID());
			customHi1ReqDao.setNETWORK_ID(hi1ReqDao.getNETWORK_ID());
			customHi1ReqDao.setFILE_PATH(hi1ReqDao.getFILE_PATH());
			customHi1ReqDao.setFILE_NAME(hi1ReqDao.getFILE_NAME());
			customHi1ReqDao.setIS_DELETED(hi1ReqDao.getIS_DELETED());
			customHi1ReqDao.setCOMMENTS_TO_ADMIN(hi1ReqDao.getCOMMENTS_TO_ADMIN());
			customHi1ReqDao.setCSP_STATUS_ID(hi1ReqDao.getCSP_STATUS_ID());
			customHi1ReqDao.setMC_STATUS_ID(hi1ReqDao.getMC_STATUS_ID());
			customHi1ReqDao.setWMS_STATUS_ID(hi1ReqDao.getWMS_STATUS_ID());
			customHi1ReqDao.setREQUEST_ID(hi1ReqDao.getREQUEST_ID());
			customHi1ReqDao.setDELIVERY_AUDIO_TYPE_ID(hi1ReqDao.getDELIVERY_AUDIO_TYPE_ID());
			customHi1ReqDao.setCSP_MESSAGE(hi1ReqDao.getCSP_MESSAGE());
			customHi1ReqDao.setSOURCE_SYSTEM_ID(hi1ReqDao.getSOURCE_SYSTEM_ID());
			customHi1ReqDao.setSYSTEM_USERS(hi1ReqDao.getSYSTEM_USERS());
			customHi1ReqDao.setLIID(hi1ReqDao.getLIID());
			customHi1ReqDao.setCR_ID(hi1ReqDao.getCR_ID());
			customHi1ReqDao.setLEA_ID(hi1ReqDao.getLEA_ID());
			customHi1ReqDao.setFLAG_CLOSER(hi1ReqDao.getFLAG_CLOSER());
			//Permisos visualizacion
			customHi1ReqDao.setAD_H_NODE_ID(hi1ReqDao.getAD_H_NODE_ID());
			
			// ###ILCMULTIPLEAPI###
			customHi1ReqDao.setHI1_ROOT_ID(hi1ReqDao.getHI1_ROOT_ID());
			customHi1ReqDao.setROOT_MONITORING_STATE(hi1ReqDao.getROOT_MONITORING_STATE());
			customHi1ReqDao.setROOT_RECEPTION_STATE(hi1ReqDao.getROOT_RECEPTION_STATE());
			customHi1ReqDao.setCO001_PROCESS_ID(hi1ReqDao.getCO001_PROCESS_ID());
			customHi1ReqDao.setLI_LIID_FORMAT_ID(hi1ReqDao.getLI_LIID_FORMAT_ID());
			customHi1ReqDao.setFINAL_LIID(hi1ReqDao.getFINAL_LIID());
			customHi1ReqDao.setNIV(hi1ReqDao.getNIV());
			
			customHi1ReqDao.executeProcedureUpdateHi1Requests();
			
			
		} catch (Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return hi1PkId;
	}
	
	public int getHiState(int hi1RequestId) throws RdhiManagerException
	{	
		int hiState = -1;
		try 
		{	
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			hi1RequestsDAO.setHI1_REQUEST_PK_ID(hi1RequestId);
			String querySentRequest = hi1RequestsDAO.getSelect();
			hi1RequestsDAO.getBean(null, querySentRequest, 0);
			hiState = hi1RequestsDAO.getHI_STATE_ID();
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
		
		return hiState;
	}
	
	
	/**
	 * Método para recuperar la fecha final de la ultima peticion ILC de un LIID concreto, para la creación de una nueva prorroga
	 * la fecha recuperada será la final+1 día a las 00:00:00
	 * @param hi1PkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getLastFinalDate(int hi1PkId) throws RdhiManagerException{
		
		String fechaFinal = null;
		try{
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			CustomHi1RequestsDAO customDao= new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1DaoAux = new Hi1RequestsDAO();
			Hi1RequestsBean custBean = new Hi1RequestsBean();
			
			hi1Dao.setHI1_REQUEST_PK_ID(hi1PkId);
			hi1Dao.select(null, 0);
			
			String query = customDao.getLastFinalDateQuery(hi1Dao.getLIID());
			hi1DaoAux.setSelect(query);
			custBean = (Hi1RequestsBean) hi1DaoAux.getBeanObject(0);
			//Incrementamos el valor de la última fecha fin en 1 día (sin tener en cuenta la hora), que es cuando empezará la siguiente prorroga
			//Ejemlo: dia 01/01/2017 15:00-> 02/01/2017 00:00 
			Date dwmsDate = Utiles.getDateFromGneralizedTimeRDHI(custBean.getEND_DATE(), "yyyyMMddHHmmssZZZZ");
			Date finalDate = Utiles.addDaysToDate(dwmsDate, 1);
			
			fechaFinal = Utiles.formatDateToStr(finalDate);
			
			return fechaFinal;
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para actualizar el estado de la petición a confirmado y modificar dicho estado en el fichero de historico de la petición o peticiones correspondiente.
	 * @param hi1PkId
	 * @throws RdhiManagerException
	 */
	public void updateHi1StateHistoricalFile(int hi1PkId, String userName) throws RdhiManagerException{
		
		int altaPkId=0;
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
		try{
			
			/*Recuperamos los datos de la peticion*/
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(hi1PkId);
			hi1Dao.select(null, 0);
			
			/***FICHERO HISTORICO***/		
			if (hi1Dao.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE) {			
				altaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1Dao.getLIID());
			} else if (hi1Dao.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE) {
				altaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1Dao.getLIID());
			}
			//Cambiamos el estado de la petición a confirmado
			hi1ReqMgr.updateHi1State(hi1Dao.getHI1_REQUEST_PK_ID(), Constants.CONFIRMED);
			hFlowMgr.updateHistoricalStatusForHi1ByUserAction(hi1Dao.getHI1_REQUEST_PK_ID(), ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, FilenameUtils.getName(hi1Dao.getFILE_NAME()),"", AuditConstants.HI1_MODULE, hi1Dao.getHI1_FILE_TYPE_ID());

			/*Actualizamos la peticion de ALTA a CONFIRMADO, en caso de que estemos generando el archivo de prorroga o cese*/
			if (altaPkId != 0){
				/*Pasamos a estado confirmado*/
				hFlowMgr.updateHistoricalStatusForHi1ByUserAction(altaPkId, ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, FilenameUtils.getName(hi1Dao.getFILE_NAME()),"", AuditConstants.HI1_MODULE, hi1Dao.getHI1_FILE_TYPE_ID());
			}	
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+"Error al actualizar el estado de la petición a confirmado y/o actualizar el historico",e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para comprobar si una petición es la última Alta o prórroga generada para un LIID.
	 * @return
	 * @throws RdhiManagerException
	 */
	@SuppressWarnings("unchecked")
	public boolean isLastHi1Request(int hi1PkId) throws RdhiManagerException{
		boolean isLastFlag = false;
		try{
			Vector<Hi1RequestsBean> vectBeans = new Vector<Hi1RequestsBean>();
			
			CustomHi1RequestsDAO customHi1Dao = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1DaoAux = new Hi1RequestsDAO();
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			
			hi1Dao.setHI1_REQUEST_PK_ID(hi1PkId);
			hi1Dao.select(null,0);
			
			vectBeans = hi1DaoAux.getVectorBeans(customHi1Dao.getQueryLastRequestFromLiid(hi1Dao.getLIID(), hi1Dao.getCREATION_DATE()), 0);
			
			//Si la query no encuentra ningun resultado en BBDD.
			if(vectBeans.size() == 0){
				isLastFlag = true;
			}
			
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return isLastFlag;
	}
	
	/**
	 * Metodo para comprobar si un @param warrantPkId contiene Altas de hi1.
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	@SuppressWarnings("unchecked")
	public boolean checkIfContainsAltas(int warrantPkId) throws RdhiManagerException{
		boolean isContainsAltas = false;
		try{
			Vector<Hi1RequestsBean> vectBeans = new Vector<Hi1RequestsBean>();
			
			CustomHi1RequestsDAO customHi1Dao = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1DaoAux = new Hi1RequestsDAO();
			
			vectBeans = hi1DaoAux.getVectorBeans(customHi1Dao.getQueryCountAltasFromWarrantId(warrantPkId), 0);
			
			//Si la query no encuentra ningun resultado en BBDD.
			if(vectBeans.size() > 0){
				isContainsAltas = true;
			}
			
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return isContainsAltas;
	}
	
	/**
	 * Método que comprueba si existen casos especiales para una petición y si es así le modifica el rootId de hi1_requests y de warrants
	 * 
	 * @param hi1PkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public ArrayList<Integer> checkSpecialCspCasesAPI(int hi1PkId) throws RdhiManagerException{
		
		try {
			//inicializamos el dao de hi1
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1PkId);
			hi1ReqDao.select(null, 0);
			//extraemos el cspid para usarlo en la comprobación
			int cspId = hi1ReqDao.getCSP_ID();
			
			Vector<CspImplementsCspCasesBean> beans = new Vector<CspImplementsCspCasesBean>();
			//inicializamos el Manager de Hi1CspsMgr
			Hi1CspsMgr cspMgr = new Hi1CspsMgr();
			//recogemos un vector con los beans de los casos especiales
			beans = cspMgr.getCspsSpecialCases(cspId, hi1ReqDao.getCR_ID());
			
			//recogemos API_CONFIGURATION_HI1
			String APIConfig;
			APIConfig = Utiles.readConfig(Constants.API_CONFIGURATION_HI1, "DWMSConfig");
			
			//creamos una lista donde guardaremos los cspIds para devorverlos
			ArrayList<Integer> listaRelatedCspsIds = new ArrayList<>();
			//comprobamos que existan casos especiales y que la configuración sea de modo API
			if(beans.size()>0 && Boolean.valueOf(APIConfig)){
				//recorremos el vector de beans y añadimos a la lista los ids
				for (CspImplementsCspCasesBean cspImplementsCspCasesBean : beans) {
					listaRelatedCspsIds.add(cspImplementsCspCasesBean.getCSP_RELATED_ID());
				}
				
				//ponemos el campo de HI1_ROOT_ID igual al hi1PkId de la petición
				CustomHi1RequestAbstractDAO CustomHi1Dao = new CustomHi1RequestAbstractDAO();
				CustomHi1Dao.setHI1_REQUEST_PK_ID(hi1PkId);
				CustomHi1Dao.setHI1_ROOT_ID(hi1PkId);
				String queryUpdateRootHi1 = CustomHi1Dao.getUpdateHi1RootIdQuery();
				CustomHi1Dao.executeUpdateDDBB(queryUpdateRootHi1);
				//ponemos el campo de WARRANT_ROOT_ID igual al warrantPkId del mandamiento al que pertenece la petición
				CustomWarrantsDAO customWarrantsDao = new CustomWarrantsDAO();
				String queryUpdateWarrant = customWarrantsDao.getUpdateWarrantRootIdQuery(hi1ReqDao.getWARRANT_ID());
				customWarrantsDao.getBeanObject(queryUpdateWarrant, 0);
				
			}
			//devolvemos los cspIds
			return listaRelatedCspsIds;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método que comprueba si la peticion con hi1PkId recibido por parametros tiene peticiones hijas y las devuelve
	 * @param hi1PkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public ArrayList<Integer> checkIfContainsChildren(int hi1PkId) throws RdhiManagerException{
		
		try {
			//Creamos la lista que devolveremos
			ArrayList<Integer> listChildrenPkId = new ArrayList<>();
			//seleccionamos la petición en BBDD
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(hi1PkId);
			hi1Dao.select(null, 0);
			//La petición solo es padre si su rootId es igual a su PkId
			if( hi1Dao.getHI1_REQUEST_PK_ID() == hi1Dao.getHI1_ROOT_ID() ){
				
				CustomHi1RequestAbstractDAO customHi1Dao = new CustomHi1RequestAbstractDAO();
				customHi1Dao.setHI1_ROOT_ID(hi1PkId);
				//Recogemos solo las hijas con processId 0, se puede quitar el processId de ahí para que sea más modularizable
				String querySelectChildren = customHi1Dao.getSelectChildrenByRootIdAndProcessId0();
				
				
				Hi1RequestsBean hi1RequestsBean = new Hi1RequestsBean();
				ArrayList<Hi1RequestsBean> arrBeans = (ArrayList<Hi1RequestsBean>) customHi1Dao.selectItemsFromDDBB(querySelectChildren, hi1RequestsBean);
				//recorremos la lista de beans y añadimos los pkId a la lista que devolveremos
				for (Hi1RequestsBean bean : arrBeans) {
					listChildrenPkId.add(bean.getHI1_REQUEST_PK_ID());
				}
				//#GORAPROBLEM
//				customHi1Dao.setCO001_PROCESS_ID(Constants.CO001_PROCESSING);
//				String queryUpdateProcess = customHi1Dao.getUpdateCO001ProcessIdByPkRootId();
//				customHi1Dao.executeUpdateDDBB(queryUpdateProcess);
			}			
		
		return listChildrenPkId;
		
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Metodo que devuelve el tipo de peticion de HI1 a partir de su id
	 * 
	 * @param hi1RequestPkId
	 * @return
	 */
	public int getHi1FileType(int hi1RequestPkId) throws Exception{
		int hi1FileType = -1;
		Hi1RequestsDAO hi1RequestDao = new Hi1RequestsDAO();
		
		try {
			hi1RequestDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1RequestDao.select(null, 0);
			hi1FileType = hi1RequestDao.getHI1_FILE_TYPE_ID();
		}
		catch(Exception e) {
			infoErrorLog("Error al recuperar el valor de HI1_FILE_TYPE_ID");
			throw e;
		}
		
		return hi1FileType;
	}
	
	
	/**
	 * Metodo que devuelve si la peticion ha recibido una respuesta de rechazo del WMS, del CSP o del MC
	 * 
	 * @param hi1RequestPkId
	 * @return
	 * @throws Exception
	 */
	public boolean getRejectionFromHi1PkId(int hi1RequestPkId) throws Exception{
		boolean rejected = false;
		Hi1RequestsDAO hi1RequestDao = new Hi1RequestsDAO();
		
		try {
			hi1RequestDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1RequestDao.select(null, 0);
			
			if(hi1RequestDao.getCSP_STATUS_ID() == 3 || hi1RequestDao.getWMS_STATUS_ID() == 1 || hi1RequestDao.getMC_STATUS_ID() == 1) {
				rejected = true;
			}
			
			return rejected;
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	/**
	 * Metodo que transformara el LIID alfanumerico por parametro a un LIID numerico
	 * 
	 * @param liid
	 * @param cspId
	 * @param leaId
	 * @return
	 */
	public String convertToNumericLiid(String liid) throws Exception{
		LeasDAO leasDao = new LeasDAO();
		LeasBean leasBean = new LeasBean();
		CustomLeasDAO customLeasDao = new CustomLeasDAO();
		CspsDAO cspDao = new CspsDAO();
		CspsBean cspBean = new CspsBean();
		CustomCspsDAO customCspDao = new CustomCspsDAO();
		String numLea = null;
		String numCsp = null;
		String numericLiid = null;
		
		try {
			String[] parts = liid.split("_");
			
			//Obtenemos el LEA_ID y lo pasamos a numerico
			String selectLea = customLeasDao.getSelectByLeaAlias(parts[0]);
			leasBean = (LeasBean)leasDao.getBeanObject(selectLea, 0);			
			numLea = Integer.toString(leasBean.getLEA_ID());
			
			while(numLea.length() < 5) {
				numLea = "0" + numLea;
			}

			//Obtenemos el CSP_ID y lo pasamos a numerico
			String selectCsp = customCspDao.getSelectFromAlias(parts[1]);
			cspBean = (CspsBean)cspDao.getBeanObject(selectCsp, 0);
			numCsp = Integer.toString(cspBean.getCSP_ID());
 			
			while(numCsp.length() < 3) {
				numCsp = "0" + numCsp;
			}
			
			//Construimos el LIID numerico
			numericLiid = numLea+"0"+numCsp+"0"+parts[2]+"0"+parts[3];
			
			return numericLiid;
		}catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que comprueba si el LIID ya existe en BBDD
	 * 
	 * @param liid
	 * @return
	 * @throws Exception
	 */
	public boolean checkLiidExists(String liid) throws Exception{
		Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
		CustomHi1RequestsDAO customHi1RequestsDao = new CustomHi1RequestsDAO();
		Vector<Hi1RequestsBean> vectorBeans = new Vector<Hi1RequestsBean>();
		
		try {
			String select = customHi1RequestsDao.getSelectCheckFromLiidAndFinalLiid(liid);
			vectorBeans = hi1ReqDao.getVectorBeans(select, 0);
			
			if(vectorBeans.size() > 0) {
				return true;
			}else {
				return false;
			}
		}catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que inserta en la BBDD el formato de Liid y el Liid final tras la insercion inicial en HI1_REQUESTS 
	 * 
	 * @param liidFormat
	 * @param manualLiid
	 * @param liid
	 * @param hi1RequestPkId
	 * @throws Exception
	 */
	public void insertLiidFormatAndFinalLiid(int liidFormat, String manualLiid, String liid, int hi1RequestPkId) throws Exception{
		String finalLiid = null;
		Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
		CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
		
		try {
				switch(liidFormat) {
					case 0: finalLiid = liid; break;
					case 1: finalLiid = convertToNumericLiid(liid);  break;
					case 2: finalLiid = manualLiid; break;
				}
			
			//Actualizamos el campo LI_LIID_FORMAT_ID
			String updateLiidFormat = customHi1ReqDao.getUpdateLiidFormatByPkId(hi1RequestPkId, liidFormat);
			hi1ReqDao.getBeanObject(updateLiidFormat, 0);
						
			//Actualizamos la peticion con su valor correspondiente de FINAL_LIID
			String updateFinalLiid = customHi1ReqDao.getUpdateFinalLiidByPkid(hi1RequestPkId, finalLiid);
			hi1ReqDao.getBeanObject(updateFinalLiid, 0);
		}catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que devuelve un array con los ficheros relacionados con una peticion a partir de su pkId y su processId
	 * 
	 * @param hi1ReqPkId
	 * @param co001ProcessId
	 */
	public ArrayList<CstLi500RequestFilesBean> getHi1RequestFilesByHi1ReqPkIdAndCo001ProcessId(int hi1ReqPkId, int co001ProcessId) throws Exception{
		CustomLi500RequestFilesDAO customLi500RequestFilesDao = new CustomLi500RequestFilesDAO();
		CstLi500RequestFilesDAO cstLi500RequestFilesDao = new CstLi500RequestFilesDAO();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();
		ArrayList<CstLi500RequestFilesBean> cstLi500RequestFilesBeanArray = new ArrayList<CstLi500RequestFilesBean>();
		
		try {
			String query = customLi500RequestFilesDao.getSelectHi1RequestFilesByHi1ReqPkIdAndCo001ProcessId();
			
			bindParams.put("P_LI500_HI1_REQUEST_PK_ID", hi1ReqPkId);
			bindParams.put("P_LI500_CO001_ID", co001ProcessId);
			
			cstLi500RequestFilesBeanArray = (ArrayList<CstLi500RequestFilesBean>)cstLi500RequestFilesDao.selectItemsFromDDBB(query, new CstLi500RequestFilesBean(), bindParams);
			
			return cstLi500RequestFilesBeanArray;
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que devuelve una peticion de HI1 a partir de su pkId
	 * 
	 * @param hi1ReqPkId
	 * @return
	 * @throws Exception
	 */
	public Hi1RequestsBean getHi1RequestByPkId(int hi1ReqPkId) throws Exception{
		Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
		
		try {
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1ReqPkId);
			hi1ReqDao.select(null, 0);
			
			return hi1ReqDao.toBean();
		}catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que inserta nuevos registros la tabla LI500_REQUEST_FILES
	 * 
	 * @param hi1ReqPkId
	 * @param fc002Id
	 * @param fileName
	 * @param filePath
	 * @param fc001Id
	 * @param co001Id
	 * @throws Exception
	 */
	public void insertLi500RequestFiles(long hi1ReqPkId, long fc002Id, String fileName, String filePath, long fc001Id, long co001Id) throws Exception{
		CstLi500RequestFilesDAO cstLi500RequestFilesDao = new CstLi500RequestFilesDAO();
		
		try {
			cstLi500RequestFilesDao.setLI500_HI1_REQUEST_PK_ID(hi1ReqPkId);
			cstLi500RequestFilesDao.setLI500_FC002_ID(fc002Id);
			cstLi500RequestFilesDao.setLI500_FILE_NAME(fileName);
			cstLi500RequestFilesDao.setLI500_FILE_PATH(filePath);
			cstLi500RequestFilesDao.setLI500_FC001_ID(fc001Id);
			cstLi500RequestFilesDao.setLI500_CO001_ID(co001Id);
			
			cstLi500RequestFilesDao.insertObjectDDBB(cstLi500RequestFilesDao.getInsert());
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	/**
	 * Metodo que actualiza la tabla LI500_REQUEST_FILES
	 * 
	 * @param hi1ReqPkId
	 * @param fc002Id
	 * @param fileName
	 * @param filePath
	 * @param fc001Id
	 * @param co001Id
	 * @throws Exception
	 */
	public void updateLi500RequestFiles(long hi1ReqPkId, long fc002Id, String fileName, String filePath, long fc001Id, long co001Id) throws Exception{
		CstLi500RequestFilesDAO cstLi500RequestFilesDao = new CstLi500RequestFilesDAO();
		
		try {
			cstLi500RequestFilesDao.setLI500_HI1_REQUEST_PK_ID(hi1ReqPkId);
			cstLi500RequestFilesDao.setLI500_FC002_ID(fc002Id);
			cstLi500RequestFilesDao.setLI500_FILE_NAME(fileName);
			cstLi500RequestFilesDao.setLI500_FILE_PATH(filePath);
			cstLi500RequestFilesDao.setLI500_FC001_ID(fc001Id);
			cstLi500RequestFilesDao.setLI500_CO001_ID(co001Id);
			
			cstLi500RequestFilesDao.executeUpdateDDBB(cstLi500RequestFilesDao.getUpdate());
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que actualiza el campo CO001_PROCESS_ID de la tabla HI1_REQUESTS a partir de su pkId
	 * 
	 * @param hi1ReqPkId
	 * @param co001Id
	 * @throws Exception
	 */
	public void updateCo001ProcessIdFromHi1Requests(int hi1ReqPkId, int co001Id) throws Exception{
		CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
		
		try {
			String query = customHi1RequestsDAO.getUpdateCo001ProcessIdByPkId(hi1ReqPkId, co001Id);
			customHi1RequestsDAO.getBeanObject(query, 0);
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que realiza el rollback de los ficheros genereados para una peticion de HI1
	 * 
	 * @param hi1ReqPkId
	 * @throws Exception
	 */
	public void rollbackHi1RequestFiles(long hi1ReqPkId) throws Exception{
		CustomLi500RequestFilesDAO customLi500RequestFilesDao = new CustomLi500RequestFilesDAO();
		CstLi500RequestFilesDAO cstLi500RequestFilesDao = new CstLi500RequestFilesDAO();
		ArrayList<CstLi500RequestFilesBean> cstLi500RequestFilesBeanArray = new ArrayList<CstLi500RequestFilesBean>();
		Hi1RequestsBean hi1ReqBean = new Hi1RequestsBean();
		HashMap<String, Object> bindParamsSelect = new HashMap<String, Object>();
		HashMap<String, Object> bindParamsDelete = new HashMap<String, Object>();
		FileUtilities fu = new FileUtilities();
		
		try {
			infoLog("!- Comenzando rollback de la peticion: " + hi1ReqPkId + " -!");
			
			/* Obtenemos los datos de los ficheros correspondientes a la peticion */
			bindParamsSelect.put("P_LI500_HI1_REQUEST_PK_ID", hi1ReqPkId);
			cstLi500RequestFilesBeanArray = (ArrayList<CstLi500RequestFilesBean>)cstLi500RequestFilesDao.selectItemsFromDDBB
					(customLi500RequestFilesDao.getSelectHi1RequestFilesByHi1ReqPkId(), new CstLi500RequestFilesBean(), bindParamsSelect);
			
			/* Eliminamos los ficheros generados y el registro en BBDD */
			for(CstLi500RequestFilesBean fileBean : cstLi500RequestFilesBeanArray) {
				fu.deleteLocalFile(fileBean.getLI500_FILE_PATH(), fileBean.getLI500_FILE_NAME());				
				infoLog("Fichero eliminado: " + fileBean.getLI500_FILE_PATH() + fileBean.getLI500_FILE_NAME());
			}
			bindParamsDelete.put("P_LI500_HI1_REQUEST_PK_ID", hi1ReqPkId);
			cstLi500RequestFilesDao.executeDeleteDDBB(customLi500RequestFilesDao.getDeleteHi1RequestFilesByHi1ReqPkId(), bindParamsDelete);
			
			/* Devolvemos el estado de la peticion a Visto por Administrador */
			updateHi1State((int)hi1ReqPkId, Constants.SEEN_BY_ADMIN);
			
			/* Devolvemos el estado del Mandamiento a Pendiente */
			hi1ReqBean = getHi1RequestByPkId((int)hi1ReqPkId);
			updateWarrantStateIdByWarrantPkId(hi1ReqBean.getWARRANT_ID(), Constants.WARRANT_STATE_PENDIENTE);
						
			infoLog("!- Fin del rollback de la peticion: " + hi1ReqPkId + " -!");
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que publica una peticion de HI1 en la cola correspondiente
	 * 
	 * @param hi1ReqPkId
	 * @param queueName
	 * @param processId
	 * @throws Exception
	 */
	public void publishHi1Request(int hi1ReqPkId, String queueName, int processId) throws Exception{
		SFIAqMgr sfiAqMgr = new SFIAqMgr();
		
		try {
			//Recogemos los datos de la conexion a BBDD
			String url = Utiles.readConfig("DB_URL", "DwmsConfig");
			String username = Utiles.readConfig("DB_USERNAME", "DwmsConfig");
			String password = Utiles.readConfig("DB_PASSWORD", "DwmsConfig");
			
			//Creamos el objeto de conexion a BBDD
			DBConfigObject dbConfigObj = new DBConfigObject(username, password, url);
			
			//Creamos el publisher para la cola de firma
			sfiAqMgr.createPublisherSFI(SFIConstants.ILC_MODULE_NAME, queueName, dbConfigObj);

			//Publicamos el HI1_REQUEST_PK_ID en la cola correspondiente	
			infoLog("Publicamos la petición de HI1 " + hi1ReqPkId + " en la cola " + queueName);
			sfiAqMgr.publishMessageSFI(hi1ReqPkId, SFIConstants.ILC_MODULE_ID, processId);		
			infoLog("Petición " + hi1ReqPkId + " publicada con éxito");
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que actualiza el CO001_ID de un fichero de HI1 API a partir de su clave primaria compuesta
	 * 
	 * @param hi1ReqPkId
	 * @param fc002Id
	 * @param co001Id
	 * @throws Exception
	 */
	public void updateCo001IdByHi1ReqPkIdAndFc002Id(long hi1ReqPkId, long fc002Id, int co001Id) throws Exception{
		CstLi500RequestFilesDAO cstLi500RequestFilesDao = new CstLi500RequestFilesDAO();	
		CustomLi500RequestFilesDAO customLi500RequestFilesDao = new CustomLi500RequestFilesDAO();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();
		
		try {
			bindParams.put("P_LI500_CO001_ID", co001Id);
			bindParams.put("P_LI500_HI1_REQUEST_PK_ID", hi1ReqPkId);
			bindParams.put("P_LI500_FC002_ID", fc002Id);
			
			cstLi500RequestFilesDao.executeUpdateDDBB(customLi500RequestFilesDao.getUpdateCo001IdByHi1ReqPkIdAndFc002Id(), bindParams);
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que actualiza el FILE_PATH de un fichero de HI1 API a partir de su clave primaria compuesta
	 * 
	 * @param hi1ReqPkId
	 * @param fc002Id
	 * @param co001Id
	 * @throws Exception
	 */
	public void updateFilePathByHi1ReqPkIdAndFc002Id(long hi1ReqPkId, long fc002Id, String filePath) throws Exception{
		CstLi500RequestFilesDAO cstLi500RequestFilesDao = new CstLi500RequestFilesDAO();	
		CustomLi500RequestFilesDAO customLi500RequestFilesDao = new CustomLi500RequestFilesDAO();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();
		
		try {
			bindParams.put("P_LI500_FILE_PATH", filePath);
			bindParams.put("P_LI500_HI1_REQUEST_PK_ID", hi1ReqPkId);
			bindParams.put("P_LI500_FC002_ID", fc002Id);
			
			cstLi500RequestFilesDao.executeUpdateDDBB(customLi500RequestFilesDao.getUpdateFilePathByHi1ReqPkIdAndFc002Id(), bindParams);
		}
		catch(Exception e) {
			throw e;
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
	
	
	/**
	 * Metodo que actualiza el historico de un alta al estado correspondiente
	 * 
	 * @param hi1ReqPkId
	 * @param state
	 * @param fileName
	 * @param userName
	 * @param moduleId
	 * @param hi1FileTypeId
	 * @throws Exception
	 */
	public void updateHi1AltaHistoricalStatusByHi1ReqPkId(int hi1ReqPkId, String state, int moduleId, int hi1FileTypeId) throws Exception{
		HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
		Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
		int hi1AltaPkId = 0;
		
		try {
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1ReqPkId);
			hi1ReqDao.select(null, 0);
			
			hFlowMgr.updateHistoricalStatusForHi1ByUserAction(hi1ReqPkId, state, "", "", moduleId, hi1FileTypeId);
			
			if (hi1ReqDao.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE) {			
				hi1AltaPkId = getHi1PkIdAltaByLiid(hi1ReqDao.getLIID());
			} else if (hi1ReqDao.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE) {
				hi1AltaPkId = getHi1PkIdAltaByLiid(hi1ReqDao.getLIID());
			}
			
			if(hi1AltaPkId != 0) {
				hFlowMgr.updateHistoricalStatusForHi1ByUserAction(hi1AltaPkId, state, "", "", moduleId, hi1FileTypeId);
			}
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que mueve el historico de una peticion de HI1 y actualiza su ruta en BBDD
	 * 
	 * @param hi1ReqPkId
	 * @param moduleId
	 * @param infoPathId
	 * @throws Exception
	 */
	public void moveHi1HistoricalFile(int hi1ReqPkId, int moduleId, int infoPathId) throws Exception{
		HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
		Hi1RequestsBean hi1ReqBean = new Hi1RequestsBean();
		PathItem pi = new PathItem();
		FileUtilities fu = new FileUtilities();
		Vector <File> vFiles = new Vector <File>();
		String currentPath = null;
		
		try {
			hi1ReqBean = getHi1RequestByPkId(hi1ReqPkId);
			
			File currentHistorical = new File(hFlowMgr.getHistoricalFlowStatePath(hi1ReqPkId, AuditConstants.HI1_MODULE));
			String newJsonName = hi1ReqBean.getREQUEST_ID() + ".json";

			File newHistorical = new File(currentHistorical.getParent() + "/" + newJsonName);
			boolean rename = currentHistorical.renameTo(newHistorical);
			if(!rename) {
				throw new Exception("No se ha podido modificar el nombre del fichero de historico");
			}
			
			pi.loadApiPathItem(hi1ReqPkId);
			fu.loadPathByInfoPathId(infoPathId, pi);
			
			vFiles.add(newHistorical);
			currentPath = fu.moveFilesAfterLoad(vFiles);
			
			hFlowMgr.setHistoricalFlowStatePath(hi1ReqPkId, AuditConstants.HI1_MODULE, currentPath, newJsonName);
		}catch(Exception e) {
			throw e;
		}
	}
}

