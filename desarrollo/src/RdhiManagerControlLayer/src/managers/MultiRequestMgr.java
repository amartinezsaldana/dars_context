package managers;

import hibernateBeans.SentRequestsBean;
import hibernateDaos.AdditionalAttachmentsDAO;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.InputFieldAddrInfDAO;
import hibernateDaos.InputFieldAuthInfDAO;
import hibernateDaos.InputFieldCoordinatesDAO;
import hibernateDaos.InputFieldIpPortDAO;
import hibernateDaos.InputFieldNamesDAO;
import hibernateDaos.InputFieldNumSerieDAO;
import hibernateDaos.InputFieldPaymentsDAO;
import hibernateDaos.InputFieldTelephonyDAO;
import hibernateDaos.InputFieldsDAO;
import hibernateDaos.SentRequestsDAO;
//import hibernateDaos.UsersDAO;
import hibernateDaos.WarrantAttachmentsDAO;

import java.io.File;
import java.util.Date;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import customDaos.CustomDataHeadersDAO;
import customDaos.CustomSentRequestsDAO;
//import customDaos.CustomUsersDAO;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;

/**
 * 
 * Manager encargado de operaciones al crear una nueva peticion
 *
 **/

public class MultiRequestMgr extends AbstractMgr {
	
	/**
	 * Método que mapeará los datos necesarios en el SentRequestBean para insertarlo en la BBDD.
	 * 
	 * @return
	 * @throws RdhiManagerException
	 */
	public SentRequestsBean mapParametersToSentRequestBeanMultiRequest(HttpServletRequest req, String newRequestCatalogId, int inputFieldTypeId,/*int warrantAttachmentId, */ CustomDataHeadersDAO customDataHeadDAO, SentRequestsDAO sentReqParentDao) throws RdhiManagerException {
		
		SentRequestsBean sentRequestsBean = new SentRequestsBean();
		String connectedUserId = null;
		int userRoleId = 0;
		String comments = "";
		try{			
			/**OBTENEMOS EL USUARIO */			
			/*if(null!= UserSessionMgr.getUserName(req) && !UserSessionMgr.getUserName(req).isEmpty()){
				connectedUserId= UserSessionMgr.getUserName(req);
				userRoleId = UserSessionMgr.getRolId(req);
			}	*/			
			
			/**GENERAMOS EL DATA HEADER */
			DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
			int dataHeaderId = dataHeadersMgr.insertDataHeader(customDataHeadDAO.getCSP_ID(), customDataHeadDAO.getWARRANT_ID(), Integer.parseInt(newRequestCatalogId), null);
			//Obtenemos requestNumber generado
			DataHeadersDAO dataHeadersDao = new DataHeadersDAO();
			dataHeadersDao.setDATA_HEADER_ID(dataHeaderId);
			dataHeadersDao.select(null, 0);
			
			//Obtenemos el sentRequestId
			String rq_num = dataHeadersDao.getREQUEST_NUMBER();
//			String[] rq_num_split = rq_num.split("_");
//			int sent_req_id = Integer.parseInt(rq_num_split[3]);
			//lo ponemos a 0 para que use el trigger
			int sent_req_id = 0;
			
			sentRequestsBean.setREQUEST_NUMBER(dataHeadersDao.getREQUEST_NUMBER());
			
			sentRequestsBean.setSENT_REQUEST_PK_ID(0);
			sentRequestsBean.setSENT_REQUEST_ID(sent_req_id);
			sentRequestsBean.setCR_ID(Integer.parseInt(newRequestCatalogId));
			
			int newInputFieldId = copiarInputField(inputFieldTypeId, sentReqParentDao.getINPUT_FIELD_ID());
			if(newInputFieldId!=0){
				sentRequestsBean.setINPUT_FIELD_ID(newInputFieldId);
			}else{ //En caso de obtener un inputFieldId que sea 0 sin que se haya producido un error durante la inserción, lanzaremos un error para no generar la petición.
				errorLog("Excepcion en la clase"+getManagerName()+": "+" El id del inputField es 0 o nulo", new RdhiManagerException("El id del inputField es 0 o nulo"));
				throw new RdhiManagerException("El id del inputField es 0 o nulo");			
			}
		
			sentRequestsBean.setUSER_NAME(connectedUserId);
			sentRequestsBean.setCOD_GRUPO(sentReqParentDao.getCOD_GRUPO());
			sentRequestsBean.setDILIG_PREV_ID(sentReqParentDao.getDILIG_PREV_ID());
			sentRequestsBean.setCREATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			/*if(UserUtil.isAdminRol(userRoleId)){
				sentRequestsBean.setRDHI_STATE(Constants.CONFIRMED); 
			}else{
				sentRequestsBean.setRDHI_STATE(Constants.SENT_TO_ADMIN);  //Estado inicial en RDHI (enviada)
			}*/
			sentRequestsBean.setFLOW_STATE_ID(0); //Estado inicial (enviada)
			//Añadimos el id del adjunto del mandamiento.
			//sentRequestsBean.setWARRANT_ATTACHMENT_ID(warrantAttachmentId);
			//sentRequestsBean.setWARRANT_ATTACHMENT_ID(sentReqParentDao.getWARRANT_ATTACHMENT_ID());
			if(sentReqParentDao.getWARRANT_ATTACHMENT_ID()!= 0){
				sentRequestsBean.setWARRANT_ATTACHMENT_ID(copyParentWarrantAttachment(sentReqParentDao.getWARRANT_ATTACHMENT_ID()));	
			}
			
			sentRequestsBean.setPRIORITY_ID(sentReqParentDao.getPRIORITY_ID());
			sentRequestsBean.setDELIVERY_POINT_HIA(sentReqParentDao.getDELIVERY_POINT_HIA());
			sentRequestsBean.setDELIVERY_POINT_HIB(sentReqParentDao.getDELIVERY_POINT_HIB());
			sentRequestsBean.setBEFORE_REQUEST_ID(sentReqParentDao.getBEFORE_REQUEST_ID());
			//sentRequestsBean.setADDITIONAL_ATTACHMENT_ID(sentReqParentDao.getADDITIONAL_ATTACHMENT_ID());
			if(sentReqParentDao.getADDITIONAL_ATTACHMENT_ID()!= 0){
				sentRequestsBean.setADDITIONAL_ATTACHMENT_ID(copyParentRequestAttachment(sentReqParentDao.getADDITIONAL_ATTACHMENT_ID()));	
			}
			sentRequestsBean.setDATA_HEADER_ID(dataHeaderId);
			sentRequestsBean.setRD_HEADER_ID("0.1");
			//TODO FCG revisar
			sentRequestsBean.setCO001_PROCESS_ID(0);
			//Eliminamos los espacios sobrantes y sustituimos los espacios entre palabras por un único espacio.
			comments = sentReqParentDao.getCOMMENTS().trim().replaceAll("\\s+", " ");
			sentRequestsBean.setCOMMENTS(comments);
			
			sentRequestsBean.setSTART_DATE(sentReqParentDao.getSTART_DATE());
			sentRequestsBean.setEND_DATE(sentReqParentDao.getEND_DATE());
			
		}		
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return sentRequestsBean;
	}
	
