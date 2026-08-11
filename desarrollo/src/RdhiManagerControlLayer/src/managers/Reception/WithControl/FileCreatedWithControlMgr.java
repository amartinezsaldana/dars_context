package managers.Reception.WithControl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.util.Calendar;
import java.util.Date;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import managers.DataHeadersMgr;
import managers.ErrorMessageMgr;
import managers.FilePathMgr;
import managers.HistoricalFlowStateMgr;
import managers.JaxbMgr;
import managers.LeasMgr;
import managers.OmvsMgr;
import managers.SentRequestsMgr;
import managers.SignMgr;

import org.apache.commons.io.FilenameUtils;
import org.xml.sax.SAXException;

import utilities.RdhiJAXBContextSingleton;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.HistoricalFlowStateConstants;
import utilities.constants.PathConstants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.constants.SemaphoreConstants;
import utilities.manager.AbstractMgr;
import utilities.semaphores.SemaphoreAdmin;
import ws.VerifyResponse;
import customDaos.CustomDataHeadersDAO;
import customDaos.WithControl.CustomResponsesDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiSQLConnectionException;
import exceptions.RdhiSignatureWebServiceException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.FileUtilities;
import files.PathItem;
import files.local.LocalFileUtilities;
import generatedClasses.RetainedDataMessage;
import hibernateRspWithControlDaos.ResponsesDAO;

public class FileCreatedWithControlMgr extends AbstractMgr {
	private static String fileName;
	
