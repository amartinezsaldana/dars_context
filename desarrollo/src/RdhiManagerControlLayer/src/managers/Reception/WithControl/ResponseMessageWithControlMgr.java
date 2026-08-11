package managers.Reception.WithControl;

import managers.FilesWithAckMgr;
import managers.UtilitiesMgr;
import managers.XmlGenerationMgr;

import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDAOException;
import exceptions.RdhiGenerateAttachmentException;
import exceptions.RdhiGenerateExcelException;
import exceptions.RdhiManagerException;
import exceptions.RdhiSQLConnectionException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.RequestID;
import generatedClasses.ResponseStatus;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;

public class ResponseMessageWithControlMgr extends AbstractMgr {
	
	/**
	 * Metodo para procesar un ResponseMessage recibido
	 * @param retainedDataMessage
	 * @throws RdhiManagerException 
	 * @throws RdhiXmlTechnicalErrorException 
	 * @throws RdhiDAOException 
	 */
	public String processReceivedResponseMessage (String fileName, RetainedDataMessage retainedDataMessage) throws RdhiManagerException, RdhiXmlTechnicalErrorException, RdhiSQLConnectionException,RdhiDAOException
	{
		infoLog("Procesando fichero recibido de tipo ResponseMessage...");
		String processOk = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		ResponseStatus responseStatus = new ResponseStatus();
		IntegrationWithControlMgr integrationWithControlMgr = new IntegrationWithControlMgr();
		//Inicializamos a -1 para distinguirlo de los estados reales de una peticion y solo deshacer el cambio de estado si es necesario
		int currentFlowState = -1;
		RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
		ResponsesWithControlMgr responsesWithControlMgr = new ResponsesWithControlMgr();
		
		try
		{
			//Obtenemos cada uno de los bloques del XML recibido
			retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
			RetainedDataPayload retainedDataPayload = retainedDataMessage.getRetainedDataPayload();
			
			//DATOS DE LA CABECERA
			RequestID requestID = retainedDataHeader.getRequestID();
			String requestNumber = requestID.getRequestNumber();
			
			String[] requestNumberElements = requestNumber.split("_");
			String crID = requestNumberElements[2].substring(1); //Quitamos la R
			
			//Obtenemos el tipo de peticion ETSI que vamos a realizar.
			int etsiPetition = Utiles.obtainOutputTypefromCrID(crID);
			//DATOS DEL PAYLOAD
			//Siempre tiene que venir, si no falla el unmarshall. No es necesario validar
			responseStatus = retainedDataPayload.getResponseMessage().getResponseStatus();
			
			//Si el responseStatus es incomplete, pasamos el parametro a false al generar el ResponseAck
			boolean responseComplete = false;
			
			if(responseStatus.getResponseComplete() != null) {
				responseComplete = true;
			}
			else if(responseStatus.getResponseFailed() != null){
				responseComplete = true;
				//Se cambia el tipo de peticion "artificial" para las peticiones que contengan un ResponseFailed.
				etsiPetition = 98;
			}
			else if (responseStatus.getResponseUnavailable() != null){
				responseComplete = true;
				//Se cambia el tipo de peticion "artificial" para las peticiones que contengan un ResponseUnavailable.
				etsiPetition = 97;
			}
			if(etsiPetition != 98 && etsiPetition != 97 && retainedDataMessage.getRetainedDataPayload().getResponseMessage().getResponsePayload() == null) {
				//Para el caso en el caso de uso 7b Reclamación de petición finalizada.
				responseComplete = true;
				etsiPetition = 99;
			}
			//Cambio de estado debido a que actualizamos el estado de la peticion a Completa o Incompleta.
			responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.STATE_UPDATED_1);
			
			//El xls tendra el mismo nombre que el xml, sin extension
			String excelName = FilenameUtils.getBaseName(fileName);
			
			 /* 
			 * PFN: Comprobar si es necesario generar ACK en BBDD
			 * 		Generar excel
			 * 		Actualizar estado BBDD
			 */
			
			//Obtenemos el estado actual, por si tenemos que deshacer el cambio
			currentFlowState = UtilitiesMgr.selectFlowStatePetition(retainedDataHeader.getRequestID().getRequestNumber());
			
			//Si el ResponseFailed no es NULL pasaremos la peticion al FLOW STATE Cerrado Rechazado
			if(responseStatus.getResponseFailed() != null) {
				infoLog("Modificamos el estado de la petición");
				integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader, Constants.CLOSED_REJECTED,fileName);
			}
			else if(responseStatus.getResponseUnavailable() != null || responseComplete)
			{
				infoLog("Modificamos el estado de la petición");
				integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader, Constants.COMPLETE_RESPONSE_STATE,fileName);
			}
			//Si recibimos  un ResponseStatus incomplete se le da a la petición el FLOW STATE INCOMPLETE_RESPONSE_STATE
			else if(!responseComplete)
			{
				infoLog("Modificamos el estado de la petición");
				integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader, Constants.INCOMPLETE_RESPONSE_STATE,fileName);
			}
			
			//Verificar que este en la tabla de ack el fichero.
			FilesWithAckMgr filesWithAckMgr = new FilesWithAckMgr();
			String ackGenerated = "";
			//Si devuelve 0, significa que no se ha generado ACk para el xml
			if(filesWithAckMgr.fileACKExists(fileName) == 0)
			{
				//Si no esta en la tabla generamos el ACK.					
				XmlGenerationMgr xmlGenerationMgr = new XmlGenerationMgr();
				//ackGenerated -> nombre del fichero ACK generado
				ackGenerated = xmlGenerationMgr.generateResponseAcknowledgementXml(retainedDataHeader, responseComplete);
				//String ackGenerated = xmlGenerationMgr.generateResponseAcknowledgementXml(retainedDataHeader, responseComplete);
				
				//Si se produce un error al generar el ack, deshacemos el cambio de estado
				if(Constants.RDHI_REQUEST_RESPONSE_FAIL.equals(ackGenerated)){
					//Deshacemos el cambio de estado 
					if (!UtilitiesMgr.updateFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(), currentFlowState,fileName))
					{
						infoErrorLog("Error al cambiar estado de la petición "+retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber());
					}
					else
					{
						infoLog("Se ha cambiado correctamente el estado de la petición");
					}
					
					return Constants.RDHI_REQUEST_RESPONSE_FAIL;
				}
				
				//Insercion del nombre del fichero en la tabla.
				filesWithAckMgr.insertFileACK(fileName);
			}
			//Como se ha generado el ACK , se cambia el estado
			responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.ACK_GENERADO);

			//Pasamos a cerrado la peticion siempre que esté Respuesta Completa Recibida.
			if(UtilitiesMgr.selectFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber()) == Constants.COMPLETE_RESPONSE_STATE){
				//if (!UtilitiesMgr.updateFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(), Constants.CLOSED_STATE,fileName))
				if (!UtilitiesMgr.updateFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(), Constants.CLOSED_STATE,ackGenerated))
				{
					infoErrorLog("Se ha producido un error al actualizar el estado de la petición a Cerrado");
					//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
					throw new RdhiManagerException("Se ha producido un error al actualizar el estado de la petición a Cerrado");
				}
				else
				{
					infoLog("Se ha actualizado el estado de la petición "+retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber()+" a Cerrado");
				}
			}
				
			//Generamos fichero attachment , lo guardamos en local (Procesados/CSP/Nombre xml) , finalmente lo insertamos en Base de Datos de Recepcion.
			infoLog("Generando ficheros adjuntos si existen para XML " + fileName);
			AttachmentGeneratorWithControlMgr attachmentGeneratorWithControlMgr = new AttachmentGeneratorWithControlMgr();		
			attachmentGeneratorWithControlMgr.generateAttachmentsIntoPathAndInsertBD(requestNumber, fileName, retainedDataMessage.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload());
			
			//Como se han generado los adjuntos, se actualiza el estado
			responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.ATT_GENERATED);
			
			//Generamos Excel con los records de la respuesta
			infoLog("Generando fichero xls "+excelName+"...");
			byte[] excelByteArray = integrationWithControlMgr.generateExcel(excelName,fileName, retainedDataHeader.getCSPID(), etsiPetition, retainedDataMessage);
			
			//Si nos llega un array vacío porque al cliente no le interesa ver los excels vacios, no lo insertaremos en BBDD.
			if(excelByteArray.length > 0) {
				GeneratedExcelsWithControlMgr generatedExcelsWithControlMgr = new GeneratedExcelsWithControlMgr();
				generatedExcelsWithControlMgr.insertGeneratedExcel(excelName, requestNumber, excelByteArray, fileName);
			}
			//Como se ha generado el Excel, se actualiza el estado.
	        responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.EXCEL_GENERATED);	   
	        
	        processOk = Constants.RDHI_REQUEST_RESPONSE_OK;
		}
		catch(RdhiManagerException e)
		{
			errorLog("Error al procesar ResponseMessage recibido, "+e.getMessage(), e);
			throw e;
		}
		catch(RdhiCopyFileException e){
			errorLog("Error al copiar el ack generado: "+e.getMessage(), e);
			
			infoErrorLog("Cambiamos el estado de la petición a "+currentFlowState);
			if (!UtilitiesMgr.updateFlowStatePetition(retainedDataHeader.getRequestID().getRequestNumber(), currentFlowState,fileName))
				infoErrorLog("Se ha producido un error cambiando el estado de la petición");
			else
				infoErrorLog("El cambio de estado se ha realizado correctamente");
			
			throw new RdhiManagerException(e.getMessage());
	   	}
		catch(RdhiGenerateExcelException e){
			errorLog("Error al procesar ResponseMessage recibido: "+e.getMessage(), e);
			
			infoErrorLog("Cambiamos el estado de la petición a "+currentFlowState);
			if (!UtilitiesMgr.updateFlowStatePetition(retainedDataHeader.getRequestID().getRequestNumber(), currentFlowState,fileName))
				infoErrorLog("Se ha producido un error cambiando el estado de la petición");
			else
				infoErrorLog("El cambio de estado se ha realizado correctamente");
			
			throw new RdhiManagerException(e.getMessage());
	   	}
		catch(RdhiGenerateAttachmentException e){
			errorLog("Error al procesar ResponseMessage recibido: "+e.getMessage(), e);
			
			infoErrorLog("Cambiamos el estado de la petición a "+currentFlowState);
			if (!UtilitiesMgr.updateFlowStatePetition(retainedDataHeader.getRequestID().getRequestNumber(), currentFlowState,fileName))
				infoErrorLog("Se ha producido un error cambiando el estado de la petición");
			else
				infoErrorLog("El cambio de estado se ha realizado correctamente");
			
			throw new RdhiManagerException(e.getMessage());
			
		} catch (RdhiXmlTechnicalErrorException e) 
		{
			errorLog("Error al procesar ResponseMessage recibido, "+e.getMessage(), e);
			throw e;
		}
		catch (RdhiSQLConnectionException e) 
		{
			errorLog("Error al procesar ResponseMessage recibido, "+e.getMessage(), e);
			throw e;
		}
		catch (RdhiDAOException e) 
		{
			errorLog("Error al procesar ResponseMessage recibido, "+e.getMessage(), e);
			throw e;
		}
		catch(Exception e)
		{
			errorLog("Error al procesar ResponseMessage recibido, "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return processOk;
	}

}
