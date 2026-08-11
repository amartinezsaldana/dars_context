package managers;

import hibernateBeans.AdminCommentsHistoryBean;
import hibernateBeans.InputFieldAddrInfBean;
import hibernateBeans.InputFieldAuthInfBean;
import hibernateBeans.InputFieldCoordinatesBean;
import hibernateBeans.InputFieldIpPortBean;
import hibernateBeans.InputFieldNamesBean;
import hibernateBeans.InputFieldNumSerieBean;
import hibernateBeans.InputFieldPaymentsBean;
import hibernateBeans.InputFieldTelephonyBean;
import hibernateBeans.InputFieldTypesBean;
import hibernateBeans.InputFieldsBean;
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
import hibernateDaos.WarrantsDAO;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

import javax.servlet.http.HttpServletRequest;

import managers.warrantModule.WarrantsModuleMgr;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.HistoricalFlowStateConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;

public class UpdateRequestMgr extends AbstractMgr {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	/**
	 * Método que mapeará los datos necesarios en el SentRequestBean para insertarlo en la BBDD.
	 * 
	 * @return
	 * @throws RdhiManagerException
	 */
	public String mapRequestDataToUpdate(HttpServletRequest req) throws RdhiManagerException {
		
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		CspsMgr cspsMgr = new CspsMgr();
		InputFieldTypesBean inputFieldTypesbean = new InputFieldTypesBean();
		InputFieldTypesMgr inputFieldTypesMgr = new InputFieldTypesMgr();
		AdminCommentsHistoryBean adminCommentHistory = new AdminCommentsHistoryBean();
		int inputFieldId = 0;
		String newRequestNumber="";
		String requestNumberStrToCheck;
		
		try{			
			int sentRequestPkId = Utiles.getParameterInt(req, "sent_request_pk_id",0);
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			//Cargamos los datos de la petición que vamos a editar.
			sentReqDao.setSENT_REQUEST_PK_ID(sentRequestPkId);
			sentReqDao.select(null, 0);
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantPkId);
			warrantsDAO.select(null, 0);
			
			String cspAlias = cspsMgr.getCspAliasfromCspId(warrantsDAO.getCSP_ID());
			
			int crId = Utiles.getParameterInt(req, "CR_ID");
						
			inputFieldTypesbean = inputFieldTypesMgr.searchInputFieldType(crId);
			int inputFieldTypeId = inputFieldTypesbean.getIN_FIELD_TYPE_ID();
			
			//Omision de las fechas para los tipos de peticion 21 y 22.
			String startDate = null, endDate = null;
			
			if(inputFieldTypeId != 21 && inputFieldTypeId != 22){
				String startHour = Utiles.getParameter(req, "START_HOUR");
				String endHour = Utiles.getParameter(req, "END_HOUR");
				startDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"START_DATE"), startHour);
				endDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"END_DATE"),endHour);
			}
			String beforeRequestId = Utiles.getParameter(req,"BEFORE_REQUEST_ID");
			int priorityId = Utiles.getParameterInt(req, "PRIORITY_ID", 1);	
			
			String niv = Utiles.getParameter(req,"NIV");
			
			requestNumberStrToCheck = getRequestNumberCheckString(warrantsDAO.getWARRANT_ID_XML(), cspAlias, crId , sentReqDao);
			
			/*ACTUALIZAMOS EL DATA HEADER*/
			DataHeadersMgr dataHeadMgr = new DataHeadersMgr();
			/*Generamos el nuevo requestNumber en BBDD y lo recuperamos*/
			newRequestNumber = dataHeadMgr.updatetDataHeaderWithStoreProcedure(sentReqDao.getDATA_HEADER_ID(), warrantsDAO.getCSP_ID(), warrantsDAO.getWARRANT_PK_ID(), requestNumberStrToCheck);
			
			/*Nuevo request number generado con los cambios realizados.*/
			sentReqDao.setREQUEST_NUMBER(newRequestNumber);
			
			/*Actualizamos el usuario que estaba editando la petición*/
			sentReqDao.setEDITING_USER_NAME("");		
			
			//Comprobamos si ha cambiado la petición del catalogo para hacer un inser o un update según corresponda. 
			if(sentReqDao.getCR_ID() != crId){
				inputFieldId = generateInputField(req, inputFieldTypeId, crId);
				sentReqDao.setCR_ID(crId);
				sentReqDao.setINPUT_FIELD_ID(inputFieldId);
			}else{
				editInputField(req, inputFieldTypeId, crId, sentReqDao.getINPUT_FIELD_ID());				
			}
			
			/*Actualizamos la Informacion Adicional*/
			String comments = Utiles.getParameter(req, "commentsToCsp");
			String commentsToAdmin = Utiles.getParameter(req, "commentsToAdmin");
			//Eliminamos los espacios sobrantes y sustituimos los espacios entre palabras por un único espacio.
			comments = comments.trim().replaceAll("\\s+", " ");
			commentsToAdmin = commentsToAdmin.trim().replaceAll("\\s+", " ");			
			/*Guardamos el registro en el historico de la base de datos*/
			if(null!=commentsToAdmin && !commentsToAdmin.isEmpty()){
				AdminCommentsHistoryMgr adminHistoryMgr = new AdminCommentsHistoryMgr();
				
				adminCommentHistory.setCOMMENT_TEXT(commentsToAdmin);
				adminCommentHistory.setUSER_NAME(Utiles.getParameter(req, "connectedUserName"));
				adminCommentHistory.setSENT_REQUEST_PK_ID(sentRequestPkId);
				//Insertamos el registro en la BBDD
				adminHistoryMgr.insertHistoryRecord(adminCommentHistory);
			}
			
			sentReqDao.setADDITIONAL_ATTACHMENT_ID(Utiles.getParameterInt(req, "additionalAttachmentId"));
			sentReqDao.setCOMMENTS(comments);
			sentReqDao.setCOMMENTS_TO_ADMIN(commentsToAdmin);
			
			//sentReqDao.setUSER_ID(connectedUserId);
			sentReqDao.setMODIFICATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			//Al editar una petición, esta deberá ser validada por el administrador de nuevo.	
			//BorrComent al probar lo de las acciones
			
			//Obtenemos el nombre del rol del usuario para saber si es administrador para poner la peticion en Visto por Administrador
			String roleName = Utiles.getParameter(req, "USER_ROLE_NAME"); 
			if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, roleName)){
				sentReqDao.setRDHI_STATE(Constants.SEEN_BY_ADMIN);
			}else{
				sentReqDao.setRDHI_STATE(Constants.SENT_TO_ADMIN);
			}
			sentReqDao.setFLOW_STATE_ID(0); //Estado inicial (borrador)
			sentReqDao.setPRIORITY_ID(priorityId);
			sentReqDao.setBEFORE_REQUEST_ID(beforeRequestId);
			sentReqDao.setEDITING_USER_NAME("");
			sentReqDao.setSTART_DATE(startDate);
			sentReqDao.setEND_DATE(endDate);
			sentReqDao.setNIV(niv);

			//Realizamos el update del registro en la BBDD
			sentReqDao.update(null, 0);
			
			/*Actualizamos el estado del Mandamiento,
			 si la peticion anteriormente estaba en estado Rechazado y es la única que habia, WARRANT_STATE_ ID = Pendiente,
			si la peticion estaba en estado Rechazado y no es la unica que habia, dejamos el WARRANT como esta
			HAY QUE TENER EN CUENTA SI HAY HI1_REQUESTS RECHAZADAS*/
			WarrantsModuleMgr warrantsModuleMgr = new WarrantsModuleMgr();
			boolean rejected = warrantsModuleMgr.getRejectedRequests(warrantPkId);
			if (rejected == false) {
				warrantsDAO.setWARRANT_STATE_ID(Constants.WARRANT_STATE_PENDIENTE);
				warrantsDAO.update(null, 0);
			}