	/**
	 * Método que mapeará los datos necesarios en el SentRequestBean para insertarlo en la BBDD.
	 * 
	 * @return
	 * @throws RdhiManagerException
	 */
	public SentRequestsBean mapParametersToSentRequestBeanMultiRequest(HttpServletRequest req, String newRequestCatalogId, CustomDataHeadersDAO customDataHeadDAO, SentRequestsDAO sentReqParentDao, JSONObject rowDataFromGrid) throws RdhiManagerException {
		
		SentRequestsBean sentRequestsBean = new SentRequestsBean();
		SentRequestsMgr sentReqMgr = new SentRequestsMgr();
		String connectedUserId = null;
		int inputFieldId=0;
		//String codGrupo = "";
		int userRoleId = 0;
		//int warrantAttachmentId=0; 
		String comments = "";
		try{
			/**OBTENEMOS EL USUARIO */			
			/*if(null != UserSessionMgr.getUserName(req) && !UserSessionMgr.getUserName(req).isEmpty()){
				connectedUserId= UserSessionMgr.getUserName(req);
				//codGrupo = UserSessionMgr.getCodGrupo(req);
				userRoleId = UserSessionMgr.getRolId(req);
			}		*/	
			
			/**GENERAMOS EL DATA HEADER */
			DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
			int newDataHeaderId = dataHeadersMgr.insertDataHeader(customDataHeadDAO.getCSP_ID(), customDataHeadDAO.getWARRANT_ID(), Integer.parseInt(newRequestCatalogId), null);
			//Obtenemos requestNumber generado
			DataHeadersDAO dataHeadersDao = new DataHeadersDAO();
			dataHeadersDao.setDATA_HEADER_ID(newDataHeaderId);
			dataHeadersDao.select(null, 0);
			
			//Obtenemos el sentRequestId
			String rq_num = dataHeadersDao.getREQUEST_NUMBER();
			String[] rq_num_split = rq_num.split("_");
			int sent_req_id = Integer.parseInt(rq_num_split[3]);
			
			sentRequestsBean.setREQUEST_NUMBER(dataHeadersDao.getREQUEST_NUMBER());
			
			sentRequestsBean.setSENT_REQUEST_PK_ID(0);
			sentRequestsBean.setSENT_REQUEST_ID(sent_req_id);
			sentRequestsBean.setCR_ID(Integer.parseInt(newRequestCatalogId));
			
			//inFieldDataId es el id del combo de input data type (dato aportado).
			if(null!=rowDataFromGrid.get("inFieldDataId") || rowDataFromGrid.getInt("inFieldDataId")!=0){

				int inputFieldTypeId = rowDataFromGrid.getInt("inFieldDataId");
				inputFieldId = sentReqMgr.generateInputField(rowDataFromGrid, inputFieldTypeId);
			}		
			sentRequestsBean.setINPUT_FIELD_ID(inputFieldId);
			
			sentRequestsBean.setUSER_NAME(connectedUserId);
			sentRequestsBean.setCOD_GRUPO(sentReqParentDao.getCOD_GRUPO());
			sentRequestsBean.setDILIG_PREV_ID(sentReqParentDao.getDILIG_PREV_ID());
			sentRequestsBean.setCREATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			/*Si el usuario es administrador, la petición creada pasará a estado confirmado directamente.*/
			/*if(UserUtil.isAdminRol(userRoleId)){
				sentRequestsBean.setRDHI_STATE(Constants.CONFIRMED); 
			}else{
				sentRequestsBean.setRDHI_STATE(Constants.SENT_TO_ADMIN);  //Estado inicial en RDHI (enviada)
			}*/
			sentRequestsBean.setFLOW_STATE_ID(0); //Estado inicial (enviada)
			
			//Añadimos el id del adjunto del mandamiento.
			//warrantAttachmentId = rowDataFromGrid.getInt("warrantAttachmentId");
			//sentRequestsBean.setWARRANT_ATTACHMENT_ID(warrantAttachmentId);
			if(sentReqParentDao.getWARRANT_ATTACHMENT_ID()!= 0){
				sentRequestsBean.setWARRANT_ATTACHMENT_ID(copyParentWarrantAttachment(sentReqParentDao.getWARRANT_ATTACHMENT_ID()));	
			}
			
			sentRequestsBean.setPRIORITY_ID(sentReqParentDao.getPRIORITY_ID());
			sentRequestsBean.setDELIVERY_POINT_HIA(sentReqParentDao.getDELIVERY_POINT_HIA());
			sentRequestsBean.setDELIVERY_POINT_HIB(sentReqParentDao.getDELIVERY_POINT_HIB());
			sentRequestsBean.setBEFORE_REQUEST_ID(sentReqParentDao.getBEFORE_REQUEST_ID());
			if(sentReqParentDao.getADDITIONAL_ATTACHMENT_ID()!= 0){
				sentRequestsBean.setADDITIONAL_ATTACHMENT_ID(copyParentRequestAttachment(sentReqParentDao.getADDITIONAL_ATTACHMENT_ID()));	
			}				
			sentRequestsBean.setDATA_HEADER_ID(newDataHeaderId);
			sentRequestsBean.setRD_HEADER_ID("0.1");
			comments = sentReqParentDao.getCOMMENTS().trim().replaceAll("\\s+", " ");
			sentRequestsBean.setCOMMENTS(comments);
			//No se contempla que al generar peticiones a partir de otra, se pueden añadir comentarios a la misma
			//sentRequestsBean.setCOMMENTS_TO_ADMIN("");
			
			sentRequestsBean.setSTART_DATE(sentReqParentDao.getSTART_DATE());
			sentRequestsBean.setEND_DATE(sentReqParentDao.getEND_DATE());
			
		}		
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return sentRequestsBean;
	}

	
	
