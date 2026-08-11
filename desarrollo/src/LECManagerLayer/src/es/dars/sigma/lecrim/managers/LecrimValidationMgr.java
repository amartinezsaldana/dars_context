package es.dars.sigma.lecrim.managers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import org.apache.commons.io.FilenameUtils;
import org.xml.sax.SAXException;

import customDaos.CustomLeasDAO;
import customs.mappers.LecrimRequestNumberMapper;
import es.dars.lecrim.managers.LecRequestMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiDigitalSignException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseStatus;
import generatedClasses.RetainedDataMessage;
import hibernateBeans.LeasBean;
import hibernateLecBeans.Lc003RequestsBean;
import hibernateLecDaos.Lc003RequestsDAO;
import hibernateLecDaos.Lc009CatalogueDAO;
import hibernateLecDaos.custom.CustomLc003RequestsDAO;
import managers.xml.LecErrorMsgMgr;
import sigma.core.mgr.LecFilePathMgr;
import sigma.core.mgr.LecIntegrationMgr;
import utilities.RdhiJAXBContextSingleton;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.SemaphoreConstants;
import utilities.constants.XmlFileConstants;
import utilities.manager.AbstractMgr;
import utilities.semaphores.SemaphoreAdmin;
import ws.VerifyResponse;

public class LecrimValidationMgr extends AbstractMgr {