	/**
	 * Metodo que trata un evento de creacion de un fichero
	 * 
	 * @param createdFile
	 * @throws Exception 
	 */
	public static void fileCreatedEvent(File createdFile) throws Exception
	{
		/**
		 * Cuando un fichero recibido por parte de una Operadora Virtual es modificado para anadirle la fecha actual en el nombre.
		 */
		boolean fileNamehasCurrentDate = false;
		String regularPath = "";
    	FileInputStream fis = null;
    	PathItem pItems = new PathItem();
    	FilePathMgr fPathMgr = new FilePathMgr();
    	FileUtilities fileUtils = new FileUtilities();
    	int responseId = 0;
    	ResponsesWithControlMgr responsesWithControlMgr = new ResponsesWithControlMgr();
    	OmvsMgr omvMgr = new OmvsMgr();
		SemaphoreAdmin sa = null;
		fileNamehasCurrentDate = false;
		
    	try{
    		Utiles.log.infoLog("El fichero "+createdFile.getAbsolutePath()+" ha sido recibido");
    		
    		URI uri = createdFile.toURI();
            regularPath=uri.getPath();
            
            /*Validamos aspectos generales del fichero antes de hacer el Unmarshal.
             * En concreto, validamos que el tamano no es superior a lo establecido y que el nombre
             * del fichero recibido es correcto */
            
            //Validamos la extension del fichero
            ReceivedFileValidationWithControlMgr receivedFileValidationWithControlMgr = new ReceivedFileValidationWithControlMgr();
            boolean hasXmlExtension = receivedFileValidationWithControlMgr.checkFileExtension(regularPath);
            
            //Recuperamos el requestNumber del nombre del fichero
            fileName = FilenameUtils.getName(regularPath);
            
        	String[] nameElementsCheck = fileName.split("_");
        	//Evitamos que ficheros con una longitud inesperada sean procesados
        	//Longitud de los Ficheros OMV y Ficheros HOST.
        	if(nameElementsCheck.length < 5 || nameElementsCheck.length > 7) {
        		//Enviamos un ErrorMessage siempre que podamos comprobar que se trata de un fichero recibido de un host y no de una operadora virtual.
        		if(nameElementsCheck.length >= 2 && omvMgr.checkCspIsHost(nameElementsCheck[1]) && receivedFileValidationWithControlMgr.checkFileExtension(regularPath)) {
        			ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
    				errorMessageMgr.generateErrorMessageBeforeUnmarshal(createdFile, "Nombre incorrecto " +  ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);
        		}
				throw new RdhiXmlTechnicalErrorException(regularPath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
        	}
        	
			String reqNumCheckOmv = nameElementsCheck[0]+"_"+nameElementsCheck[1]+"_"+nameElementsCheck[2]+"_"+nameElementsCheck[3]+"_"+nameElementsCheck[4];
            /**************************************************/
			/*
			 * Procesaremos los XML que vengan de:
			 * -XML recibidos de operadoras host.
			 * -XML recibidos de omvs de FTE.
			 */
            if(hasXmlExtension && ((!omvMgr.checkCspIsOmv(nameElementsCheck[1])) || omvMgr.checkCspIsOmvFTE(reqNumCheckOmv)))
            {
            	
            	//Validamos la firma del fichero de respuesta recibido si se ha activado en properties

            	boolean validateSignature = Boolean.parseBoolean(Utiles.readConfigWithException(Constants.VALIDATE_SIGNATURE,"DwmsConfig"));
            	VerifyResponse signatureVerify = null;
            	
            	if(validateSignature) {
            		signatureVerify = receivedFileValidationWithControlMgr.checkSignature(createdFile);
            	}
            	//Nombre del fichero
            	fileName = FilenameUtils.getName(regularPath);

            	//Obtenemos todas las partes que componen el nombre del fichero
    			String[] nameElements = fileName.split("_");
    			
    			//Formamos el request number  para comprobar el estado de la peticion
    			String reqNum = nameElements[0]+"_"+nameElements[1]+"_"+nameElements[2]+"_"+nameElements[3]+"_"+nameElements[4];
    			
    			//Verificamos que exista una petición para la respuesta recibida.
				int sentRequestPkId = new SentRequestsMgr().getSentRequestIdPKByRequestNumber(regularPath,reqNum);
				
    			//Cargamos el objeto pItem a partir del reqNum del fichero
    			pItems.loadHiAPathItembyReqNum(reqNum);
    			//Añadimos como fecha la cadena de fecha del nombre del fichero.
    			pItems.setDate(nameElements[5]);
    			
    			//0003246: SIGMA-CNP: Bucle de generación de errores en rdhiReceptionControlModule
    			//Comprobamos que el fichero no sea duplicado.
            	boolean isNotDuplicated = receivedFileValidationWithControlMgr.checkDuplicatedFile(regularPath);
            	
            	//Validamos el nombre del fichero
            	boolean hasCorrectName =  receivedFileValidationWithControlMgr.checkFileName(regularPath);
            	
    			Utiles.log.infoLog("Comprobando estado de la peticion "+reqNum);
    			
    			//Validamos el tamaño del fichero
            	boolean hasCorrectSize =  receivedFileValidationWithControlMgr.checkFileSize(regularPath);
            	
            	//Rellenamos la peticion
            	responsesWithControlMgr.updateResponseSentRequestPkId(fileName, sentRequestPkId);
    			
            	boolean hasValidState =  receivedFileValidationWithControlMgr.checkPetitionState(reqNum, regularPath);
            	//Comprobamos si ya hemos recibido el fichero
            	//En este metodo anadimos el xml a la lista de ficheros procesados. 
            	//Habra que eliminar el fichero de la lista para permitir volver a procesarlo
            	if(isNotDuplicated && hasCorrectSize && hasCorrectName && hasValidState)
	            {
            		//Actualizamos la respuesta al estado 2.
            		responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.XML_VALIDADO);
            		//Validamos el xml generado contra el xsd
            		Utiles.log.infoLog("-- VALIDACIÓN previa a Unmarshal. Validando el fichero XML: "+regularPath);
            		
            		sa = SemaphoreAdmin.getInstance();
        			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR_OBJT);
        	        try{
        	        	RdhiJAXBContextSingleton.getSingletonValidatorInstance();
            	        Validator jaxbValidator = RdhiJAXBContextSingleton.jaxbValidator;
            	        //Creamos un streamSource con el fichero a firmar
            	        //Usamos FileInputStream para los paths con caracteres con eNe
            	        fis = new FileInputStream(regularPath);
            	        StreamSource streamSource = new StreamSource(fis);
            	        jaxbValidator.validate(streamSource);
        	        }catch(SAXException e){
        	        	throw e;
        	        }catch(Exception e){
        	        	throw e;
        	        }finally{
        	        	 sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR_OBJT);
        	        }
        	        Utiles.log.infoLog("-- VALIDACIÓN previa a Unmarshal: OK");
        	        
        	        // cerramos el FileInputStream para no bloquear el archivo
        	        if (fis != null)
    					fis.close();
        	        
        			//Todas las comprobaciones previas son correctas, hacemos unmarshal del fichero
            		JaxbMgr jaxbMgr = new JaxbMgr();
            		RetainedDataMessage responseMsg = jaxbMgr.doUnmarshal(regularPath);
            		
            		//Comprobamos que los campos de informacion adicional tengan la longitud correcta
            		responsesWithControlMgr.validateResponseAfterUnmarshall(createdFile, responseMsg,signatureVerify,validateSignature);
            		
            		//Insertaremos la informacion restante de WARRANTS y de DATA_HEADERS
            		responsesWithControlMgr.updateResponseAfterUnmarshall(fileName, responseMsg);
            		
            		//Validamos la cabecera del xml de respuesta
            		//Pasamos el path al xml por si es necesario eliminarlo de la lista de xmls recibidas
            		receivedFileValidationWithControlMgr.checkXmlHeader(regularPath, responseMsg.getRdHeaderId(), responseMsg.getRetainedDataHeader());
            		
        			//Procesamos la respuesta dependiendo del tipo de xml recibido
        			ProcessReceivedFileWithControlMgr processReceivedFileWithControlMgr = new ProcessReceivedFileWithControlMgr();
        			processReceivedFileWithControlMgr.processReceivedFile(regularPath, responseMsg, pItems);
	            }
            }
            /*Comprobamos si el fichero recibido es un zip para tratarlo de otra forma diferente.*/
            else if (receivedFileValidationWithControlMgr.checkOmvFileExtension(regularPath)){
            	/*Si el fichero no tiene su archivo de firma asociado no lo procesamos*/
            	Utiles.log.infoLog("Obteniendo fichero de firma");
            	File signFile = SignMgr.getSignFile(createdFile);
            	if(signFile != null){
            		Utiles.log.infoLog("El fichero de firma ha sido ubicado en la entrada");
            		//Si el CSP no esta recogido pero nos han enviado un fichero con un formato que entendemos que los envian las operadoras virtuales.
            		if(!omvMgr.checkCspIsOmv(nameElementsCheck[1])) {
            			throw new RdhiXmlTechnicalErrorException(regularPath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
            		}

            		//Fecha en la que recibimos el fichero.
            		Date date = new Date();
            		String fechaFile = Utiles.formatDateToSec(date);
            		String fechaDir = Utiles.formatDateToMil(date);

            		/*Cargamos la ruta del fichero recibido*/
            		fileUtils.loadPathByPathType(PathConstants.PT_HIA_REC_DESCARGA_DMZ, null);            	

            		String fileNameNoDate = FilenameUtils.getName(regularPath);
            		String filePath = FilenameUtils.getPath(regularPath);
            		String[] reqNumberStr = fileNameNoDate.split("\\.");
            		String fileNameDate = reqNumberStr[0]+"_"+fechaFile+"."+FilenameUtils.getExtension(regularPath).toLowerCase();

            		fileUtils.renameFileAfterLoad(fileNameNoDate, fileNameDate);
            		/*renombramos el archivo de firma para que ponga exactamente lo mismo pero con la extension de la firma*/
            		File signFileAfterRename = SignMgr.renameOmvSignFileWithCurrentDate(fileUtils, signFile, date);
            		//TODO Tomar el tipo de firma.
        			int signatureType = 1;
            		//
            		fileNamehasCurrentDate = true;

            		//cambiamos la ruta 
            		regularPath = fileUtils.getPathAfterLoad()+fileNameDate;
            		//True si el nombre del fichero esta bien formado.
            		boolean hasCorrectName =  receivedFileValidationWithControlMgr.checkZipFileName(fileNameNoDate);
            		//True si el fichero no existe en BBDD.
            		boolean existResponse = receivedFileValidationWithControlMgr.checkResponseExists(reqNumberStr[0]);            	
            		//Seteamos el pathItem
            		pItems.setDate(fechaDir);
            		pItems.loadHiAPathItembyReqNum(reqNumberStr[0]);

            		if(hasCorrectName && !existResponse){
            			IntegrationWithControlMgr integrationControlMgr = new IntegrationWithControlMgr();
            			AttachmentGeneratorWithControlMgr attachGeneratorMgr = new AttachmentGeneratorWithControlMgr();
            			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
            			DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();

            			int sentReqPkId = sentReqMgr.getSentRequestIdPKByRequestNumber(reqNumberStr[0]);
            			//Si recibimos una respuesta para una peticion que no hemos generado.
            			if(sentReqPkId == 0) {
            				throw new RdhiXmlTechnicalErrorException(regularPath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
            			}
            			CustomDataHeadersDAO customDataHeadDao = dataHeadersMgr.getDataHeaderByReqNum(reqNumberStr[0]);
            			int dataHeaderId = customDataHeadDao.getDATA_HEADER_ID();

            			/*Insertamos la respuesta en BBDD*/
            			Utiles.log.infoLog("Insertamos la respuesta en BBDD");
            			responseId = responsesWithControlMgr.insertResponseData(fileNameDate, sentReqPkId, filePath, dataHeaderId);

            			/*Si el attachment se ha añadido correctamente actualizamos el estado.*/      		
            			Utiles.log.infoLog("Modificamos el estado de la petición");
            			responsesWithControlMgr.updateResponseProcessState(fileNameDate, ResponseProcessStateConstants.XML_PROCESSED);

            			/*Actualizamos el estado de la petición*/            		
            			integrationControlMgr.modifyFlowStatePetition(reqNumberStr[0], Constants.CLOSED_STATE , fileNameDate);

            			/*Movemos el fichero a la carpeta de procesados.*/
            			String respPath = fPathMgr.moveZipToProcessedDir(regularPath, pItems);

            			//Movemos el fichero de firma
            			String signaturePath = fPathMgr.moveSignatureFileToDir(pItems, signFileAfterRename);
            			
            			//Insertamos la firma en la tabla SIGNATURES de RSP.
            			Utiles.log.infoLog("Insertamos en BBDD la ruta de la firma del adjunto que se corresponderá con la respuesta.");
            			SignMgr signaturesMgr = new SignMgr();
            			int signatureId = signaturesMgr.insertSignature(signFileAfterRename.getName(),signaturePath,signatureType,responseId);
            			
            			/*Si todo ha ido correctamente insertamos el zip en la tabla de attachments*/
            			Utiles.log.infoLog("Insertamos en BBDD la ruta del adjunto que se corresponderá con la respuesta.");
            			attachGeneratorMgr.insertAttachIntoDB(fileNameDate, responseId, respPath,signatureId);
            			
            		}else if(existResponse){

            			Utiles.log.infoLog("El fichero: "+ createdFile.getAbsolutePath() + " el fichero recibido se añade a la tabla de adjuntos.");

            			//Movemos el fichero de firma
            			String signaturePath = fPathMgr.moveSignatureFileToDir(pItems, signFileAfterRename);
            			
            			//Obtenemos el responseId
            			ResponsesDAO responsesDAO = responsesWithControlMgr.getResponseByResponseReqNumber(reqNumberStr[0]);
            			responseId = responsesDAO.getRESPONSE_ID();
            			
            			//Insertamos la firma en la tabla SIGNATURES de RSP.
            			Utiles.log.infoLog("Insertamos en BBDD la ruta de la firma del adjunto que se corresponderá con la respuesta.");
            			SignMgr signaturesMgr = new SignMgr();
            			int signatureId =  signaturesMgr.insertSignature(signFileAfterRename.getName(),signaturePath,signatureType,responseId);

            			AttachmentGeneratorWithControlMgr attachGeneratorMgr = new AttachmentGeneratorWithControlMgr();
            			
            			String path = fPathMgr.moveAttachZipToDir(regularPath, pItems);
            			attachGeneratorMgr.insertAttachIntoDB(fileNameDate, responseId, path,signatureId);
            			
            			//Actualizamos el historico indicando que hemos recibido un adjunto adicional.
    					new HistoricalFlowStateMgr().updateHistoricalStatus(responsesDAO.getSENT_REQUEST_PK_ID(),fileName,HistoricalFlowStateConstants.ADDITIONAL_ATTACHMENT_RECEIVED,"" ,AuditConstants.HIA_MODULE);


            		}else{
            			throw new RdhiXmlTechnicalErrorException("El fichero: "+ createdFile.getAbsolutePath() + " recibido no es válido" + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
            		}	
            	}else {
            		Utiles.log.infoErrorLog("No se ha encontrado el fichero de firma en el directorio de entrada");
            	}
            }
            else if(!receivedFileValidationWithControlMgr.checkSignFileExtension(regularPath))
            {
            	Utiles.log.infoErrorLog("El fichero "+createdFile.getAbsolutePath()+" no tiene una extensión soportada, se movera al directorio de error." );
            	fPathMgr.moveXmlToErrorDir(regularPath, pItems);
            	//throw new RdhiManagerException("El fichero: "+ createdFile.getAbsolutePath() + " no tiene una extensión soportada " + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_10);
            }
    	}
    	catch (SAXException e)
    	{
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
    				
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedWithControlMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		//En este caso se ha producido un error tecnico, se debe mover el xml al directorio de Procesados
    		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error al procesar un fichero recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage(), e);
    		
    		//Cambio de estado debido a que ha sucedido un error técnico.
			responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.TECH_ERROR);
    		new HistoricalFlowStateMgr().updateHistoricalStatusByFlowState(new CustomResponsesDAO().getElementByFilename(fileName).getSENT_REQUEST_PK_ID(), Constants.ERROR,"",fileName,AuditConstants.HIA_MODULE);
    		
    		ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
			
			//Si ocurre una excepcion en el marshal, generamos un ErrorMessage con el error tipo 3
			errorMessageMgr.generateErrorMessageBeforeUnmarshal(new File(regularPath), ErrorMessageConstants.RDHI_ERROR_CODE_03, e.getMessage());
    		
    		//Movemos el xml al directorio de procesados, por ser un error tecnico
    		Utiles.log.infoLog("Movemos el xml "+regularPath+" al directorio de xml procesados");
    		fPathMgr.moveXmlToProcessedDir(regularPath, pItems);
    	}
    	catch(RdhiSQLConnectionException e) {
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
    				
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedWithControlMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		//En este caso se ha producido un error tecnico, se debe mover el xml al directorio de Procesados
    		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error al procesar un fichero XML recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage()+". Causado en el cambio de estado", e);
    	}
    	catch(RdhiDAOException e) {
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
    				
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedWithControlMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}

    		//Movemos el xml al directorio "error"
    		fPathMgr.moveXmlToErrorDir(regularPath, pItems);
    		//Movemos el archivo de firma si existe
    		File signFile= null;
    		if(!fileNamehasCurrentDate) {
    			signFile = SignMgr.getSignFile(createdFile);
    		}else{
    			signFile = new File(regularPath+Utiles.readConfigWithException("signFileExtension","DwmsConfig"));
    		}
    		if(signFile != null && signFile.exists()){
    			URI uri = signFile.toURI();
                String regularPathSign=uri.getPath();
    			fPathMgr.moveXmlToErrorDirWithoutBDUpdate(regularPathSign);
    		}
    		
    		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error al procesar un fichero recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage(), e);
    		
    		try{
    			responsesWithControlMgr.deleteFile(new File(regularPath).getName());
    		}catch(Exception ex){
        		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error en clase "+FileCreatedWithControlMgr.class+" al intentar borrar el xml recibido de BBDD.",e);
    		}

    		//Cambio de estado debido a que ha sucedido un error.
    		responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.ERROR);
			
			new HistoricalFlowStateMgr().updateHistoricalStatusByFlowState(new CustomResponsesDAO().getElementByFilename(fileName).getSENT_REQUEST_PK_ID(), Constants.ERROR,"",fileName,AuditConstants.HIA_MODULE);
    		
    	}
    	catch (RdhiXmlTechnicalErrorException e)
    	{
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedWithControlMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		
    		String[] nameElementsCheck = fileName.split("_");
    		ReceivedFileValidationWithControlMgr receivedFileValidationWithControlMgr = new ReceivedFileValidationWithControlMgr();
    		LeasMgr leasMgr = new LeasMgr();
    		
    		Date date = new Date();

        	if(receivedFileValidationWithControlMgr.checkOmvFileExtension(regularPath)) {
        		String fileName = FilenameUtils.getName(regularPath);
        		File signFile= null;
        		//Si ya tiene la fecha en el nombre, no la insertaremos.
        		if(!fileNamehasCurrentDate) {
        			
        			signFile = SignMgr.getSignFile(createdFile);
	        		//Como los ficheros que nos envian las OMV solo pueden tener el request number de nombre, tenemos que evitar duplicidades para almacenar todos los ficheros recibidos.
	        		String fechaFile = Utiles.formatDateToSec(date);
	        		String fileNameNoDate = FilenameUtils.getName(regularPath);
	            	String[] reqNumberStr = fileNameNoDate.split("\\.");
	            	
	            	fileName = new String(reqNumberStr[0]+"_"+fechaFile+"."+FilenameUtils.getExtension(regularPath));
	            	//Cargamos la ruta del fichero recibido
	            	fileUtils.loadPathByPathType(PathConstants.PT_HIA_REC_DESCARGA_DMZ, null);            	
	            	fileUtils.renameFileAfterLoad(fileNameNoDate, fileName);
	            	fileNamehasCurrentDate = true;
        		}else{
        			signFile = new File(regularPath+Utiles.readConfigWithException("signFileExtension","DwmsConfig"));
        		}
        		Utiles.log.infoLog("Movemos el xml "+regularPath+" al directorio de OMV rechazados");

        		//Peticiones de Operadoras Virtuales con un LEA definido.
        		if(nameElementsCheck.length >= 1 && leasMgr.existLea(nameElementsCheck[0])) {
        			
            		pItems.setLeaRoot(nameElementsCheck[0].substring(0,nameElementsCheck[0].length()-1));
            		
            	//Peticiones de Operadoras Virtuales con nombres incompletos
        		}else {
        			
            		pItems.setLeaRoot(Utiles.readConfigWithException("DefaultRejectedLea", "DwmsConfig"));
            		
        		}
        		//Al ser un fichero que no cumple con las especificaciones se mueve a rechazados para que se modifique y de ahi se vuelva a firmar.
        		fPathMgr.moveFileToRejectedDir(fileUtils.getPathAfterLoad() + fileName, pItems);
        		
        		
        		if(signFile != null && signFile.exists()){
        			LocalFileUtilities.deleteLocalFileByFile(signFile);
        		}

            //Peticiones de Operadoras Host.	
        	}else if (receivedFileValidationWithControlMgr.checkFileExtension(regularPath)){
        		//Movemos el xml al directorio de procesados, por ser un error tecnico
        		Utiles.log.infoLog("Movemos el xml "+regularPath+" al directorio de xml procesados");
        		if(e.getMessage().contains(ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02)){
        			//0003246: SIGMA-CNP: Bucle de generación de errores en rdhiReceptionControlModule
        			String timeStamp = Utiles.formatDateToMil(Calendar.getInstance().getTime());
        			pItems.setTimeStamp(timeStamp);
        			fPathMgr.moveXmlToProcessedDir(regularPath, pItems, PathConstants.PT_HIA_REC_PROCESADOS_DUPLICADOS);
        		}else{
        			fPathMgr.moveXmlToProcessedDir(regularPath, pItems);
        		}
        		
        		
        		//Cambio de estado debido a que ha sucedido un error técnico. Siempre que no sea porque hayamos insertado un fichero duplicado.
        		if(!e.getMessage().contains(ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02)) {
        			new ResponsesWithControlMgr().updateResponseProcessState(fileName, ResponseProcessStateConstants.TECH_ERROR);
        		}
        		
        		new HistoricalFlowStateMgr().updateHistoricalStatusByFlowState(new CustomResponsesDAO().getElementByFilename(fileName).getSENT_REQUEST_PK_ID(), Constants.ERROR,"",fileName,AuditConstants.HIA_MODULE);
        		
        	}else{
        		fPathMgr.moveXmlToErrorDirWithoutBDUpdate(regularPath);
        		Utiles.log.infoErrorLog("Extension no controlada "+createdFile.getAbsolutePath()+". "+ e.getMessage());
        	}
    		
    		//En este caso se ha producido un error tecnico, se debe mover el xml al directorio de Procesados
    		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error al procesar un fichero recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage(), e);
    	}
    	catch (RdhiManagerException e)
    	{
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedWithControlMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		
    		//Movemos el xml al directorio "error"
    		fPathMgr.moveXmlToErrorDir(regularPath, pItems);
    		//Movemos el archivo de firma si existe
    		File signFile= null;
    		if(!fileNamehasCurrentDate) {
    			signFile = SignMgr.getSignFile(createdFile);
    		}else{
    			signFile = new File(regularPath+Utiles.readConfigWithException("signFileExtension","DwmsConfig"));
    		}
    		if(signFile != null && signFile.exists()){
    			URI uri = signFile.toURI();
                String regularPathSign=uri.getPath();
    			fPathMgr.moveXmlToErrorDirWithoutBDUpdate(regularPathSign);
    		}
    		
    		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error al procesar un fichero recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage(), e);
    		
    		try{
    			responsesWithControlMgr.deleteFile(new File(regularPath).getName());
    		}catch(Exception ex){
        		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error en clase "+FileCreatedWithControlMgr.class+" al intentar borrar el xml recibido de BBDD.",e);
    		}

    		//Cambio de estado debido a que ha sucedido un error.
    		responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.ERROR);
			
			new HistoricalFlowStateMgr().updateHistoricalStatusByFlowState(new CustomResponsesDAO().getElementByFilename(fileName).getSENT_REQUEST_PK_ID(), Constants.ERROR,"",fileName,AuditConstants.HIA_MODULE);
    		
    	}
    	catch(RdhiSignatureWebServiceException e) {
    		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error en clase "+FileCreatedWithControlMgr.class+" al procesar un fichero recibido -- "+ e.getMessage(),e);
    		//Si se lanza este tipo de excepcion es porque se ha caido el Web Service nuestro para comunicarnos con el servicio de firma, sera necesario volver a ejecutar ese fichero,
    		//para volver a verificar la firma de ese fichero sin saturar los errorLogs, dormimos 5 segundos el hilo.
    		Thread.sleep(5000);
    	}
    	catch (Exception e)
    	{
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedWithControlMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error en clase "+FileCreatedWithControlMgr.class+" al procesar un fichero recibido -- "+ e.getMessage(),e);

    		//Movemos el xml al directorio "error"
    		fPathMgr.moveXmlToErrorDir(regularPath, pItems);	
    		
    		//Movemos el archivo de firma si existe
    		File signFile= null;
    		if(!fileNamehasCurrentDate) {
    			signFile = SignMgr.getSignFile(createdFile);
    		}else{
    			signFile = new File(regularPath+Utiles.readConfigWithException("signFileExtension","DwmsConfig"));
    		}
    		if(signFile != null && signFile.exists()){
    			URI uri = signFile.toURI();
                String regularPathSign=uri.getPath();
    			fPathMgr.moveXmlToErrorDirWithoutBDUpdate(regularPathSign);
    		}
    		
    		//Borrado de fichero de la tabla de RESPONSES_TEMP
    		try{
        		//Borrado de fichero de la tabla de RESPONSES_TEMP en el caso de PFN.
    			responsesWithControlMgr.deleteFile(new File(regularPath).getName());
    			
    		}catch(Exception ex){
        		Utiles.logError.errorLog(FileCreatedWithControlMgr.class, "Error en clase "+FileCreatedWithControlMgr.class+" al intentar borrar el xml recibido de BBDD.",e);
    		}

    		//Cambio de estado debido a que ha sucedido un error.
    		responsesWithControlMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.ERROR);
    		
    		new HistoricalFlowStateMgr().updateHistoricalStatusByFlowState(new CustomResponsesDAO().getElementByFilename(fileName).getSENT_REQUEST_PK_ID(), Constants.ERROR,"",fileName,AuditConstants.HIA_MODULE);
    	}
	}
}