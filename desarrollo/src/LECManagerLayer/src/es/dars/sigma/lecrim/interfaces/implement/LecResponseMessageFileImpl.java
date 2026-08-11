
package es.dars.sigma.lecrim.interfaces.implement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FilenameUtils;

import es.dars.sigma.generic.interfaces.ResponseFileTypeInterface;
import es.dars.sigma.lecrim.managers.LecrimResponseManager;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiGenerateAttachmentException;
import exceptions.RdhiManagerException;
import exceptions.RdhiSQLConnectionException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.FileUtilities;
import files.PathItem;
import files.local.LocalFileUtilities;
import generatedClasses.AdditionalAttachment;
import generatedClasses.NationalResponsePayload;
import generatedClasses.RequestID;
import generatedClasses.ResponseStatus;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import hibernateLecDaos.Lc009CatalogueDAO;
import hibernateLecRspDaos.Lc026ResponseAttachmentsDAO;
import managers.xml.LecXmlGenerationMgr;
import sigma.core.mgr.LecFilePathMgr;
import sigma.core.mgr.LecIntegrationMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.PathConstants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.constants.ResponsesTypeConstants;

/**
 * Clase para la implementación del procesamiento de ficheros de respuesta tipo
 * RSP
 * 
 * @author
 *
 */
public class LecResponseMessageFileImpl implements ResponseFileTypeInterface {

	@Override
	public void processDataFile(String sourceXmlPath, RetainedDataMessage message, PathItem pItems)
			throws RdhiDAOException, HistoricalException, RdhiXmlTechnicalErrorException, Exception {

		// Actualizamos en BBDD el tipo de fichero de respuesta recibido
		LecrimResponseManager lecResponseMgr = new LecrimResponseManager();
		lecResponseMgr.updateResponseFileTypeAfterValidation(ResponsesTypeConstants.RESPONSE_MESSAGE_FILE_ID,
				FilenameUtils.getName(sourceXmlPath));

		// ResponseMessageWithControlMgr responseMessageWithControlMgr = new
		// ResponseMessageWithControlMgr();
		String processResponse = processReceivedResponseMessage(FilenameUtils.getName(sourceXmlPath), message);

		LecFilePathMgr lecFileMgr = new LecFilePathMgr();
		// processResponse path hasta el fichero generado
		if (!Constants.RDHI_REQUEST_RESPONSE_FAIL.equalsIgnoreCase(processResponse)) {
			// Movemos el xml al directorio PteResultados para q se dispare el Poller que
			// inicia el proceso de insercion en BBDD
			Utiles.log.infoLog("XML procesado correctamente");
			Utiles.log.infoLog("Movemos el xml " + sourceXmlPath + " al directorio de xmls PteResultados");

			lecFileMgr.moveXmlToPendingResultsDir(sourceXmlPath, pItems);
		} else {
			// Lanzamos esta excepción para que informe en errorLog del error durante el
			// procesado del fichero y lo mueva a la carpeta de error
			throw new Exception("Se ha producido un error procesando el XML " + FilenameUtils.getName(sourceXmlPath)
					+ ", lo movemos a la carpeta de error");
		}

	}

