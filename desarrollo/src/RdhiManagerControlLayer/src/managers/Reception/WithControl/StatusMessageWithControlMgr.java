package managers.Reception.WithControl;

import managers.GetStatusRequestsMgr;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import generatedClasses.SignatureType;
import generatedClasses.StatusMessage;

public class StatusMessageWithControlMgr extends AbstractMgr {
	
	/**
	 * Metodo para procesar un statusMessage recibido
	 * @param retainedDataMessage
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException 
	 */
	public String processReceivedStatusMessage(RetainedDataMessage retainedDataMessage, String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		infoLog("Procesando fichero recibido de tipo StatusMessage...");
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		
		try
		{
			//Obtenemos cada uno de los bloques del XML recibido
			//String rdHeaderId = retainedDataMessage.getRdHeaderId();
			RetainedDataHeader retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
			RetainedDataPayload retainedDataPayload = retainedDataMessage.getRetainedDataPayload();
			SignatureType signatureType = retainedDataMessage.getSignature();
			
			//DATOS DEL PAYLOAD
			StatusMessage statusMessage = retainedDataPayload.getStatusMessage();

			infoLog("Modificamos el estado de la petición a Activa");
			
			//Actualizamos el estado en BBDD en funcion del RequestStatus recibido.
			GetStatusRequestsMgr getStatusRequestsMgr = new GetStatusRequestsMgr();
			
			if(statusMessage.getStatusResponse().getRequestStatus().getDelivered() != null){
				getStatusRequestsMgr.updateStatus(retainedDataHeader, Constants.RESPONSE_STATUS_ID_IN_DELIVERY, fileName);
			} else if (statusMessage.getStatusResponse().getRequestStatus().getInvalidRequestID() != null){
				getStatusRequestsMgr.updateStatus(retainedDataHeader, Constants.RESPONSE_STATUS_ID_INVALID_REQUEST_ID,fileName);
			} else if (statusMessage.getStatusResponse().getRequestStatus().getNotReady() != null){
				getStatusRequestsMgr.updateStatus(retainedDataHeader, Constants.RESPONSE_STATUS_ID_NOT_READY,fileName);
			} else if (statusMessage.getStatusResponse().getRequestStatus().getReady() != null){
				getStatusRequestsMgr.updateStatus(retainedDataHeader, Constants.RESPONSE_STATUS_ID_READY,fileName);
			} else if (statusMessage.getStatusResponse().getRequestStatus().getError()!= null){
				getStatusRequestsMgr.updateStatus(retainedDataHeader, Constants.RESPONSE_STATUS_ID_ERROR,fileName);
			}
			
			//Si no se produce una excepcion, devolvemos OK
			validationProcess = Constants.RDHI_REQUEST_RESPONSE_OK;
		}
		catch (RdhiXmlTechnicalErrorException e)
		{
			errorLog("Error al procesar StatusMessage recibido",e);
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw e;
		}
		catch(RdhiManagerException e)
		{
			errorLog("Error al procesar StatusMessage recibido",e);
			throw e;
		}
		catch(Exception e)
		{
			errorLog("Error al procesar StatusMessage recibido",e);
			throw new RdhiManagerException(e.getMessage());
		}	
		
		return validationProcess;
	}
}