	/**
	 * Método para validar la extensión de los ficheros recibidos
	 * 
	 * @param completeFilePath
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean validateXMLExtension(String completeFilePath) throws RdhiManagerException {
		infoLog("Comprobando extension del fichero...");
		Boolean isXml = false;
		try {
			String extension = FilenameUtils.getExtension(completeFilePath).toLowerCase();
			if (Constants.XML_EXTENSION.equals(extension)) {
				isXml = true;
				infoLog("La extensión del fichero es correcta");
			}
		} catch (Exception e) {
			infoErrorLog(
					"Error al validar la extensión del fichero " + completeFilePath + " recibido: " + e.getMessage());
			// Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva
			// el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		}
		return isXml;
	}

	// public boolean validateFileName(String fileName) {
	public boolean validateFileNameLength(File file) throws Exception {
		infoLog("Validando que el nombre del fichero cumple con la nomenclatura correcta...");
		Boolean isValid = false;
		// OmvsMgr omvMgr = new OmvsMgr();
		try {
			// File file = new File(regularPath+fileName);
			String[] nameElementsCheck = file.getName().split("_");
			// Evitamos que ficheros con una longitud inesperada sean procesados
			// Longitud de los Ficheros OMV y Ficheros HOST.
			if (nameElementsCheck.length < 5 || nameElementsCheck.length > 7) {

				// Validamos si la extensión del fichero recibido es válida en caso contrario
				// generamos un errorMsg
				if (validateXMLExtension(file.getAbsolutePath())) {
					LecErrorMsgMgr errorMessageMgr = new LecErrorMsgMgr();
					errorMessageMgr.generateErrorMessageBeforeUnmarshal(file,
							"Nombre incorrecto " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01,
							ErrorMessageConstants.RDHI_ERROR_CODE_01);
				}
				throw new RdhiXmlTechnicalErrorException(
						file.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			} else {
				isValid = true;
			}
		} catch (Exception e) {
			infoErrorLog("Error al validar la longitud del fichero " + file + " : " + e.getMessage());
			throw e;
		}
		return isValid;
	}

	/**
	 * Método que devuelve si el nombre del fichero de respuesta es válido
	 * 
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public boolean checkFileNameFormat(File recFile) throws Exception {
		boolean isValid = true;
		try {
			LecErrorMsgMgr errorMsgMgr = new LecErrorMsgMgr();
			// Validamos el nombre del fichero, comprobando que contenga . y _
			String fileName = recFile.getName();
			if (!recFile.getName().contains("_") || !recFile.getName().contains(".")) {
				infoErrorLog(recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09, ErrorMessageConstants.RDHI_ERROR_CODE_09);
				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09);
			}
			// Obtenemos el sufijo del xml
			// String xmlType =
			// recFile.getName().substring(recFile.getName().lastIndexOf("_"),recFile.getName().lastIndexOf("."))+"."+Constants.XML_EXTENSION;
			String xmlType = LecFilePathMgr.getXmlTypeFromFile(recFile);
			// Listado de sufijos de ficheros XMLs que podemos recibir por parte de las
			// operadoras
			List<String> allowedXmlTypes = Arrays.asList(XmlFileConstants.RDHI_SUFFIX_REQUEST_ACKNOWLEDGEMENT_FILE,
					XmlFileConstants.RDHI_SUFFIX_RESPONSE_MESSAGE_FILE, XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE,
					XmlFileConstants.RDHI_SUFFIX_CANCEL_ACKNOWLEDGEMENT_FILE,
					XmlFileConstants.RDHI_SUFFIX_STATUS_MESSAGE_FILE);

			LecrimRequestNumberMapper lecReqMapper = new LecrimRequestNumberMapper(recFile.getName());

			// Obtenemos todas las partes que componen el nombre del fichero
			String[] nameElements = fileName.split("_");
			// Verificamos que el nombre del fichero contiene el numero de bloques entre "_"
			// correcto
			infoLog("Verificando los bloques del nombre del fichero");
			if (nameElements.length != 7) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			// Validamos que el LeaId tiene 5 caracteres
			else if (nameElements[0].length() != 5) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			// Validamos que que el valor de Lea del nombre exista en BBDD
			else if (!this.existLea(nameElements[0])) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			// Validamos que el cspId tiene 3 caracteres
			else if (nameElements[1].length() != 3) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			// Validamos que el numero de peticion(crID) tiene 5 caracteres
			else if (nameElements[2].length() != 5) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			// Validamos que el IdNum tenga 6 caracteres
			else if (nameElements[3].length() != 6) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			// Validamos que el Year tenga 2 caracteres
			else if (nameElements[4].length() != 2) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			// Validamos que el timeStamp tenga 14 caracteres
			else if (nameElements[5].length() != 14) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			// Si la extension del fichero no es valida, generamos un errorMessage de tipo
			// 01
			else if (!allowedXmlTypes.contains(xmlType)) {
				infoErrorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
				errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 + " " + fileName,
						ErrorMessageConstants.RDHI_ERROR_CODE_01);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						recFile.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}

			/****************************/
			// TODO descomentar cuando este revisada e implementada la BBDD
			// Lc009CatalogueDAO lecCatalogDao = new Lc009CatalogueDAO();
			// //CatalogueRequestsMgr catalogueRequestsMgr = new CatalogueRequestsMgr();
			// //Eliminamos la R que viene en el nombre del fichero
			// String selectCatalogQuery = "SELECT * FROM LC009_CATALOGUE WHERE
			// LC009_CATALOG_VALUE = '"+lecReqMapper.getCatalogCode()+" '";
			// lecCatalogDao = (Lc009CatalogueDAO)
			// lecCatalogDao.selectObjectFromDAO(selectCatalogQuery, lecCatalogDao);
			// //String crId = nameElements[2].substring(1);
			//
			// //Comprobamos si existe el tipo de petició solicitada en el catalogo de
			// lecrim
			// if (lecCatalogDao.getLC009_ID() == 0)
			// {
			// infoErrorLog(fileName + " " +
			// ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new
			// RdhiXmlTechnicalErrorException(fileName + " " +
			// ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
			// errorMsgMgr.generateErrorMessageBeforeUnmarshal(recFile,
			// ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01 +" "+fileName ,
			// ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			//
			// //LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS
			// AL RECOGERLA EN EL PollerReception
			// throw new RdhiXmlTechnicalErrorException(recFile.getAbsolutePath() + " " +
			// ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			// }
			// else
			// {
			// infoLog("CRID válido");
			// isValid = true;
			// }
			/*********************************/

			infoLog("Validaciones del nombre de fichero finalizadas correctamente");
			isValid = true;

