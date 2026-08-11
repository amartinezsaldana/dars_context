package es.dars.sigma.lecrim.interfaces.implement;

import org.apache.commons.io.FilenameUtils;

import es.dars.sigma.generic.interfaces.ResponseFileTypeInterface;
import es.dars.sigma.lecrim.managers.LecrimResponseManager;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.PathItem;
import generatedClasses.CancelAcknowledgement;
import generatedClasses.RequestAcknowledgement;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import managers.xml.LecErrorMsgMgr;
import sigma.core.mgr.LecFilePathMgr;
import sigma.core.mgr.LecIntegrationMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.constants.ResponsesTypeConstants;

/**
 * Clase para la implementación del procesamiento de ficheros de respuesta tipo
 * RSP
 * 
 * @author
 *
 */
public class LecResponseCancelFileImpl implements ResponseFileTypeInterface {

	@Override
	public void processDataFile(String sourceXmlPath, RetainedDataMessage message, PathItem pItems)
			throws RdhiDAOException, HistoricalException, RdhiXmlTechnicalErrorException, Exception {

		// Actualizamos en BBDD el tipo de fichero de respuesta recibido
		LecrimResponseManager lecResponseMgr = new LecrimResponseManager();
		lecResponseMgr.updateResponseFileTypeAfterValidation(ResponsesTypeConstants.CANCEL_ACKNOWLEDGEMENT_FILE_ID,
				FilenameUtils.getName(sourceXmlPath));

		LecFilePathMgr fPathMgr = new LecFilePathMgr();
		String processResponse = processReceivedCancelRequest(message, FilenameUtils.getName(sourceXmlPath));

		if (Constants.RDHI_REQUEST_RESPONSE_OK.equalsIgnoreCase(processResponse)) {
			// Todo el proceso ha terminado de forma correcta
			Utiles.log.infoLog("Cancel XML procesado correctamente");
			Utiles.log.infoLog("Movemos el xml " + sourceXmlPath + " al directorio de xmls procesados");

			LecrimResponseManager lecReqMgr = new LecrimResponseManager();
			lecReqMgr.updateResponseProcessState(FilenameUtils.getName(sourceXmlPath),
					ResponseProcessStateConstants.XML_PROCESSED);

			// Movemos el fichero a pendiente de resultados
			fPathMgr.moveXmlToProcessedDir(sourceXmlPath, pItems);
		} else {
			// Lanzamos esta excepción para que informe en errorLog del error durante el
			// procesado del fichero y lo mueva a la carpeta de error
			throw new Exception("Se ha producido un error procesando el XML " + FilenameUtils.getName(sourceXmlPath)
					+ ", lo movemos a la carpeta de error");
		}

	}

	/**
	 * Metodo para procesar un cancelMsg recibido
	 * 
	 * @param retainedDataMessage
	 * @throws Exception
	 */
	private String processReceivedCancelRequest(RetainedDataMessage retainedDataMessage, String fileName)
			throws Exception {
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;

		try {
			Utiles.log.infoLog("Procesando fichero recibido de tipo CancelAcknowledgement...");

			// Obtenemos cada uno de los bloques del XML recibido
			RetainedDataHeader retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
			String requestNumber = retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber();
			// Validacion de que nos haya llegado un CancelAck.
			CancelAcknowledgement cancelAcknowledgement = (retainedDataMessage == null
					|| retainedDataMessage.getRetainedDataPayload() == null
					|| retainedDataMessage.getRetainedDataPayload().getCancelAcknowledgement() == null ? null
							: retainedDataMessage.getRetainedDataPayload().getCancelAcknowledgement());
			if (cancelAcknowledgement == null) {
				LecErrorMsgMgr errorMsgMgr = new LecErrorMsgMgr();

				errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "CancelAcknowledgement",
						ErrorMessageConstants.RDHI_ERROR_CODE_05, fileName);
				throw new RdhiXmlTechnicalErrorException("La respuesta no contiene un elemento CancelAcknowledgement");
			}

			Utiles.log.infoLog("Modificamos el estado de la petición a cerrado tras recibir el cancel");
			LecIntegrationMgr integrationWithControlMgr = new LecIntegrationMgr();
			// validationProcess
			// =integrationWithControlMgr.modifyFlowStatePetition(requestNumber,
			// Constants.CLOSED_CANCELED_STATE, fileName);
			validationProcess = integrationWithControlMgr.modifyFlowStatePetition(retainedDataHeader,
					Constants.CLOSED_CANCELED_STATE, fileName);
			return validationProcess;
		}

		// Lanzamos el error tecnico
		catch (RdhiXmlTechnicalErrorException e) {
			Utiles.log.infoErrorLog("Error en clase " + this.getClass()
					+ " de LECRIM al procesar un RequestAcknowledgement. La respuesta no contiene un elemento RequestAcknowledgement: "
					+ e.getMessage());
			throw e;
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error en clase " + this.getClass()
					+ " al procesar RequestAcknowledgement recibido: " + e.getMessage());
			// Generamos una excepcion. En la capa superior se copiara el xml a la carpeta
			// "Error"
			throw e;
		}
	}
}
