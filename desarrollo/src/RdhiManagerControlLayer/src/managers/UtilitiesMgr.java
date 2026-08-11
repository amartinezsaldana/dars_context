package managers;

import generatedClasses.RetainedDataHeader;
import hibernateDaos.SentRequestsDAO;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;

import org.apache.commons.io.FileExistsException;
import org.apache.commons.io.FileUtils;

import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.HistoricalFlowStateConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomDataHeadersDAO;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;
import exceptions.RdhiXmlTechnicalErrorException;
import managers.HistoricalFlowStateMgr;

public class UtilitiesMgr extends AbstractMgr {
	/**
	 * Metodo que actualiza el estado (Flow State) de una peticion.
	 * @return
	 * @throws RdhiManagerException 
	 */
	public static boolean updateFlowStatePetition(String reqNum , int state, String fileName) throws RdhiManagerException{
		Utiles.log.infoLog("-- Actualizando estado de la peticion");
		try{
			if (reqNum.contains("_"))
			{
				//Obtenemos el dataHeader
				DataHeadersMgr dhMgr = new DataHeadersMgr();
				CustomDataHeadersDAO customDataHeadersDAO = dhMgr.getDataHeaderByReqNum(reqNum);
				
				//Obtenemos la peticion (SentRequest)
				SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
				SentRequestsDAO sentRequestsDao = sentRequestsMgr.getFromDataHeaderId(customDataHeadersDAO.getDATA_HEADER_ID());
				
				new HistoricalFlowStateMgr().updateHistoricalStatusByFlowState(sentRequestsDao.getSENT_REQUEST_PK_ID(),state,"", fileName,AuditConstants.HIA_MODULE);
				if(state == Constants.CLOSED_STATE) {
					//Si el estado de la peticion es cerrada, en el historico no figurara el nombre del fichero.
					new HistoricalFlowStateMgr().updateHistoricalStatus(sentRequestsDao.getSENT_REQUEST_PK_ID(), "" ,HistoricalFlowStateConstants.CLOSED_STATE_MESSAGE,"" ,AuditConstants.HIA_MODULE);
				}
				//Actualizamos el Flow State.
				sentRequestsMgr.updateFlowState(sentRequestsDao.getSENT_REQUEST_PK_ID(), state);
				return true;
			}
		}catch(RdhiManagerException e){
			Utiles.logError.errorLog(UtilitiesMgr.class, "Error en la actualizacion del estado de la peticion: "+reqNum+". "+e.getMessage(), e);
			throw e;
		}catch(Exception e){
			Utiles.logError.errorLog(UtilitiesMgr.class, "Error en la actualizacion del estado de la peticion: "+reqNum+". "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return false;
	}
	/**
	 * Metodo para obtener FLOW_STATE_ID de la peticion 
	 * 
	 * @param sentRequestId
	 * @return
	 * @throws RdhiManagerException
	 */
	public static int selectFlowStatePetition(String reqNum) throws RdhiManagerException
	{	
		Utiles.log.infoLog("-- Seleccionando estado de la peticion");
		try{
			if (reqNum.contains("_"))
			{
				//Obtenemos el dataHeader
				DataHeadersMgr dhMgr = new DataHeadersMgr();
				CustomDataHeadersDAO customDataHeadersDAO = dhMgr.getDataHeaderByReqNum(reqNum);
				
				//Obtenemos la peticion (SentRequest)
				SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
				SentRequestsDAO sentRequestsDao = sentRequestsMgr.getFromDataHeaderId(customDataHeadersDAO.getDATA_HEADER_ID());
				
				//Actualizamos el Flow State.
				return sentRequestsMgr.getFlowState(sentRequestsDao.getSENT_REQUEST_PK_ID());
			}
		}catch(RdhiManagerException e){
			Utiles.logError.errorLog(UtilitiesMgr.class, "Error en la actualizacion del estado de la peticion: "+reqNum+". "+e.getMessage(), e);
			throw e;
		}catch(Exception e){
			Utiles.logError.errorLog(UtilitiesMgr.class, "Error en la actualizacion del estado de la peticion: "+reqNum+". "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return -1;
	}
	/**
	 * Metodo que permite actualizar el RDHI State a el valor que se le pasa por parametro.
	 * @param reqNum
	 * @param state
	 * @return
	 * @throws RdhiManagerException
	 */
	public static boolean updateRdhiStatePetition(String reqNum , int state) throws RdhiManagerException{
		Utiles.log.infoLog("-- Actualizando estado de la peticion");
		try{
			if (reqNum.contains("_"))
			{
				//Obtenemos el dataHeader
				DataHeadersMgr dhMgr = new DataHeadersMgr();
				CustomDataHeadersDAO customDataHeadersDAO = dhMgr.getDataHeaderByReqNum(reqNum);
				
				//Obtenemos la peticion (SentRequest)
				SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
				SentRequestsDAO sentRequestsDao = sentRequestsMgr.getFromDataHeaderId(customDataHeadersDAO.getDATA_HEADER_ID());
				
				//Actualizamos el RDHI State.
				//Pasamos cadena vacia como usuario q esta editando la peticion
				sentRequestsMgr.updateRdhiState(sentRequestsDao.getSENT_REQUEST_PK_ID(), state, "");
				return true;
			}
		}catch(RdhiManagerException e){
			Utiles.logError.errorLog(UtilitiesMgr.class, "Error en la actualizacion del estado de la peticion: "+reqNum+". "+e.getMessage(), e);
			throw e;
		}catch(Exception e){
			Utiles.logError.errorLog(UtilitiesMgr.class, "Error en la actualizacion del estado de la peticion: "+reqNum+". "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return false;
	}
//	/**
//	 * Este metodo recoge mueve un fichero XML en el directorio de Errores.
//	 * @param errorXML
//	 * @param timeStamp
//	 * @return
//	 */
//	public static void moveFiletoErrorDirectory(File fileToCopy, String path){
//			try{
//				//Movemos el fichero XML a la carpeta de errors.
//				File fileWithPath = new File(path);
//				FileUtils.moveFileToDirectory(fileToCopy, fileWithPath, true);
//			}catch(IOException ex){
//				Utiles.log.infoErrorLog("No se ha podido copiar el fichero: "+fileToCopy.getName()+" al directorio "+fileToCopy.getPath());
//			}
//		}
	
	/**
	 * Metodo que mueve el fichero de la carpeta origen a la carpeta destino. Solo se copiara el fichero indicado en fileName 
	 * Se crea el directorio destino si no existe.
	 * 
	 * @param srcPath
	 * @param destPath
	 * @return
	 * @throws RdhiCopyFileException
	 */
	public static synchronized boolean moveFile(String srcPath, String destPath) throws RdhiCopyFileException
	{
		boolean moveFilesProcess = false;
		Utiles.log.infoLog("Moviendo archivo "+srcPath+" a "+destPath);
		
		//Movemos archivo
		try 
		{
			File srcFile = new File(srcPath);
			File destDir = new File(destPath);
			
			//Forzamos a crear el directorio destino si no existe
			FileUtils.moveFileToDirectory(srcFile, destDir, true);
			if(new File(destPath+"/"+srcFile.getName()).exists())
			{
				Utiles.log.infoLog("Archivo movido correctamente");
				moveFilesProcess = true;
			}
			else
			{
				Utiles.log.infoErrorLog("No se ha podido mover el archivo: "+srcPath);
			}
		}
		catch (NullPointerException e) 
		{
			moveFilesProcess = false;
			Utiles.logError.errorLog(UtilitiesMgr.class, e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch (FileExistsException e) 
		{
			moveFilesProcess = true;
			Utiles.log.infoErrorLog("El archivo "+srcPath+" ya existe en el destino");

			//Eliminamos el archivo del origen
			FileUtils.forceDelete(new File(srcPath));
		}
		catch (IOException e) 
		{
			moveFilesProcess = false;
			Utiles.logError.errorLog(UtilitiesMgr.class, e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch (Exception e) 
		{
			moveFilesProcess = false;
			Utiles.logError.errorLog(UtilitiesMgr.class, e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
		}
		finally
		{
			return moveFilesProcess;
		}
	}
	
	/**
	 * Metodo que mueve el fichero al directorio de error (xml_path_processing_error)
	 * 
	 * @param srcPath
	 * @return
	 * @throws RdhiManagerException 
	 */
	public static synchronized void moveXmlToErrorDir(String srcPath) throws RdhiManagerException
	{
		Utiles.log.infoLog("Moviendo xml al directorio de error");
		
		try {
			String errorPath = Utiles.readConfigWithException("xml_path_processing_error", "RdhiReceptionControlModule");
			if (!moveFile(srcPath, errorPath))
			{
				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de error");
				throw new RdhiManagerException("Error moviendo "+srcPath+" al directorio de error");
			}
			else{
				Utiles.log.infoLog(srcPath+" movido correctamente");
			}
		} catch (FileNotFoundException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (RdhiNoPropertyFoundException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (IOException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (URISyntaxException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (RdhiCopyFileException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (Exception ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		}
	}
	
	/**
	 * Metodo que mueve el fichero al directorio de procesados (xml_path_processed)
	 * 
	 * @param srcPath
	 * @return
	 * @throws RdhiManagerException 
	 */
	public static synchronized void moveXmlToProcessedDir(String srcPath, String csp) throws RdhiManagerException
	{
		Utiles.log.infoLog("Moviendo xml al directorio de procesados");

		try {
			String processedFilePath = Utiles.readConfigWithException("xml_path_processed", "RdhiReceptionControlModule");
			
			//En base al CSP obtenemos la ruta donde debemos dejar el XML 
			//Obtenemos el path para el CSP
			String cspPath = Utiles.readConfig("csp_path_"+csp);
			if(!(cspPath != null))
				cspPath = Utiles.readConfigWithException("csp_path_default");
			
			processedFilePath += cspPath;
			
			if (!moveFile(srcPath, processedFilePath))
			{
				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados");
				throw new RdhiManagerException("Error moviendo "+srcPath+" al directorio de procesados");
			}
			else{
				Utiles.log.infoLog(srcPath+" movido correctamente");
			}
		} catch (FileNotFoundException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (RdhiNoPropertyFoundException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (IOException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (URISyntaxException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			//Movemos al directorio de xmls erroneos
			moveXmlToErrorDir(srcPath);
			//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
		} catch (RdhiCopyFileException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			//Movemos al directorio de xmls erroneos
			moveXmlToErrorDir(srcPath);
			//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
		} catch (Exception ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			//Movemos al directorio de xmls erroneos
			moveXmlToErrorDir(srcPath);
			//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
		}
	}
	
	/**
	 * Metodo que mueve el fichero al directorio de PteResultados (xml_path_pending_results)
	 * 
	 * @param srcPath
	 * @return
	 * @throws RdhiManagerException 
	 */
	public static synchronized void moveXmlToPendingResultsDir(String srcPath) throws RdhiManagerException
	{
		Utiles.log.infoLog("Moviendo xml al directorio de PteResultado");
		
		try {
			String pendingResultsPath = Utiles.readConfigWithException("xml_path_pending_results", "RdhiReceptionControlModule");
			if (!moveFile(srcPath, pendingResultsPath))
			{
				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de pendiente de resultados");
				throw new RdhiManagerException("Error moviendo "+srcPath+" al directorio de pendiente de resultados");
			}
			else{
				Utiles.log.infoLog(srcPath+" movido correctamente");
			}
		} catch (FileNotFoundException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (RdhiNoPropertyFoundException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (IOException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (URISyntaxException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			//Movemos al directorio de xmls erroneos
			moveXmlToErrorDir(srcPath);
			//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
		} catch (RdhiCopyFileException ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			//Movemos al directorio de xmls erroneos
			moveXmlToErrorDir(srcPath);
			//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
		} catch (Exception ex) {
			Utiles.logError.errorLog(UtilitiesMgr.class, ex.getMessage(), ex);
			//Movemos al directorio de xmls erroneos
			moveXmlToErrorDir(srcPath);
			//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
		}
	}
	/**
	 * Metodo que genera una RdhiXmlTechnicalErrorException así como un errorMessage para los casos en los que el cambio de FLOW_STATE no es valido.
	 * (Normalmente tiene este uso, pero en un futuro puede que nos interese generar un errorMessage así como la RdhiXmlTechnicalErrorException.
	 */
	public static void generateRdhiXmlTechnicalErrorException(Class calledClass,RetainedDataHeader retainedDataHeader,String errorType,String errorMessage, String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException{
		RdhiXmlTechnicalErrorException technicalErrorException = new RdhiXmlTechnicalErrorException(errorMessage);
		Utiles.logError.errorLog(calledClass,errorMessage,technicalErrorException);
		new ErrorMessageMgr().generateErrorMessageAfterUnmarshal(retainedDataHeader,technicalErrorException.getMessage(), errorType,fileName);
		//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
		throw technicalErrorException;
	}
	
}