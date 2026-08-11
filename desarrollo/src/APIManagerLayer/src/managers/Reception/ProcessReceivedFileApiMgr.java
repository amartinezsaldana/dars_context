package managers.Reception;

import managers.IntegrationMgr;

import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.PathItem;
import generatedAPIClasses.IntegrationDataMessage;

public class ProcessReceivedFileApiMgr extends AbstractMgr {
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
	public void processReceivedFile(String sourceXmlPath, IntegrationDataMessage message, PathItem pItems, int hiRequestId, int moduleId) throws RdhiXmlTechnicalErrorException, RdhiManagerException, RdhiDAOException
	{
		String processResponse = "";
		String fileName = FilenameUtils.getName(sourceXmlPath);
		
		infoLog("Procesando xml "+sourceXmlPath+" recibido...");
		
		try {
			RequestAcknowledgementApiMgr requestAcknowledgementApiMgr = new RequestAcknowledgementApiMgr();
			processResponse = requestAcknowledgementApiMgr.processRequestAckApi(message, fileName, hiRequestId, moduleId);
			
			if(Constants.RDHI_REQUEST_RESPONSE_OK.equalsIgnoreCase(processResponse))
			{
				//Todo el proceso ha terminado de forma correcta
				Utiles.log.infoLog("XML procesado correctamente");
				Utiles.log.infoLog("Movemos el xml "+sourceXmlPath+" al directorio de xmls procesados");
				new ResponsesApiMgr().updateResponseProcessState(FilenameUtils.getName(sourceXmlPath), ResponseProcessStateConstants.XML_API_PROCESSED);

				IntegrationMgr intMgr = new IntegrationMgr();
				intMgr.moveXmlToProcessedDir(sourceXmlPath, pItems);
			}
			else
			{
				//Lanzamos esta excepción para que informe en errorLog del error durante el procesado del fichero y lo mueva a la carpeta de error
				throw new RdhiManagerException("Se ha producido un error procesando el XML "+FilenameUtils.getName(sourceXmlPath)+", lo movemos a la carpeta de error");
			}
		} catch (Exception e) {
			errorLog("Error procesando la respuesta: "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
