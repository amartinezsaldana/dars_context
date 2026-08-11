package managers;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.AdminCommentsHistoryBean;
import hibernateBeans.InputFieldTypesBean;
import hibernateBeans.SentRequestsBean;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import managers.warrantModule.WarrantsStateMgr;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import customDaos.CustomDiligenciasPreviasDAO;
import customDaos.CustomWarrantsDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones al crear una nueva peticion
 *
 **/

public class NewRequestMgr extends AbstractMgr {
	

	/**
	 * Metodo que guarda en base de datos una nueva peticion
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
public int saveNewRequest(HttpServletRequest req) throws RdhiManagerException {
	
	int sentRequestId = 0;
	String connectedUserName = null;
	String codGrupo = "";
	String userRoleName = "";
	
	try
	{
		SentRequestsMgr sentReqMgr = new SentRequestsMgr();
		JSONArray auxJsonArray = new JSONArray();
		auxJsonArray.add(Utiles.getParameter(req, "dataJson"));
		JSONObject jsonSentRequestData = auxJsonArray.getJSONObject(0);
		
		int input_field_type = jsonSentRequestData.getInt("INPUT_FIELD_TYPE_ID");
		// Introducimos primero el dato aportado y luego insertamos la PREALTA segun el ID que devuelve el introducir el dato aportado
		int inputFieldId = sentReqMgr.generateInputField(jsonSentRequestData, input_field_type);
		connectedUserName=Utiles.getParameter(req, "CONNECTED_USER_NAME");
		if(connectedUserName.isEmpty() && null != UserSessionMgr.getUserName(req) && !UserSessionMgr.getUserName(req).isEmpty()){
			connectedUserName= UserSessionMgr.getUserName(req);
		}
		codGrupo=Utiles.getParameter(req, "CODIGO_GRUPO");
		if(codGrupo.isEmpty() && null != UserSessionMgr.getCodGrupo(req) && !UserSessionMgr.getCodGrupo(req).isEmpty()){
			codGrupo = UserSessionMgr.getCodGrupo(req);
		}
		userRoleName=Utiles.getParameter(req, "USER_ROLE_NAME");
		if(userRoleName.isEmpty() && null != UserSessionMgr.getUserName(req) && !UserSessionMgr.getUserName(req).isEmpty()){
			userRoleName = UserSessionMgr.getUserRoleName(req);
		}
		
		/* Recogida de Parametros del formulario */
		//En función del valor de la propery del fichero de configuración, el valor del CSP_ID lo recuperaremos del formulario simple o el complejo
		int cspId  = jsonSentRequestData.getInt("CSP_ID");
	
		int crId = jsonSentRequestData.getInt("CR_ID");
		/* A partir del crId obtenemos el InputFieldTypeId correspondiente para saber que parametro esperar y llamamos al metodo correspondiente para obtener el Bean del InputField*/
		InputFieldTypesBean inputFieldTypesbean = new InputFieldTypesBean();
		InputFieldTypesMgr inputFieldTypesMgr = new InputFieldTypesMgr();
		
		inputFieldTypesbean = inputFieldTypesMgr.searchInputFieldType(crId);
		int inputFieldTypeId = inputFieldTypesbean.getIN_FIELD_TYPE_ID();
		
		//Omision de las fechas para los tipos de peticion 21 y 22.
		String startDate = null, endDate = null;
		
		SentRequestsBean sentRequestsBean = new SentRequestsBean();
		
