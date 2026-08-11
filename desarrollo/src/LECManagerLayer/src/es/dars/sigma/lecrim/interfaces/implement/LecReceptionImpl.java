package es.dars.sigma.lecrim.interfaces.implement;

import java.io.File;

import org.apache.commons.io.FilenameUtils;
import org.xml.sax.SAXException;

import customs.mappers.LecrimRequestNumberMapper;
import es.dars.sigma.generic.interfaces.ReceptionInterface;
import es.dars.sigma.generic.interfaces.ResponseFileTypeInterface;
import es.dars.sigma.lecrim.factories.LecFactoryFile;
import es.dars.sigma.lecrim.managers.LecrimResponseManager;
import es.dars.sigma.lecrim.managers.LecrimValidationMgr;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.PathItem;
import generatedClasses.RetainedDataMessage;
import managers.xml.LecErrorMsgMgr;
import managers.xml.LecXmlGenerationMgr;
import sigma.core.mgr.LecFilePathMgr;
import utilities.Utiles;
import utilities.constants.ErrorMessageConstants;

public class LecReceptionImpl implements ReceptionInterface {

	public void processReceivedFile(File receivedFile) throws RdhiDAOException, HistoricalException, Exception {

		PathItem pItems = new PathItem();
		LecFilePathMgr lecPathMgr = new LecFilePathMgr();
		String completePath = "";

		try {
			completePath = receivedFile.getAbsolutePath();
			// Paso 1 validación de la firma del fichero XML de LECRIM
			// boolean validateSignature =
			// Boolean.parseBoolean(Utiles.readConfigWithException(Constants.VALIDATE_SIGNATURE,"DwmsConfig"));
			// VerifyResponse signatureVerify = null;
			//
			// if(validateSignature) {
			// signatureVerify =
			// receivedFileValidationWithControlMgr.checkSignature(createdFile);
			// }
			// Paso 2 Actualizamos el estado del registro en BBDD

			// Actualizamos la respuesta al estado 2.
			// responsesWithControlMgr.updateResponseProcessState(fileName,
			// ResponseProcessStateConstants.XML_VALIDADO);

			// Paso 3 validamos si el fichero recibido es válido para el estado actual de la
			// petición
			// boolean hasValidState =
			// receivedFileValidationWithControlMgr.checkPetitionState(reqNum, regularPath);

			LecrimRequestNumberMapper lecReqMapper = new LecrimRequestNumberMapper(receivedFile.getName());
			// Cargamos el objeto pItem a partir del reqNum del fichero
			pItems.loadLecPathItembyLecNum(lecReqMapper.getLecNumber());
			// Obtenemos todas las partes que componen el nombre del fichero
			// Añadimos como fecha la cadena de fecha del nombre del fichero.
			String[] nameElements = receivedFile.getName().split("_");
			pItems.setDate(nameElements[5]);// Inicializamos el pathItem

			//
			// Validamos el contenido del XML
			LecrimValidationMgr lecrimValidationMgr = new LecrimValidationMgr();
			lecrimValidationMgr.validateXml(FilenameUtils.getFullPath(completePath), receivedFile.getName());
			// lecrimValidationMgr.validateXml(receivedFile.getAbsolutePath());

			LecXmlGenerationMgr lecXmlMgr = new LecXmlGenerationMgr();
			// Realizamos unmarshal del fichero recibido
			// RetainedDataMessage retDataMsg =
			// lecXmlMgr.getRetainedDataMessageFromFile(receivedFile.getAbsolutePath(),
			// receivedFile.getName());
			RetainedDataMessage retDataMsg = lecXmlMgr
					.getRetainedDataMessageFromFile(FilenameUtils.getFullPath(completePath), receivedFile.getName());

			// Validamos los datos obtenidos en el retainedDataMessage

			// LLamamos a la factoria encargada de manejar la implementación de los tipos de
			// ficheros de recepción para el módulo de LECRIM.
			LecFactoryFile factory = new LecFactoryFile();
			// Interfaz para el procesamiento de ficheros en función del tipo del mismo
			ResponseFileTypeInterface fileTypeIface = factory.getMgr(receivedFile.getName());
			fileTypeIface.processDataFile(completePath, retDataMsg, pItems);

		} catch (SAXException e) {
			// En este caso se ha producido un error tecnico, se debe mover el xml al
			// directorio de Procesados
			// Escribimos en el log
			Utiles.log.infoErrorLog(
					"Error en clase " + this.getClass() + " al procesar un fichero recibido: " + e.getMessage());
			// Actualizamos el estado de la respuesta
			// Cambio de estado debido a que ha sucedido un error técnico.
			// TODO actualizar el estado de la respuesta en BBDD
			// responsesWithControlMgr.updateResponseProcessState(receivedFile,
			// ResponseProcessStateConstants.TECH_ERROR);

			LecErrorMsgMgr errorMessageMgr = new LecErrorMsgMgr();

			// Si ocurre una excepcion en el marshal, generamos un ErrorMessage con el error
			// tipo 3
			errorMessageMgr.generateErrorMessageBeforeUnmarshal(receivedFile,
					ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_03 + " " + e.getMessage(),
					ErrorMessageConstants.RDHI_ERROR_CODE_03);

			// Movemos el xml al directorio de procesados, por ser un error tecnico
			Utiles.log.infoLog("Movemos el xml " + completePath + " al directorio de xml procesados");
			lecPathMgr.moveXmlToProcessedDir(completePath, pItems);

			///////// TODO AÑADIR EL INSERT DEL HISTORICO DE LA PETICION
			// LecIntegrationMgr . insert historical action
			throw e;
		} catch (RdhiXmlTechnicalErrorException e) {
			// Escribimos en el log
			Utiles.log.infoErrorLog(
					"Error en clase " + this.getClass() + " al procesar un fichero recibido: " + e.getMessage());
			Utiles.log.infoLog("Movemos el xml " + completePath + " al directorio de xml procesados");

			lecPathMgr.moveXmlToProcessedDir(completePath, pItems);
			// Actualizamos el estado de la petición de respuesta
			// Cambio de estado debido a que ha sucedido un error técnico. Siempre que no
			// sea porque hayamos insertado un fichero duplicado.
			// if(!e.getMessage().contains(ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02))
			// {
			// new ResponsesWithControlMgr().updateResponseProcessState(fileName,
			// ResponseProcessStateConstants.TECH_ERROR);
			// }

			// if(e.getMessage().contains(ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02)){
			// //0003246: SIGMA-CNP: Bucle de generación de errores en
			// rdhiReceptionControlModule
			// String timeStamp = Utiles.formatDateToMil(Calendar.getInstance().getTime());
			// pItems.setTimeStamp(timeStamp);
			// fPathMgr.moveXmlToProcessedDir(regularPath, pItems,
			// PathConstants.PT_HIA_REC_PROCESADOS_DUPLICADOS);
			// }else{
			// fPathMgr.moveXmlToProcessedDir(regularPath, pItems);
			// }

			///////// TODO AÑADIR EL INSERT DEL HISTORICO DE LA PETICION
			// LecIntegrationMgr . insert historical action
			throw e;
		} catch (RdhiManagerException e) {
			// Escribimos en el log
			Utiles.log.infoErrorLog(
					"Error en clase " + this.getClass() + " al procesar un fichero recibido: " + e.getMessage());

			// Cabio de estado debido a que se ha producido un error
			// lecresponsesWithControlMgr.updateResponseProcessState(fileName,
			// ResponseProcessStateConstants.ERROR);
			// Movemos el xml al directorio "error"
			lecPathMgr.moveXmlToErrorDir(completePath, pItems);

			// TODO, borrar el ficherod e la tabla de respuestas
			// Borrado de fichero de la tabla de LEC RESPONSES

			throw e;

		} catch (Exception e) {
			// Escribimos en el log
			Utiles.log.infoErrorLog(
					"Error en clase " + this.getClass() + " al procesar un fichero recibido: " + e.getMessage());

			// Cabio de estado debido a que se ha producido un error
			// lecresponsesWithControlMgr.updateResponseProcessState(fileName,
			// ResponseProcessStateConstants.ERROR);

			// Movemos el xml al directorio "error"
			lecPathMgr.moveXmlToErrorDir(completePath, pItems);
			throw e;
		}
	}