	/**
	 * Metodo para procesar un ResponseMessage recibido
	 * 
	 * @param retainedDataMessage
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException
	 * @throws RdhiDAOException
	 */
	private String processReceivedResponseMessage(String fileName, RetainedDataMessage retainedDataMessage)
			throws RdhiManagerException, RdhiXmlTechnicalErrorException, RdhiSQLConnectionException, RdhiDAOException {
		Utiles.log.infoLog("Procesando fichero recibido de tipo ResponseMessage...");
		String processOk = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		// Inicializamos a -1 para distinguirlo de los estados reales de una peticion y
		// solo deshacer el cambio de estado si es necesario
		int currentFlowState = -1;

		try {
			LecrimResponseManager lecRspMgr = new LecrimResponseManager();
			LecIntegrationMgr lecIntMgr = new LecIntegrationMgr();

			RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
			// Obtenemos cada uno de los bloques del XML recibido
			retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
			RetainedDataPayload retainedDataPayload = retainedDataMessage.getRetainedDataPayload();
			ResponseStatus responseStatus = new ResponseStatus();

			// DATOS DE LA CABECERA
			RequestID requestID = retainedDataHeader.getRequestID();
			String requestNumber = requestID.getRequestNumber();
			String[] requestNumberElements = requestNumber.split("_");
			String crID = requestNumberElements[2].substring(1); // Quitamos la L

			// Obtenemos el tipo de peticion ETSI que vamos a realizar.
			// int etsiPetition = Utiles.obtainOutputTypefromCrID(crID);
			// TODO tipos ETSI de respuestas ---IMPLEMENTAR LECRIM
			// int etsiPetition = Utiles.obtainOutputTypefromCrID(crID);
			int etsiPetition = getEtsiFromCRCode(crID);
			// DATOS DEL PAYLOAD
			// Siempre tiene que venir, si no falla el unmarshall. No es necesario validar
			responseStatus = retainedDataPayload.getResponseMessage().getResponseStatus();

			// Si el responseStatus es incomplete, pasamos el parametro a false al generar
			// el ResponseAck
			boolean responseComplete = false;

			if (responseStatus.getResponseComplete() != null) {
				responseComplete = true;
			} else if (responseStatus.getResponseFailed() != null) {
				responseComplete = true;
				// Se cambia el tipo de peticion "artificial" para las peticiones que contengan
				// un ResponseFailed.
				etsiPetition = 98;
			} else if (responseStatus.getResponseUnavailable() != null) {
				responseComplete = true;
				// Se cambia el tipo de peticion "artificial" para las peticiones que contengan
				// un ResponseUnavailable.
				etsiPetition = 97;
			}
			if (etsiPetition != 98 && etsiPetition != 97
					&& retainedDataMessage.getRetainedDataPayload().getResponseMessage().getResponsePayload() == null) {
				// Para el caso en el caso de uso 7b Reclamación de petición finalizada.
				responseComplete = true;
				etsiPetition = 99;
			}

			// Cambio de estado debido a que actualizamos el estado de la peticion a
			// Completa o Incompleta.
			lecRspMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.STATE_UPDATED_1);

			// Obtenemos el estado actual, por si tenemos que deshacer el cambio
			currentFlowState = lecIntMgr.getFlowStatePetition(retainedDataHeader.getRequestID().getRequestNumber());

			updateLecReqStateByResponseStatus(retainedDataMessage, responseComplete, fileName);

			// Verificar que este en la tabla de ack el fichero.
			// FilesWithAckMgr filesWithAckMgr = new FilesWithAckMgr();
			String ackGenerated = "";
			// Si no esta en la tabla generamos el ACK.
			LecXmlGenerationMgr lecXmlMgr = new LecXmlGenerationMgr();
			// ackGenerated -> nombre del fichero ACK generado

			/* Inicializamos los campos que necesitaremos en la ruta */
			ackGenerated = lecXmlMgr.generateResponseAcknowledgementXml(retainedDataHeader, responseComplete);
			// String ackGenerated =
			// xmlGenerationMgr.generateResponseAcknowledgementXml(retainedDataHeader,
			// responseComplete);

			// Si se produce un error al generar el ack, deshacemos el cambio de estado
			// if(Constants.RDHI_REQUEST_RESPONSE_FAIL.equals(ackGenerated)){
			// //Deshacemos el cambio de estado
			// if
			// (!UtilitiesMgr.updateFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(),
			// currentFlowState,fileName))
			// {
			// infoErrorLog("Error al cambiar estado de la petición
			// "+retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber());
			// }
			// else
			// {
			// Utiles.log.infoLog("Se ha cambiado correctamente el estado de la petición");
			// }
			//
			// return Constants.RDHI_REQUEST_RESPONSE_FAIL;
			// }
			// Si devuelve 0, significa que no se ha generado ACk para el xml
			// if(filesWithAckMgr.fileACKExists(fileName) == 0)
			// {
			// //Si no esta en la tabla generamos el ACK.
			// LecXmlGenerationMgr lecXmlMgr = new LecXmlGenerationMgr();
			// //ackGenerated -> nombre del fichero ACK generado
			// ackGenerated =
			// lecXmlMgr.generateResponseAcknowledgementXml(retainedDataHeader,
			// responseComplete);
			// //String ackGenerated =
			// xmlGenerationMgr.generateResponseAcknowledgementXml(retainedDataHeader,
			// responseComplete);
			//
			// //Si se produce un error al generar el ack, deshacemos el cambio de estado
			// if(Constants.RDHI_REQUEST_RESPONSE_FAIL.equals(ackGenerated)){
			// //Deshacemos el cambio de estado
			// if
			// (!UtilitiesMgr.updateFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(),
			// currentFlowState,fileName))
			// {
			// infoErrorLog("Error al cambiar estado de la petición
			// "+retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber());
			// }
			// else
			// {
			// infoLog("Se ha cambiado correctamente el estado de la petición");
			// }
			//
			// return Constants.RDHI_REQUEST_RESPONSE_FAIL;
			// }
			//
			// //Insercion del nombre del fichero en la tabla.
			// filesWithAckMgr.insertFileACK(fileName);
			// }
			// Como se ha generado el ACK , se cambia el estado
			lecRspMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.ACK_GENERADO);

