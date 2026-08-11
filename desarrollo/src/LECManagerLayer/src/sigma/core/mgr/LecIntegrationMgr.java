package sigma.core.mgr;

import exceptions.RdhiManagerException;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import hibernateLecDaos.Lc003RequestsDAO;
import managers.xml.LecErrorMsgMgr;
import utilities.constants.Constants;
import utilities.constants.DBConstants;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.XmlFileConstants;
import utilities.manager.AbstractMgr;

public class LecIntegrationMgr extends AbstractMgr{

	/**
	 * Actalizamos el flowState de la petición padre
	 * @param reqNumber
	 * @param futureState
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public String modifyFlowStatePetition(/*String reqNumber*/RetainedDataHeader retainedDataHeader, int newState , String fileName) throws Exception 
	{
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		try {
		String reqNumber = retainedDataHeader.getRequestID().getRequestNumber();
		//Recuperamos los datos de la peticion
		Lc003RequestsDAO lc003Dao = getLC003DaoFromReqNumber(reqNumber);
			
		if(!isflowStateChangeCorrect((int) lc003Dao.getLC003_FLOW_STATE_ID(), newState)) {
			LecErrorMsgMgr errorMsgMgr = new LecErrorMsgMgr();	
			errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, ErrorMessageConstants.RDHI_ERROR_CODE_07, "Error al procesar la petición, se ha intentado hacer un cambio de estado inválido" , fileName);
		}else {
			//Lc003RequestsDAO lc003Dao = getLC003DaoFromReqNumber(reqNumber);
			//Actualizamos el estado de la petición
			lc003Dao.setLC003_FLOW_STATE_ID(newState);
			lc003Dao.updateData();
			infoLog("Se ha actualizado el estado de la petición "+reqNumber+" al estado "+newState+".");
		}
		
		validationProcess = Constants.RDHI_REQUEST_RESPONSE_OK;
		return validationProcess;
		
		}catch(Exception e) {
			infoErrorLog("Error al actualizar el flowState de la petición padre: " + e.getMessage());
			throw e;
		}
	}
	
	
	/**
	 * Comprobamos si el cambio de estado a realizar en la petición es correcto.
	 * @param current_state
	 * @param future_state
	 * @return
	 */
	private boolean isflowStateChangeCorrect(int current_state, int future_state){
		switch(current_state){
			case Constants.DRAFT_STATE:
				if(future_state == Constants.SENT_STATE){
					return true;
				}
				break;
			case Constants.SENT_STATE:
				if(future_state == Constants.ACTIVE_STATE || future_state == Constants.CLOSED_ERROR_STATE){
					return true;
				}
				break;
			case Constants.ACTIVE_STATE:
				if(future_state == Constants.INCOMPLETE_RESPONSE_STATE || future_state == Constants.COMPLETE_RESPONSE_STATE || future_state == Constants.CANCEL_SENT_STATE || future_state == Constants.CLOSED_REJECTED){
					return true;
				}
				break;
			case Constants.INCOMPLETE_RESPONSE_STATE:
				if(future_state ==  Constants.INCOMPLETE_RESPONSE_STATE || future_state == Constants.COMPLETE_RESPONSE_STATE || future_state == Constants.CANCEL_SENT_STATE || future_state == Constants.CLOSED_ERROR_STATE ){
					return true;
				}
				break;
			case Constants.COMPLETE_RESPONSE_STATE:
				if(future_state ==  Constants.CLOSED_STATE ||  future_state ==  Constants.CLOSED_ERROR_STATE ){
					return true;
				}
				break;
			case Constants.CANCEL_SENT_STATE:
				if(future_state ==  Constants.CLOSED_CANCELED_STATE ||  future_state ==  Constants.CLOSED_ERROR_STATE ){
					return true;
				}
				break;
			default:
				return false;
		}
		return false;
	}
	
	
	
	/**
	 * Método para recuperar el flowState de una petición de LECRIM
	 * @param reqNumber
	 * @return
	 * @throws Exception
	 */
	public int getFlowStatePetition(String reqNumber) throws Exception 
	{
		try {			
			Lc003RequestsDAO lc003Dao = getLC003DaoFromReqNumber(reqNumber);
			return (int) lc003Dao.getLC003_FLOW_STATE_ID();
			
		}catch(Exception e) {
			infoErrorLog("Error al recuperar el flowState de una petición de LECRIM: " + e.getMessage());
			throw e;
		}
	}
	
	
	/*
	 * TODO Mover los metodos de mapeo de Bean y DAO a un mismo Mgr, preferiblemente LecRequestMgr
	 */
	/**
	 * Método para recuerar el dao de una peticion de lecrim a partir de su requestNumber
	 * @param reqNumber
	 * @return
	 * @throws Exception
	 */
	public Lc003RequestsDAO getLC003DaoFromReqNumber(String reqNumber) throws Exception {
		try {
			
			Lc003RequestsDAO lc003Dao = new Lc003RequestsDAO(DBConstants.DB_CONNECTION_LEC);
			//Lc003RequestsDAO lc003Dao = new Lc003RequestsDAO(DBConstants.DB_CONNECTION_RDHI);
			String query = "SELECT * FROM LC003_REQUESTS WHERE LC003_LEC_NUMBER = '" +reqNumber+"'";
			lc003Dao = (Lc003RequestsDAO) lc003Dao.selectObjectFromDAO(query, lc003Dao);
			return lc003Dao;
			
		}catch(Exception e) {
			infoErrorLog("Error al recuperar el dao de una petición de LECRIM a partir de " + reqNumber + " : " + e.getMessage());
			throw e;
		}
	}
	
