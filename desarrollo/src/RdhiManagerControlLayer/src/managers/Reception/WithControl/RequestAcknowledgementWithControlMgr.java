package managers.Reception.WithControl;

import managers.ErrorMessageMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.RequestAcknowledgement;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;

public class RequestAcknowledgementWithControlMgr extends AbstractMgr {
	
	/**
	 * Metodo para procesar un requestAck recibido
	 * 
	 * @param retainedDataMessage
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException 
	 */
	public String processReceivedRequestAcknowledgement(RetainedDataMessage retainedDataMessage, String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		infoLog("Procesando fichero recibido de tipo RequestAcknowledgement...");
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		
		try
		{
			//Obtenemos cada uno de los bloques del XML recibido
			RetainedDataHeader retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
			
			//Validacion de que nos haya llegado un RequestAcknowledgement.
			RequestAcknowledgement requestAcknowledgement = (retainedDataMessage == null || retainedDataMessage.getRetainedDataPayload() == null || retainedDataMessage.getRetainedDataPayload().getRequestAcknowledgement() == null ? null : retainedDataMessage.getRetainedDataPayload().getRequestAcknowledgement());
			if( requestAcknowledgement == null) {
				ErrorMessageMgr errorMsgMgr = new ErrorMessageMgr();
				errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "RequestAcknowledgement", ErrorMessageConstants.RDHI_ERROR_CODE_05,fileName);

				RdhiXmlTechnicalErrorException rdhiXmlTechnicalErrorException = new RdhiXmlTechnicalErrorException("La respuesta no contiene un elemento RequestAcknowledgement");
				Utiles.logError.errorLog(RequestAcknowledgementWithControlMgr.class,"Error en clase RequestAcknowledgementWithControlMgr al procesar un RequestAcknowledgement -- La respuesta no contiene un elemento RequestAcknowledgement",rdhiXmlTechnicalErrorException);
				throw rdhiXmlTechnicalErrorException;
			}
			//DATOS DEL PAYLOAD
			infoLog("Modificamos el estado de la petición");
			IntegrationWithControlMgr integrationWithControlMgr = new IntegrationWithControlMgr();
			validationProcess = integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader, Constants.ACTIVE_STATE,fileName);
			
			return validationProcess;
		} 
		catch (RdhiXmlTechnicalErrorException e) 
		{
			errorLog("Error al procesar RequestAcknowledgement recibido",e);
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw e;
		} 
		catch(RdhiManagerException e)
		{
			errorLog("Error al procesar RequestAcknowledgement recibido",e);
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw e;
		}
		catch(Exception e)
		{
			errorLog("Error al procesar RequestAcknowledgement recibido",e);
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw new RdhiManagerException(e.getMessage());
		}		
	}	
}
