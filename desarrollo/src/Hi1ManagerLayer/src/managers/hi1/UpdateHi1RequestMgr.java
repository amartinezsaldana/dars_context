package managers.hi1;

import hibernateDaos.Hi1CatalogueRequestsDAO;
import hibernateDaos.Hi1InputFieldTelephonyDAO;
import hibernateDaos.Hi1InputFieldValuesDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import managers.HistoricalFlowStateMgr;
import managers.UsersHiMgr;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;

public class UpdateHi1RequestMgr extends AbstractMgr {
	
	/**
	 * Método que mapeará los datos necesarios en el Hi1RequestsDAO para insertarlo en la BBDD.
	 * 
	 * @return
	 * @throws RdhiManagerException
	 */
	public int mapRequestDataToUpdate(HttpServletRequest req) throws RdhiManagerException {
		
		int hi1RequestPkId = 0;
		int inputFieldId = 0;
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		
		try{
			
			hi1RequestPkId = Utiles.getParameterInt(req, "hi1_request_pk_id",0);		
			
			//Cargamos los datos de la petición que vamos a editar.
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1ReqDao.select(null, 0);
			
			String startHour = Utiles.getParameter(req, "START_HOUR");
			String endHour = Utiles.getParameter(req, "END_HOUR");
			String startDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"START_DATE"), startHour);
			String endDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"END_DATE"),endHour);
				
			int priorityId = Utiles.getParameterInt(req, "HI1_PRIORITY_ID", 1);
			String comments = Utiles.getParameter(req,"commentsToCsp");
			String commentsToAdmin = Utiles.getParameter(req, "commentsToAdmin");
		
			int hi1ReqTypeId = Utiles.getParameterInt(req, "HI1_REQUEST_TYPE_ID", 0);
			
			int intCriteriaId = Utiles.getParameterInt(req, "INTERCEPTION_CRITERIA_ID");
			int networkId = Utiles.getParameterInt(req, "NETWORK_ID");
			
			int interceptionModeId = Utiles.getParameterInt(req, "INTERCEPTION_MODE_ID", 0);
			int deliveryAudioTypeId = Utiles.getParameterInt(req, "HI1_DELIVERY_AUDIO_TYPE_ID", 0);
			
			String inputFieldValue = Utiles.getParameter(req, "INPUT_FIELD_VALUE");
			int countryId = Utiles.getParameterInt(req, "countryCode");
			
			int liidFormat = Utiles.getParameterInt(req, "LIID_FORMAT");
			String hi1ManualLiid = Utiles.getParameter(req, "MANUAL_LIID");
			
			String niv = Utiles.getParameter(req, "NIV");
			
			Hi1CatalogueRequestsDAO hi1CatReqDao = new Hi1CatalogueRequestsDAO();
			hi1CatReqDao.setHI1_CATALOGUE_REQUEST_ID(hi1ReqDao.getCR_ID());
			hi1CatReqDao.select(null, 0);
			
			int oldHi1ReqTypeId = hi1CatReqDao.getINPUT_FIELD_TYPE_ID();
			
			//Obtenemos el valor de inputFieldId
			Hi1InputFieldMgr hi1InputFieldMgr = new Hi1InputFieldMgr();
			inputFieldId = hi1InputFieldMgr.updateInputFieldId(hi1ReqTypeId, intCriteriaId, countryId, inputFieldValue, oldHi1ReqTypeId, hi1CatReqDao, hi1ReqDao);
			
			if(inputFieldId != 0) {
				hi1ReqDao.setINPUT_FIELD_ID(inputFieldId);
				
				Hi1CatalogueRequestsMgr hi1ReqCatMgr = new Hi1CatalogueRequestsMgr();
				int crId = hi1ReqCatMgr.getCrId(hi1ReqDao.getHI1_FILE_TYPE_ID(), hi1ReqTypeId, intCriteriaId);
				hi1ReqDao.setCR_ID(crId);
			}
			
			
			/*Actualizamos el usuario que estaba editando la petición*/
			hi1ReqDao.setEDITING_USER_NAME("");	
			hi1ReqDao.setMODIFICATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			hi1ReqDao.setSTART_DATE(startDate);
			hi1ReqDao.setEND_DATE(endDate);
			
			hi1ReqDao.setPRIORITY_ID(priorityId);
			hi1ReqDao.setINTERCEPTION_MODE_ID(interceptionModeId);
			hi1ReqDao.setNETWORK_ID(networkId);
			hi1ReqDao.setDELIVERY_AUDIO_TYPE_ID(deliveryAudioTypeId);
			
			hi1ReqDao.setCSP_MESSAGE(comments);
			hi1ReqDao.setCOMMENTS_TO_ADMIN(commentsToAdmin);
			
			String roleName = Utiles.getParameter(req, "USER_ROLE_NAME");
			/*Actualizamos el estado de la peticion Hi1*/
			if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, roleName)){
				hi1ReqDao.setHI_STATE_ID(Constants.SEEN_BY_ADMIN);
			}else{
				hi1ReqDao.setHI_STATE_ID(Constants.SENT_TO_ADMIN);
			}
			String finalLiid = null;
			
			//Realizamos las comprobaciones sobre el formato de LIID
			switch(liidFormat) {
				case 0: finalLiid =  hi1ReqDao.getLIID(); break;
				case 1: finalLiid = hi1ReqMgr.convertToNumericLiid(hi1ReqDao.getLIID());  break;
				case 2: finalLiid = hi1ManualLiid; break;
			}
			
			hi1ReqDao.setLI_LIID_FORMAT_ID(liidFormat);
			hi1ReqDao.setFINAL_LIID(finalLiid);

			hi1ReqDao.setNIV(niv);
			
			
			//Realizamos el update del registro en la BBDD
			//hi1ReqDao.update(null, 0);
			hi1ReqMgr.updateHi1Requests(hi1ReqDao);
			
			/*Actualizamos datos del WARRANT = cspId y warrantAttachment*/
			/*Actualizamos el estado del Mandamiento,
			 si la peticion anteriormente estaba en estado Rechazado y es la única que habia, WARRANT_STATE_ ID = Pendiente,
			si la peticion estaba en estado Rechazado y no es la unica que habia, dejamos el WARRANT como esta*/
			WarrantsDAO warrDao = new WarrantsDAO();
			warrDao.setWARRANT_PK_ID(hi1ReqDao.getWARRANT_ID());
			warrDao.select(null, 0);
			
			Hi1WarrantsMgr hi1WarrantsMgr = new Hi1WarrantsMgr();
			boolean rejected = hi1WarrantsMgr.getRejectedRequests(hi1ReqDao.getWARRANT_ID());
			if (rejected == false) {
				warrDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_PENDIENTE);
			}
			warrDao.update(null, 0);
