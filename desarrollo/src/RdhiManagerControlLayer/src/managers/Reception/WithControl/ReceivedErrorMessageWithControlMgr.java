package managers.Reception.WithControl;

import java.util.Date;

import customDaos.WithControl.CustomReceivedErrorsDAO;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.FurtherInformation;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import generatedClasses.SignatureType;

public class ReceivedErrorMessageWithControlMgr extends AbstractMgr {
	/**
	 * Metodo para procesar un ErrorMessage recibido
	 * @param retainedDataMessage
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException 
	 */
	public String processReceivedErrorMessage(RetainedDataMessage retainedDataMessage, String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		infoLog("Procesando fichero recibido de tipo ErrorMessage...");
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		
		try
		{
			//Obtenemos cada uno de los bloques del XML recibido
			String rdHeaderId = retainedDataMessage.getRdHeaderId();
			RetainedDataHeader retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
			RetainedDataPayload retainedDataPayload = retainedDataMessage.getRetainedDataPayload();
			SignatureType signatureType = retainedDataMessage.getSignature();
			
			//DATOS DEL PAYLOAD
			FurtherInformation errorMessage = retainedDataPayload.getErrorMessage();
			
			infoLog("Modificamos el estado de la petición");
			IntegrationWithControlMgr integrationWithControlMgr = new IntegrationWithControlMgr();
			
    		//Almacenar motivo en BBDD
			String RECEIVED_ERROR_CONTACT_INFO = (retainedDataPayload == null || errorMessage == null || errorMessage.getContactInformation() == null ? "" : errorMessage.getContactInformation() ); 
			String RECEIVED_ERROR_INFORMATION = (retainedDataPayload == null || errorMessage == null || errorMessage.getInformation() == null ? "" : errorMessage.getInformation() ); 
			//Nos quedamos con los 255 primeros caracteres si nos vienen más.
			if(RECEIVED_ERROR_INFORMATION != null && RECEIVED_ERROR_INFORMATION.length() > 255) {
				RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION.substring(0, 254);
			}
			int RECEIVED_ERROR_TYPE_ID = 0; 
			
			if(RECEIVED_ERROR_INFORMATION != null && RECEIVED_ERROR_INFORMATION.length() > 8) {
				String errorTypeString = RECEIVED_ERROR_INFORMATION.substring(7,8);
				if(!Utiles.esNumero(errorTypeString)) {
					Utiles.log.infoErrorLog("El formato del RECEIVED_ERROR_INFORMATION no es el especificado en la definicion. '" + errorTypeString + "' deberia ser un numero entero");
				}
				RECEIVED_ERROR_TYPE_ID = Integer.parseInt(errorTypeString);
				
			}
			//Insercion en BBDD del Error recibido.
			insertNewResponseID(RECEIVED_ERROR_CONTACT_INFO, fileName, RECEIVED_ERROR_INFORMATION, RECEIVED_ERROR_TYPE_ID,new ResponsesWithControlMgr().getResponseIdByResponseFilename(fileName));
			validationProcess = integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader, Constants.CLOSED_ERROR_STATE, fileName);
		}
		catch(RdhiXmlTechnicalErrorException e){
			errorLog("Error al procesar ErrorMessage recibido",e);
			throw e;
		}
		catch(RdhiManagerException e)
		{
			errorLog("Error al procesar ErrorMessage recibido",e);
			throw e;
		}
		catch(Exception e)
		{
			errorLog("Error al procesar ErrorMessage recibido",e);
			throw new RdhiManagerException(e.getMessage());
		}
		return validationProcess;
	} 
	/**
	 * Metodo que permite la insercion en BBDD de los errores recibidos.
	 * @param RECEIVED_ERROR_CONTACT_INFO
	 * @param RECEIVED_ERROR_FILENAME
	 * @param RECEIVED_ERROR_INFORMATION
	 * @param RECEIVED_ERROR_TYPE_ID
	 * @throws Exception 
	 */
	public void insertNewResponseID(String RECEIVED_ERROR_CONTACT_INFO,String RECEIVED_ERROR_FILENAME, String RECEIVED_ERROR_INFORMATION, int RECEIVED_ERROR_TYPE_ID , int responseId) throws Exception {
		CustomReceivedErrorsDAO customReceivedErrorsDAO = new CustomReceivedErrorsDAO();
	
		customReceivedErrorsDAO.setRESPONSE_ID(new ResponsesWithControlMgr().getResponseIdByResponseFilename(RECEIVED_ERROR_FILENAME));
		customReceivedErrorsDAO.setRECEIVED_ERROR_CONTACT_INFO(RECEIVED_ERROR_CONTACT_INFO);
		customReceivedErrorsDAO.setRECEIVED_ERROR_ERROR_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
		customReceivedErrorsDAO.setRECEIVED_ERROR_FILENAME(RECEIVED_ERROR_FILENAME);
		customReceivedErrorsDAO.setRECEIVED_ERROR_INFORMATION(RECEIVED_ERROR_INFORMATION);
		customReceivedErrorsDAO.setRECEIVED_ERROR_TYPE_ID(RECEIVED_ERROR_TYPE_ID);
		
		try {
			customReceivedErrorsDAO.insert(null,0);
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
	}
}
