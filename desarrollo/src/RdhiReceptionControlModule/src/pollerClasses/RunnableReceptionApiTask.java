package pollerClasses;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.Vector;

import managers.Reception.FileCreatedApiMgr;

import org.apache.commons.vfs2.FileSystemException;

import utilities.AbstractRunnableMgr;
import utilities.FileNameApiComparator;
import utilities.Utiles;
import utilities.constants.PathConstants;
import utilities.semaphores.SemaphoreUtils;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiNoPropertyFoundException;
import files.FileUtilities;
import files.semaphores.SemaphoreFileUtilities;

public class RunnableReceptionApiTask extends AbstractRunnableMgr {
	private static FileUtilities fileUtil = null;
	private static FileUtilities fileUtilDescarga = null;
	private static SemaphoreFileUtilities sfu = null;
	private static boolean iCreateLocked = false;
	
	public RunnableReceptionApiTask(String keyMapExecutor) {
		super(keyMapExecutor);
		fileUtil =null;
		fileUtilDescarga = null;
	}

	@Override
	public void startTask() {
		File file = null;
		File fileDown = null;
		try {
			//Obtener de base de datos las rutas que hay que mirar (PP)
			//ReceptionMcSourcesMgr receptionMcSourcesMgr = new ReceptionMcSourcesMgr();
			//Vector<ReceptionMcSourcesBean> mcPathList = receptionMcSourcesMgr.loadReceptionMcSources();
			//Cargar de uno en uno los ficheros que se encuentren en el path de los id de entrada
			//ordenar por fecha
			//añadir a la lista final
			
			// Solo iniciamos las variables referenetes a las carpetas en caso de que sea la primera ejecucion
			if(fileUtil == null){
				fileUtil = new FileUtilities();
		        fileUtil.loadPathByPathType(PathConstants.PT_API_REC_ENTRADA, null);
			}else if (!fileUtil.isLoaded()){
				fileUtil.loadPathByPathType(PathConstants.PT_API_REC_ENTRADA, null);
			}
			
			
	        if(fileUtilDescarga==null){
		        fileUtilDescarga = new FileUtilities();
		        fileUtilDescarga.loadPathByPathType(PathConstants.PT_API_REC_DESCARGA_DMZ, null);
	        }else if (!fileUtilDescarga.isLoaded()){
	        	fileUtilDescarga.loadPathByPathType(PathConstants.PT_API_REC_DESCARGA_DMZ, null);
			}
	        
	        Vector<String> vsFilesBeforeStart = fileUtil.getFileNamesAfterLoad();
	        
	        /*Ordenamos la lista de ficheros por fecha de modificacion, de forma que los ultimos en haber sido
	         modificados o añadidos sean los ultimos en procesarse.
	         */
	        Collections.sort(vsFilesBeforeStart, new FileNameApiComparator());

			Utiles.log.debugLog("Ficheros ordenados");
			
	        if(sfu == null){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA);
	        }
	        /*FIXME Version 2.1.6 - Rev*/
			else if (!sfu.isLoaded()){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA_DMZ);
	        }
	        /*FIXME Version 2.1.6 - Rev*/
	        
	        String lockFileName;
	        
	        for( int i=0 ; i<vsFilesBeforeStart.size() && !isShutingDown() ; i++ ){
	        	String fileName = vsFilesBeforeStart.get(i);
	        	lockFileName=SemaphoreUtils.obtainIdLockNameFromFilename(fileName);
	        	try{
	        		Utiles.log.debugLog("Intento hacer lock el RN: "+ lockFileName);
					if(sfu.tryLock(lockFileName)){
	        			iCreateLocked=true;
	        			
	        			if(fileUtil.existFileByNameAfterLoad(fileName)){
				        	Utiles.log.infoLog("*************** Fichero "+fileName+" recibido.");
				        	
				        	file = fileUtil.getFileByNameAfterLoad(fileName);
				        	
				        	fileDown = fileUtilDescarga.getFileByNameAfterLoad(file.getName());
				        	
				        	//System.out.println(file.getAbsolutePath());
				        	//FileObject fileObjt = fsManager.resolveFile(file.getAbsolutePath());
				        	
				        	FileCreatedApiMgr.fileCreatedEvent(fileDown);
	        			}
	        		}else{
						Utiles.log.debugLog("Me salto el fichero: "+ fileName);
					}
		        } catch (FileSystemException e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
				} catch (FileNotFoundException e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
				}catch (RdhiNoPropertyFoundException e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
				} catch (Exception e) {
					 Utiles.logError.errorLog(RunnableReceptionTask.class, e.getMessage(), e);
				}finally{
					if(fileDown != null){
		    			if(!fileDown.exists()){
		    				if(file!= null){
		    					file.delete();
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
			Utiles.logError.errorLog(RunnableReceptionTask.class, t.getMessage(), (Exception)t);
		}		
	}

}
