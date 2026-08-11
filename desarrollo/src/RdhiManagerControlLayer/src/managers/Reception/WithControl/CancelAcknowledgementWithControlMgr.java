package managers.Reception.WithControl;

import managers.ErrorMessageMgr;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.CancelAcknowledgement;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;

public class CancelAcknowledgementWithControlMgr extends AbstractMgr {
	
	/**
	 * Metodo para procesar un CancelAck Recibido
	 * @param retainedDataMessage
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException 
	 */
	public String processReceivedCancelAcknowledgement(RetainedDataMessage retainedDataMessage, String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		infoLog("Procesando fichero recibido de tipo CancelAcknowledgement...");
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		
		try
		{
			//Obtenemos cada uno de los bloques del XML recibido
			RetainedDataHeader retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
			
			//Validacion de que nos haya llegado un CancelAck.
			CancelAcknowledgement cancelAcknowledgement = (retainedDataMessage == null || retainedDataMessage.getRetainedDataPayload() == null || retainedDataMessage.getRetainedDataPayload().getCancelAcknowledgement() == null ? null : retainedDataMessage.getRetainedDataPayload().getCancelAcknowledgement());
			if( cancelAcknowledgement == null) {
				ErrorMessageMgr errorMsgMgr = new ErrorMessageMgr();
				errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "CancelAcknowledgement", ErrorMessageConstants.RDHI_ERROR_CODE_05,fileName);

				RdhiXmlTechnicalErrorException rdhiXmlTechnicalErrorException = new RdhiXmlTechnicalErrorException("La respuesta no contiene un elemento CancelAcknowledgement");
				Utiles.logError.errorLog(CancelAcknowledgementWithControlMgr.class,"Error en clase CancelAcknowledgementWithControlMgr al procesar un CancelAcknowledgement -- La respuesta no contiene un elemento CancelAcknowledgement",rdhiXmlTechnicalErrorException);
				throw rdhiXmlTechnicalErrorException;
			}
			
			infoLog("Modificamos el estado de la petición");
			IntegrationWithControlMgr integrationWithControlMgr = new IntegrationWithControlMgr();
			validationProcess = integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader, Constants.CLOSED_CANCELED_STATE,fileName);
		}
		catch(RdhiXmlTechnicalErrorException e)
		{
			errorLog("Error al procesar CancelAcknowledgement recibido",e);
			throw e;
		}
		catch(RdhiManagerException e)
		{
			errorLog("Error al procesar CancelAcknowledgement recibido",e);
			throw e;
		}
		catch(Exception e)
		{
			errorLog("Error al procesar CancelAcknowledgement recibido",e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return validationProcess;
	}
}