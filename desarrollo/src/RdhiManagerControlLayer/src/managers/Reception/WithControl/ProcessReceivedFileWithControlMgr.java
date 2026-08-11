package managers.Reception.WithControl;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiSQLConnectionException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.PathItem;
import generatedClasses.RetainedDataMessage;
import managers.FilePathMgr;

import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.constants.XmlFileConstants;
import utilities.manager.AbstractMgr;

public class ProcessReceivedFileWithControlMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encarga de llamar al manager correspondiente, dependiendo del tipo de xml recibido.
	 * Se encarga de mover el xml a la carpeta correspondiente, despues de procesarlo
	 * 
	 * @param sourceXmlPath
	 * @param message
	 * @throws RdhiXmlTechnicalErrorException
	 * @throws RdhiManagerException
	 * @throws RdhiDAOException 
	 */
	public void processReceivedFile(String sourceXmlPath, RetainedDataMessage message, PathItem pItems) throws RdhiSQLConnectionException,RdhiXmlTechnicalErrorException, RdhiManagerException, RdhiDAOException
	{
		//Leemos del properties el valor de la organizacion para diferenciar los casos
		String processResponse = "";
		
		infoLog("Procesando xml "+sourceXmlPath+" recibido...");
		
		try {
			FilePathMgr fPathMgr = new FilePathMgr();
			//Obtenemos el sufijo del fichero para saber de que tipo es, asi como otros valores de interes a partir del nombre del fichero
			String xmlType = sourceXmlPath.substring(sourceXmlPath.lastIndexOf("_"),sourceXmlPath.lastIndexOf("."))+"."+Constants.XML_EXTENSION;
			infoLog("El xml recibido es de tipo: "+xmlType);
			
			//En funcion del tipo de fichero XML llamamos a un Manager o a otro pasando como parametro el retainedDataMessage
			if(XmlFileConstants.RDHI_SUFFIX_REQUEST_ACKNOWLEDGEMENT_FILE.equals(xmlType))
			{
				RequestAcknowledgementWithControlMgr requestAcknowledgementWithControlMgr = new RequestAcknowledgementWithControlMgr();
				processResponse = requestAcknowledgementWithControlMgr.processReceivedRequestAcknowledgement(message,FilenameUtils.getName(sourceXmlPath));
				
				if(Constants.RDHI_REQUEST_RESPONSE_OK.equalsIgnoreCase(processResponse))
				{
					//Todo el proceso ha terminado de forma correcta
    				Utiles.log.infoLog("XML procesado correctamente");
    				Utiles.log.infoLog("Movemos el xml "+sourceXmlPath+" al directorio de xmls procesados");
    				new ResponsesWithControlMgr().updateResponseProcessState(FilenameUtils.getName(sourceXmlPath), ResponseProcessStateConstants.XML_PROCESSED);

    				fPathMgr.moveXmlToProcessedDir(sourceXmlPath, pItems);
				}
				else
				{
					//Lanzamos esta excepción para que informe en errorLog del error durante el procesado del fichero y lo mueva a la carpeta de error
					throw new RdhiManagerException("Se ha producido un error procesando el XML "+FilenameUtils.getName(sourceXmlPath)+", lo movemos a la carpeta de error");
				}
			}
			else if(XmlFileConstants.RDHI_SUFFIX_RESPONSE_MESSAGE_FILE.equals(xmlType))	
			{
				ResponseMessageWithControlMgr responseMessageWithControlMgr = new ResponseMessageWithControlMgr();
				processResponse = responseMessageWithControlMgr.processReceivedResponseMessage(FilenameUtils.getName(sourceXmlPath), message);
				
				//processResponse path hasta el fichero generado
				if(!Constants.RDHI_REQUEST_RESPONSE_FAIL.equalsIgnoreCase(processResponse))
				{
    			 	//Movemos el xml al directorio PteResultados para q se dispare el Poller que inicia el proceso de insercion en BBDD
    				Utiles.log.infoLog("XML procesado correctamente");
    				Utiles.log.infoLog("Movemos el xml "+sourceXmlPath+" al directorio de xmls PteResultados");

    				fPathMgr.moveXmlToPendingResultsDir(sourceXmlPath, pItems);
				}
				else
				{
					//Lanzamos esta excepción para que informe en errorLog del error durante el procesado del fichero y lo mueva a la carpeta de error
					throw new RdhiManagerException("Se ha producido un error procesando el XML "+FilenameUtils.getName(sourceXmlPath)+", lo movemos a la carpeta de error");
				}
			}
			else if(XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE.equals(xmlType))	
			{
				ReceivedErrorMessageWithControlMgr errorMessageMgr = new ReceivedErrorMessageWithControlMgr();
				processResponse = errorMessageMgr.processReceivedErrorMessage(message,FilenameUtils.getName(sourceXmlPath));
				
				if(Constants.RDHI_REQUEST_RESPONSE_OK.equalsIgnoreCase(processResponse))
				{
					//Todo el proceso ha terminado de forma correcta
    				Utiles.log.infoLog("XML procesado correctamente");
    				Utiles.log.infoLog("Movemos el xml "+sourceXmlPath+" al directorio de xmls procesados");
    				new ResponsesWithControlMgr().updateResponseProcessState(FilenameUtils.getName(sourceXmlPath), ResponseProcessStateConstants.XML_PROCESSED);

    				fPathMgr.moveXmlToProcessedDir(sourceXmlPath, pItems);
				}
				else
				{
					//Lanzamos esta excepción para que informe en errorLog del error durante el procesado del fichero y lo mueva a la carpeta de error
					throw new RdhiManagerException("Se ha producido un error procesando el XML "+FilenameUtils.getName(sourceXmlPath)+", lo movemos a la carpeta de error");
				}
			}
			else if(XmlFileConstants.RDHI_SUFFIX_CANCEL_ACKNOWLEDGEMENT_FILE.equals(xmlType))	
			{
				CancelAcknowledgementWithControlMgr cancelAcknowledgementWithControlMgr = new CancelAcknowledgementWithControlMgr();
				processResponse = cancelAcknowledgementWithControlMgr.processReceivedCancelAcknowledgement(message,FilenameUtils.getName(sourceXmlPath));
				
				if(Constants.RDHI_REQUEST_RESPONSE_OK.equalsIgnoreCase(processResponse))
				{
					//Todo el proceso ha terminado de forma correcta
    				Utiles.log.infoLog("XML procesado correctamente");
    				Utiles.log.infoLog("Movemos el xml "+sourceXmlPath+" al directorio de xmls procesados");
    				new ResponsesWithControlMgr().updateResponseProcessState(FilenameUtils.getName(sourceXmlPath), ResponseProcessStateConstants.XML_PROCESSED);

    				fPathMgr.moveXmlToProcessedDir(sourceXmlPath, pItems);
				}
				else
				{
					//Lanzamos esta excepción para que informe en errorLog del error durante el procesado del fichero y lo mueva a la carpeta de error
					throw new RdhiManagerException("Se ha producido un error procesando el XML "+FilenameUtils.getName(sourceXmlPath)+", lo movemos a la carpeta de error");
				}
			}
			else if(XmlFileConstants.RDHI_SUFFIX_STATUS_MESSAGE_FILE.equals(xmlType))	
			{
				StatusMessageWithControlMgr statusMessageWithControlMgr = new StatusMessageWithControlMgr();
				processResponse = statusMessageWithControlMgr.processReceivedStatusMessage(message,FilenameUtils.getName(sourceXmlPath));
				
				if(Constants.RDHI_REQUEST_RESPONSE_OK.equalsIgnoreCase(processResponse))
				{
					//Todo el proceso ha terminado de forma correcta
    				Utiles.log.infoLog("XML procesado correctamente");
    				Utiles.log.infoLog("Movemos el xml "+sourceXmlPath+" al directorio de xmls procesados");
    				new ResponsesWithControlMgr().updateResponseProcessState(FilenameUtils.getName(sourceXmlPath), ResponseProcessStateConstants.XML_PROCESSED);

    				fPathMgr.moveXmlToProcessedDir(sourceXmlPath, pItems);
				}
				else
				{
					//Lanzamos esta excepción para que informe en errorLog del error durante el procesado del fichero y lo mueva a la carpeta de error
					throw new RdhiManagerException("Se ha producido un error procesando el XML "+FilenameUtils.getName(sourceXmlPath)+", lo movemos a la carpeta de error");
				}
			}
		} catch (RdhiXmlTechnicalErrorException e) {
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			errorLog("Error procesando la respuesta: "+e.getMessage(), e);
			throw e;
		} catch (RdhiManagerException e) {
			errorLog("Error procesando la respuesta: "+e.getMessage(), e);
			throw e;
		} catch(RdhiSQLConnectionException e){
			errorLog("Error procesando la respuesta: "+e.getMessage(), e);
			throw e;
	   	} catch (RdhiDAOException e) {
	   		errorLog("Error procesando la respuesta: "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog("Error procesando la respuesta: "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}