package managers.Reception.WithControl;

import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseStatus;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import hibernateRspWithControlBeans.ResponsesBean;
import hibernateRspWithControlDaos.ResponsesDAO;

import java.io.File;
import java.util.Date;
import java.util.Vector;

import managers.ErrorMessageMgr;

import org.apache.commons.io.FilenameUtils;

import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.Utiles;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.ResponseConstants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.manager.AbstractMgr;
import ws.VerifyResponse;
import customDaos.WithControl.CustomDataHeadersDAO;
import customDaos.WithControl.CustomResponsesDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiSQLConnectionException;
import exceptions.RdhiXmlTechnicalErrorException;

public class ResponsesWithControlMgr extends AbstractMgr{
	public static Log4jGenerator log = new Log4jGenerator();
	
	/**
	 * Este metodo se llamara para insertar los ficheros en la tabla y evitar ficheros duplicados.
	 * @param fileName
	 * @throws Exception 
	 */
	public void insertResponseBeforeUnmarshall(String fileName, int sentRequestPkId, String filePath) throws Exception{
		log.infoLog("Insertamos en la tabla RESPONSES un nuevo nombre de fichero.");
		
		try {
			ResponsesDAO responsesDAO = new ResponsesDAO();
			responsesDAO.setRESPONSE_RECEPTION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			//Estado XML recibido.
			responsesDAO.setRESPONSE_PROCESS_STATE_ID(ResponseProcessStateConstants.XML_RECIBIDO);
			
			//Obtenemos el SentRequestPkId, si es 0 es que no existe ese registro.
			responsesDAO.setSENT_REQUEST_PK_ID(sentRequestPkId);
			responsesDAO.setRESPONSE_TYPE(Utiles.obtainOutputTypefromCrID(fileName.split("_")[2].replace("R", "")));
			responsesDAO.setRESPONSE_FILENAME(fileName);
			responsesDAO.setFILEPATH(filePath);

			//Lo ponemos como una petición completa.
			responsesDAO.setRESPONSE_STATUS_ID(ResponseConstants.RESPONSE_STATUS_COMPLETE);
			responsesDAO.insert(null,0);
			
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
	}
	
	public int insertResponseData(String fileName, int sentRequestPkId, String filePath, int dataHeaderId) throws RdhiManagerException{
		log.infoLog("Insertamos en la tabla RESPONSES un nuevo nombre de fichero.");
		
		int responseId = 0;
		
		try {
			ResponsesDAO responsesDAO = new ResponsesDAO();
			responsesDAO.setRESPONSE_RECEPTION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			//Estado XML recibido.
			responsesDAO.setRESPONSE_PROCESS_STATE_ID(ResponseProcessStateConstants.XML_RECIBIDO);
			
			//Obtenemos el SentRequestPkId, si es 0 es que no existe ese registro.
			responsesDAO.setSENT_REQUEST_PK_ID(sentRequestPkId);
			responsesDAO.setRESPONSE_TYPE(Utiles.obtainOutputTypefromCrID(fileName.split("_")[2].replace("R", "")));
			responsesDAO.setRESPONSE_FILENAME(fileName);
			responsesDAO.setFILEPATH(filePath);
			responsesDAO.setDATA_HEADER_ID(dataHeaderId);

			//Lo ponemos como una petición completa.
			responsesDAO.setRESPONSE_STATUS_ID(ResponseConstants.RESPONSE_STATUS_COMPLETE);
			responseId = responsesDAO.insert(null,0);
			
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return responseId;
	}
	/**
	 * Comprobamos la longitud de distintos campos para asegurarnos que no superen la longitud especificada.
	 * @param fileName
	 * @param responseMsg
	 * @throws RdhiXmlTechnicalErrorException
	 * @throws RdhiManagerException 
	 */
	@SuppressWarnings("null")
	public void validateResponseAfterUnmarshall(File createdFile , RetainedDataMessage responseMsg, VerifyResponse verifyResponse,boolean validateSignature) throws RdhiXmlTechnicalErrorException, RdhiManagerException {
		//Campos de información adicional.
		AdditionalInformation additionalInformation = responseMsg == null || responseMsg.getRetainedDataPayload() == null || responseMsg.getRetainedDataPayload().getResponseMessage() == null || responseMsg.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload() == null || responseMsg.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload().getAdditionalInformation() == null ? null : responseMsg.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload().getAdditionalInformation();
		
		if(additionalInformation != null) { 
			Utiles.log.infoLog("Información adicional recibida.");
			
			String ADDITIONAL_CONTACT_INFO = additionalInformation.getContactInformation() == null ? null : additionalInformation.getContactInformation();
			String ADDITIONAL_OTHER_INFO = additionalInformation.getOtherInformation() == null ? null : additionalInformation.getOtherInformation();
			
			//Control del tamaño maximo de los campos e insercion.
			if(ADDITIONAL_CONTACT_INFO != null && ADDITIONAL_CONTACT_INFO.length() > 500 ) {
				ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
				errorMessageMgr.generateErrorMessageAfterUnmarshal(responseMsg.getRetainedDataHeader(), "El campo ADDITIONAL_CONTACT_INFO supera los 500 caracteres" , ErrorMessageConstants.RDHI_ERROR_CODE_04, createdFile.getName());
				throw new RdhiXmlTechnicalErrorException("El campo ADDITIONAL_CONTACT_INFO supera los 500 caracteres");
			}
			
			if(ADDITIONAL_OTHER_INFO != null && ADDITIONAL_OTHER_INFO.length() > 500 ) {
				ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
				errorMessageMgr.generateErrorMessageAfterUnmarshal(responseMsg.getRetainedDataHeader(), "El campo ADDITIONAL_OTHER_INFO supera los 500 caracteres" , ErrorMessageConstants.RDHI_ERROR_CODE_04, createdFile.getName());
				throw new RdhiXmlTechnicalErrorException("El campo ADDITIONAL_OTHER_INFO supera los 500 caracteres");
			}
		}
		
		//Si es un responseFailed comprobaremos sus campos.
		ResponseStatus responseStatus = responseMsg == null || responseMsg.getRetainedDataPayload() == null || responseMsg.getRetainedDataPayload().getResponseMessage() == null || responseMsg.getRetainedDataPayload().getResponseMessage().getResponseStatus() == null ? null : responseMsg.getRetainedDataPayload().getResponseMessage().getResponseStatus();
		if(responseStatus != null && responseStatus.getResponseFailed() != null){
			if(responseStatus.getResponseFailed().getContactInformation() != null && responseStatus.getResponseFailed().getContactInformation().length() > 500) {
				ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
				errorMessageMgr.generateErrorMessageAfterUnmarshal(responseMsg.getRetainedDataHeader(),"El campo CONTACT_INFORMATION supera los 500 caracteres" , ErrorMessageConstants.RDHI_ERROR_CODE_04, createdFile.getName());
				throw new RdhiXmlTechnicalErrorException("El campo CONTACT_INFORMATION supera los 500 caracteres");
			}
			if(responseStatus.getResponseFailed().getInformation() != null && responseStatus.getResponseFailed().getInformation().length() > 500) {
				ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
				errorMessageMgr.generateErrorMessageAfterUnmarshal(responseMsg.getRetainedDataHeader(),"El campo INFORMATION supera los 500 caracteres" , ErrorMessageConstants.RDHI_ERROR_CODE_04, createdFile.getName());
				throw new RdhiXmlTechnicalErrorException("El campo INFORMATION supera los 500 caracteres");
			}
		}
		if(validateSignature) {
			//Validacion de la firma
			if(verifyResponse == null || !verifyResponse.isResult()) {
				ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
				errorMessageMgr.generateErrorMessageAfterUnmarshal(responseMsg.getRetainedDataHeader(), verifyResponse.getErrorMessage(), ErrorMessageConstants.RDHI_ERROR_CODE_06, createdFile.getName());
				throw new RdhiXmlTechnicalErrorException("La firma del fichero de entrada no es válida");
			}
		}
	}
	/**
	 * Metodo que actualiza la informacion de la base de Recepcion, inserta Warrants y DataHeader, y actualizamos la tabla Responses.
	 * @param fileName
	 * @return
	 * @throws Exception 
	 */
	public void updateResponseAfterUnmarshall(String fileName , RetainedDataMessage responseMsg) throws Exception {
		try {
			RetainedDataHeader retainedDataHeader = (responseMsg == null || responseMsg.getRetainedDataHeader() == null) ? null : responseMsg.getRetainedDataHeader();
			//WARRANTS
			String warrantId = retainedDataHeader == null || retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhWarrantID() == null ? null :  retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhWarrantID(); 
			int WARRANT_PK_ID = 0;
			
			//COMPROBACION DE SU EXISTENCIA O INSERCION
			//El WARRANT_ID_XML es un elemento imprescindible a la hora de insertar en BBDD, si no está incluido en el fichero de entrada no manejaremos WARRANTS
			
			if(warrantId != null) {
				//Comprobacion de que exista un WARRANT con ese WARRANT_ID_XML. Si no tenemos Warrant, insertaremos de todos modos el DATA_HEADER.
				WarrantsWithControlMgr warrants = new WarrantsWithControlMgr();
				WARRANT_PK_ID = warrants.obtainWarrantPkIdByWarrantIdXML(warrantId);
				//Si nos devuelve -1 es que no tenemos un Warrant por lo que lo insertamos.
				if(WARRANT_PK_ID == -1) {
					int insertOk = warrants.insertWarrantWithRetainedHeader(retainedDataHeader);
					//Si falla la insercion devolvemos un fallo.
					if(insertOk == -1) {
						Utiles.logError.errorLog(this.getClass(), "Fallo en la insercion en BBDD de Respuestas del WARRANT", new RdhiManagerException());
						throw new RdhiManagerException("Fallo en la insercion en BBDD de Respuestas del WARRANT");
					}
					//Obtenemos el valor de la PK de Warrants para actualizarlo.
					WARRANT_PK_ID = insertOk;
				}
			}
			//DATA_HEADER
			//Comprobamos si existe ya un DataHeader para el Response.
			DataHeadersWithControlMgr dataHeaderMgr = new DataHeadersWithControlMgr();
			String requestNumber = retainedDataHeader == null || retainedDataHeader.getRequestID() == null || retainedDataHeader.getRequestID().getRequestNumber() == null ? null : retainedDataHeader.getRequestID().getRequestNumber();
			if(requestNumber == null) {
				Utiles.logError.errorLog(this.getClass(), "Carecemos del REQUEST_NUMBER en el fichero de entrada", new RdhiManagerException());
				throw new RdhiManagerException("Carecemos del REQUEST_NUMBER en el fichero de entrada");
			}
			CustomDataHeadersDAO dataHeaderDAO =  dataHeaderMgr.getDataHeaderByReqNum(requestNumber);
			int dataHeaderId = dataHeaderDAO.getDATA_HEADER_ID();
			//Si no existe un DataHeader se inserta
			if(dataHeaderId == 0) {
				
				//Insercion de DataHeader
				dataHeaderId = dataHeaderMgr.insertDataHeaderWithRetainedHeader(retainedDataHeader, WARRANT_PK_ID, fileName);
				//Si falla la insercion devolvemos un fallo.
				if(dataHeaderId == -1) {
					Utiles.logError.errorLog(this.getClass(), "Fallo en la insercion en BBDD de Respuestas del DATA_HEADER", new RdhiManagerException());
					throw new RdhiManagerException("Fallo en la insercion en BBDD de Respuestas del DATA_HEADER");
				}
			}else {
				//Si existe el DATA_HEADER, le actualizaremos si no dispone de la informacion de WARRANT_ID y COURT_ID.
				if(dataHeaderDAO.getWARRANT_ID() == 0 && WARRANT_PK_ID != 0  ) {
					//Actualizacion de DataHeader para insertar el Warrant.
					dataHeaderMgr.updateDataHeaderWarrant(dataHeaderId, WARRANT_PK_ID);
				}
				if(dataHeaderDAO.getCOURT_ID() == 0 && retainedDataHeader.getNationalHeaderParameters() != null && retainedDataHeader.getNationalHeaderParameters().getCourtInformation() != null  && retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhIdentificador() != null) {
					//Actualizacion de DataHeader para insertar el Court en el DataHeader ya existente.
					String courtCode = retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhIdentificador();
					int courtId = new CourtsWithControlMgr().getCourtIdByCourtCode(courtCode, fileName ,retainedDataHeader);
					dataHeaderMgr.updateDataHeaderCourt(dataHeaderId, courtId);
				}
			}
			//Actualizacion del  RESPONSES.
			//Una vez que ya tenemos el DATA_HEADER_ID y el WARRANT_ID podemos actualizar el registro que insertamos previamente en la tabla RESPONSES.
			//Actualizacion de los datos del Responses ya insertado.
			
			ResponsesDAO responsesDAO = new CustomResponsesDAO().getElementByFilename(fileName);
			responsesDAO.setDATA_HEADER_ID(dataHeaderId);
			
			AdditionalInformation additionalInformation = responseMsg == null || responseMsg.getRetainedDataPayload() == null || responseMsg.getRetainedDataPayload().getResponseMessage() == null || responseMsg.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload() == null || responseMsg.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload().getAdditionalInformation() == null ? null : responseMsg.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload().getAdditionalInformation();
			
			if(additionalInformation != null) { 
				Utiles.log.infoLog("Información adicional recibida.");
				
				String ADDITIONAL_CONTACT_INFO = additionalInformation.getContactInformation() == null ? null : additionalInformation.getContactInformation();
				String ADDITIONAL_OTHER_INFO = additionalInformation.getOtherInformation() == null ? null : additionalInformation.getOtherInformation();
				
				responsesDAO.setADDITIONAL_CONTACT_INFO(ADDITIONAL_CONTACT_INFO);
				
				responsesDAO.setADDITIONAL_OTHER_INFO(ADDITIONAL_OTHER_INFO);
			}
			
			//Actualizacion del Response Status. Tiene que venir, si no falla el Unmarshall.
			ResponseStatus responseStatus = responseMsg == null || responseMsg.getRetainedDataPayload() == null || responseMsg.getRetainedDataPayload().getResponseMessage() == null || responseMsg.getRetainedDataPayload().getResponseMessage().getResponseStatus() == null ? null : responseMsg.getRetainedDataPayload().getResponseMessage().getResponseStatus();
			//Los ResponseAck no incluyen valor.
			if(responseStatus != null) {
				if(responseStatus.getResponseComplete() != null){
					responsesDAO.setRESPONSE_STATUS_ID(ResponseConstants.RESPONSE_STATUS_COMPLETE);
				}
				else if(responseStatus.getResponseFailed() != null){
					responsesDAO.setRESPONSE_STATUS_ID(ResponseConstants.RESPONSE_STATUS_FAILED);
				}
				else if (responseStatus.getResponseUnavailable() != null){
					responsesDAO.setRESPONSE_STATUS_ID(ResponseConstants.RESPONSE_STATUS_UNAVAILABLE);
				}
				else if (responseStatus.getResponseIncomplete() != null){
					responsesDAO.setRESPONSE_STATUS_ID(ResponseConstants.RESPONSE_STATUS_INCOMPLETE);
				}
			}
			
			responsesDAO.update(null,0);
		}catch(RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
	}
	
	/**
	 * Metodo que busca el nombre de un fichero en la tabla RESPONSES.
	 * @param fileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public int responseExists(String fileName) throws RdhiManagerException {
		
		log.infoLog("Buscamos en la tabla FILE_WITH_ACK el nombre del fichero.");
		int count = 0;
		try 
		{
			ResponsesDAO responsesDAO = new ResponsesDAO();
			FiltroRDHI filtroFileName = new FiltroRDHI("RESPONSE_FILENAME", fileName, FiltroRDHI.STRING, FiltroRDHI.IGUAL);
			Vector<FiltroRDHI> vectorFiltros = new Vector<FiltroRDHI>();
			vectorFiltros.add(filtroFileName);
			count = responsesDAO.getNumRegistros(0, vectorFiltros);
		} 
		catch (Exception e) 
		{			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return count;
	}
	
	/**
	 * Metodo para comprobar si un reqNumber de una respuesta existe en BBDD.
	 * @param reqNumber
	 * @throws RdhiManagerException
	 */
	public int responseReqNumberExists(String reqNumber) throws RdhiManagerException{
		log.infoLog("Buscamos en la tabla FILE_WITH_ACK el nombre del fichero.");
		int count = 0;
		try{
			ResponsesDAO responsesDAO = new ResponsesDAO();
			FiltroRDHI filtroFileName = new FiltroRDHI("RESPONSE_FILENAME", reqNumber, FiltroRDHI.STRING, FiltroRDHI.LIKE);
			Vector<FiltroRDHI> vectorFiltros = new Vector<FiltroRDHI>();
			vectorFiltros.add(filtroFileName);
			count = responsesDAO.getNumRegistros(0, vectorFiltros);
		}catch (Exception e) 
		{			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return count;
	}
	
	/**
	 * Metodo que borra de la tabla RESPONSES_TEMP el fichero que no ha sido procesado correctamente.
	 * @param fileName
	 * @throws RdhiManagerException
	 */
	public void deleteFile(String fileName) throws RdhiManagerException{
		try 
		{
			if(responseExists(fileName) > 0){
				log.infoLog("Borramos de la tabla RESPONSES el fichero "+fileName+" ya que no ha sido procesado correctamente.");
				ResponsesDAO responsesDAO = new ResponsesDAO();
				responsesDAO.setRESPONSE_FILENAME(fileName);
				responsesDAO.delete(null, 0);
				log.infoLog("Eliminado de la tabla RESPONSES el fichero "+fileName+" correctamente.");
			}
		} 
		catch (Exception e) 
		{			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo para obtener la fecha de recepcion del xml
	 * 
	 * @param fileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getFirstReceptionDate(String fileName) throws RdhiManagerException
	{
		CustomResponsesDAO responsesDAO = new CustomResponsesDAO();
		
		try {
			responsesDAO.setRESPONSE_FILENAME(fileName);
			String querySelect = responsesDAO.getSelectFromFileName();
		
			responsesDAO.getBean(null, querySelect, 0);
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responsesDAO.getRESPONSE_RECEPTION_DATE();
	}
	/**
	 * Metodo que cambia de estado una respuesta-
	 * @param fileName Registro de respuesta.
	 * @param State Estado al que le vamos a pasar.
	 * @throws RdhiManagerException 
	 * @throws RdhiSQLConnectionException
	 * @throws RdhiDAOException
	 * @throws Exception 
	 */
	public void updateResponseProcessState(String fileName, int State) throws RdhiManagerException, RdhiSQLConnectionException, RdhiDAOException{
		
		try {
			CustomResponsesDAO customResponsesDAO = new CustomResponsesDAO();

			Utiles.log.infoLog("Se va a actualizar el estado de la respuesta "+fileName);
			ResponsesDAO res = customResponsesDAO.getElementByFilename(fileName);
			
			if(res.getRESPONSE_ID() == 0 ){
				//Si recibimos un objeto con id 0, es que no existe en BBDD. Lo indicamos en el log
				//UtilitiesMgr.generateRdhiXmlTechnicalErrorException(ResponsesWithControlMgr.class, new RetainedDataHeader(), ErrorMessageConstants.RDHI_ERROR_CODE_07, "No se pudo acceder a Base de Datos",fileName);
				Utiles.log.infoErrorLog("Se ha producido un error actualizando el estado de la respuesta "+fileName+ " al estado "+State);
				throw new RdhiManagerException("Error al recuperar el objeto de Base de Datos");
			}
			else
			{
				customResponsesDAO.updateResponse(customResponsesDAO.updateResponseProcessStateQuery(res.getRESPONSE_ID(), State));
				Utiles.log.infoLog("Estado actualizado correctamente");
			}
		} catch (RdhiSQLConnectionException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Metodo que rellena el SENT_REQUEST_PK_ID
	 * @param fileName Registro de respuesta.
	 * @param State Estado al que le vamos a pasar.
	 * @throws Exception 
	 */
	public void updateResponseSentRequestPkId(String fileName, int sentRequestPkId) throws RdhiSQLConnectionException,Exception {
		
		try {
			Utiles.log.infoLog("Se va a actualizar el estado de la respuesta "+fileName);
			ResponsesDAO res = new CustomResponsesDAO().getElementByFilename(fileName);
			CustomResponsesDAO customResponsesDAO = new CustomResponsesDAO();

			if(res.getRESPONSE_ID() == 0 ){
				//Si recibimos un objeto con id 0, es que no existe en BBDD. Lo indicamos en el log
				//UtilitiesMgr.generateRdhiXmlTechnicalErrorException(ResponsesWithControlMgr.class, new RetainedDataHeader(), ErrorMessageConstants.RDHI_ERROR_CODE_07, "No se pudo acceder a Base de Datos",fileName);
				Utiles.log.infoErrorLog("Se ha producido un error actualizando el SENT_REQUEST_PK_ID de la respuesta "+fileName);
				throw new RdhiManagerException("Error al recuperar el objeto de Base de Datos");
			}
			else
			{
				customResponsesDAO.updateResponse(customResponsesDAO.updateResponseSentRequestPkId(res.getRESPONSE_ID(), sentRequestPkId));
				Utiles.log.infoLog("Respuesta actualizada correctamente");
			}
			
		} 
		catch (RdhiSQLConnectionException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		}catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
	}
	
	/**
	 * Metodo para obtener el RESPONSE_ID a partir del request number
	 * 
	 * @param reqNum
	 * @return
	 * @throws RdhiManagerException 
	 * @throws Exception 
	 */
	public int getResponseIdByResponseFilename (String responseFilename) throws RdhiManagerException
	{	
		CustomResponsesDAO dhDAO = new CustomResponsesDAO();
		//Si no tenemos extensión se la agregaremos.
		String extension = FilenameUtils.getExtension(responseFilename);
		if(extension == null || "".equals(extension)) {
			responseFilename = responseFilename.concat(".xml");
		}
		ResponsesDAO response;
		try {
			response = dhDAO.getElementByFilename(responseFilename);
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return response.getRESPONSE_ID();
	}
	
	/**
	 * Metodo para recuperar el id de una respuesta a partir de su reqNumber
	 * @param reqNumber
	 * @throws RdhiManagerException
	 */
	public int getResponseIdByResponseReqNumber (String reqNumber) throws RdhiManagerException
	{	
		CustomResponsesDAO dhDAO = new CustomResponsesDAO();
		
		ResponsesDAO response;
		try {
			response = dhDAO.getElementByReqNumber(reqNumber);
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return response.getRESPONSE_ID();
	}
	
	/**
	 * Metodo para recuperar el objeto de una respuesta a partir de su reqNumber
	 * @param reqNumber
	 * @throws RdhiManagerException
	 */
	public ResponsesDAO getResponseByResponseReqNumber (String reqNumber) throws RdhiManagerException
	{	
		CustomResponsesDAO dhDAO = new CustomResponsesDAO();
		
		ResponsesDAO response;
		try {
			response = dhDAO.getElementByReqNumber(reqNumber);
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return response;
	}
	
	
	public ResponsesBean getResponseDataById(int responseId) throws RdhiManagerException
	{	
		ResponsesBean respBean = new ResponsesBean();
		
		ResponsesDAO respDao = new ResponsesDAO();
		try {
			respDao.setRESPONSE_ID(responseId);
			respDao.select(null, 0);
			
			respBean = respDao.toBean();
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return respBean;
	}
	
	/**
	 * Metodo que actualiza las columnas de la respuesta que almacenan su nombre y su localizacion.
	 * @throws RdhiManagerException 
	 */
	public void updateFilePath(String srcPath,String FILEPATH) throws RdhiManagerException {
		try {
			//Tomamos el nombre de fichero
			String fileName = FilenameUtils.getName(srcPath);

			//Obtenemos el ResponseDAO
			CustomResponsesDAO dhDAO = new CustomResponsesDAO();
			ResponsesDAO responsesDAO = dhDAO.getElementByFilename(fileName);
			
			dhDAO.updateResponse(dhDAO.updateResponseFilePath(responsesDAO.getRESPONSE_ID(), FILEPATH));

		}catch(RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo para actualizar la ruta de un fichero zip recibido.
	 * @param srcPath
	 * @param FILEPATH
	 * @throws RdhiManagerException
	 */
	public void updateZipFilePath(String srcPath,String FILEPATH) throws RdhiManagerException {
		try {
			//Tomamos el nombre de fichero
			String fileName = FilenameUtils.getName(srcPath);
			String[] reqNumberStr = fileName.split("\\.");
			
			//Obtenemos el ResponseDAO
			CustomResponsesDAO dhDAO = new CustomResponsesDAO();
			ResponsesDAO responsesDAO = dhDAO.getElementByReqNumber(reqNumberStr[0]);
			
			dhDAO.updateResponse(dhDAO.updateResponseFilePath(responsesDAO.getRESPONSE_ID(), FILEPATH));
			
		}catch(RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}