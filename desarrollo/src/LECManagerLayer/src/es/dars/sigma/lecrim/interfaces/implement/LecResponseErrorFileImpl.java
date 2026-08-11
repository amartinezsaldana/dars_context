package es.dars.sigma.lecrim.interfaces.implement;

import org.apache.commons.io.FilenameUtils;

import es.dars.sigma.generic.interfaces.ResponseFileTypeInterface;
import es.dars.sigma.lecrim.managers.LecrimResponseManager;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.PathItem;
import generatedClasses.FurtherInformation;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import sigma.core.mgr.LecFilePathMgr;
import sigma.core.mgr.LecIntegrationMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.constants.ResponsesTypeConstants;

/**
 * Clase para la implementación del procesamiento de ficheros de respuesta tipo RSP
 * @author
 *
 */
public class LecResponseErrorFileImpl implements ResponseFileTypeInterface{

	@Override
	public void processDataFile(String sourceXmlPath, RetainedDataMessage message, PathItem pItems)
			throws RdhiDAOException, HistoricalException, RdhiXmlTechnicalErrorException, Exception{
		
		//Actualizamos en BBDD el tipo de fichero de respuesta recibido
		LecrimResponseManager lecResponseMgr = new LecrimResponseManager();
		lecResponseMgr.updateResponseFileTypeAfterValidation(ResponsesTypeConstants.ERROR_MESSAGE_FILE_ID, FilenameUtils.getName(sourceXmlPath));
		
		LecFilePathMgr fPathMgr = new LecFilePathMgr();
		String processResponse = processReceivedErrorMsg(message,FilenameUtils.getName(sourceXmlPath));
		
		if(Constants.RDHI_REQUEST_RESPONSE_OK.equalsIgnoreCase(processResponse))
		{
			//Todo el proceso ha terminado de forma correcta
			Utiles.log.infoLog("XML de error recibido procesado correctamente");
			Utiles.log.infoLog("Movemos el xml de error recibido "+sourceXmlPath+" al directorio de xmls procesados");
			
			LecrimResponseManager lecReqMgr = new LecrimResponseManager(); 
			lecReqMgr.updateResponseProcessState(FilenameUtils.getName(sourceXmlPath), ResponseProcessStateConstants.XML_PROCESSED);

			//Movemos el fichero a pendiente de resultados
			fPathMgr.moveXmlToProcessedDir(sourceXmlPath, pItems);
		}
		else
		{
			//Lanzamos esta excepción para que informe en errorLog del error durante el procesado del fichero y lo mueva a la carpeta de error
			throw new Exception("Se ha producido un error procesando el XML "+FilenameUtils.getName(sourceXmlPath)+", lo movemos a la carpeta de error");
		}
		
	}
	
	
	/**
	 * Metodo para procesar un requestAck recibido
	 * 
	 * @param retainedDataMessage
	 * @throws Exception 
	 */
	private String processReceivedErrorMsg(RetainedDataMessage retainedDataMessage, String fileName) throws Exception
	{
		Utiles.log.infoLog("Procesando fichero recibido de tipo RequestAcknowledgement...");
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		
		try
		{
			RetainedDataHeader retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
			RetainedDataPayload retainedDataPayload = retainedDataMessage.getRetainedDataPayload();
			//DATOS DEL PAYLOAD
			FurtherInformation errorMessage = retainedDataPayload.getErrorMessage();
			Utiles.log.infoLog("Modificamos el estado de la petición");
			LecIntegrationMgr integrationWithControlMgr = new LecIntegrationMgr();
			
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
			//TODO INSERTAR LA RESPUESTA DE ERROR -- POST PRUEBAS VODAFONE
			//insertNewResponseID(RECEIVED_ERROR_CONTACT_INFO, fileName, RECEIVED_ERROR_INFORMATION, RECEIVED_ERROR_TYPE_ID,);
			//validationProcess = integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader.getRequestID().getRequestNumber(), Constants.CLOSED_ERROR_STATE, fileName);
			validationProcess = integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader, Constants.CLOSED_ERROR_STATE, fileName);
			return validationProcess;	
		} 
		catch(Exception e)
		{
			Utiles.logError.errorLog(this.getClass(), "Error al procesar RequestAcknowledgement recibido"+e.getMessage() ,e);
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			//throw new RdhiManagerException(e.getMessage());
			throw e;
		}	
	}	
	
}