		if(inputFieldTypeId != 21 && inputFieldTypeId != 22){
			String startHour = jsonSentRequestData.getString("HORA_INICIO");
			String endHour = jsonSentRequestData.getString("HORA_FIN");
			startDate = Utiles.formatStringtoGeneralizedTimeRDHI(jsonSentRequestData.getString("FECHA_INICIO"), startHour);
			endDate = Utiles.formatStringtoGeneralizedTimeRDHI(jsonSentRequestData.getString("FECHA_FIN"),endHour);
			sentRequestsBean.setSTART_DATE(startDate);
			sentRequestsBean.setEND_DATE(endDate);
		}
		//Incluimos el nuevo warrantAttachmenteId
		int warrantAttachmentId = Utiles.getParameterInt(req, "WARRANT_ATTACHMENT_ID",0);
		//Ahora usaremos un campo hidden para pasarle el id del mandamiento.
		int warrantPkId = Utiles.getParameterInt(req, "WARRANT_ID_HIDDEN",0);
		String beforeRequestId = jsonSentRequestData.getString("BEFORE_REQUEST_ID");
		String deliveryPointHIA = Utiles.getParameter(req,"DELIVERY_POINT_HIA");
		String deliveryPointHIB = Utiles.getParameter(req,"DELIVERY_POINT_HIB");
		int priorityId = jsonSentRequestData.getInt("PRIORITY_ID");
		int additionalAttachmentId = Utiles.getParameterInt(req, "ADDITIONAL_ATTACHMENT_ID",0);
		String comments = Utiles.getParameter(req,"COMMENTS");
		String commentsToAdmin = Utiles.getParameter(req,"COMMENTS_TO_ADMIN");
		//Eliminamos los espacios sobrantes y sustituimos los espacios entre palabras por un único espacio.
		comments = comments.trim().replaceAll("\\s+", " ");
		commentsToAdmin = commentsToAdmin.trim().replaceAll("\\s+", " ");
		
		String niv = jsonSentRequestData.getString("NIV");
		
		AdminCommentsHistoryBean adminCommentHistory = new AdminCommentsHistoryBean();	
		
		/*INSERTAMOS LA INFORMACION DE LA DILIGENCIA PREVIA*/
		CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
		customWarrantsDAO.setWARRANT_PK_ID(warrantPkId);
		
		int diligPreviaId = customWarrantsDAO.getWarrantDiligPrevId(warrantPkId);
		sentRequestsBean.setDILIG_PREV_ID(diligPreviaId);
		
		/*Recuperamos el codigo de grupo de la diligencia previa con la que se asocia el mandamiento para insertarlo en BBDD.*/
		CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
		String diligCodGrupo = customDiligenciasPreviasDAO.getDiligPreviaCodGrupo(diligPreviaId);
		//FIXME se corregira la diligencia previa para que el valor recuperado sea el correcto
		
		/*INSERCION DEL DATA HEADER*/
		DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
		int dataHeaderId = dataHeadersMgr.insertDataHeader(cspId, warrantPkId, crId, null);
		
		//Obtenemos requestNumber generado
		DataHeadersDAO dataHeadersDao = new DataHeadersDAO();
		dataHeadersDao.setDATA_HEADER_ID(dataHeaderId);
		dataHeadersDao.select(null, 0);
		
		String rq_num = dataHeadersDao.getREQUEST_NUMBER();
//		String[] rq_num_split = rq_num.split("_");
//		int sent_req_id = Integer.parseInt(rq_num_split[3]);
		//lo ponemos a 0 para que use el trigger
		int sent_req_id = 0;
		
		sentRequestsBean.setREQUEST_NUMBER(rq_num);
		
		sentRequestsBean.setSENT_REQUEST_PK_ID(0);
		sentRequestsBean.setSENT_REQUEST_ID(sent_req_id);
		sentRequestsBean.setCR_ID(crId);
		sentRequestsBean.setINPUT_FIELD_ID(inputFieldId);
		
		sentRequestsBean.setUSER_NAME(connectedUserName);
		/*El grupo de la petición será aquel definido por la diligencia previa del mandamiento al que pertenece*/
		sentRequestsBean.setCOD_GRUPO(diligCodGrupo);
		sentRequestsBean.setCREATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
		
		//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//		int ADHNodeId = 0;
//		if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
//			ADHNodeId = Utiles.getParameterInt(req, Constants.USER_H_NODE_PK_ID);
//		}else if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_DGP)
//				|| Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_PFN)){
//			ADDBMgr adDbMgr = new ADDBMgr();
//			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(diligCodGrupo);
//			ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
//		}
		ADDBMgr adDbMgr = new ADDBMgr();
		AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(diligCodGrupo);
		int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
		sentRequestsBean.setAD_H_NODE_ID(ADHNodeId);
		
