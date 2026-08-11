package managers.PreAlta;

import hibernateBeans.CatalogueRequestsBean;
import hibernateBeans.SentRequestsBean;
import hibernateDaos.CatalogueRequestsDAO;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.PrealtaRequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Date;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import managers.DataHeadersMgr;
import managers.HistoricalFlowStateMgr;
import managers.UsersHiMgr;
import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import customDaos.CustomCatalogueRequestsDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

public class HIARequestsMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadHIARequests(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");
		String responseMgr = null;
		
		try 
		{
			int inicio = Utiles.getParameterInt(req, "start", 0);
			int limit = Utiles.getParameterInt(req, "limit", -1);
			
			int cspId = Utiles.getParameterInt(req, "csp_id", 0);
			int serviceId =  Utiles.getParameterInt(req, "service_id", 0);
			int inputTypeId = Utiles.getParameterInt(req, "input_field_id", 0);
			Vector<CatalogueRequestsBean> catalogBeans = new Vector<>();
			
			CatalogueRequestsDAO catalogDao = new CatalogueRequestsDAO();
			CustomCatalogueRequestsDAO customCatalog = new CustomCatalogueRequestsDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, catalogDao.getTabla());
			
			//Añadimos el filtro por servicio
			if (serviceId != -1){
		    	filtros.add(new FiltroRDHI("SERVICE_ID",serviceId));
			}				
			//Anadimos el filtro por dato aportado
			if (inputTypeId != -1 ){
		    	filtros.add(new FiltroRDHI("IN_FIELD_TYPE_ID",inputTypeId));
			}			
			
			if(cspId == 0){
				catalogBeans = catalogDao.getBeans(0, inicio, limit, filtros, sort, dir);
			}else{
				String query = customCatalog.getSelectFilterByCspImplementsCR(-1, -1, sort, dir, filtros, cspId);
				catalogBeans = catalogDao.getVectorBeans(query, 0);
			}
			
			responseMgr = ObjectSerializer.getJsonStore("registros", catalogBeans,catalogBeans.size());
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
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
	
	public int insertSentRequestFromPrealta (int prealtaRequestId, int prealtaId, int warrantId, String codGrupo, int warrantAttachmentId, String userRoleName, String userName, int ADHNodeId) throws RdhiManagerException {
		
		int sentRequestPkId = 0;
		SentRequestsBean sentRequestBean = new SentRequestsBean();
		
		try {
			
			sentRequestBean = mapSentRequestBeanFromPrealta(prealtaRequestId, prealtaId, warrantId, userName, codGrupo, warrantAttachmentId, userRoleName, ADHNodeId);
			
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			sentRequestsDAO.beanToODB(sentRequestBean);
		
			infoLog(sentRequestsDAO.getInsert());
			
			sentRequestPkId = sentRequestsDAO.insert(null, 0);
			
			
			//BorrComent al probar el correcto funcionamiento de las acciones
//			String roleSAdmin = Utiles.readConfig("RolSuperAdmin", "DwmsConfig");
//			String roleAdmin = Utiles.readConfig("RolAdmin", "DwmsConfig");
//			String rolGestorUsuarios = Utiles.readConfig("RolGestorUsuarios", "DwmsConfig");
//			String rolOperador = Utiles.readConfig("RolOperador", "DwmsConfig");
//			if((null != roleSAdmin && !roleSAdmin.isEmpty() && roleSAdmin.equalsIgnoreCase(userRoleName)) || (null != roleAdmin && !roleAdmin.isEmpty() && roleAdmin.equalsIgnoreCase(userRoleName))) {
//				new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestPkId,Constants.CONFIRMED,AuditConstants.HIA_MODULE, sentRequestBean.getFILENAME(),sentRequestBean.getREQUEST_NUMBER(),userName);
//			}else if((null != rolGestorUsuarios && !rolGestorUsuarios.isEmpty() && rolGestorUsuarios.equalsIgnoreCase(userRoleName)) || (null != rolOperador && !rolOperador.isEmpty() && rolOperador.equalsIgnoreCase(userRoleName))) {
//				new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestPkId,Constants.SENT_TO_ADMIN,AuditConstants.HIA_MODULE, sentRequestBean.getFILENAME(),sentRequestBean.getREQUEST_NUMBER(),userName);
//			}else {
//				throw new Exception("User Role no esperado");
//			}
			
			if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, userRoleName)) {
				new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestPkId,Constants.CONFIRMED,AuditConstants.HIA_MODULE, sentRequestBean.getFILENAME(),sentRequestBean.getREQUEST_NUMBER(),userName);
			}else{
				new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestPkId,Constants.SENT_TO_ADMIN,AuditConstants.HIA_MODULE, sentRequestBean.getFILENAME(),sentRequestBean.getREQUEST_NUMBER(),userName);
			}
			
		}
		catch (Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return sentRequestPkId;
		
	}
	
	public SentRequestsBean mapSentRequestBeanFromPrealta (int prealtaRequestId, int prealtaId, int warrantId, String userName, String codGrupo,
			int warrantAttachmentId, String userRoleName, int ADHNodeId) throws RdhiManagerException {
		
		//La clase padre
		SentRequestsBean sentRequestsBean = new SentRequestsBean();
		int inputFieldId = 0;
		
		try {		
			
			PrealtaRequestsDAO prealtaRequestDAO = new PrealtaRequestsDAO();
			prealtaRequestDAO.setPREALTA_REQUEST_ID(prealtaRequestId);
			prealtaRequestDAO.select(null, 0);
			
			/* Siempre añadimos el input Field id a la petición de HIA generada para evitar errores en la recepcion de respuestas como
			se indica en el ticket 0002907: SIGMA: Error al procesar respuesta de petición R9Z01, cuando esta ha sido generada desde prealta. */
			inputFieldId = prealtaRequestDAO.getINPUT_FIELD_ID();
			sentRequestsBean.setINPUT_FIELD_ID(inputFieldId);
			
			sentRequestsBean.setSTART_DATE(prealtaRequestDAO.getSTART_DATE());
			sentRequestsBean.setEND_DATE(prealtaRequestDAO.getEND_DATE());
			sentRequestsBean.setCR_ID(prealtaRequestDAO.getCR_ID());
			sentRequestsBean.setCOMMENTS(prealtaRequestDAO.getCOMMENTS_TO_CSP());
			sentRequestsBean.setCOMMENTS_TO_ADMIN(prealtaRequestDAO.getCOMMENTS_TO_ADMIN());
			sentRequestsBean.setADDITIONAL_ATTACHMENT_ID(prealtaRequestDAO.getADDITIONAL_ATTACHMENT_ID());
			sentRequestsBean.setCOD_GRUPO(codGrupo);
			sentRequestsBean.setUSER_NAME(userName);
			sentRequestsBean.setNIV(prealtaRequestDAO.getNIV());

			//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//			int ADHNodeId = 0;
//			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
//				ADHNodeId = Utiles.getParameterInt(req, Constants.USER_H_NODE_PK_ID);
//			}else if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_DGP)
//			|| Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_PFN)){
//				ADDBMgr adDbMgr = new ADDBMgr();
//				AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(cod_grupo);
//				ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
//			}
			sentRequestsBean.setAD_H_NODE_ID(ADHNodeId);
			
			sentRequestsBean.setCREATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
			//Pasamos el beforeRequestNumber como null debido a que no existe.
			int dataHeaderId = dataHeadersMgr.insertDataHeader(prealtaRequestDAO.getCSP_ID(), warrantId, prealtaRequestDAO.getCR_ID(), null);
			sentRequestsBean.setDATA_HEADER_ID(dataHeaderId);
			
			//Ponemos la prioridad en Normal por defecto.
			sentRequestsBean.setPRIORITY_ID(1);
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantId);
			warrantsDAO.select(null, 0);
			
			sentRequestsBean.setDILIG_PREV_ID(warrantsDAO.getDILIG_PREV_ID());
			sentRequestsBean.setWARRANT_ATTACHMENT_ID(warrantAttachmentId);
			
			/*Si el usuario es administrador, la petición creada pasará a estado confirmado directamente.*/
			//BorrComent al probar lo de las acciones
//			if(UserUtil.isAdminRol(userRoleName)){
//				sentRequestsBean.setRDHI_STATE(Constants.CONFIRMED); 
//			}else{
//				sentRequestsBean.setRDHI_STATE(Constants.SENT_TO_ADMIN);  //Estado inicial en RDHI (enviada)
//			}
			if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, userRoleName)){
				sentRequestsBean.setRDHI_STATE(Constants.CONFIRMED); 
			}else{
				sentRequestsBean.setRDHI_STATE(Constants.SENT_TO_ADMIN);  //Estado inicial en RDHI (enviada)
			}
			
			sentRequestsBean.setFLOW_STATE_ID(0);  //Estado inicial en RDHI (enviada)
			
			DataHeadersDAO dataHeadersDAO = new DataHeadersDAO();
			dataHeadersDAO.setDATA_HEADER_ID(dataHeaderId);
			dataHeadersDAO.select(null, 0);
			
			sentRequestsBean.setREQUEST_NUMBER(dataHeadersDAO.getREQUEST_NUMBER());
			sentRequestsBean.setRD_HEADER_ID("0.1");
			
			String reqNum = dataHeadersDAO.getREQUEST_NUMBER();
//			String[] rqNumSplit = reqNum.split("_");
//			int sentReqId = Integer.parseInt(rqNumSplit[3]);
			//lo ponemos a 0 para que use el trigger
			int sentReqId = 0;
			sentRequestsBean.setSENT_REQUEST_ID(sentReqId);
		}
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	
		return sentRequestsBean;
		
	}

	public void updatePrealtaRequestStatus(int prealtaRequestId, int stateId) {
		// TODO Auto-generated method stub
		try {
			
			PrealtaRequestsDAO prealtaReqDAO = new PrealtaRequestsDAO();
			prealtaReqDAO.setPREALTA_REQUEST_ID(prealtaRequestId);
			prealtaReqDAO.select(null, 0);
			
			prealtaReqDAO.setPREALTA_REQUEST_STATE_ID(stateId);
			prealtaReqDAO.update(null, 0);
			
		} 
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
		}
	}

}