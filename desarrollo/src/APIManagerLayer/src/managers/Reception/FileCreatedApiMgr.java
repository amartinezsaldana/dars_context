package managers.Reception;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import managers.HistoricalFlowStateApiMgr;
import managers.IntegrationMgr;
import managers.WmsJaxbMgr;

import org.apache.commons.io.FilenameUtils;
import org.xml.sax.SAXException;

import customDaos.WithControl.CustomResponsesApiDAO;

import utilities.Utiles;
import utilities.WmsJAXBContextSingleton;
import utilities.constants.Constants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.constants.SemaphoreConstants;
import utilities.manager.AbstractMgr;
import utilities.semaphores.SemaphoreAdmin;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.PathItem;
import generatedAPIClasses.IntegrationDataMessage;

public class FileCreatedApiMgr extends AbstractMgr {
	private static String fileName;
	/**
	 * Metodo que trata un evento de creacion de un fichero
	 * 
	 * @param createdFile
	 * @throws Exception 
	 */
	public static void fileCreatedEvent(File createdFile) throws Exception
	{
		String regularPath = "";
    	FileInputStream fis = null;
    	PathItem pItems = new PathItem();
    	//FilePathMgr fPathMgr = new FilePathMgr();
    	IntegrationMgr integrationMgr = new IntegrationMgr();
    	//FileUtilities fileUtils = new FileUtilities();
    	//int responseId=0;
		SemaphoreAdmin sa = null;
		//Indica el modulo al que pertenece la peticion
    	int moduleId = 0;

    	try{
    		Utiles.log.infoLog("El fichero "+createdFile.getAbsolutePath()+" ha sido recibido");
    		
    		URI uri = createdFile.toURI();
            regularPath=uri.getPath();
            //Recuperamos el requestNumber del nombre del fichero
            fileName = FilenameUtils.getName(regularPath);
            /*Validamos aspectos generales del fichero antes de hacer el Unmarshal.
             * En concreto, validamos que el tamano no es superior a lo establecido y que el nombre
             * del fichero recibido es correcto */
            
            //Validamos la extension del fichero
            FileValidationApiMgr fileValidationApiMgr = new FileValidationApiMgr();
            boolean hasXmlExtension = fileValidationApiMgr.checkFileExtension(regularPath);
            
            /**************************************************/
            //if(hasXmlExtension && fileValidationApiMgr.checkFileName(fileName)){
            if(hasXmlExtension){
//            	if (fileValidationApiMgr.isILCXml(fileName)){
//            		moduleId = Constants.ILC_MODULE;
//            	}
//            	else{
//            		moduleId = Constants.CD_MODULE;
//            		//TODO Rellenar pathItems
//            	}
            	
            	moduleId = Constants.ILC_MODULE;
            	
            	ResponsesApiMgr responsesApiMgr = new ResponsesApiMgr();
				//Insercion del nombre del fichero en la tabla
            	responsesApiMgr.insertResponseBeforeUnmarshall(fileName, 0, FilenameUtils.getPath(regularPath), moduleId);
            	
            	//TODO Comprobar si la peticion esta en estado enviado
            	//boolean hasValidState =  receivedFileValidationWithControlMgr.checkPetitionState(reqNum, regularPath);
            	
            	sa = SemaphoreAdmin.getInstance();
    			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_API_VALIDATOR_OBJT);
    	        try{
    	        	WmsJAXBContextSingleton.getSingletonValidatorInstance();
        	        Validator jaxbValidator = WmsJAXBContextSingleton.jaxbValidator;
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
    	        	 sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_API_VALIDATOR_OBJT);
    	        }
    	        Utiles.log.infoLog("-- VALIDACIÓN previa a Unmarshal: OK");
    	        
    	        // cerramos el FileInputStream para no bloquear el archivo
    	        if (fis != null)
					fis.close();
    	        
    	        //Actualizar estado
        		responsesApiMgr.updateResponseProcessState(fileName, ResponseProcessStateConstants.XML_API_VALIDADO);
    	        
    			//Todas las comprobaciones previas son correctas, hacemos unmarshal del fichero
    	        WmsJaxbMgr wmsJaxbMgr = new WmsJaxbMgr();
    	        IntegrationDataMessage responseMsg = wmsJaxbMgr.doUnmarshal(regularPath);
    	        
            	int hiRequestId = 0;
//            	if (fileValidationApiMgr.isILCXml(fileName)){
//            		RequestAcknowledgementApiMgr requestAcknowledgementApiMgr = new RequestAcknowledgementApiMgr();
//            		hiRequestId = requestAcknowledgementApiMgr.getHi1RequestPkIdByRequestId(responseMsg.getRequestID());
//            		pItems.loadApiPathItemByPkId(hiRequestId, responseMsg.getMessageSource().intValue());
//            	}
//            	else{
//            		//TODO Probar este metodo
//            		//hiRequestId = new SentRequestsMgr().getSentRequestIdPKByRequestNumber(regularPath,reqNum);
//            		//TODO
//            		//Cargamos el objeto pItem a partir del reqNum del fichero
//        			//pItems.loadHiAPathItembyReqNum(reqNum);
//        			//Añadimos como fecha la cadena de fecha del nombre del fichero.
//        			//pItems.setDate(nameElements[5]);
//            	}
            	
        		RequestAcknowledgementApiMgr requestAcknowledgementApiMgr = new RequestAcknowledgementApiMgr();
        		hiRequestId = requestAcknowledgementApiMgr.getHi1RequestPkIdByRequestId(responseMsg.getRequestID());
        		pItems.loadApiPathItemByPkId(hiRequestId, responseMsg.getMessageSource().intValue());
            	
            	responsesApiMgr.updateResponseApiIds(fileName, hiRequestId, responseMsg.getRequestID(), responseMsg.getLeaID(), responseMsg.getMessageSource().intValue(), moduleId);
        		
    	        ProcessReceivedFileApiMgr processReceivedFileApiMgr = new ProcessReceivedFileApiMgr();    	     
    	        processReceivedFileApiMgr.processReceivedFile(regularPath, responseMsg, pItems, hiRequestId, moduleId);
            }
            else
            {
            	Utiles.log.infoLog("El fichero "+createdFile.getAbsolutePath()+" no tiene extensión xml");
            }
    	}
    	catch (SAXException e)
    	{
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
    				
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedApiMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		//En este caso se ha producido un error tecnico, se debe mover el xml al directorio de Procesados
    		Utiles.logError.errorLog(FileCreatedApiMgr.class, "Error al procesar un fichero recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage(), e);
    		
    		//Cambio de estado debido a que ha sucedido un error técnico.
			new ResponsesApiMgr().updateResponseProcessState(fileName, ResponseProcessStateConstants.TECH_API_ERROR);
    		new HistoricalFlowStateApiMgr().updateHistoricalStatusForApi(new CustomResponsesApiDAO().getElementByFilename(fileName).getHI_REQUEST_PK_ID(), ResponseProcessStateConstants.API_ERROR,"",fileName,moduleId);
    		
    		//Movemos el xml al directorio de procesados, por ser un error tecnico
    		Utiles.log.infoLog("Movemos el xml "+regularPath+" al directorio de xml procesados error");
    		//Anadimos la fecha para la ruta
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
			String date = sdf.format(new Date());
			/*Insertamos el Date*/
			pItems.setDate(date);
    		integrationMgr.moveXmlToProcessedErrorDir(regularPath, pItems);
    	}
    	catch(RdhiDAOException e) {
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedApiMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		new HistoricalFlowStateApiMgr().updateHistoricalStatusForApi(new CustomResponsesApiDAO().getElementByFilename(fileName).getHI_REQUEST_PK_ID(), ResponseProcessStateConstants.API_ERROR,"",fileName,moduleId);

    		//En este caso se ha producido un error tecnico, se debe mover el xml al directorio de Procesados
    		Utiles.logError.errorLog(FileCreatedApiMgr.class, "Error al procesar un fichero XML recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage()+". Causado en el cambio de estado", e);
    	}
    	catch (RdhiXmlTechnicalErrorException e)
    	{
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedApiMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		
    		//Movemos el xml al directorio de procesados, por ser un error tecnico
    		Utiles.log.infoLog("Movemos el xml "+regularPath+" al directorio de xml procesados error");
    		//Anadimos la fecha para la ruta
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
			String date = sdf.format(new Date());
			/*Insertamos el Date*/
			pItems.setDate(date);
    		integrationMgr.moveXmlToProcessedErrorDir(regularPath, pItems);
    		
    		//En este caso se ha producido un error tecnico, se debe mover el xml al directorio de Procesados
    		Utiles.logError.errorLog(FileCreatedApiMgr.class, "Error al procesar un fichero recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage(), e);
			
    		//Cambio de estado debido a que ha sucedido un error técnico. Siempre que no sea porque hayamos insertado un fichero duplicado.
			new ResponsesApiMgr().updateResponseProcessState(fileName, ResponseProcessStateConstants.TECH_API_ERROR);
    		
			new HistoricalFlowStateApiMgr().updateHistoricalStatusForApi(new CustomResponsesApiDAO().getElementByFilename(fileName).getHI_REQUEST_PK_ID(), ResponseProcessStateConstants.API_ERROR,"",fileName,moduleId);    		
    	}
    	catch (RdhiManagerException e)
    	{
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedApiMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		
    		//Movemos el xml al directorio "error"
    		integrationMgr.moveXmlToErrorDir(regularPath, pItems);
    		
    		Utiles.logError.errorLog(FileCreatedApiMgr.class, "Error al procesar un fichero recibido "+createdFile.getAbsolutePath()+". "+ e.getMessage(), e);

    		//Cambio de estado debido a que ha sucedido un error.
			new ResponsesApiMgr().updateResponseProcessState(fileName, ResponseProcessStateConstants.API_ERROR);
			
			new HistoricalFlowStateApiMgr().updateHistoricalStatusForApi(new CustomResponsesApiDAO().getElementByFilename(fileName).getHI_REQUEST_PK_ID(), ResponseProcessStateConstants.API_ERROR,"",fileName,moduleId);
    	}
    	catch (Exception e)
    	{
    		// Cerramos el FileInputStream para que no se quede bloqueado y nos deje mover el fichero
    		if(fis != null){
    			try {
					fis.close();
    			} catch (IOException ex) {
    				Utiles.logError.errorLog(FileCreatedApiMgr.class,ex.getMessage(), ex);
    				throw new RdhiManagerException(ex.getMessage());
    			}
    		}
    		Utiles.logError.errorLog(FileCreatedApiMgr.class, "Error en clase "+FileCreatedApiMgr.class+" al procesar un fichero recibido -- "+ e.getMessage(),e);

    		//Movemos el xml al directorio "error"
    		integrationMgr.moveXmlToErrorDir(regularPath, pItems);	    	

    		//Cambio de estado debido a que ha sucedido un error.
    		new ResponsesApiMgr().updateResponseProcessState(fileName, ResponseProcessStateConstants.API_ERROR);
    		
    		new HistoricalFlowStateApiMgr().updateHistoricalStatusForApi(new CustomResponsesApiDAO().getElementByFilename(fileName).getHI_REQUEST_PK_ID(), ResponseProcessStateConstants.API_ERROR,"",fileName,moduleId);
    	}
	}
}