		/*Si el usuario es administrador, la petición creada pasará a estado confirmado directamente.*/
		if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, userRoleName)){
			sentRequestsBean.setRDHI_STATE(Constants.CONFIRMED); 
		}else{
			sentRequestsBean.setRDHI_STATE(Constants.SENT_TO_ADMIN);  //Estado inicial en RDHI (enviada)
		}
		sentRequestsBean.setFLOW_STATE_ID(0); //Estado inicial (borrador)
		
		sentRequestsBean.setPRIORITY_ID(priorityId);
		sentRequestsBean.setDELIVERY_POINT_HIA(deliveryPointHIA);
		sentRequestsBean.setDELIVERY_POINT_HIB(deliveryPointHIB);
		sentRequestsBean.setBEFORE_REQUEST_ID(beforeRequestId);
		sentRequestsBean.setADDITIONAL_ATTACHMENT_ID(additionalAttachmentId);
		sentRequestsBean.setDATA_HEADER_ID(dataHeaderId);
		sentRequestsBean.setRD_HEADER_ID("0.1");
		sentRequestsBean.setCOMMENTS(comments);
		sentRequestsBean.setCOMMENTS_TO_ADMIN(commentsToAdmin);
		
		//Incorporamos el adjunto del mandamiento de la peticion
		sentRequestsBean.setWARRANT_ATTACHMENT_ID(warrantAttachmentId);
		sentRequestsBean.setCO001_PROCESS_ID(0);
		
		sentRequestsBean.setNIV(niv);
		
		SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
		sentRequestId = sentRequestsMgr.insertSentRequest(sentRequestsBean);
		
		/*Guardamos el registro en el historico de la base de datos*/
		if(null!=commentsToAdmin && !commentsToAdmin.isEmpty()){
			AdminCommentsHistoryMgr adminHistoryMgr = new AdminCommentsHistoryMgr();
			
			adminCommentHistory.setCOMMENT_TEXT(commentsToAdmin);
			adminCommentHistory.setUSER_NAME(connectedUserName);
			adminCommentHistory.setSENT_REQUEST_PK_ID(sentRequestId);
			//Insertamos el registro en la BBDD
			adminHistoryMgr.insertHistoryRecord(adminCommentHistory);
		}
		
		if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, userRoleName)) {
			new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestId,Constants.CONFIRMED,AuditConstants.HIA_MODULE, sentRequestsBean.getFILENAME(),sentRequestsBean.getREQUEST_NUMBER(),connectedUserName);
		}else{
			new HistoricalFlowStateMgr().createHistoricalFSByHiState(sentRequestId,Constants.SENT_TO_ADMIN,AuditConstants.HIA_MODULE, sentRequestsBean.getFILENAME(),sentRequestsBean.getREQUEST_NUMBER(),connectedUserName);
		}

		WarrantsDAO warrantsDAO = new WarrantsDAO();
		warrantsDAO.setWARRANT_PK_ID(warrantPkId);
		warrantsDAO.select(null,0);
		//Comprobamos que el Mandamiento Judicial esté tramitado, si es así lo pasaríamos a pendiente.
		if(warrantsDAO.getWARRANT_STATE_ID() == Constants.WARRANT_STATE_TRAMITADO) {
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			warrantsMgr.updateWarrantState(warrantPkId, Constants.WARRANT_STATE_PENDIENTE);
		}
		/*Vamos a actualizar la columna WARRANT_REQUEST_TYPE_ID*/
		WarrantsStateMgr warrStateMgr = new WarrantsStateMgr();
		warrStateMgr.updateWarrantRequestTypeId(warrantPkId);
		
	
	}catch (ParamRequestException e)
	{
		errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
		throw new RdhiManagerException(e.getMessage());
	}
	catch (Exception e) 
	{
		errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
		throw new RdhiManagerException(e.getMessage());
	}
	
	return sentRequestId;
	}
}