			return isValid;

		} catch (RdhiXmlTechnicalErrorException e) {
			infoErrorLog("Error técnico en la clase " + this.getClass() + " en el método checkFileNameFormat: "
					+ e.getMessage());
			// Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva
			// el xml a la carpeta de "error"
			throw (e);
		} catch (Exception e) {
			infoErrorLog("Error al validar el nombre del fichero de respuesta: " + e.getMessage());
			throw (e);
		}
	}

	/**
	 * Método para comprobar el tamaño de un fichero
	 * 
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public boolean checkFileSize(File file) throws Exception, RdhiXmlTechnicalErrorException {
		infoLog("Comprobando tamaño del fichero recibido para LECRIM...");
		Boolean isValid = false;
		try {
			LecErrorMsgMgr errorMessageMgr = new LecErrorMsgMgr();
			if (file.length() <= ErrorMessageConstants.RDHI_MAX_FILE_SIZE) {
				isValid = true;
				infoLog("Tamaño del fichero correcto");
			} else if (file.length() > ErrorMessageConstants.RDHI_MAX_FILE_SIZE) {

				infoErrorLog(file.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09);
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09, ErrorMessageConstants.RDHI_ERROR_CODE_09);
				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						file.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09);
			}
		} catch (RdhiXmlTechnicalErrorException e) {
			infoErrorLog(
					"Error técnico en la clase " + this.getClass() + " en el método checkFileSize: " + e.getMessage());
			// Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva
			// el xml a la carpeta de "error"
			throw e;
		} catch (Exception e) {
			infoErrorLog("Error al comprobar el tamaño del fichero: " + e.getMessage());
			// Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva
			// el xml a la carpeta de "error"
			throw e;
		}
		return isValid;
	}

	/**
	 * Método para validar si el fichero recibido ya se ha procesado y existe en el
	 * sistema
	 * 
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	// public boolean checkDuplicatedFile(String fileName, String filePath) throws
	// Exception {
	public boolean checkDuplicatedFile(File file) throws Exception, RdhiXmlTechnicalErrorException {
		boolean isValid = false;
		try {
			infoLog("Validamos si el fichero recibido se ha procesado y existe en el sistema");
			LecrimResponseManager lecRspMgr = new LecrimResponseManager();
			// Si no existe la respuesta devolvera un 0
			if (lecRspMgr.lecrimResponseExists(file.getName()) == 0) {

				////// INSERTAMOS LA RESPUESTA EN LA TABLA DE REESPUESTAS DE LECRIM////////
				infoLog("Insertamos la respuesta en la tabla RESPONSES de LECRIM");
				lecRspMgr.insertPreUnmarshalLecResponse(file.getName(), file.getAbsolutePath());
				infoLog("Respuesta insertada con éxito.");
				isValid = true;
			} else {
				infoErrorLog(file.getName() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02);
				LecErrorMsgMgr errorMessageMgr = new LecErrorMsgMgr();
				String receptionDate = lecRspMgr.getFirstReceptionDateWithFormat(file.getName());
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, receptionDate,
						ErrorMessageConstants.RDHI_ERROR_CODE_02);

				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(
						file.getAbsolutePath() + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02);
			}
			return isValid;
		} catch (RdhiXmlTechnicalErrorException e) {
			infoErrorLog("Error técnico en la clase " + this.getClass() + " en el método checkDuplicatedFile: "
					+ e.getMessage());
			// Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva
			// el xml a la carpeta de "error"
			throw e;
		} catch (Exception e) {
			infoErrorLog(
					"Error al comprobar si " + file + " se ha procesado y existe en el sistema: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que comprueba si existe una petición correspondiente al fichero de
	 * respuesta recibido
	 * 
	 * @param receivedFile
	 * @param lecNumber
	 * @return
	 * @throws Exception
	 * @throws RdhiXmlTechnicalErrorException
	 */
	public boolean checkRequestExist(File receivedFile, String lecNumber)
			throws Exception, RdhiXmlTechnicalErrorException {
		boolean isValid = false;
		Lc003RequestsBean lc003RequestsBean = new Lc003RequestsBean();
		CustomLc003RequestsDAO customLc003RequestsDAO = new CustomLc003RequestsDAO();
		LecRequestMgr lecReqMgr = new LecRequestMgr();

		try {
			lc003RequestsBean = lecReqMgr.getRequestByLecNumber(lecNumber);

			if (lc003RequestsBean.getLC003_ID() == 0) {
				RdhiXmlTechnicalErrorException technicalErrorException = new RdhiXmlTechnicalErrorException(
						"El fichero recibido no hace referencia a ninguna petición de la base de datos.");
				new LecErrorMsgMgr().generateErrorMessageBeforeUnmarshal(receivedFile,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_04 + " "
								+ "El fichero recibido no hace referencia a ninguna petición de la base de datos.",
						ErrorMessageConstants.RDHI_ERROR_CODE_04);
				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw technicalErrorException;
			}

			isValid = true;
			return isValid;
		} catch (RdhiXmlTechnicalErrorException e) {
			infoErrorLog("Error técnico en la clase " + this.getClass() + " en el método checkRequestExist : "
					+ e.getMessage());
			throw e;
		} catch (Exception e) {
			infoErrorLog(
					"Error al comprobar si existe una petición correspondiente a receivedFile : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para validar si la operadora del fichero recibido existe
	 * 
	 * @param cspAlias
	 * @return
	 */
	public boolean validateSystemCSP(String cspAlias) {
		infoLog("Comprobamos si la operadora del fichero recibido existe.");
		boolean cspIsValid = false;
		try {
			infoLog("La operadora es válida");
			cspIsValid = true;
		} catch (Exception e) {
			infoErrorLog("Error al comprobar si la operadora del fichero recibido existe: " + e.getMessage());
			throw e;
		}
		return cspIsValid;
	}

	// TODO OMVs
	// /**
	// * Metodo para comprobar que la extension del fichero es la de la firma
	// * @param filePath
	// * @return
	// * @throws RdhiManagerException
	// */
	// public boolean checkSignFileExtension(String filePath)
	// {
	// //TODO implementar validación de la firma cuando se tengan los requisitos
	// necesarios
	// //FIXME ver la clase para ejemplos -> ReceivedFileValidationControlMgr
	// return true;
	// }

	/**
	 * Metodo que comprueba que la peticion no está cerrada
	 * 
	 * @param filePath
	 * @return
	 * @throws RdhiXmlTechnicalErrorException
	 */
	public boolean checkPetitionState(File file) throws RdhiXmlTechnicalErrorException, Exception {
		try {
			infoLog("Comprobamos el estado de la petición");
			boolean validState = true;
			LecIntegrationMgr lecIntegrationMgr = new LecIntegrationMgr();
			LecrimRequestNumberMapper lecMapper = new LecrimRequestNumberMapper(file.getName());

			// Validacion de que si el fichero esta en un estado cerrado, si es asi
			// finalizara el procesamiento del fichero.
			int actualFlowState = lecIntegrationMgr.getFlowStatePetition(lecMapper.getLecNumber());
			if (actualFlowState == Constants.CLOSED_STATE || actualFlowState == Constants.CLOSED_CANCELED_STATE
					|| actualFlowState == Constants.CLOSED_ERROR_STATE) {
				validState = false;
				RdhiXmlTechnicalErrorException technicalErrorException = new RdhiXmlTechnicalErrorException(
						"Error al procesar XML, el estado de la petición es cerrada");
				infoErrorLog("Error en la clase" + this.getClass()
						+ " al procesar XML, el estado de la petición es cerrada" + technicalErrorException);
				// new LecErrorMsgMgr().generateErrorMessageBeforeUnmarshal(new File(
				// file.getAbsolutePath()), ErrorMessageConstants.RDHI_ERROR_CODE_07,"Error al
				// procesar XML, el estado de la petición es cerrada");
				new LecErrorMsgMgr().generateErrorMessageBeforeUnmarshal(file,
						ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_07 + " "
								+ "Error al procesar XML, el estado de la petición es cerrada",
						ErrorMessageConstants.RDHI_ERROR_CODE_07);
				// LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL
				// RECOGERLA EN EL PollerReception
				throw technicalErrorException;
			}

			return validState;

		} catch (RdhiXmlTechnicalErrorException e) {
			infoErrorLog("Error técnico en la clase " + this.getClass() + " en el método checkPetitionState : "
					+ e.getMessage());
			throw e;
		} catch (Exception e) {
			infoErrorLog("Error al comprobar que la petición no está cerrada: " + e.getMessage());
			throw e;
		}

	}

	//////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Funcion que validará el contenido de un XML contra el XSD, además
	 * 
	 * @param filePath
	 * @param fileName
	 * @throws RdhiDigitalSignException
	 * @throws SAXException
	 * @throws IOException
	 * @throws RdhiException
	 * @throws RdhiManagerException
	 */
	public void validateXml(String filePath, String fileName)
			throws SAXException, RdhiException, IOException, RdhiManagerException {
		// String fullPath = filePath.concat(fileName);
		SemaphoreAdmin sa = null;
		FileInputStream fis = null;
		try {
			String fullPath = filePath.concat(fileName);
			infoLog("VALIDACIÓN. Validando el fichero XML: " + fullPath);

			sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR_OBJT);

			infoLog("VALIDACIÓN. Tomando validador");

			RdhiJAXBContextSingleton.getSingletonValidatorInstance();

			Validator jaxbValidator = RdhiJAXBContextSingleton.jaxbValidator;

			infoLog("VALIDACIÓN. Validador preparado");

			// Usamos FileInputStream para los paths con caracteres con eNe

			fis = new FileInputStream(fullPath);

			StreamSource streamSource = new StreamSource(fis);
			jaxbValidator.validate(streamSource);

			infoLog("VALIDACIÓN. OK - El fichero XML " + fullPath + " es válido");

		} catch (SAXException e) {
			infoErrorLog("Invalid system identifier : " + e.getMessage());
			throw e;
		} catch (RdhiException e) {
			infoErrorLog("Error en la clase " + this.getClass()
					+ " en el método validateXml al validar el contenido de un XML contra el XSD: " + e.getMessage());
			throw e;
		} catch (FileNotFoundException e) {
			infoErrorLog("Invalid file path: " + e.getMessage());
			throw e;
		} catch (IOException e) {
			infoErrorLog("Error en la clase " + this.getClass()
					+ " en el método validateXml al validar el contenido de un XML contra el XSD: " + e.getMessage());
			throw e;
		} finally {
			try {
				if (fis != null)
					fis.close();
			} catch (IOException ex) {
				infoErrorLog("Error en la clase " + this.getClass()
						+ " en el método validateXml al validar el contenido de un XML contra el XSD: "
						+ ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			}
			if (sa != null) {
				sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR_OBJT);
			}
		}
	}

	/**
	 * Comprobamos la longitud de distintos campos para asegurarnos que no superen
	 * la longitud especificada.
	 * 
	 * @param fileName
	 * @param responseMsg
	 * @throws Exception
	 */
	public void validateResponseAfterUnmarshall(File createdFile, RetainedDataMessage responseMsg,
			VerifyResponse verifyResponse, boolean validateSignature) throws RdhiXmlTechnicalErrorException, Exception {

		boolean error = false;
		String errorDetail = null;
		String errorCode = null;

		try {
			// Campos de información adicional.
			AdditionalInformation additionalInformation = responseMsg == null
					|| responseMsg.getRetainedDataPayload() == null
					|| responseMsg.getRetainedDataPayload().getResponseMessage() == null
					|| responseMsg.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload() == null
					|| responseMsg.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload()
							.getAdditionalInformation() == null ? null
									: responseMsg.getRetainedDataPayload().getResponseMessage()
											.getNationalResponsePayload().getAdditionalInformation();

			if (additionalInformation != null) {
				infoLog("Información adicional recibida");

				String ADDITIONAL_CONTACT_INFO = additionalInformation.getContactInformation() == null ? null
						: additionalInformation.getContactInformation();
				String ADDITIONAL_OTHER_INFO = additionalInformation.getOtherInformation() == null ? null
						: additionalInformation.getOtherInformation();

				// Control del tamaño maximo de los campos e insercion.
				if (ADDITIONAL_CONTACT_INFO != null && ADDITIONAL_CONTACT_INFO.length() > 500) {
					errorCode = ErrorMessageConstants.RDHI_ERROR_CODE_04;
					errorDetail = "El campo ADDITIONAL_CONTACT_INFO supera los 500 caracteres";
					error = true;
				}

				if (ADDITIONAL_OTHER_INFO != null && ADDITIONAL_OTHER_INFO.length() > 500) {
					errorCode = ErrorMessageConstants.RDHI_ERROR_CODE_04;
					errorDetail = "El campo ADDITIONAL_OTHER_INFO supera los 500 caracteres";
					error = true;
				}
			}

			// Si es un responseFailed comprobaremos sus campos.
			ResponseStatus responseStatus = responseMsg == null || responseMsg.getRetainedDataPayload() == null
					|| responseMsg.getRetainedDataPayload().getResponseMessage() == null
					|| responseMsg.getRetainedDataPayload().getResponseMessage().getResponseStatus() == null ? null
							: responseMsg.getRetainedDataPayload().getResponseMessage().getResponseStatus();
			if (responseStatus != null && responseStatus.getResponseFailed() != null) {
				if (responseStatus.getResponseFailed().getContactInformation() != null
						&& responseStatus.getResponseFailed().getContactInformation().length() > 500) {
					errorCode = ErrorMessageConstants.RDHI_ERROR_CODE_04;
					errorDetail = "El campo CONTACT_INFORMATION supera los 500 caracteres";
					error = true;
				}
				if (responseStatus.getResponseFailed().getInformation() != null
						&& responseStatus.getResponseFailed().getInformation().length() > 500) {

					errorCode = ErrorMessageConstants.RDHI_ERROR_CODE_04;
					errorDetail = "El campo INFORMATION supera los 500 caracteres";
					error = true;
				}
			}

			if (validateSignature) {
				// Validacion de la firma
				if (verifyResponse == null || !verifyResponse.isResult()) {
					// errorDetail = verifyResponse.getErrorMessage();
					errorDetail = "La firma del fichero de entrada no es válida";
					errorCode = ErrorMessageConstants.RDHI_ERROR_CODE_06;
					error = true;
				}
			}
			////////////////////
			if (error) {
				LecErrorMsgMgr errorMessageMgr = new LecErrorMsgMgr();
				errorMessageMgr.generateErrorMessageAfterUnmarshal(responseMsg.getRetainedDataHeader(), errorDetail,
						errorCode, createdFile.getName());
				throw new RdhiXmlTechnicalErrorException(errorDetail);
			}

		} catch (RdhiXmlTechnicalErrorException e) {
			infoErrorLog("Error técnico en la clase " + this.getClass()
					+ " en el método validateResponseAfterUnmarshall : " + e.getMessage());
			// Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva
			// el xml a la carpeta de "error"
			throw e;
		} catch (Exception e) {
			infoErrorLog("Error al comprobar la longitud de distintos campos: " + e.getMessage());
			// Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva
			// el xml a la carpeta de "error"
			throw e;
		}
	}

	/**
	 * Metodo que comprueba si el alias recibido existe en BBDD
	 * 
	 * @param leaAlias
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean existLea(String leaAlias) throws RdhiManagerException {
		boolean existLea = false;

		try {
			CustomLeasDAO leasDAO = new CustomLeasDAO();

			String queryLeas = leasDAO.getSelectFromAlias(leaAlias);
			LeasBean leasBean = (LeasBean) leasDAO.getBeanObject(queryLeas, 0);
			if (leasBean != null)
				existLea = true;
		} catch (RdhiDAOException e) {
			infoErrorLog("Error al comprobar si el alias recibido existe en BBDD: " + e.getMessage());
			throw new RdhiManagerException(e.getMessage());
		}

		return existLea;
	}

	// TODO Añadir validación
	//
	// /**
	// * Metodo que valida la cabecera para el modulo de recepcion
	// *
	// * @param filePath Nombre del fichero necesario para el caso en el que haya
	// que eliminarlo de la lista de xml procesados en el WS
	// * @param rdHeaderId
	// * @param retainedDataHeader
	// * @return
	// * @throws RdhiManagerException
	// * @throws RdhiXmlTechnicalErrorException
	// */
	// public void checkXmlHeader(String filePath, String rdHeaderId,
	// RetainedDataHeader retainedDataHeader) throws RdhiManagerException,
	// RdhiXmlTechnicalErrorException
	// {
	// infoLog("Validando la cabecera del xml recibido...");
	// LecErrorMsgMgr errorMsgMgr = new LecErrorMsgMgr();
	// LecIntegrationMgr integrationWithControlMgr = new LecIntegrationMgr();
	// //fileName = FilenameUtils.removeExtension(fileName);
	// try
	// {
	// infoLog("Validamos que existan todos los elementos obligatorios");
	//
	// //Validamos que exitan todos los datos de la cabecera que se indica en el
	// documento Campos necesarios de entrada_v150204
	// if (null == retainedDataHeader.getRequestID().getRequestNumber() ||
	// retainedDataHeader.getRequestID().getRequestNumber().isEmpty())
	// {
	// infoErrorLog("La etiqueta RequestNumber no existe o esta vacía", new
	// RdhiXmlTechnicalErrorException("La etiqueta RequestNumber no existe o esta
	// vacía"));
	// errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader,
	// "requestNumber", ErrorMessageConstants.RDHI_ERROR_CODE_05,fileName);
	//
	// //LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS
	// AL RECOGERLA EN EL PollerReception
	// throw new RdhiXmlTechnicalErrorException("La etiqueta RequestNumber no existe
	// o esta vacía");
	// }
	//
	// //Validamos el formato de los datos
	// infoLog("Todas las etiquetas obligatorias existen. Validamos el contenido");
	//
	// infoLog("Validamos el formato de la fecha y que sea anterior a hoy");
	// //Validando formato de la fecha y que sea una fecha anterior a la del sistema
	// Date sentDate =
	// Utiles.getDateFromGneralizedTimeRDHI(retainedDataHeader.getTimeStamp(),
	// "yyyyMMddHHmmssZZZZ");
	// //obtenemos la fecha actual desde Utiles para asegurarnos que sea la hora con
	// respecto a Madrid
	// Date currentDate = Utiles.getDateGneralizedTimeRDHIFormat();
	// if (!Pattern.matches(RegExpConstants.RDHI_REGEX_GENERALIZEDTIME,
	// retainedDataHeader.getTimeStamp()) || sentDate.after(currentDate))
	// {
	// infoErrorLog("El valor de la etiqueta timStamp no es válida", new
	// RdhiXmlTechnicalErrorException("El valor de la etiqueta timeStamp no es
	// válida"));
	// errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader,
	// "<timeStamp>"+retainedDataHeader.getTimeStamp()+"</timeStamp>",
	// ErrorMessageConstants.RDHI_ERROR_CODE_04,fileName);
	//
	// //LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS
	// AL RECOGERLA EN EL PollerReception
	// throw new RdhiXmlTechnicalErrorException("El valor de la etiqueta timeStamp
	// no es válida");
	// }
	//
	// //Validamos que el LEA exista en BBDD
	// infoLog("Validamos el valor de LeaId");
	// LeasMgr leasMgr = new LeasMgr();
	// if
	// (!leasMgr.existLea(retainedDataHeader.getRequestID().getAuthorisedOrganisationID()))
	// {
	// infoErrorLog("El valor de LeaId no coincide con el que esta en el fichero
	// properties", new RdhiXmlTechnicalErrorException("El valor de LeaId no
	// coincide con el que esta en el fichero properties"));
	// errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader,
	// "<authorisedOrganisationID>"+retainedDataHeader.getRequestID().getAuthorisedOrganisationID()+"</authorisedOrganisationID>",
	// ErrorMessageConstants.RDHI_ERROR_CODE_04,fileName);
	//
	// //LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS
	// AL RECOGERLA EN EL PollerReception
	// throw new RdhiXmlTechnicalErrorException("El valor de LeaId no coincide con
	// el que esta en el fichero properties");
	// }
	//
	// //Comprobamos con la BD
	// //Comprobamos si es valido el CSP recibido
	// infoLog("Comprobamos si es valido el CSP recibido
	// "+retainedDataHeader.getCSPID());
	// integrationWithControlMgr.isValidCsp(retainedDataHeader, fileName);
	//
	// //Comprobacion del requestnumber
	// infoLog("Comprobamos si es valido el requestNumber recibido
	// "+retainedDataHeader.getRequestID().getRequestNumber());
	// integrationWithControlMgr.isValidRequestNumber(retainedDataHeader, fileName);
	//
	// //Comprobacion del codigo de pais
	// infoLog("Comprobamos si es valido el CountryCode recibido
	// "+retainedDataHeader.getRequestID().getCountryCode());
	// integrationWithControlMgr.isValidCountryCode(retainedDataHeader, fileName);
	// }
	// catch (RdhiXmlTechnicalErrorException e)
	// {
	// infoErrorLog(e.getMessage(), e);
	// //LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS
	// AL RECOGERLA EN EL PollerReception
	// throw e;
	// }
	// catch (RdhiManagerException e)
	// {
	// infoErrorLog("Error al validar la cabecera, " + e.getMessage(), e);
	// throw e;
	// }
	// catch (Exception e)
	// {
	// infoErrorLog("Error al validar la cabecera, " + e.getMessage(), e);
	// throw new RdhiManagerException(e.getMessage());
	// }
	// }
}
