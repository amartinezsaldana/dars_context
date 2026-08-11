package pollerClasses;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Vector;

import managers.SignMgr;
import managers.Reception.WithControl.FileCreatedWithControlMgr;

import org.apache.commons.vfs2.FileSystemException;

import utilities.AbstractRunnableMgr;
import utilities.FileNameExtractor;
import utilities.Utiles;
import utilities.constants.PathConstants;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiNoPropertyFoundException;
import files.FileUtilities;
import files.semaphores.SemaphoreFileUtilities;

public class RunnableReceptionTask extends AbstractRunnableMgr {
	private static FileUtilities fileUtil = null;
	private static FileUtilities fileUtilDescarga = null;
	private static SemaphoreFileUtilities sfu = null;
	private static boolean iCreateLocked = false;
	
	public RunnableReceptionTask(String keyMapExecutor) {
		super(keyMapExecutor);
		fileUtil =null;
		fileUtilDescarga = null;
	}
	
	@Override
	public void startTask() {

		File file = null;
		File fileDown = null;
		try {
			// Solo iniciamos las variables referentes a las carpetas en caso de que sea la primera ejecucion
			if(fileUtil == null){
				fileUtil = new FileUtilities();
		        fileUtil.loadPathByPathType(PathConstants.PT_HIA_REC_ENTRADA, null);
			}else if (!fileUtil.isLoaded()){
				fileUtil.loadPathByPathType(PathConstants.PT_HIA_REC_ENTRADA, null);
			}
			
			
	        if(fileUtilDescarga==null){
		        fileUtilDescarga = new FileUtilities();
		        fileUtilDescarga.loadPathByPathType(PathConstants.PT_HIA_REC_DESCARGA_DMZ, null);
	        }else if (!fileUtilDescarga.isLoaded()){
	        	fileUtilDescarga.loadPathByPathType(PathConstants.PT_HIA_REC_DESCARGA_DMZ, null);
			}
	        
	        if(sfu == null){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA);
	        }
	        /*FIXME Version 2.1.6 - Rev*/
			else if (!sfu.isLoaded()){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA_DMZ);
	        }
	        /*FIXME Version 2.1.6 - Rev*/
	        
	        Vector<String> firstElement;
	        String lockFileName = null;
	        String fileName;
	        //Cogemos el primer elemento que pueda ser bloqueado por un semaforo
	        while((firstElement = FileNameExtractor.getFirstElementFile(fileUtil, sfu)) != null && !isShutingDown()) {
	        	
	        	try {
	    	        fileName = firstElement.get(0);
	    	        lockFileName = firstElement.get(1);
	    	        iCreateLocked = true;
        			if(fileUtil.existFileByNameAfterLoad(fileName)){
			        	Utiles.log.infoLog("*************** Fichero " + fileName + " recibido.");
			        	
			        	file = fileUtil.getFileByNameAfterLoad(fileName);
			        	
			        	fileDown = fileUtilDescarga.getFileByNameAfterLoad(file.getName());
			        	
			        	if(fileDown != null && fileDown.exists()){
			        		FileCreatedWithControlMgr.fileCreatedEvent(fileDown);
			        	}
        			}
		        } catch (FileSystemException e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
				} catch (FileNotFoundException e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
				}catch (RdhiNoPropertyFoundException e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
				} catch (Exception e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
				}catch(Throwable e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), new Exception(e.getMessage()));
				}
	        	finally{
	        		
					if(fileDown != null){
		    			if(!fileDown.exists()){
		    				if(file!= null){
		    					Utiles.log.debugLog("Intento borrar el fichero: "+ file.getName());
		    					file.delete();
		    					
			    				//Eliminamos su fichero de firma de la ruta de Entrada
			    				File signFile = SignMgr.getSignFile(file);
			    				if(signFile != null) {
			    					Utiles.log.debugLog("Intento borrar el fichero de firma: "+ signFile.getName());
			    					signFile.delete();
			    				}
			    				
			    				file = null;
		    				}
		    			}
		    			fileDown=null;
		    		}
					if(iCreateLocked){
						iCreateLocked=false;
						Utiles.log.debugLog("Intento deshacer lock el RN: "+ lockFileName);
						sfu.unlock(lockFileName);
						Utiles.log.debugLog("Lock deshecho");
					}
				}
	        }
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
		} catch (RdhiException e) {
			Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
		} catch (Throwable t) {
			Utiles.logError.errorLog(RunnableReceptionTask.class, t.getMessage(), new Exception(t.getMessage()));
		}		
	}
}