	public boolean validateReceivedFile(File receivedFile) throws RdhiDAOException, HistoricalException, Exception {
		boolean validationOk = false;
		boolean hasCorrectSize = false;
		boolean isNotDuplicated = false;
		boolean fileNameFormatValid = false;
		boolean requestExist = false;
		PathItem pItems = new PathItem();
		LecFilePathMgr lecPathMgr = new LecFilePathMgr();
		String completefilePath = "";
		try {
			// Recuperamos el path del fichero recibido
			completefilePath = receivedFile.getAbsolutePath();
			// String filePath = FilenameUtils.getPath(receivedFile.getAbsolutePath());
			// Recuperamos el nombre del fichero a partir del path.
			// String fileName = FilenameUtils.getName(receivedFile.getAbsolutePath());
			LecrimValidationMgr lecrimValidationMgr = new LecrimValidationMgr();

			// Inicializamos el pathItems
			LecrimRequestNumberMapper lecReqMapper = new LecrimRequestNumberMapper(receivedFile.getName());
			pItems.loadLecPathItembyLecNum(lecReqMapper.getLecNumber());
			// Añadimos como fecha la cadena de fecha del nombre del fichero.
			String[] nameElements = receivedFile.getName().split("_");
			pItems.setDate(nameElements[5]);

			// Validamos el formato del nombre del fichero recibido.
			boolean validName = lecrimValidationMgr.validateFileNameLength(receivedFile);

			if (validName) {
				// Validamos el tamaño del fichero
				hasCorrectSize = lecrimValidationMgr.checkFileSize(receivedFile);
			}
			if (hasCorrectSize) {
				// Comprobamos que el fichero no sea duplicado.
				// isDuplicated = lecrimValidationMgr.checkDuplicatedFile(fileName, filePath);
				// Validamos el nombre del fichero
				// fileNameFormatValid = lecrimValidationMgr.checkFileNameFormat(regularPath);
				fileNameFormatValid = lecrimValidationMgr.checkFileNameFormat(receivedFile);
			}
			if (fileNameFormatValid) {
				// Comprobamos que existe una peticion relacionada con la respuesta en BBDD
				requestExist = lecrimValidationMgr.checkRequestExist(receivedFile, lecReqMapper.getLecNumber());
			}
			if (requestExist) {
				// Comprobamos que el fichero no sea duplicado.
				// TODO pasar el responseID o crear uno por defecto
				isNotDuplicated = lecrimValidationMgr.checkDuplicatedFile(receivedFile);
				// isDuplicated = lecrimValidationMgr.checkDuplicatedFile(fileName, filePath,
				// responseTypeId);
				// fileNameFormatValid = lecrimValidationMgr.checkFileNameFormat(regularPath);
			}
			if (isNotDuplicated) {
				boolean stateOk = lecrimValidationMgr.checkPetitionState(receivedFile);
				stateOk = true;
				if (stateOk) {
					validationOk = true;
				}
			}

			LecrimResponseManager lecResponseMgr = new LecrimResponseManager();
			// lecResponseMgr.updateLecReqResponse(receivedFile.getName());
			// Rellenamos la peticion
			// responsesWithControlMgr.updateResponseSentRequestPkId(fileName,
			// sentRequestPkId);

			// boolean hasValidState =
			// receivedFileValidationWithControlMgr.checkPetitionState(reqNum, regularPath);
			// TODO verificar que existe un registro en la base de datos para la respuesta
			// recibida
			// Verificamos que exista una petición para la respuesta recibida.
			// int sentRequestPkId = new
			// SentRequestsMgr().getSentRequestIdPKByRequestNumber(regularPath,reqNum);
			// TODO validar la firma?

			return validationOk;

		} catch (RdhiXmlTechnicalErrorException e) {
			// Escribimos en el log
			Utiles.log.infoErrorLog(
					"Error en clase " + this.getClass() + " al procesar un fichero recibido: " + e.getMessage());
			Utiles.log.infoLog("Movemos el xml " + receivedFile.getAbsolutePath() + " al directorio de xml procesados");

			lecPathMgr.moveXmlToProcessedDir(receivedFile.getAbsolutePath(), pItems);
			// Actualizamos el estado de la petición de respuesta
			// Cambio de estado debido a que ha sucedido un error técnico. Siempre que no
			// sea porque hayamos insertado un fichero duplicado.
			// if(!e.getMessage().contains(ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02))
			// {
			// new ResponsesWithControlMgr().updateResponseProcessState(fileName,
			// ResponseProcessStateConstants.TECH_ERROR);
			// }
			///////// TODO AÑADIR EL INSERT DEL HISTORICO DE LA PETICION
			// LecIntegrationMgr . insert historical action
			throw (e);
		} catch (RdhiManagerException e) {
			// Escribimos en el log
			Utiles.log.infoErrorLog(
					"Error en clase " + this.getClass() + " al procesar un fichero recibido: " + e.getMessage());

			// Cabio de estado debido a que se ha producido un error
			// lecresponsesWithControlMgr.updateResponseProcessState(fileName,
			// ResponseProcessStateConstants.ERROR);
			// Movemos el xml al directorio "error"
			lecPathMgr.moveXmlToErrorDir(completefilePath, pItems);

			// TODO, borrar el ficherod e la tabla de respuestas
			// Borrado de fichero de la tabla de LEC RESPONSES

			throw e;

		} catch (Exception e) {
			// Escribimos en el log
			Utiles.log.infoErrorLog(
					"Error en clase " + this.getClass() + " al procesar un fichero recibido: " + e.getMessage());

			// Cabio de estado debido a que se ha producido un error
			// lecresponsesWithControlMgr.updateResponseProcessState(fileName,
			// ResponseProcessStateConstants.ERROR);

			// Movemos el xml al directorio "error"
			lecPathMgr.moveXmlToErrorDir(completefilePath, pItems);

			// TODO, borrar el ficherod e la tabla de respuestas
			// Borrado de fichero de la tabla de RESPONSES_TEMP

			throw e;
		}
	}

}