//	
//	public boolean fileAckExists() throws Exception{
//		boolean exists = true;
//		
//		return exists;
//	}
	
	
	/****************OBTENEMOS EL NOMBRE DEL FICHERO A GENERAR EN FUNCION DEL DATAMESAGE Y SU TIPO***/
	
	/**
	 * Método para obtener el nombre del fichero de respuesta a generar a partir de su tipo y el contenido del dataMessage
	 * @param rdm
	 * @return
	 */
	//public static String getFileNameByRetainedDataMessage(RetainedDataMessage rdm){
	public static String getFileNameByRetainedDataMsg(RetainedDataMessage rdm){
		String fileName = "";
		String requestNumber = rdm.getRetainedDataHeader().getRequestID().getRequestNumber();
		String time = rdm.getRetainedDataHeader().getTimeStamp().substring(0,14);
		
		if (rdm.getRetainedDataPayload().getCancelMessage()!=null)
			fileName = requestNumber+"_"+time+XmlFileConstants.RDHI_SUFFIX_CANCEL_MESSAGE_FILE;
		else if (rdm.getRetainedDataPayload().getGetStatusMessage()!=null)
			fileName = requestNumber+"_"+time+XmlFileConstants.RDHI_SUFFIX_GETSTATUS_MESSAGE_FILE;
		else if (rdm.getRetainedDataPayload().getErrorMessage()!=null && rdm.getRetainedDataHeader().getRequestID().getRequestNumber() == null)
			//Este caso es exclusivo del Error Tipo 5.
			fileName = requestNumber+"_"+rdm.getRetainedDataHeader().getCSPID()+"_RXXXX_XXXXXX_XX_"+time+XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE;
		else if (rdm.getRetainedDataPayload().getErrorMessage()!=null)
			fileName = requestNumber+"_"+time+XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE;
		else if (rdm.getRetainedDataPayload().getResponseAcknowledgement()!=null)
			fileName = requestNumber+"_"+time+XmlFileConstants.RDHI_SUFFIX_RESPONSE_ACKNOWLEDGEMENT_FILE;
		else
			fileName = requestNumber+"_"+time+XmlFileConstants.RDHI_SUFFIX_REQUEST_MESSAGE_FILE;
		
		return fileName;
	}
}
