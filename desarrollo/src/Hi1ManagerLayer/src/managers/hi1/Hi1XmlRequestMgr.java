package managers.hi1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import org.xml.sax.SAXException;

import GAITA_managers.Hi1GaitaMgr;
import GAITA_managers.Hi1JaxbMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDigitalSignException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import generatedAPIClasses.CourtData;
import generatedAPIClasses.IntegrationDataMessage;
import generatedAPIClasses.ObjectFactory;
import generatedAPIClasses.RequestLIMessage;
import generatedAPIClasses.WarrantData;
import generatedHi1_GAITA_Classes.Request;
import generatedHi1_GAITA_Classes.TargetKey;
import hibernateBeans.AdHierarchyNodesBean;
import hibernateDaos.CourtTypesDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.LeaDepartmentMappingDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.ProcedureTypesDAO;
import hibernateDaos.ProvincesDAO;
import hibernateDaos.TownsDAO;
import hibernateDaos.WarrantAttachmentsDAO;
import hibernateDaos.WarrantsDAO;
import managers.ADDBMgr;
import managers.WmsJaxbMgr;
import utilities.ADUtiles;
import utilities.GAITAHi1JAXBContextSingleton;
import utilities.Utiles;
import utilities.WmsJAXBContextSingleton;
import utilities.constants.Constants;
import utilities.constants.FcConstants;
import utilities.constants.Hi1Constants;
import utilities.constants.PathConstants;
import utilities.constants.SemaphoreConstants;
import utilities.manager.AbstractMgr;
import utilities.semaphores.SemaphoreAdmin;

public class Hi1XmlRequestMgr extends AbstractMgr {

	/**
	 * Clase que coge los datos de la Base De Datos y los mapea en el XML.
	 * 
	 * @param hi1RequestPkId
	 * @param hi1RequestId
	 * @param warrantId
	 * @param priorityId
	 * @param startTime
	 * @param endTime
	 * @param cspId
	 * @param hi1RequestNumber
	 * @param codGrupoId
	 * @param inputFieldId
	 * @param comments
	 * @param interceptionModeId
	 * @param networkId
	 * @param userName
	 * @param creationDate
	 * @param editingUserName
	 * @return
	 * @throws RdhiManagerException
	 */

