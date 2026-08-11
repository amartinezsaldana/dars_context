package managers.hi1;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.Hi1RequestsBean;
import hibernateDaos.CspsDAO;
import hibernateDaos.Hi1CatalogueRequestsDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.WarrantsDAO;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.omg.CORBA.OMGVMCID;

import managers.ADDBMgr;
import managers.HistoricalFlowStateMgr;
import managers.UserSessionMgr;
import managers.UsersHiMgr;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.ApiConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import customDaos.CustomHi1RequestsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class Hi1CessationMgr extends AbstractMgr {
	
	/**
	 * Método que guarda la peticion de Cese
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	
	public int saveCessationRequest(HttpServletRequest req) throws RdhiManagerException {
		
		int hi1ExtReqPkId = 0;
		String connectedUserName = null;
		String codGrupo = null;
		String roleName = null;
			
		try
		{
			
			connectedUserName = UserSessionMgr.getUserName(req);
			//codGrupo = UserSessionMgr.getCodGrupo(req);
			//0003140: Error en el código de grupo al crear ceses y prórrogas
			codGrupo = Utiles.getParameter(req, "CODIGO_GRUPO");
			roleName = UserSessionMgr.getUserRoleName(req);
			
			int fileTypeId = Utiles.getParameterInt(req, "fileTypeId");
			
			int altaReqPkId = Utiles.getParameterInt(req, "oldHi1RequestId");
			
			int priorityId = Utiles.getParameterInt(req, "priorityId");
			
			boolean isRejected = Utiles.getParameterBoolean(req, "rejected");
			
			String warrantIdString = Utiles.getParameter(req, "warrantId");
			int warrantId = Integer.parseInt(warrantIdString);
			
			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
			int hi1ReqId = hi1ReqMgr.getHi1RequestId();
			
			WarrantsDAO warrDao = new WarrantsDAO();
			warrDao.setWARRANT_PK_ID(warrantId);
			warrDao.select(null, 0);
			
			Hi1RequestsDAO altaHi1ReqDao = new Hi1RequestsDAO();
			altaHi1ReqDao.setHI1_REQUEST_PK_ID(altaReqPkId);
			altaHi1ReqDao.select(null, 0);
			
			String ceseHour = Utiles.getParameter(req, "cessationHour");	
			String ceseDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"cessationDate"),ceseHour);
			
			String niv = Utiles.getParameter(req, "niv");
			
			//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//			int ADHNodeId = 0;
//			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
//				ADHNodeId = Utiles.getParameterInt(req, Constants.USER_H_NODE_PK_ID);
//			}else if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_DGP)
//					|| Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_PFN)){
//				ADDBMgr adDbMgr = new ADDBMgr();
//				AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(codGrupo);
//				ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
//			}
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(codGrupo);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			
			hi1ExtReqPkId = insertHi1CessationRequest(altaReqPkId, priorityId, warrantId, fileTypeId, ceseDate, hi1ReqId, connectedUserName, roleName, codGrupo, warrDao.getDILIG_PREV_ID(), altaHi1ReqDao.getLEA_ID(), ADHNodeId, isRejected, niv);
			
				
		}
		catch (Exception e)
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return hi1ExtReqPkId;
		
	}
	
	/**
	 * Metodo que inserta en la tabla HI1_REQUESTS la peticion de ALTA correspondiente al hi1SentRequestsBean
	 * @param sentRequestsBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertHi1CessationRequest(int altaReqPkId, int priorityId, int warrantId, int fileTypeId, String prorrogaDate, 
			int hi1ReqId, String connectedUserName, String roleName, String codGrupo, int diligPrevId, int leaId, int ADHNodeId, boolean isRejected, String niv) throws RdhiManagerException {
		
		int hi1RequestPkId = 0;
		String requestId = null;
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();	
		Hi1RequestsDAO hi1RequestsDao = new Hi1RequestsDAO();
		
		try 
		{
				infoLog("-- Procedemos a insertar los datos del Hi1RequestDAO en BBDD...");
				
				Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
				hi1ReqDao.setHI1_REQUEST_PK_ID(altaReqPkId);
				hi1ReqDao.select(null, 0);
				
				Hi1CatalogueRequestsDAO hi1CatReqDao = new Hi1CatalogueRequestsDAO();
				hi1CatReqDao.setHI1_CATALOGUE_REQUEST_ID(hi1ReqDao.getCR_ID());
				hi1CatReqDao.select(null, 0);
				
				/*Obtenemos el Hi1_Catalogue_Request*/
				Hi1CatalogueRequestsMgr hi1CatReqMgr = new Hi1CatalogueRequestsMgr();
				int crId = hi1CatReqMgr.getCrId(fileTypeId, hi1CatReqDao.getINPUT_FIELD_TYPE_ID(), hi1CatReqDao.getINTERCEPTION_CRITERIA_ID());
				
				customHi1ReqDao.setHI1_REQUEST_ID(hi1ReqId);
				customHi1ReqDao.setSTART_DATE(hi1ReqDao.getSTART_DATE());
				customHi1ReqDao.setEND_DATE(prorrogaDate);
				customHi1ReqDao.setUSER_NAME(connectedUserName);
				customHi1ReqDao.setCREATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
				//customHi1ReqDao.setPRIORITY_ID(hi1ReqDao.getPRIORITY_ID());
				customHi1ReqDao.setPRIORITY_ID(priorityId);
				customHi1ReqDao.setWARRANT_ID(warrantId);
				customHi1ReqDao.setCSP_ID(hi1ReqDao.getCSP_ID());
				customHi1ReqDao.setINPUT_FIELD_ID(hi1ReqDao.getINPUT_FIELD_ID());
//				/*Si el usuario es administrador, la petición creada pasará a estado confirmado directamente.*/				
				if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, roleName)){
					customHi1ReqDao.setHI_STATE_ID(Constants.SENT_TO_CSP); 
				}else{
					customHi1ReqDao.setHI_STATE_ID(Constants.SENT_TO_ADMIN);  //Estado inicial en RDHI (enviada)
				}
				customHi1ReqDao.setCOD_GRUPO(codGrupo);
				customHi1ReqDao.setDILIG_PREV_ID(diligPrevId);
				customHi1ReqDao.setINTERCEPTION_MODE_ID(hi1ReqDao.getINTERCEPTION_MODE_ID());
				customHi1ReqDao.setHI1_FILE_TYPE_ID(fileTypeId);
				customHi1ReqDao.setNETWORK_ID(hi1ReqDao.getNETWORK_ID());
				customHi1ReqDao.setCOMMENTS_TO_ADMIN(hi1ReqDao.getCOMMENTS_TO_ADMIN());
				customHi1ReqDao.setDELIVERY_AUDIO_TYPE_ID(hi1ReqDao.getDELIVERY_AUDIO_TYPE_ID());
				customHi1ReqDao.setSYSTEM_USERS(hi1ReqDao.getSYSTEM_USERS());
				customHi1ReqDao.setLIID(hi1ReqDao.getLIID());
				customHi1ReqDao.setSOURCE_SYSTEM_ID(Integer.valueOf(Utiles.readConfig("system_source", "DwmsConfig")));
				customHi1ReqDao.setCSP_MESSAGE(hi1ReqDao.getCSP_MESSAGE());
				customHi1ReqDao.setCR_ID(crId);
				
				//Añadimos el id del nodo en el que se encuentra el usuario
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
				leasDAO.setLEA_ID(hi1ReqDao.getLEA_ID());
				leasDAO.select(null, 0);
				
				String leaAlias = leasDAO.getLEA_ALIAS();
				
				customHi1ReqDao.setLEA_ID(leaId);
				//Siempre lo ponemos a 0 para que entre en la tarea periodica
				customHi1ReqDao.setFLAG_CLOSER(0);
				
				customHi1ReqDao.setHI1_ROOT_ID(hi1ReqDao.getHI1_ROOT_ID());
				customHi1ReqDao.setROOT_MONITORING_STATE(0);
				customHi1ReqDao.setROOT_RECEPTION_STATE(0);
				customHi1ReqDao.setCO001_PROCESS_ID(0);
				customHi1ReqDao.setLI_LIID_FORMAT_ID(hi1ReqDao.getLI_LIID_FORMAT_ID());
				customHi1ReqDao.setFINAL_LIID(hi1ReqDao.getFINAL_LIID());
				customHi1ReqDao.setNIV(niv);
				
				SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
				String date = sdf.format(new Date());
				
				CspsDAO cspsDao = new CspsDAO();
				cspsDao.setCSP_ID(hi1ReqDao.getCSP_ID());
				cspsDao.select(null, 0);
				
				String cspAlias = cspsDao.getCSP_ALIAS();
				