//			0002922: Error en el control de errores al confirmar una peticion HIA
			try{
				/*Actualizacion del HISTORICO*/
				HistoricalFlowStateMgr historicalFlowStateMgr = new HistoricalFlowStateMgr();
				historicalFlowStateMgr.updateHistoricalStatusForHi1ByUserAction(hi1RequestPkId, ADConstants.ACC_ROL_ILC_EDITAR_PET, "", Utiles.getParameter(req, "connectedUserName"), AuditConstants.HI1_MODULE, hi1ReqDao.getHI1_FILE_TYPE_ID());
			}catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			}
//			if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, req)){
//				historicalFlowStateMgr.updateHistoricalStatusForHi1ByUserAction(hi1RequestPkId, ADConstants.ACC_ROL_ILC_EDITAR_PET, "", UserSessionMgr.getUserName(req), AuditConstants.HI1_MODULE, hi1ReqDao.getHI1_FILE_TYPE_ID());
//			}else{
//				historicalFlowStateMgr.updateHistoricalStatusForHi1ByUserAction(hi1RequestPkId, ADConstants.ACC_ROL_ILC_EDITAR_PET, "", UserSessionMgr.getUserName(req), AuditConstants.HI1_MODULE, hi1ReqDao.getHI1_FILE_TYPE_ID());
//			}
		}		
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return hi1RequestPkId;
		
	}

}
