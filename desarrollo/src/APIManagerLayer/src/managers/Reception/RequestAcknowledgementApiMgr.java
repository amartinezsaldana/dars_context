package managers.Reception;

import generatedAPIClasses.IntegrationDataMessage;
import hibernateBeans.CspStatusBean;
import hibernateBeans.Hi1IntegrationMessagesBean;
import hibernateBeans.McStatusBean;
import hibernateBeans.WmsStatusBean;
import hibernateDaos.Hi1IntegrationMessagesDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.HiIntegrationStatesDAO;

import java.util.Date;

import managers.HistoricalFlowStateApiMgr;
import managers.IntegrationMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomCspStatusDAO;
import customDaos.CustomHi1IntegrationStatesDao;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomMcStatusDAO;
import customDaos.CustomWmsStatusDAO;
import customDaos.WithControl.CustomResponsesApiDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class RequestAcknowledgementApiMgr extends AbstractMgr {
	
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
	
	public String processRequestAckApi(IntegrationDataMessage message, String fileName, int hiRequestId, int moduleId) throws RdhiManagerException{
		infoLog("Procesando fichero ack recibido de API...");
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		String query = "";
		String auxCSPFailReason = "";
		String auxMCFailReason = "";
		String auxWMSFailReason = "";
		
		try {
			if (message.getRequestStatusMessage() != null){
				HiIntegrationStatesDAO hiIntegrationStatesDAO = new HiIntegrationStatesDAO();
				Hi1IntegrationMessagesDAO hi1IntMsgDao = new Hi1IntegrationMessagesDAO();
				
				CustomHi1IntegrationStatesDao customHi1IntMsgDao = new CustomHi1IntegrationStatesDao();
				customHi1IntMsgDao.setREQUEST_INTEGRATION_ID(hiRequestId);
				String queryCountHi1IntMsg = customHi1IntMsgDao.countByHi1RequestPkId();
				int numRegHi1IntMsg = customHi1IntMsgDao.executeSelectCount(queryCountHi1IntMsg);
				if(numRegHi1IntMsg>0){
					String querySelectHi1IntMsg = customHi1IntMsgDao.selectByHi1RequestPkId();
					Hi1IntegrationMessagesBean hi1IntMsgBean = new Hi1IntegrationMessagesBean();
					hi1IntMsgBean = (Hi1IntegrationMessagesBean)customHi1IntMsgDao.selectObjectFromDAO(querySelectHi1IntMsg, hi1IntMsgBean);
					
					hi1IntMsgDao.setHI1_INTEGRATION_MESSAGES_PK_ID(hi1IntMsgBean.getHI1_INTEGRATION_MESSAGES_PK_ID());
					hi1IntMsgDao.select(null, 0);
				}
				hiIntegrationStatesDAO.setREQUEST_STATE_RECEPTION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
				hiIntegrationStatesDAO.setREQUEST_INTEGRATION_ID(hiRequestId);
				
				if (message.getRequestStatusMessage().getCSPStatus() != null){
					CustomCspStatusDAO customCspStatusDAO = new CustomCspStatusDAO();
					query = customCspStatusDAO.getSelectFromValue(message.getRequestStatusMessage().getCSPStatus().intValue());
					CspStatusBean cspStatusBean = (CspStatusBean) customCspStatusDAO.getBeanObject(query, 0);
					hiIntegrationStatesDAO.setCSP_STATUS_ID(cspStatusBean.getCSP_STATUS_ID());
				}
				if (message.getRequestStatusMessage().getCSPFailReason() != null){
					// Al haber problemas con las comillas dobles, las reemplazamos por su escape en HTML
					auxCSPFailReason = message.getRequestStatusMessage().getCSPFailReason().replace("\"", "&quot;");
					hiIntegrationStatesDAO.setCSP_MESSAGE(auxCSPFailReason);
					hi1IntMsgDao.setCSP_MESSAGE(auxCSPFailReason);
					//hiIntegrationStatesDAO.setCSP_MESSAGE(message.getRequestStatusMessage().getCSPFailReason());
					//hi1IntMsgDao.setCSP_MESSAGE(message.getRequestStatusMessage().getCSPFailReason());
				}
				
				if (message.getRequestStatusMessage().getMCStatus() != null){
					CustomMcStatusDAO customMcStatusDAO = new CustomMcStatusDAO();
					query = customMcStatusDAO.getSelectFromValue(message.getRequestStatusMessage().getMCStatus().intValue());
					McStatusBean mcStatusBean = (McStatusBean) customMcStatusDAO.getBeanObject(query, 0);
					hiIntegrationStatesDAO.setMC_STATUS_ID(mcStatusBean.getMC_STATUS_ID());
				}
				if (message.getRequestStatusMessage().getMCFailReason() != null){
					// Al haber problemas con las comillas dobles, las reemplazamos por su escape en HTML
					auxMCFailReason = message.getRequestStatusMessage().getMCFailReason().replace("\"", "&quot;");
					hiIntegrationStatesDAO.setMC_MESSAGE(auxMCFailReason);
					hi1IntMsgDao.setMC_MESSAGE(auxMCFailReason);
					//hiIntegrationStatesDAO.setMC_MESSAGE(message.getRequestStatusMessage().getMCFailReason());
					//hi1IntMsgDao.setMC_MESSAGE(message.getRequestStatusMessage().getMCFailReason());
				}
				
				if (message.getRequestStatusMessage().getWMSStatus() != null){
					CustomWmsStatusDAO customWmsStatusDAO = new CustomWmsStatusDAO();
					query = customWmsStatusDAO.getSelectFromValue(message.getRequestStatusMessage().getWMSStatus().intValue());
					WmsStatusBean wmsStatusBean = (WmsStatusBean) customWmsStatusDAO.getBeanObject(query, 0);
					hiIntegrationStatesDAO.setWMS_STATUS_ID(wmsStatusBean.getWMS_STATUS_ID());
				}
				if (message.getRequestStatusMessage().getWMSFailReason() != null){
					// Al haber problemas con las comillas dobles, las reemplazamos por su escape en HTML
					auxWMSFailReason = message.getRequestStatusMessage().getWMSFailReason().replace("\"", "&quot;");
					hiIntegrationStatesDAO.setWMS_MESSAGE(auxWMSFailReason);
					hi1IntMsgDao.setWMS_MESSAGE(auxWMSFailReason);
					//hiIntegrationStatesDAO.setWMS_MESSAGE(message.getRequestStatusMessage().getWMSFailReason());
					//hi1IntMsgDao.setWMS_MESSAGE(message.getRequestStatusMessage().getWMSFailReason());
				}
				if(numRegHi1IntMsg==0){
					hi1IntMsgDao.setREQUEST_INTEGRATION_ID(hiRequestId);
					hi1IntMsgDao.insert(null, 0);
				}else{
					hi1IntMsgDao.update(null, 0);
				}
				hiIntegrationStatesDAO.setINTEGRATION_STATE_FILENAME(fileName);
				hiIntegrationStatesDAO.insert(null, 0);
				
				if (moduleId == Constants.ILC_MODULE){
					IntegrationMgr integrationMgr = new IntegrationMgr();
					integrationMgr.updateHi1Requests(hiIntegrationStatesDAO);
					//Actualizamos el estado de la respuesta
					ResponsesApiMgr responsesApiMgr = new ResponsesApiMgr();
					responsesApiMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.STATE_UPDATED_API);
					//Actualizamos el historico
					new HistoricalFlowStateApiMgr().updateHistoricalStatusForApi(new CustomResponsesApiDAO().getElementByFilename(fileName).getHI_REQUEST_PK_ID(), ResponseProcessStateConstants.STATE_UPDATED_API,"",fileName,moduleId);
				}
				else{
					//TODO actualizar estado en sentRequests
				}
				validationProcess = Constants.RDHI_REQUEST_RESPONSE_OK;
			}
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		infoLog("El fichero se ha procesado con respuesta "+validationProcess);
		return validationProcess;
	}
}