//				//Comprobamos si la operadora es una OMV para poner el valor del CSP_STATUS a OK por defecto //ticket 0003847								
//				if(cspsDao != null && cspsDao.getCSP_STANDARD_HI1()==0){
//					customHi1ReqDao.setCSP_STATUS_ID(ApiConstants.CSP_STATUS_OK);
//				}
//				/***********/
				
				requestId = hi1ReqMgr.getLastRequestId(leaAlias, cspAlias, date);
				
				hi1RequestPkId = customHi1ReqDao.executeProcedureInsertHi1RequestsCYP(0, requestId);
				
				/*Generamos el fichero de historico*/
				hi1ReqMgr.generateHistoricalFile(hi1RequestPkId, fileTypeId);	
				
				/*Actualizamos la peticion de ALTA, en caso de que estemos generando el archivo de PRORROGA*/
				if (altaReqPkId != 0){
					HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
					
					if(isRejected) {
						hFlowMgr.updateHistoricalStatusForHi1ByUserAction(altaReqPkId, ADConstants.ACC_ROL_ILC_CREAR_CESE_RECHAZO, "", connectedUserName, AuditConstants.HI1_MODULE, fileTypeId);
						
						/* Actualizamos el estado de la peticion a cerrado por rechazo */
						String update = customHi1ReqDao.updateHi1State(altaReqPkId, Constants.HI_CLOSED_REJECTED);
						hi1RequestsDao.executeParamQuery(0, update);
					}else {
						hFlowMgr.updateHistoricalStatusForHi1ByUserAction(altaReqPkId, ADConstants.ACC_ROL_ILC_CREAR_CESE, "", connectedUserName, AuditConstants.HI1_MODULE, fileTypeId);
					}
				}
						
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
	 * Método que comprueba si existe el Cese de una peticion de Alta
	 * @param liid
	 * @return
	 * @throws RdhiManagerException
	 */
	public int isCeseExist(String liid) throws RdhiManagerException{
		
		int ceseExist= 0;
		
		try {
			
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			
			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
			String query = customHi1RequestsDAO.chekIfCeseExist(liid);
			
			Hi1RequestsBean beans = (Hi1RequestsBean) hi1RequestsDAO.getBeanObject(query, 0);
			if (beans != null){
				ceseExist = 1;
			}
			
		} catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());	
		}
		
		return ceseExist;
		
	}
	
	/**
	 * Método que comprueba si existe el Cese de una peticion de Alta
	 * @param liid
	 * @return
	 * @throws RdhiManagerException
	 */
	public int isCeseConfirmedExist(String liid) throws RdhiManagerException{
		
		int ceseExist= 0;
		
		try {
			
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			
			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
			String query = customHi1RequestsDAO.chekIfCeseConfirmedExist(liid);
			
			Hi1RequestsBean beans = (Hi1RequestsBean) hi1RequestsDAO.getBeanObject(query, 0);
			if (beans != null){
				ceseExist = 1;
			}
			
		} catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());	
		}
		
		return ceseExist;
		
	}
}