	/**
	 * Método para guardar múltiples peticiones en la base de datos.
	 * 
	 * @param req
	 * @throws RdhiManagerException
	 */
	public int saveMultiRequest(HttpServletRequest req) throws RdhiManagerException {

		SentRequestsBean sentRequestsBean = new SentRequestsBean();
		SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
		int sentRequestPkId = 0;
		
		try{
			String newRequestCatalogId = Utiles.getParameter(req, "newRequestCatalogId");
			int inputFieldTypeId = Utiles.getParameterInt(req, "inFieldTypeId", 0);
			int warrantAttachmentId = Utiles.getParameterInt(req, "warrantAttachmentId", 0);
			
			//Recuperamos el jsonArray que hemos pasado a js.			
			JSONArray jsonRequestData = new JSONArray();
			jsonRequestData.add(Utiles.getParameter(req, "jsonRequestData"));
			
			//Cargamos todos los datos de la cabecera de la petición padre desde el objeto correspondiente del arrayJson.
			JSONArray requestDataJsonArray= jsonRequestData.getJSONArray(0);			
			JSONObject jsonDataHeader= (JSONObject) requestDataJsonArray.getJSONObject(0).get("jsonDataHeader");
			//Convertimos el objeto json al objeto java correspondiente.
			CustomDataHeadersDAO customDataHeadDAO = (CustomDataHeadersDAO) JSONObject.toBean(jsonDataHeader, CustomDataHeadersDAO.class);
			
			//Cargamos todos los datos de la cabecera de la petición padre desde el objeto correspondiente del arrayJson.
			JSONObject jsonSentRequest=(JSONObject) requestDataJsonArray.getJSONObject(1).get("jsonSentRequest");
			//Convertimos el objeto json al objeto java correspondiente.
			SentRequestsDAO sentReqDao  = (SentRequestsDAO) JSONObject.toBean(jsonSentRequest, SentRequestsDAO.class);

			
			//Formamos el sentRequest nuevo que insertaremos en BBDD
			sentRequestsBean = mapParametersToSentRequestBeanMultiRequest(req, newRequestCatalogId, inputFieldTypeId,/* warrantAttachmentId,*/ customDataHeadDAO, sentReqDao);
			
			//Insertamos el registro en la base de datos y recuperamos su id para generar el XML
			sentRequestPkId = sentRequestsMgr.insertSentRequest(sentRequestsBean);		
			
			//Comprobamos el rol del usuario para determinar que estado inicial tendra la peticion
			String userId = String.valueOf(Utiles.getSessionAttribute(req, "userId"));
			
			/*CustomUsersDAO customUsersDao = new CustomUsersDAO();
			customUsersDao.setUSER_ID(Integer.parseInt(userId));
			UsersDAO usersDao = new UsersDAO();
			String query = customUsersDao.getSelectByUserId();
			usersDao.getBean(null, query, 0);
			
			//Insertamos en el historico
			if(usersDao.getROLE_ID() == Constants.SUPER_ADMIN || usersDao.getROLE_ID() == Constants.ADMIN) {
				new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestPkId,Constants.CONFIRMED,AuditConstants.HIA_MODULE, sentRequestsBean.getFILENAME(),sentRequestsBean.getREQUEST_NUMBER(),usersDao.getUSER_NAME());
			}else if(usersDao.getROLE_ID() == Constants.SUPERVISOR || usersDao.getROLE_ID() == Constants.OPERADOR) {
				new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestPkId,Constants.SENT_TO_ADMIN,AuditConstants.HIA_MODULE, sentRequestsBean.getFILENAME(),sentRequestsBean.getREQUEST_NUMBER(),usersDao.getUSER_NAME());
			}else {
				throw new Exception("User Role no esperado");
			}
			*/
		}catch (Exception e) {
			
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return sentRequestPkId;
	}
	
	/**
	 * Método encargado de recuperar los datos de la petición para el Grid de peticiones multiples.
	 * 
	 * @param req
	 * @return
	 */
	public String loadSentRequestsAndDataHeader(HttpServletRequest req) throws RdhiManagerException{
		
		String responseMgr = null;
		String requestNumberParent = Utiles.getParameter(req, "requestNumberParent");
		try 
		{
			
			CustomDataHeadersDAO customDataHeadDAO = new CustomDataHeadersDAO();
			String queryDataHeader = customDataHeadDAO.getSelectFromReqNumber(requestNumberParent);
			customDataHeadDAO.getBean(null, queryDataHeader, 0);
			
			//Cargamos todos los datos de la petición padre
			CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
			String queryRequest = customSentReqDao.getSelectFromRequestNumber(requestNumberParent);
			
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			sentReqDao.getBean(null, queryRequest, 0);
			
			//Pasaremos los DAOs obtenidos a un array json de 2 objetos, uno por cada clase.
			String dataHeaderStr = ObjectSerializer.BeanToJSON(customDataHeadDAO);
			String sentRequestStr = ObjectSerializer.BeanToJSON(sentReqDao);
			
			JSONObject jsonDataHeader= new JSONObject();
			jsonDataHeader.put("jsonDataHeader", dataHeaderStr);
			
			JSONObject jsonSentRequest= new JSONObject();
			jsonSentRequest.put("jsonSentRequest", sentRequestStr);

			JSONArray jsonData = new JSONArray();
			jsonData.add(jsonDataHeader);
			jsonData.add(jsonSentRequest);
			
			responseMgr = jsonData.toString();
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
	 * Método para guardar múltiples peticiones en la base de datos.
	 * 
	 * @param req
	 * @throws RdhiManagerException
	 */
	public int saveMultiRequestWithNewInputData(HttpServletRequest req) throws RdhiManagerException {

		/*SentRequestsBean sentRequestsBean = new SentRequestsBean();
		SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
		String newRequestCatalogId = Utiles.getParameter(req, "newRequestCatalogId");
		int sentRequestPkId = 0;
		
		try{

			//Recuperamos el jsonArray que hemos pasado a js.
			JSONArray auxJsonArray = new JSONArray();
			auxJsonArray.add(Utiles.getParameter(req, "rowData"));
			JSONObject rowDataFromGrid = auxJsonArray.getJSONObject(0);
			
			JSONArray jsonRequestData = new JSONArray();
			jsonRequestData.add(Utiles.getParameter(req, "jsonRequestData"));
			
			//Cargamos todos los datos de la cabecera de la petición padre desde el objeto correspondiente del arrayJson.
			JSONArray requestDataJsonArray= jsonRequestData.getJSONArray(0);			
			JSONObject jsonDataHeader= (JSONObject) requestDataJsonArray.getJSONObject(0).get("jsonDataHeader");
			//Convertimos el objeto json al objeto java correspondiente.
			CustomDataHeadersDAO customDataHeadDAO = (CustomDataHeadersDAO) JSONObject.toBean(jsonDataHeader, CustomDataHeadersDAO.class);
			
			//Cargamos todos los datos de la cabecera de la petición padre desde el objeto correspondiente del arrayJson.
			JSONObject jsonSentRequest=(JSONObject) requestDataJsonArray.getJSONObject(1).get("jsonSentRequest");
			//Convertimos el objeto json al objeto java correspondiente.
			SentRequestsDAO sentReqDao  = (SentRequestsDAO) JSONObject.toBean(jsonSentRequest, SentRequestsDAO.class);

			
			//Formamos el sentRequest nuevo que insertaremos en BBDD
			sentRequestsBean = mapParametersToSentRequestBeanMultiRequest(req, newRequestCatalogId, customDataHeadDAO, sentReqDao, rowDataFromGrid);
			
			//Insertamos el registro en la base de datos y recuperamos su id para generar el XML
			sentRequestPkId = sentRequestsMgr.insertSentRequest(sentRequestsBean);	
			
			//Comprobamos el rol del usuario para determinar que estado inicial tendra la peticion
			String userId = String.valueOf(Utiles.getSessionAttribute(req, "userId"));
			
			CustomUsersDAO customUsersDao = new CustomUsersDAO();
			customUsersDao.setUSER_ID(Integer.parseInt(userId));
			UsersDAO usersDao = new UsersDAO();
			String query = customUsersDao.getSelectByUserId();
			usersDao.getBean(null, query, 0);
			
			//Insertamos en el historico
			if(usersDao.getROLE_ID() == Constants.SUPER_ADMIN || usersDao.getROLE_ID() == Constants.ADMIN) {
				new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestPkId,Constants.CONFIRMED,AuditConstants.HIA_MODULE, sentRequestsBean.getFILENAME(),sentRequestsBean.getREQUEST_NUMBER(),usersDao.getUSER_NAME());
			}else if(usersDao.getROLE_ID() == Constants.SUPERVISOR || usersDao.getROLE_ID() == Constants.OPERADOR) {
				new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestPkId,Constants.SENT_TO_ADMIN,AuditConstants.HIA_MODULE, sentRequestsBean.getFILENAME(),sentRequestsBean.getREQUEST_NUMBER(),usersDao.getUSER_NAME());
			}else {
				throw new Exception("User Role no esperado");
			}
			
		}catch (Exception e) {
			
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return sentRequestPkId;*/
		return 0;
	}
	
	/**
	 * Método utilizado para copiar el input field de la petición padre e insertarlo en la base de datos
	 * como un input field con id diferentes pero mismos datos.
	 */
	public int copiarInputField(int inputFieldTypeId,int inputFieldId) throws RdhiManagerException{
		
		int newInputFieldId=0;
		
		try{
			switch(inputFieldTypeId){

			case 1:
			case 2:
				InputFieldTelephonyDAO inputFieldTelephonyDAO = new InputFieldTelephonyDAO();
				inputFieldTelephonyDAO.setINPUT_FIELD_TELEPHONY_ID(inputFieldId);
				inputFieldTelephonyDAO.select(null,0);
				inputFieldTelephonyDAO.setINPUT_FIELD_TELEPHONY_ID(0);
				newInputFieldId = inputFieldTelephonyDAO.insert(null, 0);
				break;
			/*INPUT FIELD SIMPLE*/
			case 3:
			case 4:
			case 5:	
			case 12:
			case 14:
			case 17:
			case 19:
			case 20:
			case 99:
				InputFieldsDAO inFieldDAO = new InputFieldsDAO();		
				
				inFieldDAO.setINPUT_FIELD_ID(inputFieldId);
				inFieldDAO.select(null, 0);
				//Una vez recuperados los datos del inputField, seteamos el id a 0, para insertar un registro duplicado pero con distinto id en BBDD.
				inFieldDAO.setINPUT_FIELD_ID(0);
				newInputFieldId = inFieldDAO.insert(null, 0);
				
				break;		
				
			/*INPUT FIELD AUTH*/	
			case 6:
			case 7:
			case 8:
			case 9:	
				InputFieldAuthInfDAO infDao = new InputFieldAuthInfDAO();
				
				infDao.setINPUT_FIELD_AUTH_INF_ID(inputFieldId);
				infDao.select(null, 0);
				infDao.setINPUT_FIELD_AUTH_INF_ID(0);
				newInputFieldId = infDao.insert(null, 0);				
				break;		
			
			/*INPUT FIELD ADDRESS INFO*/
			case 11:
			case 13:
				InputFieldAddrInfDAO inputFieldAddrInfDao = new InputFieldAddrInfDAO();
								
				inputFieldAddrInfDao.setINPUT_FIELD_ADD_INF_ID(inputFieldId);
				inputFieldAddrInfDao.select(null,0);
				inputFieldAddrInfDao.setINPUT_FIELD_ADD_INF_ID(0);
				newInputFieldId = inputFieldAddrInfDao.insert(null,0);
				break;
			
			/*INPUT FIELD NAMES*/
			case 10:
				InputFieldNamesDAO inFieldNamesDao = new InputFieldNamesDAO();
				
				inFieldNamesDao.setINPUT_FIELD_NAME_ID(inputFieldId);
				inFieldNamesDao.select(null,0);
				inFieldNamesDao.setINPUT_FIELD_NAME_ID(0);
				newInputFieldId = inFieldNamesDao.insert(null,0);
				break;
				
			/*INPUT FIELD COORDINATES*/
			case 15:				
				InputFieldCoordinatesDAO inFieldCoordinatesDao = new InputFieldCoordinatesDAO();
				
				inFieldCoordinatesDao.setINPUT_FIELD_COORD_ID(inputFieldId);
				inFieldCoordinatesDao.select(null, 0);
				inFieldCoordinatesDao.setINPUT_FIELD_COORD_ID(0);
				newInputFieldId  = inFieldCoordinatesDao.insert(null, 0);
				
				break;
			
			/*INPUT FIELD NUM_SERIE*/
			case 16:				
				InputFieldNumSerieDAO inFieldNumSerieDao = new InputFieldNumSerieDAO();
				
				inFieldNumSerieDao.setINPUT_FIELD_NUM_SERIE_ID(inputFieldId);
				inFieldNumSerieDao.select(null,0);
				inFieldNumSerieDao.setINPUT_FIELD_NUM_SERIE_ID(0);
				newInputFieldId = inFieldNumSerieDao.insert(null,0);
				break;
				
			/*INPUT FIELD IP_PORT*/
			case 18:
				InputFieldIpPortDAO inFieldIpPortDao = new InputFieldIpPortDAO();
				
				inFieldIpPortDao.setINPUT_FIELD_IP_PORT_ID(inputFieldId);
				inFieldIpPortDao.select(null, 0);
				inFieldIpPortDao.setINPUT_FIELD_IP_PORT_ID(0);
				newInputFieldId = inFieldIpPortDao.insert(null, 0);
				break;
				
				/*INPUT FIELD PAYMENT*/
			case 21:
			case 22:
				InputFieldPaymentsDAO inFieldPaymentDAO = new InputFieldPaymentsDAO();
				
				inFieldPaymentDAO.setINPUT_FIELD_PAYMENT_ID(inputFieldId);
				inFieldPaymentDAO.select(null,0);
				inFieldPaymentDAO.setINPUT_FIELD_PAYMENT_ID(0);
				newInputFieldId = inFieldPaymentDAO.insert(null,0);
									
				break;
			}
			
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return newInputFieldId;
	}
	
	public int copyParentRequestAttachment(int parentAttachmentId) throws RdhiManagerException{
		int newAttachmentId= 0;
		FileUtilities fileUtil = new FileUtilities();
		PathItem pItem = new PathItem();
		Vector<File> vFile = new Vector<File>();
		Date date = new Date();
		String newPath;
		try{
			AdditionalAttachmentsDAO addAttachmentDao = new AdditionalAttachmentsDAO();
			AdditionalAttachmentsDAO newAddAttachmentDao = new AdditionalAttachmentsDAO();
			addAttachmentDao.setADDITIONAL_ATTACHMENT_ID(parentAttachmentId);
			addAttachmentDao.select(null,0);
			
			pItem.setDate(Utiles.formatDateToMil(date));
			File newFile = fileUtil.getFileByPath(addAttachmentDao.getADDITIONAL_ATTACHMENT_PATH()+"/"+addAttachmentDao.getADDITIONAL_ATTACHMENT_FILENAME());
			vFile.add(newFile);
			newPath = fileUtil.copyFilesToPathByPathType(PathConstants.PT_HIA_ENV_ADJUNTOS_DEFECTO, vFile, pItem);
			
			newAddAttachmentDao.setADDITIONAL_ATTACHMENT_PATH(newPath);
			newAddAttachmentDao.setADDITIONAL_ATTACHMENT_FILENAME(newFile.getName());
			
			newAttachmentId = newAddAttachmentDao.insert(null, 0);
			
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return newAttachmentId;
	}
	
	/**
	 * Método para añadir a una peticion el adjunto del mandamiento igual al de la petición padre.
	 * @param parentWarrantAttachId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int copyParentWarrantAttachment(int parentWarrantAttachId) throws RdhiManagerException{
		int newWarrantAttachmentId= 0;
		FileUtilities fileUtil = new FileUtilities();
		PathItem pItem = new PathItem();
		Vector<File> vFile = new Vector<File>();
		Date date = new Date();
		String newPath;
		try{
			
			WarrantAttachmentsDAO warrantAttachDao = new WarrantAttachmentsDAO();
			WarrantAttachmentsDAO newWarrantAttachDao = new WarrantAttachmentsDAO();
			warrantAttachDao.setWARRANT_ATTACHMENT_ID(parentWarrantAttachId);
			warrantAttachDao.select(null,0);
//			AdditionalAttachmentsDAO addAttachmentDao = new AdditionalAttachmentsDAO();
//			AdditionalAttachmentsDAO newAddAttachmentDao = new AdditionalAttachmentsDAO();
//			addAttachmentDao.setADDITIONAL_ATTACHMENT_ID(parentAttachmentId);
//			addAttachmentDao.select(null,0);
			
			pItem.setDate(Utiles.formatDateToMil(date));
			//File newFile = fileUtil.getFileByPath(addAttachmentDao.getADDITIONAL_ATTACHMENT_PATH()+"/"+addAttachmentDao.getADDITIONAL_ATTACHMENT_FILENAME());
			File newFile = fileUtil.getFileByPath(warrantAttachDao.getWARRANT_ATTACHMENT_PATH()+"/"+warrantAttachDao.getWARRANT_FILENAME());
			vFile.add(newFile);
			newPath = fileUtil.copyFilesToPathByPathType(PathConstants.PT_HIA_ENV_MANDAMIENTOS_DEFECTO, vFile, pItem);
			
			newWarrantAttachDao.setWARRANT_ATTACHMENT_PATH(newPath);
			newWarrantAttachDao.setWARRANT_FILENAME(newFile.getName());
			
			newWarrantAttachmentId = newWarrantAttachDao.insert(null, 0);
			
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return newWarrantAttachmentId;
	}	
}