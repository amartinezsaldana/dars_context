package es.dars.sigma.lecrim.interfaces.implement;

import java.io.File;

import org.apache.commons.io.FilenameUtils;

import es.dars.sigma.generic.interfaces.ResponseFileTypeInterface;
import es.dars.sigma.lecrim.managers.LecrimResponseManager;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.PathItem;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import generatedClasses.SignatureType;
import generatedClasses.StatusMessage;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ResponsesTypeConstants;

/**
 * Clase para la implementación del procesamiento de ficheros de respuesta tipo
 * RSP
 * 
 * @author
 *
 */
public class LecResponseStatusFileImpl implements ResponseFileTypeInterface {

	@Override
	public void processDataFile(String sourceXmlPath, RetainedDataMessage message, PathItem pItems)
			throws RdhiDAOException, HistoricalException, RdhiXmlTechnicalErrorException, Exception {

		Utiles.log.infoLog("Procesando fichero recibido de tipo StatusMessage...");
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;

		try {
			// Actualizamos en BBDD el tipo de fichero de respuesta recibido
			LecrimResponseManager lecResponseMgr = new LecrimResponseManager();
			lecResponseMgr.updateResponseFileTypeAfterValidation(ResponsesTypeConstants.STATUS_MESSAGE_FILE_ID,
					FilenameUtils.getName(sourceXmlPath));

			// Obtenemos cada uno de los bloques del XML recibido
			// String rdHeaderId = retainedDataMessage.getRdHeaderId();
			RetainedDataHeader retainedDataHeader = message.getRetainedDataHeader();
			RetainedDataPayload retainedDataPayload = message.getRetainedDataPayload();
			SignatureType signatureType = message.getSignature();

			// DATOS DEL PAYLOAD
			StatusMessage statusMessage = retainedDataPayload.getStatusMessage();

			Utiles.log.infoLog("Modificamos el estado de LECRIM de la petición a Activa");

			// Actualizamos el estado en BBDD en funcion del RequestStatus recibido.
			// GetStatusRequestsMgr getStatusRequestsMgr = new GetStatusRequestsMgr();

			// if(statusMessage.getStatusResponse().getRequestStatus().getDelivered() !=
			// null){
			// getStatusRequestsMgr.updateStatus(retainedDataHeader,
			// Constants.RESPONSE_STATUS_ID_IN_DELIVERY, fileName);
			// } else if
			// (statusMessage.getStatusResponse().getRequestStatus().getInvalidRequestID()
			// != null){
			// getStatusRequestsMgr.updateStatus(retainedDataHeader,
			// Constants.RESPONSE_STATUS_ID_INVALID_REQUEST_ID,fileName);
			// } else if (statusMessage.getStatusResponse().getRequestStatus().getNotReady()
			// != null){
			// getStatusRequestsMgr.updateStatus(retainedDataHeader,
			// Constants.RESPONSE_STATUS_ID_NOT_READY,fileName);
			// } else if (statusMessage.getStatusResponse().getRequestStatus().getReady() !=
			// null){
			// getStatusRequestsMgr.updateStatus(retainedDataHeader,
			// Constants.RESPONSE_STATUS_ID_READY,fileName);
			// } else if (statusMessage.getStatusResponse().getRequestStatus().getError()!=
			// null){
			// getStatusRequestsMgr.updateStatus(retainedDataHeader,
			// Constants.RESPONSE_STATUS_ID_ERROR,fileName);
			// }
			// TODO actualizar el getStatus
			// if(customDataHeadersDao.getDATA_HEADER_ID() == 0 ){
			// UtilitiesMgr.generateRdhiXmlTechnicalErrorException(GetStatusRequestsMgr.class,
			// retainedDataHeader, ErrorMessageConstants.RDHI_ERROR_CODE_07, "No se solicitó
			// el estado de esta petición.", fileName);
			// }

			// Si no se produce una excepcion, devolvemos OK
			validationProcess = Constants.RDHI_REQUEST_RESPONSE_OK;
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error al procesar el fichero de respuesta tipo RSP: " + e.getMessage());
			// error al procesar
			throw e;
		}

	}

}