//			0002922: Error en el control de errores al confirmar una peticion HIA
			try{
				//Actualizacion del historico
				HistoricalFlowStateMgr historicalFlowStateMgr = new HistoricalFlowStateMgr();
				historicalFlowStateMgr.updateHistoricalStatus(sentRequestPkId, "",HistoricalFlowStateConstants.EDITED, Utiles.getParameter(req, "connectedUserName"), AuditConstants.HIA_MODULE);
				
				if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, roleName)){
					historicalFlowStateMgr.updateHistoricalStatusByHiState(sentRequestPkId, Constants.SEEN_BY_ADMIN, Utiles.getParameter(req, "connectedUserName"), "", AuditConstants.HIA_MODULE);
				}else{
					historicalFlowStateMgr.updateHistoricalStatusByHiState(sentRequestPkId, Constants.SENT_TO_ADMIN, Utiles.getParameter(req, "connectedUserName"), "", AuditConstants.HIA_MODULE);
				}
			}catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			}
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return newRequestNumber;
		
	}

	/**
	 * Método que insertará el inputField del tipo correspondiente en la BBDD
	 * 
	 * @return inputFieldId
	 * @throws RdhiManagerException
	 */
	public int generateInputField (HttpServletRequest req, int inputFieldTypeId, int crId) throws RdhiManagerException {
	
		int inputFieldId = 0;
		try{
			switch(inputFieldTypeId){

			/*INPUT FIELD TELEPHONY*/
			case 1:
			case 2:
				InputFieldTelephonyMgr inputFieldTelephonyMgr = new InputFieldTelephonyMgr();
				InputFieldTelephonyBean inputFieldTelephonyBean = new InputFieldTelephonyBean();
				
				inputFieldTelephonyBean = inputFieldTelephonyMgr.obtainInputFieldTelephonyBean(req, inputFieldTypeId);
				inputFieldId = inputFieldTelephonyMgr.insertInputField(inputFieldTelephonyBean.getINPUT_FIELD_TYPE_ID(), inputFieldTelephonyBean.getCOUNTRY_ID(), inputFieldTelephonyBean.getINPUT_FIELD_NUMBER());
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
				InputFieldsMgr inputMgr = new InputFieldsMgr();
				InputFieldTypesMgr inputFieldTypesMgr = new InputFieldTypesMgr();
				String inputFieldValue = Utiles.getParameter(req, "inputFieldType_"+String.valueOf(inputFieldTypeId));
				String inputFieldTypeDesc = inputFieldTypesMgr.searchInputFieldType(crId).getIN_FIELD_TYPE_SHOW();
			
				inputFieldId = inputMgr.insertInputField(inputFieldTypeId,inputFieldValue,inputFieldTypeDesc);
				
				break;
			/*INPUT FIELD PAYMENT*/
			case 21:
			case 22:
				InputFieldPaymentInfMgr payMgr = new InputFieldPaymentInfMgr();
				InputFieldPaymentsBean payBean = new InputFieldPaymentsBean();
				
				String hora = Utiles.getParameter(req,"inputFieldType_"+String.valueOf(inputFieldTypeId)+"_Hora")+":00";
				payBean = payMgr.obtainInputFieldPaymentsBean(req, inputFieldTypeId);
				payBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
				payBean.setINPUT_FIELD_PAYMENT_DATE(Utiles.formatStringtoGeneralizedTimeRDHI(payBean.getINPUT_FIELD_PAYMENT_DATE(),hora));
				inputFieldId = payMgr.insertInputFieldPaymentInf(payBean);				
				break;
				
			/*INPUT FIELD AUTH*/	
			case 6:
			case 7:
			case 8:
			case 9:
				InputFieldAuthInfMgr infMgr = new InputFieldAuthInfMgr();		
				InputFieldAuthInfBean infBean = new InputFieldAuthInfBean();
				
				infBean = infMgr.obtainInputFieldAddrInfBean(req, inputFieldTypeId);
				inputFieldId = infMgr.insertInputFieldAuthInf(infBean);
				
				break;		
			
			/*INPUT FIELD ADDRESS INFO*/
			case 11:
			case 13:
				InputFieldAddrInfBean inputFieldAddrInfBean = new InputFieldAddrInfBean();
				InputFieldAddrInfMgr inputFieldAddrInfMgr = new InputFieldAddrInfMgr();			

				inputFieldAddrInfBean = inputFieldAddrInfMgr.obtainInputFieldAddrInfBean(req, inputFieldTypeId);
				inputFieldId = inputFieldAddrInfMgr.insertInputFieldAddrInf(inputFieldAddrInfBean);				
				break;
			
			/*INPUT FIELD NAMES*/
			case 10:
				InputFieldNamesBean inputFieldNamesBean = new InputFieldNamesBean();
				InputFieldNamesMgr inputFieldNamesMgr = new InputFieldNamesMgr();
				
				inputFieldNamesBean = inputFieldNamesMgr.obtainInputFieldNamesBean(req);
				inputFieldId = inputFieldNamesMgr.insertInputFieldNames(inputFieldNamesBean);
				break;
				
			/*INPUT FIELD COORDINATES*/
			case 15:				
				InputFieldCoordinatesBean inputFieldCoordinatesBean = new InputFieldCoordinatesBean();
				InputFieldCoordinatesMgr inputFieldCoordinatesMgr = new InputFieldCoordinatesMgr();
				
				inputFieldCoordinatesBean = inputFieldCoordinatesMgr.obtainInputFieldCoordinatesBean(req);
				inputFieldId = inputFieldCoordinatesMgr.insertInputFieldCoordinates(inputFieldCoordinatesBean);
				break;
			
			/*INPUT FIELD NUM_SERIE*/
			case 16:				
				InputFieldNumSerieBean inputFieldNumSerieBean = new InputFieldNumSerieBean();
				InputFieldNumSerieMgr inputFieldNumSerieMgr = new InputFieldNumSerieMgr();
				
				inputFieldNumSerieBean = inputFieldNumSerieMgr.obtainInputFieldNumSerieBean(req);
				inputFieldId = inputFieldNumSerieMgr.insertInputFieldNumSerie(inputFieldNumSerieBean);
				break;
				
			/*INPUT FIELD IP_PORT*/
			case 18:
				InputFieldIpPortBean inputFieldIpPortBean = new InputFieldIpPortBean();
				InputFieldIpPortMgr inputFieldIpPortMgr = new InputFieldIpPortMgr();
				
				inputFieldIpPortBean = inputFieldIpPortMgr.obtainInputFieldIpPortBean(req);
				inputFieldId = inputFieldIpPortMgr.insertInputFieldIpPort(inputFieldIpPortBean);
				break;	
			
			/*NO ESTRUCTURADO*/
			case 99:
				InputFieldsMgr inputNoStructMgr = new InputFieldsMgr();
				InputFieldTypesMgr inputFieldTypesNoStructMgr = new InputFieldTypesMgr();
				String inputFieldValueNoStruct = " ";
				String inputFieldTypeDescNoStruct = inputFieldTypesNoStructMgr.searchInputFieldType(crId).getIN_FIELD_TYPE_SHOW();
			
				inputFieldId = inputNoStructMgr.insertInputField(inputFieldTypeId,inputFieldValueNoStruct,inputFieldTypeDescNoStruct);
				break;
			}
			
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return inputFieldId;
}
	
	/**
	 * Método que editara el inputField de la BBDD
	 * 
	 * @param req
	 * @param inputFieldTypeId
	 * @param crId
	 * @param inputFieldId
	 * @throws RdhiManagerException
	 */
	public void editInputField (HttpServletRequest req, int inputFieldTypeId, int crId, int inputFieldId) throws RdhiManagerException {

		try{
			switch(inputFieldTypeId){
			/*INPUT FIELD TELEPHONY*/
			case 1:
			case 2:
				InputFieldTelephonyBean inputFieldTelephonyBean = new InputFieldTelephonyBean();
				InputFieldTelephonyDAO inputFieldTelephonyDAO = new InputFieldTelephonyDAO();
				
				inputFieldTelephonyBean.setCOUNTRY_ID(Utiles.getParameterInt(req, "inputFieldType_"+String.valueOf(inputFieldTypeId)+"_PhoneCode"));
				
				CountriesMgr countriesMgr = new CountriesMgr();
				String phoneCode = countriesMgr.getPhoneCode(inputFieldTelephonyBean.getCOUNTRY_ID());
				//Se le anade el prefijo.
				inputFieldTelephonyBean.setINPUT_FIELD_NUMBER(phoneCode + Utiles.getParameter(req, "inputFieldType_"+String.valueOf(inputFieldTypeId)));
				inputFieldTelephonyBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
				inputFieldTelephonyBean.setINPUT_FIELD_TELEPHONY_ID(inputFieldId);
				inputFieldTelephonyDAO.beanToODB(inputFieldTelephonyBean);
				inputFieldTelephonyDAO.update(null, 0);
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
				InputFieldTypesMgr inputFieldTypesMgr = new InputFieldTypesMgr();
				InputFieldsBean inFieldBean = new InputFieldsBean();
				InputFieldsDAO inFieldDAO = new InputFieldsDAO();		
				
				inFieldBean.setINPUT_FIELD_VALUE( Utiles.getParameter(req, "inputFieldType_"+String.valueOf(inputFieldTypeId)));
				inFieldBean.setFIELD_TYPE_DESC(inputFieldTypesMgr.searchInputFieldType(crId).getIN_FIELD_TYPE_SHOW());				
				inFieldBean.setINPUT_FIELD_ID(inputFieldId);
				inFieldBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
				
				inFieldDAO.beanToODB(inFieldBean);
				inFieldDAO.update(null, 0);
				
				break;
			/*INPUT FIELD PAYMENT*/
			case 21:
			case 22:
				InputFieldPaymentInfMgr payMgr = new InputFieldPaymentInfMgr();
				InputFieldPaymentsBean payBean = new InputFieldPaymentsBean();
				InputFieldPaymentsDAO inFieldPaymentDAO = new InputFieldPaymentsDAO();				
				
				String hora = Utiles.getParameter(req,"inputFieldType_"+String.valueOf(inputFieldTypeId)+"_Hora")+":00";
				payBean = payMgr.obtainInputFieldPaymentsBean(req, inputFieldTypeId);
				payBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
				payBean.setINPUT_FIELD_PAYMENT_DATE(Utiles.formatStringtoGeneralizedTimeRDHI(payBean.getINPUT_FIELD_PAYMENT_DATE(),hora));
				payBean.setINPUT_FIELD_PAYMENT_ID(inputFieldId);
				
				inFieldPaymentDAO.beanToODB(payBean);
				inFieldPaymentDAO.update(null, 0);							
				break;
				
			/*INPUT FIELD AUTH*/	
			case 6:
			case 7:
			case 8:
			case 9:
				InputFieldAuthInfMgr infMgr = new InputFieldAuthInfMgr();		
				InputFieldAuthInfBean infBean = new InputFieldAuthInfBean();
				InputFieldAuthInfDAO infDao = new InputFieldAuthInfDAO();
				infBean = infMgr.obtainInputFieldAddrInfBean(req, inputFieldTypeId);
				
				infDao.beanToODB(infBean);
				infDao.setINPUT_FIELD_AUTH_INF_ID(inputFieldId);
				infDao.update(null, 0);				
				break;		
			
			/*INPUT FIELD ADDRESS INFO*/
			case 11:
			case 13:
				InputFieldAddrInfBean inputFieldAddrInfBean = new InputFieldAddrInfBean();
				InputFieldAddrInfMgr inputFieldAddrInfMgr = new InputFieldAddrInfMgr();	
				InputFieldAddrInfDAO inputFieldAddrInfDao = new InputFieldAddrInfDAO();

				inputFieldAddrInfBean = inputFieldAddrInfMgr.obtainInputFieldAddrInfBean(req, inputFieldTypeId);
				inputFieldAddrInfDao.beanToODB(inputFieldAddrInfBean);
				inputFieldAddrInfDao.setINPUT_FIELD_ADD_INF_ID(inputFieldId);
				inputFieldAddrInfDao.update(null,0);
				break;
			
			/*INPUT FIELD NAMES*/
			case 10:
				InputFieldNamesBean inputFieldNamesBean = new InputFieldNamesBean();
				InputFieldNamesMgr inputFieldNamesMgr = new InputFieldNamesMgr();
				InputFieldNamesDAO inFieldNamesDao = new InputFieldNamesDAO();
				
				inputFieldNamesBean = inputFieldNamesMgr.obtainInputFieldNamesBean(req);
				inFieldNamesDao.beanToODB(inputFieldNamesBean);
				inFieldNamesDao.setINPUT_FIELD_NAME_ID(inputFieldId);
				inFieldNamesDao.update(null,0);
				break;
				
			/*INPUT FIELD COORDINATES*/
			case 15:				
				InputFieldCoordinatesBean inputFieldCoordinatesBean = new InputFieldCoordinatesBean();
				InputFieldCoordinatesMgr inputFieldCoordinatesMgr = new InputFieldCoordinatesMgr();
				InputFieldCoordinatesDAO inFieldCoordinatesDao = new InputFieldCoordinatesDAO();
				
				inputFieldCoordinatesBean = inputFieldCoordinatesMgr.obtainInputFieldCoordinatesBean(req);
				inFieldCoordinatesDao.beanToODB(inputFieldCoordinatesBean);
				inFieldCoordinatesDao.setINPUT_FIELD_COORD_ID(inputFieldId);
				inFieldCoordinatesDao.update(null, 0);
				break;
			
			/*INPUT FIELD NUM_SERIE*/
			case 16:				
				InputFieldNumSerieBean inputFieldNumSerieBean = new InputFieldNumSerieBean();
				InputFieldNumSerieMgr inputFieldNumSerieMgr = new InputFieldNumSerieMgr();
				InputFieldNumSerieDAO inFieldNumSerieDao = new InputFieldNumSerieDAO();
				
				inputFieldNumSerieBean = inputFieldNumSerieMgr.obtainInputFieldNumSerieBean(req);
				inFieldNumSerieDao.beanToODB(inputFieldNumSerieBean);
				inFieldNumSerieDao.setINPUT_FIELD_NUM_SERIE_ID(inputFieldId);
				inFieldNumSerieDao.update(null,0);
				break;
				
			/*INPUT FIELD IP_PORT*/
			case 18:
				InputFieldIpPortBean inputFieldIpPortBean = new InputFieldIpPortBean();
				InputFieldIpPortMgr inputFieldIpPortMgr = new InputFieldIpPortMgr();
				InputFieldIpPortDAO inFieldIpPortDao = new InputFieldIpPortDAO();
				
				inputFieldIpPortBean = inputFieldIpPortMgr.obtainInputFieldIpPortBean(req);
				inFieldIpPortDao.beanToODB(inputFieldIpPortBean);
				inFieldIpPortDao.setINPUT_FIELD_IP_PORT_ID(inputFieldId);
				inFieldIpPortDao.update(null, 0);
				break;	
				
				/*NO ESTRUCTURADO*/
			case 99:
				InputFieldTypesMgr inputFieldTypesNoStructMgr = new InputFieldTypesMgr();
				InputFieldsBean inFieldBeanNoStruct = new InputFieldsBean();
				InputFieldsDAO inFieldDAONoStruct = new InputFieldsDAO();	
				
				inFieldBeanNoStruct.setFIELD_TYPE_DESC(inputFieldTypesNoStructMgr.searchInputFieldType(crId).getIN_FIELD_TYPE_SHOW());
				inFieldBeanNoStruct.setINPUT_FIELD_ID(inputFieldId);
				inFieldBeanNoStruct.setINPUT_FIELD_VALUE(" ");
				inFieldBeanNoStruct.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
				
				inFieldDAONoStruct.beanToODB(inFieldBeanNoStruct);
				inFieldDAONoStruct.setINPUT_FIELD_ID(inputFieldId);
				inFieldDAONoStruct.update(null,0);				
				break;
			}
			
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
}
	
	/**
	 * Método que forma y devuelve la cadena request_number que tendremos que usar para la validación contra la BBDD.
	 * 
	 * @param warrantIdXml
	 * @param cspAlias
	 * @param crId
	 * @throws RdhiManagerException
	 */
	public String getRequestNumberCheckString(String warrantIdXml, String cspAlias, int crId, SentRequestsDAO sentRequest) throws RdhiManagerException{

		String requestNumberNew = null;
		
		try {
			CatalogueRequestsMgr catalogMgr = new CatalogueRequestsMgr();
			String requestType = catalogMgr.getRequestIdentifierfromCrId(crId);
			SimpleDateFormat sdf = new SimpleDateFormat("yy");
			String[] list = warrantIdXml.split("_");
			String organizacion = list[0];
			
			String oldRequestNumber = sentRequest.getREQUEST_NUMBER();
			String[] oldReqNumberItems = oldRequestNumber.split("_");
			/* Configuramos la zona horaria para que independientemente de la hora del servidor
			 * obtengamos la hora en España */
			sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));

			String year = sdf.format(Calendar.getInstance().getTime());
			
			/*Comprobamos si hay algun cambio */
			if(!oldReqNumberItems[0].equals(organizacion) || !oldReqNumberItems[1].equals(cspAlias) ||!oldReqNumberItems[4].equals(year) 
					|| sentRequest.getCR_ID()!= crId){
				
				requestNumberNew = organizacion+"_"+cspAlias+"_"+"R"+requestType+"_"+"%%"+"_"+year;
			}
			/*Si no se ha producido ningun cambio en los datos usaremos el requestNumber actual a la hora de hacer el update en BBDD*/
			else{
				requestNumberNew = oldRequestNumber;
			}			

		} catch (RdhiManagerException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} catch(Exception e){

		}

		return requestNumberNew;
	}	
}