	public String generateNewRequest(int hi1RequestPkId)
			throws RdhiManagerException {

		String response = null;
		FileOutputStream fos = null;
		try {

			// Clase para crear XML de REQUEST
			ObjectFactory factory = new ObjectFactory();

			// Definimos la clase Integration Data Message
			IntegrationDataMessage integrationDataMsg = factory
					.createIntegrationDataMessage();

			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			hi1RequestsDAO.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1RequestsDAO.select(null, 0);

			integrationDataMsg.setRequestID(hi1RequestsDAO.getREQUEST_ID());

			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(hi1RequestsDAO.getWARRANT_ID());
			warrantsDAO.select(null, 0);

			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1RequestsDAO.getLEA_ID());
			leasDao.select(null, 0);

			String leaName = leasDao.getLEA_ALIAS();
			integrationDataMsg.setLeaID(leaName);

			Hi1CspsMgr hi1CspsMgr = new Hi1CspsMgr();
			String cspAlias = hi1CspsMgr.getCspAliasfromCspId(hi1RequestsDAO
					.getCSP_ID());
			integrationDataMsg.setCspID(cspAlias);

			String codGrupo = ADUtiles.getCodGrupo(hi1RequestsDAO
					.getCOD_GRUPO());

			integrationDataMsg.setRequestGroup(codGrupo);

			DiligenciasPreviasDAO diligenciasPreviasDAO = new DiligenciasPreviasDAO();
			diligenciasPreviasDAO.setDILIG_PREV_ID(warrantsDAO
					.getDILIG_PREV_ID());
			diligenciasPreviasDAO.select(null, 0);
			integrationDataMsg.setRequestCase(diligenciasPreviasDAO
					.getDILIG_PREV_NAME());

			BigInteger bigInt = BigInteger.valueOf(hi1RequestsDAO
					.getSOURCE_SYSTEM_ID());
			integrationDataMsg.setMessageSource(bigInt);

			GregorianCalendar c = new GregorianCalendar();
			c.setTime(new Date());
			XMLGregorianCalendar msgCreationDate = DatatypeFactory
					.newInstance().newXMLGregorianCalendar(c);
			integrationDataMsg.setMessageCreationDate(msgCreationDate);

			integrationDataMsg.setSystemUsers(Utiles
					.blobToString(hi1RequestsDAO.getSYSTEM_USERS()));

			WarrantDataObjectMgr warrantDataMgr = new WarrantDataObjectMgr();
			WarrantData warrantData = warrantDataMgr
					.getWarrantData(hi1RequestsDAO.getWARRANT_ID());
			integrationDataMsg.setWarrantData(warrantData);

			CourtDataMgr courtDataMgr = new CourtDataMgr();
			
			CourtData courtData = courtDataMgr.getCourtData(hi1RequestsDAO
					.getWARRANT_ID());
			
			//Pasamos a mayuscula el nombre del tipo del juzgado
			courtData.setCourtType(courtData.getCourtType().toUpperCase());
			
			//Eliminamos los ceros a la izquierda del numero del juzgado
			courtData.setCourtNumber(String.valueOf(Integer.parseInt(courtData.getCourtNumber())));
			
			integrationDataMsg.setCourtData(courtData);

			RequestLIMessageMgr requestLIMsgMgr = new RequestLIMessageMgr();
			RequestLIMessage requestLIMsg = requestLIMsgMgr
					.getRequestLIMessage(hi1RequestsDAO.getHI1_FILE_TYPE_ID(),
							hi1RequestsDAO.getPRIORITY_ID(),
							hi1RequestsDAO.getCREATION_DATE(),
							hi1RequestsDAO.getSTART_DATE(),
							hi1RequestsDAO.getEND_DATE(),
							hi1RequestsDAO.getINTERCEPTION_MODE_ID(),
							hi1RequestsDAO.getINPUT_FIELD_ID(),
							hi1RequestsDAO.getNETWORK_ID(),
							hi1RequestsDAO.getDELIVERY_AUDIO_TYPE_ID(),
							hi1RequestsDAO.getLIID(),
							hi1RequestsDAO.getCSP_MESSAGE());
			integrationDataMsg.setRequestLIMessage(requestLIMsg);

			response = getXmlByIntegrationDataMsg(integrationDataMsg,
					hi1RequestsDAO.getLIID(), hi1RequestsDAO.getLEA_ID(),
					hi1RequestPkId);

		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} finally {
			if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					errorLog(e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
		return response;

	}

	/**
	 * Clase que coge los datos de la Base De Datos y los mapea en el XML.
	 * 
	 * @param hi1RequestPkId
	 * @param hi1RequestId
	 * @param warrantId
	 * @param priorityId
	 * @param startTime
	 * @param endTime
	 * @param cspId
	 * @param hi1RequestNumber
	 * @param codGrupoId
	 * @param inputFieldId
	 * @param comments
	 * @param interceptionModeId
	 * @param networkId
	 * @param userName
	 * @param creationDate
	 * @param editingUserName
	 * @return
	 * @throws RdhiManagerException
	 */

	public String generateNewRequestAPI( Hi1RequestsDAO hi1RequestsDAO, WarrantsDAO warrantsDAO )
			throws RdhiManagerException {

		String response = null;
		FileOutputStream fos = null;
		try {
			
			// Creamos y llenamos el dao de LEA para conseguir su alias
			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1RequestsDAO.getLEA_ID());
			leasDao.select(null, 0);
			
			/*recuperar a partir de ad_h_node_id de la tabla de la peticion, la cadena de grupo entera y luego pasarla al getcodgrupo de abajo*/
			//recuperamos el AdHierarchyNodesBean a partir del ad_h_node_id de la request
			ADDBMgr addbMgr = new ADDBMgr();
			AdHierarchyNodesBean aHNB = addbMgr.getAdHNodeBeanFromADHnodeId(hi1RequestsDAO.getAD_H_NODE_ID());
			//guardamos el codigo de grupo en una variable y lo seteamos al integrationDataMsg
			String codGrupo = aHNB.getCOD_H_NODE_STR();
			
			
			Hi1CspsMgr hi1CspsMgr = new Hi1CspsMgr();
			// Conseguimos el CSP_ALIAS
			String cspAlias = hi1CspsMgr.getCspAliasfromCspId(warrantsDAO.getCSP_ID());
			
			// instanciamos el dao de diligencias previas y lo cargamos a partir del leaId del warrant
			DiligenciasPreviasDAO diligenciasPreviasDAO = new DiligenciasPreviasDAO();
			diligenciasPreviasDAO.setDILIG_PREV_ID(warrantsDAO
					.getDILIG_PREV_ID());
			diligenciasPreviasDAO.select(null, 0);
			
					
			//creamos un calendario para poner la fecha actual en el formato adecuado
			GregorianCalendar c = new GregorianCalendar();
			c.setTime(new Date());
			XMLGregorianCalendar msgCreationDate = DatatypeFactory
					.newInstance().newXMLGregorianCalendar(c);
			
			//Conseguimos todos los datos que necesitamos para generar el XML
			WarrantAttachmentsDAO warrantAttachmentDAO = new WarrantAttachmentsDAO();
			warrantAttachmentDAO.setWARRANT_ATTACHMENT_ID(warrantsDAO.getWARRANT_ATTACHMENT_ID());
			warrantAttachmentDAO.select(null,0);
			
			String AttachmentWarrantFileName = warrantAttachmentDAO.getWARRANT_FILENAME();
			String attachmentWarrantPath = warrantAttachmentDAO.getWARRANT_ATTACHMENT_PATH();
			FileUtilities fileUtil = new FileUtilities();
			byte[] fileContent =  fileUtil.getFileContentByPath(attachmentWarrantPath, AttachmentWarrantFileName);
			
			CourtsDAO courtsDAO = new CourtsDAO();
			courtsDAO.setCOURT_ID(warrantsDAO.getCOURT_ID());
			courtsDAO.select(null, 0);
			
			ProvincesDAO provincesDAO = new ProvincesDAO();
			provincesDAO.setPROVINCE_ID(courtsDAO.getPROVINCE_ID());
			provincesDAO.select(null, 0);
			
			TownsDAO townsDAO = new TownsDAO();
			townsDAO.setTOWN_ID(courtsDAO.getTOWN_ID());
			townsDAO.select(null, 0);
			
			ProcedureTypesDAO procedureTypesDAO = new ProcedureTypesDAO();
			procedureTypesDAO.setPROCEDURE_TYPE_ID(warrantsDAO.getPROCEDURE_TYPE_ID());
			procedureTypesDAO.select(null, 0);
			
			
			CourtTypesDAO courtTypesDAO = new CourtTypesDAO();
			courtTypesDAO.setCOURT_TYPE_ID(courtsDAO.getCOURT_TYPE_ID());
			courtTypesDAO.select(null, 0);
			
			
			
			//instanciamos el mappeador de XML y le pasamos los datos que habiamos recogido
			Hi1RequestXmlMappingMgr hi1RequestXmlMapping = new Hi1RequestXmlMappingMgr();
			
			//damos formato a la fecha de creacion del mandamiento
			XMLGregorianCalendar warrantDocCreationDate = Utiles.getXMLGregorianCalendarFormat(warrantsDAO.getWARRANT_DOCUMENT_DATE());
			
			//mapeamos los datos de WarrantData
			WarrantData warrantData = hi1RequestXmlMapping.mappingWarrantData(warrantDocCreationDate, warrantsDAO.getWARRANT_ID_XML(), AttachmentWarrantFileName, attachmentWarrantPath, fileContent);
			//mapeamos los datos de courtData 
			//Cambios ticket 3868
			//Pasamos a mayuscula el nombre del tipo del juzgado
			String courtTypeUpper = courtTypesDAO.getCOURT_TYPE_NAME().toUpperCase();
			//Eliminamos los ceros a la izquierda del numero del juzgado
			String formattedCourtNumber = String.valueOf( Integer.parseInt(courtsDAO.getCOURT_NUMBER()) ) ;
			CourtData courtData = hi1RequestXmlMapping.mappingCourtData(provincesDAO.getPROVINCE_CODE(), townsDAO.getTOWN_CODE_XML(), courtTypeUpper, formattedCourtNumber, procedureTypesDAO.getPROCEDURE_TYPE_DESC(), warrantsDAO.getPROCEDURE_NUMBER());
			//CourtData courtData = hi1RequestXmlMapping.mappingCourtData(provincesDAO.getPROVINCE_CODE(), townsDAO.getTOWN_CODE_XML(), courtTypesDAO.getCOURT_TYPE_NAME(), courtsDAO.getCOURT_NUMBER(), procedureTypesDAO.getPROCEDURE_TYPE_DESC(), warrantsDAO.getPROCEDURE_NUMBER());
			
			
			//formateamos los campos necesarios para LiMessage
			BigInteger hi1FileTypeBigInt = BigInteger.valueOf(hi1RequestsDAO.getHI1_FILE_TYPE_ID());
			BigInteger bigPriority = BigInteger.valueOf(hi1RequestsDAO.getPRIORITY_ID());
			XMLGregorianCalendar hi1CreationDate = Utiles.getXMLGregorianCalendarFormat(hi1RequestsDAO.getCREATION_DATE());
			XMLGregorianCalendar hi1StartDate = Utiles.getXMLGregorianCalendarZuluFormat(hi1RequestsDAO.getSTART_DATE());
			XMLGregorianCalendar hi1EndDate = Utiles.getXMLGregorianCalendarZuluFormat(hi1RequestsDAO.getEND_DATE());
			
			//Mapeamos RequestLIMessage
			RequestLIMessage requestLIMsg = hi1RequestXmlMapping.mappingRequestLIMessage(hi1FileTypeBigInt,
					bigPriority,
					hi1CreationDate,
					hi1StartDate,
					hi1EndDate,
					hi1RequestsDAO.getINTERCEPTION_MODE_ID(),
					hi1RequestsDAO.getINPUT_FIELD_ID(),
					hi1RequestsDAO.getNETWORK_ID(),
					hi1RequestsDAO.getDELIVERY_AUDIO_TYPE_ID(),
					hi1RequestsDAO.getFINAL_LIID(),
					hi1RequestsDAO.getCSP_MESSAGE());

			
			//Mapeamos IntegrationDataMessage
			IntegrationDataMessage integrationDataMsg = hi1RequestXmlMapping.mappingIntegrationDataMessage(hi1RequestsDAO.getREQUEST_ID(), leasDao.getLEA_ALIAS(), cspAlias, codGrupo, diligenciasPreviasDAO
					.getDILIG_PREV_NAME(), BigInteger.valueOf(hi1RequestsDAO
							.getSOURCE_SYSTEM_ID()), msgCreationDate, Utiles
							.blobToString(hi1RequestsDAO.getSYSTEM_USERS()), warrantData, courtData, requestLIMsg);
			

			//Generamos el XML y devolvemos su nombre en response
			response = getXmlByIntegrationDataMsgAPI(integrationDataMsg,
					hi1RequestsDAO.getFINAL_LIID(), 
					warrantsDAO.getLEA_ID(),
					hi1RequestsDAO.getHI1_REQUEST_PK_ID());

		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} finally {
			if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					errorLog(e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
		return response;

	}
	
	
	/**
	 * Método con el que se genera el XML a partir del elemento
	 * IntegrationDataMsg
	 * 
	 * @param intDataMsg
	 * @param liid
	 * @return
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	private String getXmlByIntegrationDataMsg(
			IntegrationDataMessage intDataMsg, String liid, int leaId,
			int hi1RequestPkId) throws RdhiCopyFileException,
			RdhiManagerException {

		String response = null;
		FileUtilities fUtilities = new FileUtilities();
		Hi1RequestsFileMgr hi1RequestsFileMgr = new Hi1RequestsFileMgr();
		PathItem pi;
		String fileName = "";
		String filePath = "";

		try {

			/*
			 * inicializamos el tipo de ruta a pendiente de envio ya que se
			 * generaran ahi al principio.
			 */
			int cPathType = PathConstants.PT_HI1_ENV_PTE_ENVIO;

			/* Inicializamos los campos que necesitaremos en la ruta */
			pi = new PathItem();
			pi.loadHi1PathItembyLiid(intDataMsg.getRequestID());

			/* Generamos el nombre del fichero */
			IntegrationDataMsgMgr intDataMsgMgr = new IntegrationDataMsgMgr();
			fileName = intDataMsgMgr.getFileNameByIntegrationDataMsg(liid);

			/* generamos la ruta donde guardaremos el fichero */
			filePath = fUtilities.getPathByPathType(cPathType, pi);

			/**
			 * COMPROBAMOS SI LA CONFIGURACION PARA LA GENERACION DEL XML ES DE
			 * LA API DE INTEGRACION O TIPO GAITA
			 */
			String config = Utiles.readConfig(Constants.API_CONFIGURATION_HI1,
					"DWMSConfig");

			if (Boolean.valueOf(config)) {
				Hi1CspsMgr hi1CspMgr = new Hi1CspsMgr();
				//Ticket 4199
				// Si la CSP es una operadora virtual de TME cambiamos el valor de csp_id por el alias del host (TME)
				//intDataMsg.setCspID(hi1CspMgr.getCspAliasTME(intDataMsg.getCspID()));
				intDataMsg.setCspID(hi1CspMgr.getCspHostSpCasesAlias(intDataMsg.getCspID()));
				
				/* Generamos el fichero a traves de jaxb */
				WmsJaxbMgr wmsJaxbMgr = new WmsJaxbMgr();
				wmsJaxbMgr.doMarshal(intDataMsg, filePath, fileName);
				/* firmamos el fichero */
				// signXml(filePath, fileName);
				/* validamos el fichero */
				validateXml(filePath, fileName);
			} else {

				Request request = getGaitaRequestData(hi1RequestPkId,
						intDataMsg);
				Hi1JaxbMgr hi1JaxbMgr = new Hi1JaxbMgr();
				hi1JaxbMgr.doMarshal(request, filePath, fileName);
				/* firmamos el fichero */
				// signXml(filePath, fileName);
				validateXmlGaita(filePath, fileName);
			}

			/* actualizamos los datos en la BD */
			savePathGeneratedFile(intDataMsg, filePath, fileName);

			/* utilizamos como respuesta la ruta del fichero creado */
			response = fileName;

			/*
			 * Movemos el/los ficheros dependiendo de el tipo y las peticiones
			 * confirmadas
			 */
			moveRelatedXmls(intDataMsg, pi, leaId);

		} catch (RdhiCopyFileException e) {
			errorLog(e.getMessage(), e);
			// NO CAMBIAR EL TIPO DE EXCEPCION QUE LANZAMOS, SE CAPTURA ESTE
			// TIPO DE EXCEPCION PARA CONTROLAR UN CASO CONCRETO
			// Se controla el error al copiar las peticiones. En este caso se
			// muestra un mensaje distinto al usuario y se limpia el formulario
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiCopyFileException(e.getMessage());
		} catch (SAXException e) {
			errorLog("Error en la validación del XML. " + e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		// catch (RdhiDigitalSignException e) {
		// errorLog("Error en la generación de la firma del XML. "+e.getMessage(),
		// e);
		// response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
		// throw new RdhiManagerException(e.getMessage());
		// }
		catch (IOException e) {
			errorLog("Error en la validación del XML. " + e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiManagerException e) {
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		} finally {
			if (Hi1Constants.HI1_REQUEST_RESPONSE_FAIL.equals(response)) {
				// RollBack
				hi1RequestsFileMgr.onFailRollBack(filePath, fileName,
						intDataMsg);
			}
		}
		return response;
	}

	/**
	 * Método con el que se genera el XML a partir del elemento
	 * IntegrationDataMsg
	 * 
	 * @param intDataMsg
	 * @param liid
	 * @return
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	private String getXmlByIntegrationDataMsgAPI(
			IntegrationDataMessage intDataMsg, String liid, int leaId,
			int hi1RequestPkId) throws RdhiCopyFileException,
			RdhiManagerException {

		String response = null;
		FileUtilities fUtilities = new FileUtilities();
		Hi1RequestsFileMgr hi1RequestsFileMgr = new Hi1RequestsFileMgr();
		PathItem pi;
		String fileName = "";
		String filePath = "";
		Hi1CspsMgr hi1CspMgr = new Hi1CspsMgr();
		
		try {

			/*
			 * inicializamos el tipo de ruta a pendiente de envio ya que se
			 * generaran ahí.
			 */
			int cPathType = PathConstants.PT_HI1_ENV_PTE_ENVIO;

			/* Inicializamos los campos que necesitaremos en la ruta */
			pi = new PathItem();
			pi.loadHi1PathItembyLiid(intDataMsg.getRequestID());

			/* Generamos el nombre del fichero */
			IntegrationDataMsgMgr intDataMsgMgr = new IntegrationDataMsgMgr();
			
			//Modificamos el liid que usaremos en el nombre para que contenga la operadora del CSP_ID ya que puede ser una petición hija
//			String [] splittedLiid = liid.split("_");
//			splittedLiid[1] = intDataMsg.getCspID();
//			liid = splittedLiid[0] + "_" + splittedLiid[1] + "_" + splittedLiid[2] + "_" + splittedLiid[3];
			fileName = intDataMsgMgr.getFileNameByIntegrationDataMsg(liid);	
			
			//Ticket 4199
			// Si la CSP es una operadora virtual de TME cambiamos el valor de csp_id por el alias del host (TME)
			//intDataMsg.setCspID(hi1CspMgr.getCspAliasTME(intDataMsg.getCspID()));
			intDataMsg.setCspID(hi1CspMgr.getCspHostSpCasesAlias(intDataMsg.getCspID()));
			
			/* generamos la ruta donde guardaremos el fichero */
			filePath = fUtilities.getPathByPathType(cPathType, pi);


				/* Generamos el fichero a traves de jaxb */
				WmsJaxbMgr wmsJaxbMgr = new WmsJaxbMgr();
				wmsJaxbMgr.doMarshal(intDataMsg, filePath, fileName);
				/* firmamos el fichero */
				// signXml(filePath, fileName);
				/* validamos el fichero */
				validateXml(filePath, fileName);


			/* actualizamos los datos en la BD */
			savePathGeneratedFile(intDataMsg, filePath, fileName);

			/* utilizamos como respuesta la ruta del fichero creado */
			response = fileName;

		} catch (SAXException e) {
			errorLog("Error en la validación del XML. " + e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		catch (IOException e) {
			errorLog("Error en la validación del XML. " + e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiManagerException e) {
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		} finally {
			if (Hi1Constants.HI1_REQUEST_RESPONSE_FAIL.equals(response)) {
				// RollBack
				hi1RequestsFileMgr.onFailRollBack(filePath, fileName,
						intDataMsg);
			}
		}
		return response;
	}
	
	/**
	 * Funcion que validará un xml
	 * 
	 * @param filePath
	 * @param fileName
	 * @throws RdhiDigitalSignException
	 * @throws SAXException
	 * @throws IOException
	 * @throws RdhiException
	 * @throws RdhiManagerException
	 */
	private void validateXml(String filePath, String fileName)
			throws SAXException, RdhiException, IOException,
			RdhiManagerException {

		String fullPath = filePath.concat(fileName);
		SemaphoreAdmin sa = null;
		FileInputStream fis = null;

		try {
			infoLog("-- VALIDACIÓN. Validando el fichero XML: " + fullPath);

			sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_HI1_VALIDATOR);

			infoLog("-- VALIDACIÓN. Tomando validador");

			WmsJAXBContextSingleton.getSingletonValidatorInstance();

			Validator jaxbValidator = WmsJAXBContextSingleton.jaxbValidator;

			infoLog("-- VALIDACIÓN. Validador preparado");

			// Usamos FileInputStream para los paths con caracteres con eNe

			fis = new FileInputStream(fullPath);

			StreamSource streamSource = new StreamSource(fis);
			jaxbValidator.validate(streamSource);

			infoLog("-- VALIDACIÓN. OK - El fichero XML " + fullPath
					+ " es válido.");

		} catch (SAXException e) {
			throw e;
		} catch (RdhiException e) {
			throw e;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		} finally {
			try {
				if (fis != null)
					fis.close();
			} catch (IOException ex) {
				errorLog(ex.getMessage(), ex);
				throw new RdhiManagerException(ex.getMessage());
			}
			if (sa != null) {
				sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_HI1_VALIDATOR);
			}
		}
	}

	/**
	 * Funcion que nos guardara las rutas donde los ficheros se generaron
	 * temporalemente
	 * 
	 * @param rdm
	 * @param filePath
	 * @param fileName
	 * @throws RdhiManagerException
	 */
	private void savePathGeneratedFile(IntegrationDataMessage intDataMsg,
			String filePath, String fileName) throws RdhiManagerException {
		String requestId = intDataMsg.getRequestID();
		Hi1RequestsMgr.updateHi1RequesPathByRequestId(filePath, fileName,
				requestId);
	}

	/**
	 * Funcion que realizará el movimiento de fichero a su carpeta
	 * correspondiente
	 * 
	 * @param intDataMsg
	 * @param filePath
	 * @param fileName
	 * @param pi
	 * @param hi1ReqNumber
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	private void moveRelatedXmls(IntegrationDataMessage intDataMsg,
			PathItem pi, int leaId) throws RdhiCopyFileException,
			RdhiManagerException {

		Hi1RequestsFileMgr hi1RequestFileMgr = new Hi1RequestsFileMgr();
		String warrantIdXml = intDataMsg.getWarrantData().getWarrantID();
		String requestId = intDataMsg.getRequestID();
		String liid = intDataMsg.getRequestLIMessage().getLIParameters()
				.getTargetKey().getLIID();
		int fileTypeId = intDataMsg.getRequestLIMessage().getRequestMode()
				.intValue();
		hi1RequestFileMgr.moveRequestFiles(warrantIdXml, liid, fileTypeId,
				requestId, leaId);

	}

	/**********************************************/
	/** Metodos para la generacion del XML de GAITA */
	/**********************************************/

	/**
	 * Método para mapear los datos en el objeto Request, clase generada a
	 * partir del .xsd de GAITA
	 * 
	 * @param hi1RequestPkId
	 * @param intDataMsg
	 * @return
	 * @throws RdhiManagerException
	 */
	public Request getGaitaRequestData(int hi1RequestPkId,
			IntegrationDataMessage intDataMsg) throws RdhiManagerException {

		// Clase para crear XML de REQUEST del proyecto de GAITA
		generatedHi1_GAITA_Classes.ObjectFactory factory = new generatedHi1_GAITA_Classes.ObjectFactory();

		Request request = factory.createRequest();
		try {
			Hi1GaitaMgr gaitaMgr = new Hi1GaitaMgr();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			hi1RequestsDAO.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1RequestsDAO.select(null, 0);

			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(hi1RequestsDAO.getWARRANT_ID());
			warrantsDAO.select(null, 0);

			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1RequestsDAO.getLEA_ID());
			leasDao.select(null, 0);
			String leaName = leasDao.getLEA_ALIAS();

			Hi1CspsMgr cspMgr = new Hi1CspsMgr();
			String cspName = cspMgr
					.getCspNamefromCspId(warrantsDAO.getCSP_ID());

			int diligPrevId = warrantsDAO.getDILIG_PREV_ID();
			DiligenciasPreviasDAO diligenciasPreviasDAO = new DiligenciasPreviasDAO();
			diligenciasPreviasDAO.setDILIG_PREV_ID(diligPrevId);
			diligenciasPreviasDAO.select(null, 0);
			String year = Integer.toString(diligenciasPreviasDAO.getYEAR());
			// Formaremos una cadena de diligencias previas diferente para el
			// XML de GAITA
			// String diligenciasPrevias =
			// diligenciasPreviasDAO.getDILIG_PREV_NAME();
			// dsName que usaremos para recuperar los datos necesarios de las
			// diferentes OUs
			String dsName = hi1RequestsDAO.getCOD_GRUPO();

			// Se modifica para que siempre sea 1 en XML de GAITA - Por los
			// requerimientos del ticket: 0003084
			// if (!"".equals(warrantsDAO.getORIGINAL_WARRANT_DATE())){
			// request.setOriginalWarrantExist(1);
			// } else {
			// request.setOriginalWarrantExist(0);
			// }
			request.setOriginalWarrantExist(1);

			request.setRequestMode(hi1RequestsDAO.getHI1_FILE_TYPE_ID());
			request.setIsUrgent(hi1RequestsDAO.getPRIORITY_ID());

			String leaMcName = leaName + "_" + cspName;
			request.setLEAMcName(leaMcName);

			XMLGregorianCalendar hi1StartDate = Utiles
					.getXMLGregorianCalendarFormat(hi1RequestsDAO
							.getSTART_DATE());
			request.setStartTime(hi1StartDate);
			XMLGregorianCalendar hi1EndDate = Utiles
					.getXMLGregorianCalendarFormat(hi1RequestsDAO.getEND_DATE());
			request.setEndTime(hi1EndDate);
			/**TICKET 0003176*/
			//XMLGregorianCalendar warrantCreationDate = Utiles.getXMLGregorianCalendarFormat(warrantsDAO.getWARRANT_CREATION_DATE());
			//request.setWarrantCreationDate(warrantCreationDate);
			XMLGregorianCalendar warrantDocDate = Utiles.getXMLGregorianCalendarFormat(warrantsDAO.getWARRANT_DOCUMENT_DATE());
			request.setWarrantCreationDate(warrantDocDate);
			// Creation DATE
			XMLGregorianCalendar hi1CreationDate = Utiles
					.getXMLGregorianCalendarFormat(hi1RequestsDAO
							.getCREATION_DATE());

			BigInteger bigIntModeId = BigInteger.valueOf(hi1RequestsDAO
					.getINTERCEPTION_MODE_ID());

			request.setInterceptionMode(bigIntModeId);

			// String codGrupo = ADUtiles.getGrupo(dsName);
			// Request Case = Unidad + Especialidad
			String especialidad = ADUtiles.getEspecialidad(dsName);
			String unidad = ADUtiles.getUnidad(dsName);
			//0003123: [GAITA] Cambio generacion XML
			String grupo = ADUtiles.getGrupo(dsName);
			String hi1Case = unidad + "_" + especialidad + "_" + grupo;
			String hi1DiligenciaPreviaStr = gaitaMgr
					.generarDiligenciaPreviaXMLGaita(warrantsDAO, hi1Case);

			request.setRequestCase(hi1Case);
			/**
			 * EN LUGAR DE USAR LAS DILIGENCIAS PREVIAS QUE GENERAMOS Y
			 * ALMACENAMOS EN BBDD, será necesario modificar la cadena para la
			 * generación de los XML de hi1 VERINT
			 */
			request.setRequestSubCase(hi1DiligenciaPreviaStr);

			request.setCreatedBy(hi1RequestsDAO.getUSER_NAME());
			String listaUsuarios = Utiles.blobToString(hi1RequestsDAO
					.getSYSTEM_USERS());
			request.setUsuariosSistema(listaUsuarios);

			// Editar caso ETI
			Request.CasoETI casoEti = new Request.CasoETI();
			// El caso ETI lvl 1 será Unidad + Especialidad
			casoEti.setCasoNivel1(hi1Case);
			//0003159: [GAITA] Modificar el valor de caso_nivel_2 y Procedure Year
			String procedureNumber = warrantsDAO.getPROCEDURE_NUMBER();
			String procedureNumberYear = procedureNumber.substring(procedureNumber.length()-4, procedureNumber.length());
			casoEti.setCasoNivel2(procedureNumberYear);
//			casoEti.setCasoNivel2(year);
			/**
			 * EN LUGAR DE USAR LAS DILIGENCIAS PREVIAS QUE GENERAMOS Y
			 * ALMACENAMOS EN BBDD, será necesario modificar la cadena para la
			 * generación de los XML de hi1 de BAE
			 */
			casoEti.setCasoNivel3(gaitaMgr.getCasoLvl3(warrantsDAO));
			request.setCasoETI(casoEti);

			// Añadimos el comentario de la operadora
			request.setCSPName(cspName);
			request.setCSPMessage(hi1RequestsDAO.getCSP_MESSAGE());

			// Se cargara el valor INFORMACION o ASUNTOS INTERNOS en funcion de
			// la OU del usuario.
			LeaDepartmentMappingDAO leaDepartmentDao = new LeaDepartmentMappingDAO();
			leaDepartmentDao.setLEA_DEPARTMENT_ID(leasDao
					.getLEA_DEPARTMENT_ID());
			leaDepartmentDao.select(null, 0);
			request.setLEAGroupName(leaDepartmentDao.getGAITA_LEA_GROUP_NAME());

			/**
			 * Seteamos el adjunto del mandamiento a partir del
			 * integrationDataMessage
			 */
			Request.WarrantAttachments warrantAttachments = new Request.WarrantAttachments();
			Request.WarrantAttachments.WarrantAttachment warrantAttachmentData = new Request.WarrantAttachments.WarrantAttachment();
			warrantAttachmentData.setWarrantAttachmentName(intDataMsg
					.getWarrantData().getWarrantAttachmentFileName());
			warrantAttachmentData.setFileContent(intDataMsg.getWarrantData()
					.getWarrantAttachment());
			// IsWarrant Siempre será 1
			warrantAttachmentData.setIsWarrant(1);
			warrantAttachments.getWarrantAttachment()
					.add(warrantAttachmentData);
			request.setWarrantAttachments(warrantAttachments);

//			String GAITA_REQUEST_NUMBER = gaitaMgr.getGaitaReqNumber(
//					hi1RequestsDAO.getLIID(), hi1CreationDate.getYear());
			
			//0003155: [Gaita][HI1] Se ha pedido modificar el campo <case_id>
			String GAITA_REQUEST_NUMBER = hi1RequestsDAO.getLIID();
			// Seteamos los campos especificos.
			request.setSpecificFields(gaitaMgr.mapSpecificFields(warrantsDAO,
					hi1RequestsDAO.getLIID(), dsName));

			// Llamamos al manager de RequestType
			Request.RequestType requestType = new Request.RequestType();
			TargetKey targetKey = gaitaMgr.mapTargetKey(
					hi1RequestsDAO.getINPUT_FIELD_ID(),
					hi1RequestsDAO.getNETWORK_ID(),
					hi1RequestsDAO.getDELIVERY_AUDIO_TYPE_ID(),
					GAITA_REQUEST_NUMBER);
			requestType.setTargetKey(targetKey);
			request.setRequestType(requestType);

			/**
			 * FIXME ENTENDEMOS QUE DEBERIA SER ADJUNTOS EN LUGAR DE WARRANT
			 * ATTACHMENTS. ??
			 */
			boolean existAttach = (warrantAttachments != null);
			request.setHasAttachments(existAttach);

			return request;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Funcion que validará un xml contra el XSD de GAITA
	 * 
	 * @param filePath
	 * @param fileName
	 * @throws RdhiDigitalSignException
	 * @throws SAXException
	 * @throws IOException
	 * @throws RdhiException
	 * @throws RdhiManagerException
	 */
	private void validateXmlGaita(String filePath, String fileName)
			throws SAXException, RdhiException, IOException,
			RdhiManagerException {

		String fullPath = filePath.concat(fileName);
		SemaphoreAdmin sa = null;
		FileInputStream fis = null;

		try {
			infoLog("-- VALIDACIÓN. Validando el fichero XML de GAITA: "
					+ fullPath);

			sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_HI1_VALIDATOR);

			infoLog("-- VALIDACIÓN XML GAITA. Tomando validador");

			GAITAHi1JAXBContextSingleton.getSingletonValidatorInstance();

			Validator jaxbValidator = GAITAHi1JAXBContextSingleton.jaxbValidator;

			infoLog("-- VALIDACIÓN XML GAITA. Validador preparado");

			// Usamos FileInputStream para los paths con caracteres con eNe
			fis = new FileInputStream(fullPath);

			StreamSource streamSource = new StreamSource(fis);
			jaxbValidator.validate(streamSource);

			infoLog("-- VALIDACIÓN. OK - El fichero XML de GAITA" + fullPath
					+ " es válido.");

		} catch (SAXException e) {
			throw e;
		} catch (RdhiException e) {
			throw e;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		} finally {
			try {
				if (fis != null)
					fis.close();
			} catch (IOException ex) {
				errorLog(ex.getMessage(), ex);
				throw new RdhiManagerException(ex.getMessage());
			}
			if (sa != null) {
				sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_HI1_VALIDATOR);
			}
		}
	}

	
	/**
	 * Metodo que genera el fichero XML para una peticion de HI1 API dy que devuelve el nombre de dicho fichero
	 * 
	 * @param hi1ReqPkId
	 * @param cspInfoValue
	 * @param infoPathId
	 * @param fc002Id
	 * @param fc001Id
	 * @return
	 * @throws Exception
	 */
	public String generateXmlApiRequestFile(int hi1ReqPkId, long cspInfoValue, int infoPathId, long fc002Id, long fc001Id) throws Exception {
		
		Hi1WarrantModuleMgr warrantMgr = new Hi1WarrantModuleMgr();
		IntegrationDataMsgMgr intDataMsgMgr = new IntegrationDataMsgMgr();
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		Hi1CspsMgr hi1CspMgr = new Hi1CspsMgr();
		Hi1RequestXmlMappingMgr hi1RequestXmlMapping = new Hi1RequestXmlMappingMgr();
		
		Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
		WarrantsDAO warrantsDAO = new WarrantsDAO();
		WarrantAttachmentsDAO warrantAttachmentDAO = new WarrantAttachmentsDAO();
		CourtsDAO courtsDAO = new CourtsDAO();
		ProvincesDAO provincesDAO = new ProvincesDAO();
		TownsDAO townsDAO = new TownsDAO();
		ProcedureTypesDAO procedureTypesDAO = new ProcedureTypesDAO();
		CourtTypesDAO courtTypesDAO = new CourtTypesDAO();
		
		FileUtilities fUtilities = new FileUtilities();
		PathItem pi = new PathItem();
		FileOutputStream fos = null;
		String fileName = "";
		String filePath = "";
		
		try {
			/* Cargamos los datos de la peticion de HI1 y del mandamiento en sus respectivos DAOs */
			hi1RequestsDAO.setHI1_REQUEST_PK_ID(hi1ReqPkId);
			hi1RequestsDAO.select(null, 0);
			warrantsDAO = warrantMgr.getWarrantData(hi1RequestsDAO.getWARRANT_ID());
			
			/* Creamos y llenamos el dao de LEA para conseguir su alias */
			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1RequestsDAO.getLEA_ID());
			leasDao.select(null, 0);
			
			/* Recuperamos el AdHierarchyNodesBean a partir del ad_h_node_id de la request */
			ADDBMgr addbMgr = new ADDBMgr();
			AdHierarchyNodesBean aHNB = addbMgr.getAdHNodeBeanFromADHnodeId(hi1RequestsDAO.getAD_H_NODE_ID());
			//guardamos el codigo de grupo en una variable y lo seteamos al integrationDataMsg
			String codGrupo = aHNB.getCOD_H_NODE_STR();		
			
			
			/* Conseguimos el CSP_ALIAS */
			String cspAlias = hi1CspMgr.getCspAliasfromCspId(warrantsDAO.getCSP_ID());
			
			
			/* Instanciamos el dao de diligencias previas y lo cargamos a partir del leaId del warrant */
			DiligenciasPreviasDAO diligenciasPreviasDAO = new DiligenciasPreviasDAO();
			diligenciasPreviasDAO.setDILIG_PREV_ID(warrantsDAO
					.getDILIG_PREV_ID());
			diligenciasPreviasDAO.select(null, 0);
			
					
			/* Creamos un calendario para poner la fecha actual en el formato adecuado */
			GregorianCalendar c = new GregorianCalendar();
			c.setTime(new Date());
			XMLGregorianCalendar msgCreationDate = DatatypeFactory
					.newInstance().newXMLGregorianCalendar(c);
			
			/* Conseguimos todos los datos que necesitamos para generar el XML */
			warrantAttachmentDAO.setWARRANT_ATTACHMENT_ID(warrantsDAO.getWARRANT_ATTACHMENT_ID());
			warrantAttachmentDAO.select(null,0);
			
			String AttachmentWarrantFileName = warrantAttachmentDAO.getWARRANT_FILENAME();
			String attachmentWarrantPath = warrantAttachmentDAO.getWARRANT_ATTACHMENT_PATH();
			FileUtilities fileUtil = new FileUtilities();
			byte[] fileContent =  fileUtil.getFileContentByPath(attachmentWarrantPath, AttachmentWarrantFileName);
			
			courtsDAO.setCOURT_ID(warrantsDAO.getCOURT_ID());
			courtsDAO.select(null, 0);
			
			provincesDAO.setPROVINCE_ID(courtsDAO.getPROVINCE_ID());
			provincesDAO.select(null, 0);
			
			townsDAO.setTOWN_ID(courtsDAO.getTOWN_ID());
			townsDAO.select(null, 0);
			
			procedureTypesDAO.setPROCEDURE_TYPE_ID(warrantsDAO.getPROCEDURE_TYPE_ID());
			procedureTypesDAO.select(null, 0);
			
			courtTypesDAO.setCOURT_TYPE_ID(courtsDAO.getCOURT_TYPE_ID());
			courtTypesDAO.select(null, 0);
		
			
			/* Damos formato a la fecha de creacion del mandamiento */
			XMLGregorianCalendar warrantDocCreationDate = Utiles.getXMLGregorianCalendarFormat(warrantsDAO.getWARRANT_DOCUMENT_DATE());
			
			/* Mapeamos los datos de WarrantData */
			WarrantData warrantData = hi1RequestXmlMapping.mappingWarrantData(warrantDocCreationDate, warrantsDAO.getWARRANT_ID_XML(), AttachmentWarrantFileName, attachmentWarrantPath, fileContent);
			
			/* Mapeamos los datos de courtData 
				Cambios ticket 3868
				Pasamos a mayuscula el nombre del tipo del juzgado
			*/
			String courtTypeUpper = courtTypesDAO.getCOURT_TYPE_NAME().toUpperCase();
			
			/* Eliminamos los ceros a la izquierda del numero del juzgado */
			String formattedCourtNumber = String.valueOf( Integer.parseInt(courtsDAO.getCOURT_NUMBER()) ) ;
			CourtData courtData = hi1RequestXmlMapping.mappingCourtData(provincesDAO.getPROVINCE_CODE(), townsDAO.getTOWN_CODE_XML(), courtTypeUpper, formattedCourtNumber, procedureTypesDAO.getPROCEDURE_TYPE_DESC(), warrantsDAO.getPROCEDURE_NUMBER());
	
			
			/* Formateamos los campos necesarios para LiMessage */
			BigInteger hi1FileTypeBigInt = BigInteger.valueOf(hi1RequestsDAO.getHI1_FILE_TYPE_ID());
			BigInteger bigPriority = BigInteger.valueOf(hi1RequestsDAO.getPRIORITY_ID());
			XMLGregorianCalendar hi1CreationDate = Utiles.getXMLGregorianCalendarFormat(hi1RequestsDAO.getCREATION_DATE());
			XMLGregorianCalendar hi1StartDate = Utiles.getXMLGregorianCalendarZuluFormat(hi1RequestsDAO.getSTART_DATE());
			XMLGregorianCalendar hi1EndDate = Utiles.getXMLGregorianCalendarZuluFormat(hi1RequestsDAO.getEND_DATE());
			
			/* Mapeamos RequestLIMessage */
			RequestLIMessage requestLIMsg = hi1RequestXmlMapping.mappingRequestLIMessage(hi1FileTypeBigInt,
					bigPriority,
					hi1CreationDate,
					hi1StartDate,
					hi1EndDate,
					hi1RequestsDAO.getINTERCEPTION_MODE_ID(),
					hi1RequestsDAO.getINPUT_FIELD_ID(),
					hi1RequestsDAO.getNETWORK_ID(),
					hi1RequestsDAO.getDELIVERY_AUDIO_TYPE_ID(),
					hi1RequestsDAO.getFINAL_LIID(),
					hi1RequestsDAO.getCSP_MESSAGE());

			
			/* Mapeamos IntegrationDataMessage */
			IntegrationDataMessage integrationDataMsg = hi1RequestXmlMapping.mappingIntegrationDataMessage(hi1RequestsDAO.getREQUEST_ID(), leasDao.getLEA_ALIAS(), cspAlias, codGrupo, diligenciasPreviasDAO
					.getDILIG_PREV_NAME(), BigInteger.valueOf(hi1RequestsDAO
							.getSOURCE_SYSTEM_ID()), msgCreationDate, Utiles
							.blobToString(hi1RequestsDAO.getSYSTEM_USERS()), warrantData, courtData, requestLIMsg);
			

			/* Generamos el XML */
			fileName = intDataMsgMgr.getFileNameByIntegrationDataMsg(hi1RequestsDAO.getFINAL_LIID());	
			
			/* Cambiamos el valor del CspId si la configuracion lo requiere */
			if(cspInfoValue == FcConstants.CSP_INFO_TRUE) {
				integrationDataMsg.setCspID(hi1CspMgr.getAliasCspCargado(integrationDataMsg.getCspID()));
			}
			
			/* Generamos la ruta donde guardaremos el fichero */
			pi.loadHi1PathItembyLiid(integrationDataMsg.getRequestID());
			filePath = fUtilities.getPathByPathType(infoPathId, pi);


			/* Generamos el fichero a traves de jaxb */
			WmsJaxbMgr wmsJaxbMgr = new WmsJaxbMgr();
			wmsJaxbMgr.doMarshal(integrationDataMsg, filePath, fileName);

			/* Validamos el fichero */
			validateXml(filePath, fileName);


			/* Insertamos el fichero en BBDD */
			hi1ReqMgr.insertLi500RequestFiles(hi1ReqPkId, fc002Id, fileName, filePath, fc001Id, Constants.CO001_PENDING_SIGNATURE);

		} catch (Exception e) {
			infoErrorLog(e.getMessage());
			throw e;
		} finally {
			if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					errorLog(e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
		
		return fileName;
	}
	
	
}