			// Pasamos a cerrado la peticion siempre que esté Respuesta Completa Recibida.
			// if(lecIntMgr.getFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber())
			// == Constants.COMPLETE_RESPONSE_STATE){
			// //if
			// (!UtilitiesMgr.updateFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(),
			// Constants.CLOSED_STATE,fileName))
			// if
			// (!lecIntMgr.modifyFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(),
			// Constants.CLOSED_STATE,ackGenerated))
			// {
			// infoErrorLog("Se ha producido un error al actualizar el estado de la petición
			// a Cerrado");
			// //Generamos una excepcion. En la capa superior se copiara el xml a la carpeta
			// "Error"
			// throw new RdhiManagerException("Se ha producido un error al actualizar el
			// estado de la petición a Cerrado");
			// }
			// else
			// {
			// Utiles.log.infoLog("Se ha actualizado el estado de la petición
			// "+retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber()+"
			// a Cerrado");
			// }
			// }
			//
			LecIntegrationMgr lecIntegrationMgr = new LecIntegrationMgr();
			lecIntegrationMgr.modifyFlowStatePetition(retainedDataHeader, Constants.CLOSED_STATE, fileName);

			// Generamos fichero attachment , lo guardamos en local (Procesados/CSP/Nombre
			// xml) , finalmente lo insertamos en Base de Datos de Recepcion.
			Utiles.log.infoLog("Generando ficheros adjuntos si existen para XML " + fileName);
			// AttachmentGeneratorWithControlMgr attachmentGeneratorWithControlMgr = new
			// AttachmentGeneratorWithControlMgr();
			// TODO FIXME, probar la parte de adjuntos
			generateAttachmentsIntoPathAndInsertBD(requestNumber, fileName,
					retainedDataMessage.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload());
			// Como se han generado los adjuntos, se actualiza el estado
			lecRspMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.ATT_GENERATED);

			/////////////////////// GENERACION DE EXCEL ///////////////////////
			// TODO implementación de los excels
			// El xls tendra el mismo nombre que el xml, sin extension
			// String excelName = FilenameUtils.getBaseName(fileName);
			// //Generamos Excel con los records de la respuesta
			// infoLog("Generando fichero xls "+excelName+"...");
			// byte[] excelByteArray =
			/////////////////////// integrationWithControlMgr.generateExcel(excelName,fileName,
			/////////////////////// retainedDataHeader.getCSPID(), etsiPetition,
			/////////////////////// retainedDataMessage);
			//
			// //Si nos llega un array vacío porque al cliente no le interesa ver los excels
			/////////////////////// vacios, no lo insertaremos en BBDD.
			// if(excelByteArray.length > 0) {
			// GeneratedExcelsWithControlMgr generatedExcelsWithControlMgr = new
			/////////////////////// GeneratedExcelsWithControlMgr();
			// generatedExcelsWithControlMgr.insertGeneratedExcel(excelName, requestNumber,
			/////////////////////// excelByteArray, fileName);
			// }
			// //Como se ha generado el Excel, se actualiza el estado.
			// responsesWithControlMgr.updateResponseProcessState(fileName,
			/////////////////////// ResponseProcessStateConstants.EXCEL_GENERATED);

			processOk = Constants.RDHI_REQUEST_RESPONSE_OK;
		} catch (RdhiManagerException e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass() + " al procesar ResponseMessage recibido: "
					+ e.getMessage());
			throw e;
		} catch (RdhiXmlTechnicalErrorException e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass() + " al procesar ResponseMessage recibido: "
					+ e.getMessage());
			throw e;
		} catch (RdhiSQLConnectionException e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass() + " al procesar ResponseMessage recibido: "
					+ e.getMessage());
			throw e;
		} catch (RdhiDAOException e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass() + " al procesar ResponseMessage recibido: "
					+ e.getMessage());
			throw e;
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass() + " al procesar ResponseMessage recibido: "
					+ e.getMessage());
			throw new RdhiManagerException(e.getMessage());
		}

		return processOk;
	}

	/**************************************************************/

	private int getEtsiFromCRCode(String CrCode) throws Exception {
		try {
			Utiles.log.infoLog("Obtenemos el tipo etsi a partir del código del catálogo de la petición");
			Lc009CatalogueDAO lc009Dao = new Lc009CatalogueDAO();
			String query = "SELECT * FROM LC009_CATALOGUE WHERE LC009_CATALOGUE_CODE = '" + CrCode + "'";
			lc009Dao = (Lc009CatalogueDAO) lc009Dao.selectObjectFromDAO(query, lc009Dao);
			return (int) lc009Dao.getLC009_IN_FIELD_TYP_ID();

		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass()
					+ " al obtener el tipo etsi a partir del código del catálogo de la petición: " + e.getMessage());
			throw e;
		}
	}

	/**************************************************************/
	private void updateLecReqStateByResponseStatus(RetainedDataMessage retainedDataMessage, boolean responseComplete,
			String fileName) throws Exception {
		LecIntegrationMgr lecIntMgr = new LecIntegrationMgr();

		// DATOS DEL PAYLOAD
		// Siempre tiene que venir, si no falla el unmarshall. No es necesario validar
		ResponseStatus responseStatus = retainedDataMessage.getRetainedDataPayload().getResponseMessage()
				.getResponseStatus();

		if (responseStatus.getResponseFailed() != null) {
			Utiles.log.infoLog("Modificamos el estado de la petición");
			// lecIntMgr.modifyFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(),
			// Constants.CLOSED_REJECTED,fileName);
			lecIntMgr.modifyFlowStatePetition(retainedDataMessage.getRetainedDataHeader(), Constants.CLOSED_REJECTED,
					fileName);
		} else if (responseStatus.getResponseUnavailable() != null || responseComplete) {
			Utiles.log.infoLog("Modificamos el estado de la petición");
			// lecIntMgr.modifyFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(),
			// Constants.COMPLETE_RESPONSE_STATE,fileName);
			lecIntMgr.modifyFlowStatePetition(retainedDataMessage.getRetainedDataHeader(),
					Constants.COMPLETE_RESPONSE_STATE, fileName);
		}
		// Si recibimos un ResponseStatus incompleto se le da a la petición el FLOW
		// STATE INCOMPLETE_RESPONSE_STATE
		else if (!responseComplete) {
			Utiles.log.infoLog("Modificamos el estado de la petición");
			// lecIntMgr.modifyFlowStatePetition(retainedDataMessage.getRetainedDataHeader().getRequestID().getRequestNumber(),
			// Constants.INCOMPLETE_RESPONSE_STATE,fileName);
			lecIntMgr.modifyFlowStatePetition(retainedDataMessage.getRetainedDataHeader(),
					Constants.INCOMPLETE_RESPONSE_STATE, fileName);
		}
	}

	/****************************************************
	 * ADJUNTOS DE LECRIM
	 ******************************************/
	/**
	 * Método que recupera los adjuntos de la respuesta guardandolos en una ruta y
	 * posteriormente insertando la ruta en BBDD.
	 * 
	 * @param requestNumber
	 * @param xmlFileName
	 * @param nationalResponsePayload
	 * @throws RdhiGenerateAttachmentException
	 */
	private void generateAttachmentsIntoPathAndInsertBD(String requestNumber, String fileName,
			NationalResponsePayload nationalResponsePayload) throws RdhiGenerateAttachmentException {

		List<AdditionalAttachment> listaAttachments = new ArrayList<AdditionalAttachment>();
		// ResponsesWithControlMgr responsesWithControlMgr = new
		// ResponsesWithControlMgr();
		// AdditionalAttachmentWithControlMgr attachmentControlMgr = new
		// AdditionalAttachmentWithControlMgr();
		FileUtilities fileUtil = new FileUtilities();
		HashMap<String, byte[]> hMapFile = new HashMap<String, byte[]>();
		// ArrayList<Integer> generatedAttachmentsList = new ArrayList<>();
		int responseId = 0;

		try {
			LecrimResponseManager lecMgr = new LecrimResponseManager();
			// Si tenemos adjunto en la respuesta
			if (nationalResponsePayload != null && nationalResponsePayload.getAdditionalAttachment() != null) {

				// Obtenemos el listado de ficheros adjuntos que contiene el XML
				listaAttachments = nationalResponsePayload.getAdditionalAttachment();
				// responseId =
				// responsesWithControlMgr.getResponseIdByResponseFilename(fileName);
				// Por cada adjunto del XML de la respuesta, lo insertamos en la ruta
				// especificada.
				for (int i = 0; i < listaAttachments.size(); ++i) {
					// Creamos el fichero en la ruta definida.
					if ((listaAttachments.get(i).getFileName() != null)
							&& (listaAttachments.get(i).getAttachment() != null)) {
						String attachmentPath = "";
						int attachmentId = 0;

						String attachmentFileName = listaAttachments.get(i).getFileName();
						hMapFile.put(attachmentFileName, listaAttachments.get(i).getAttachment());
						PathItem pathItems = new PathItem();
						pathItems.loadLecPathItembyLecNum(requestNumber);

						String pathDate = fileName.split("_")[5];
						pathItems.setDate(pathDate);

						/* Insertamos el adjunto en BBDD con el attachmentPath vacio */
						// attachmentId = insertAttachIntoDB(attachmentFileName, attachmentPath,
						// responseId, 0);
						// generatedAttachmentsList.add(attachmentId);

						/* Recuperamos la ruta en la que debemos dejar el fichero. */
						attachmentPath = fileUtil.getPathByPathType(PathConstants.PT_LEC_REC_PROCESADOS, pathItems);

						/*
						 * ticket 0002985 añadimos a la ruta de los adjuntos el nivel del id del adjunto
						 * generado en BBDD, para que en caso de venir adjuntos con el mismo nombre no
						 * se produzca un error al escribirse en la misma ruta.
						 */
						responseId = lecMgr.getResponseIdFromFileName(fileName);
						attachmentId = responseId;
						// attachmentId = lecMgr.getResponseIdFromFileName(fileName);
						attachmentPath += "att" + attachmentId + "/";
						Utiles.log.infoLog("Generando adjunto: " + listaAttachments.get(i).getFileName() + " en "
								+ attachmentPath);
						/* Escribimos el fichero en la ruta correspondiente */
						LocalFileUtilities.writeFilesToLocalPath(hMapFile, attachmentPath);

						/*
						 * Actualizamos el registro del adjunto en BBDD para incluir la ruta final en la
						 * que se ha dejado
						 */
						// attachmentControlMgr.updateAdditionalAttachment(attachmentPath,
						// attachmentFileName, responseId, 0, attachmentId);

						// INSERTAMOS EL REGISTRO EN BBDD despues de escribierlo en la ruta
						// correspondiente
						attachmentId = insertAttachIntoDB(attachmentFileName, attachmentPath, responseId, 0);

						/*
						 * Es necesario limpiar el hashMap en cada iteración, ya que si no, se intenta
						 * procesar un fichero que ya se ha procesado, por no haberse eliminado de la
						 * lista. Consultar el ticket 0002905:
						 */
						hMapFile.clear();
					}
				}

			}
		} catch (RdhiDAOException e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass()
					+ " al recuperar los adjuntos de la respuesta: " + e.getMessage());
			// rollBackAttachments(generatedAttachmentsList);
			throw new RdhiGenerateAttachmentException("Error al generar los ficheros adjuntos: " + e.getMessage());
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass()
					+ " al recuperar los adjuntos de la respuesta: " + e.getMessage());
			// rollBackAttachments(generatedAttachmentsList);
			throw new RdhiGenerateAttachmentException("Error al generar los ficheros adjuntos: " + e.getMessage());
		}
	}

	/**
	 * Método para inserta en la tabla de adjunto los mismos datos que el fichero de
	 * respuesta en el caso de que hayamos recibido un fichero zip.
	 * 
	 * @param fileName
	 * @param responseId
	 * @throws Exception
	 */
	public int insertAttachIntoDB(String fileName, String filePath, int responseId, int signatureId) throws Exception {
		int attachId = 0;
		try {
			Lc026ResponseAttachmentsDAO lc026Dao = new Lc026ResponseAttachmentsDAO();
			lc026Dao.setLC026_LC025_ID(responseId);
			lc026Dao.setLC026_ATTACHMENT_PATH(filePath);
			lc026Dao.setLC026_ATTACHMENT_FILE_NAME(fileName);

			String query = " Insert into LC026_RESPONSE_ATTACHMENTS (LC026_LC025_ID, LC026_ATTACHMENT_PATH, LC026_ATTACHMENT_FILE_NAME ) "
					+ "Values (:LC026_LC025_ID, :LC026_ATTACHMENT_PATH, :LC026_ATTACHMENT_FILE_NAME ) ";

			attachId = lc026Dao.insertObjectDDBB(query);

		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error en la clase " + this.getClass()
					+ " al insertar en la tabla de adjuntos los mismos datos que el fichero de respuesta en el caso de que hayamos recibido un archivo zip: "
					+ e.getMessage());
			throw e;
		}
		return attachId;
	}

	// TODO FCG implementar en siguiente versión real no pruebas.
	// /**
	// * Método para borrar los ficheros adjuntos tanto del sistema como de la BBDD
	// en caso de que se produzca algun error en el procesamiento de los
	// * adjuntos de una respuesta.
	// * @param generatedAttachmentsList
	// */
	// public void rollBackAttachments(ArrayList<Integer> generatedAttachmentsList){
	//
	// AdditionalAttachmentWithControlMgr attachControMgr = new
	// AdditionalAttachmentWithControlMgr();
	// try{
	// for (int attachId : generatedAttachmentsList){
	// AdditionalAttachmentsBean attachBean=
	// attachControMgr.selectAdditionalAttachment(attachId);
	// attachControMgr.deleteAdditionalAttachment(attachId);
	// /*borramos el fichero del sistema de archivos.*/
	// LocalFileUtilities.deleteLocalFileByPathAndName(attachBean.getADDITIONAL_ATTACHMENT_PATH(),
	// attachBean.getADDITIONAL_ATTACHMENT_FILENAME());
	// }
	// }catch(Exception e){
	// Utiles.logError.errorLog(e.getClass(), "Error al realizar rollback de los
	// adjuntos tras error en el sistema. ", e);
	// }
	// }

}
