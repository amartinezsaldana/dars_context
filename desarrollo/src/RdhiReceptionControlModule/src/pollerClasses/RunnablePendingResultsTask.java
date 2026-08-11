package pollerClasses;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.Vector;

import managers.Reception.WithControl.FilePendingResultsWithControlMgr;
import managers.Reception.WithControl.ReceivedFileValidationWithControlMgr;

import org.apache.commons.vfs2.FileSystemException;

import utilities.AbstractRunnableMgr;
import utilities.FileNameComparator;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.PathConstants;
import utilities.constants.XmlFileConstants;
import utilities.semaphores.SemaphoreUtils;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import files.FileUtilities;
import files.semaphores.SemaphoreFileUtilities;

public class RunnablePendingResultsTask extends AbstractRunnableMgr {

	private static FileUtilities fileUtil =null;

	private static SemaphoreFileUtilities sfu = null;

	private static boolean iCreateLocked = false;
	
	public RunnablePendingResultsTask(String keyMapExecutor) {
		super(keyMapExecutor);
		fileUtil =null;
	}
	
	@Override
	public void startTask() {
		File receivedFile = null;
		try {	       
			// Solo iniciamos las variables referenetes a las carpetas en caso de que sea la primera ejecucion
			if(fileUtil==null){
				fileUtil = new FileUtilities();
				fileUtil.loadPathByPathType(PathConstants.PT_HIA_REC_PTE_RESULTADO, null);
			}else if (!fileUtil.isLoaded()){
				fileUtil.loadPathByPathType(PathConstants.PT_HIA_REC_PTE_RESULTADO, null);
			}
			
	        Vector<String> vsFilesBeforeStart = fileUtil.getFileNamesAfterLoad();
	        
	        /*Ordenamos la lista de ficheros por fecha de modificacion, de forma que los ultimos en haber sido
	         modificados o añadidos sean los ultimos en procesarse.
	         */
	        Collections.sort(vsFilesBeforeStart, new FileNameComparator());

			Utiles.log.debugLog("Ficheros ordenados");
			
	        if(sfu == null){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_PTE_RESULTADO);
	        }
	        /*FIXME Version 2.1.6 - Rev*/
			else if (!sfu.isLoaded()){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA_DMZ);
	        }
	        /*FIXME Version 2.1.6 - Rev*/
	        
	        String lockFileName;
	        for( int i=0 ; i<vsFilesBeforeStart.size() && !isShutingDown() ; i++ ){
	        	
	        	String fileName = vsFilesBeforeStart.get(i);
	        	lockFileName=SemaphoreUtils.obtainRNLockNameFormFilename(fileName);
	        	try {
	        		Utiles.log.debugLog("Intento hacer lock el RN: "+ lockFileName);
					if(sfu.tryLock(lockFileName)){
	        			iCreateLocked=true;
	        			if(fileUtil.existFileByNameAfterLoad(fileName)){
			        		// En caso de existir realizamos el camino normal
			        		Utiles.log.infoLog("*************** Procesando "+fileName+".");
		
			        		receivedFile = fileUtil.getFileByNameAfterLoad(fileName);
		
			        		//Verificamos que la entrada sea un ResponseMessage para prevenir una entrada inesperada.
		
			        		ReceivedFileValidationWithControlMgr receivedFileValidationMgr = new ReceivedFileValidationWithControlMgr();
		
			        		//Nombre del fichero con su localizacion
			        		String sourceXmlPath = receivedFile.getPath();
		
			        		//Tipo del XML.
			        		String xmlType = sourceXmlPath.substring(sourceXmlPath.lastIndexOf("_"),sourceXmlPath.lastIndexOf("."))+"."+Constants.XML_EXTENSION;
		
			        		if(receivedFileValidationMgr.checkFileExtension(sourceXmlPath) && XmlFileConstants.RDHI_SUFFIX_RESPONSE_MESSAGE_FILE.equals(xmlType)) {
			        			new FilePendingResultsWithControlMgr().filePendingResultsWithControl(receivedFile);
			        		}else {
			        			// En caso contrario dejamos un registro en el log
			        			Utiles.log.infoLog("Se ha introducido como entrada un fichero que no es un ResponseMessage: " + receivedFile.getPath());
			        		}
	        			}
	        		}else{
						Utiles.log.debugLog("Me salto el fichero: "+ fileName);
					}
	        	} catch (FileSystemException e) {
	        		Utiles.logError.errorLog(RunnablePendingResultsTask.class, e.getMessage(), e);
	        	} catch (FileNotFoundException e) {
	        		Utiles.logError.errorLog(RunnablePendingResultsTask.class, e.getMessage(), e);
	        	}catch (Exception e) {
	        		Utiles.logError.errorLog(RunnablePendingResultsTask.class, e.getMessage(), e);
	        	}catch (Throwable t){
	    			Utiles.logError.errorLog(RunnablePendingResultsTask.class, t.getMessage(), new Exception(t.getMessage()));
	    		}finally{
	        		if(iCreateLocked){
						iCreateLocked=false;
						Utiles.log.debugLog("Intento deshacer lock el RN: "+ lockFileName);
						sfu.unlock(lockFileName);
						Utiles.log.debugLog("Lock deshecho");
					}
	        	}
	        	
	        }
	        
        
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(RunnablePendingResultsTask.class, e.getMessage(), e);
		} catch (RdhiException e) {
			Utiles.logError.errorLog(RunnablePendingResultsTask.class, e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(RunnablePendingResultsTask.class, e.getMessage(), e);
		}catch (Throwable t){
			Utiles.logError.errorLog(RunnablePendingResultsTask.class, t.getMessage(), new Exception(t));
		}
		
	}

}
