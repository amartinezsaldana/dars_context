
package reception.poller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.util.Vector;

import es.dars.sigma.generic.factories.ReceptionFactory;
import es.dars.sigma.generic.managers.ReceptionFileMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import files.FileUtilities;
import files.semaphores.SemaphoreFileUtilities;
import reception.utilities.FileNameExtractor;
import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utilities.constants.PathConstants;

public class LecrimRunnableReceptionTask extends AbstractRunnableMgr {
	private static FileUtilities fileUtil = null;
	private static FileUtilities fileUtilDescarga = null;
	private static SemaphoreFileUtilities sfu = null;
	private static boolean iCreateLocked = false;

	public LecrimRunnableReceptionTask(String keyMapExecutor) {
		super(keyMapExecutor);
		fileUtil = null;
		fileUtilDescarga = null;
	}

	@Override
	public void startTask() {

		File file = null;
		File fileDown = null;
		try {
			// Solo iniciamos las variables referentes a las carpetas en caso de que sea la
			// primera ejecucion
			// if(fileUtil == null || !fileUtil.isLoaded()){
			// fileUtil = new FileUtilities();
			// fileUtil.loadPathByPathType(PathConstants.PT_LEC_REC_ENTRADA, null);
			// }
			// else if (!fileUtil.isLoaded()){
			// fileUtil.loadPathByPathType(PathConstants.PT_LEC_REC_ENTRADA, null);
			// }

			if (fileUtilDescarga == null || !fileUtilDescarga.isLoaded()) {
				fileUtilDescarga = new FileUtilities();
				fileUtilDescarga.loadPathByPathType(PathConstants.PT_LEC_REC_DESCARGA_DMZ, null);
			}
			// else if (!fileUtilDescarga.isLoaded()){
			// fileUtilDescarga.loadPathByPathType(PathConstants.PT_LEC_REC_DESCARGA_DMZ,
			// null);
			// }

			if (sfu == null || !sfu.isLoaded()) {
				sfu = new SemaphoreFileUtilities(PathConstants.PT_LEC_REC_SMF_ENTRADA);
			}
			// else if (!sfu.isLoaded()){
			// sfu = new SemaphoreFileUtilities(PathConstants.PT_LEC_REC_SMF_ENTRADA);
			// }

			// Solo iniciamos las variables referentes a las carpetas en caso de que sea la
			// primera ejecucion
			// if(fileUtil == null){
			// fileUtil = new FileUtilities();
			// fileUtil.loadPathByPathType(PathConstants.PT_LEC_REC_ENTRADA, null);
			// }else if (!fileUtil.isLoaded()){
			// fileUtil.loadPathByPathType(PathConstants.PT_LEC_REC_ENTRADA, null);
			// }
			//
			//
			// if(fileUtilDescarga==null){
			// fileUtilDescarga = new FileUtilities();
			// fileUtilDescarga.loadPathByPathType(PathConstants.PT_LEC_REC_DESCARGA_DMZ,
			// null);
			// }else if (!fileUtilDescarga.isLoaded()){
			// fileUtilDescarga.loadPathByPathType(PathConstants.PT_LEC_REC_DESCARGA_DMZ,
			// null);
			// }
			//
			// if(sfu == null){
			// sfu = new SemaphoreFileUtilities(PathConstants.PT_LEC_REC_SMF_ENTRADA);
			// }
			// /*FIXME Version 2.1.6 - Rev*/
			// else if (!sfu.isLoaded()){
			// sfu = new SemaphoreFileUtilities(PathConstants.PT_LEC_REC_SMF_ENTRADA);
			// }
			//

			Vector<String> firstElement;
			String lockFileName = null;
			String fileName;
			// Cogemos el primer elemento que pueda ser bloqueado por un semaforo
			while ((firstElement = FileNameExtractor.getFirstElementFile(fileUtilDescarga, sfu)) != null
					&& !isShutingDown()) {

				try {
					fileName = firstElement.get(0);
					lockFileName = firstElement.get(1);
					iCreateLocked = true;
					// if(fileUtil.existFileByNameAfterLoad(fileName)){
					Utiles.log.infoLog("************* LecReception -- Fichero " + fileName + " recibido");

					// file = fileUtil.getFileByNameAfterLoad(fileName);
					fileDown = fileUtilDescarga.getFileByNameAfterLoad(fileName);
					if (fileDown != null && fileDown.exists()) {
						// FileCreatedWithControlMgr.fileCreatedEvent(fileDown);
						// TODO FCG INI
						// LLAMADA AL METODO DE PROCESAMIENTO CORRESPONDIENTE
						// if(XML)
						ReceptionFileMgr.FileRecieved(fileDown, ReceptionFactory.ReceptionLec);
						// IF(omv¿?)
						// TODO FCG FIN
					}
					// }
				} catch (FileSystemException e) {
					Utiles.logError.errorLog(LecrimRunnableReceptionTask.class,
							"Error en clase LecrimRunnableReceptionTask en el método startTask(): " + e.getMessage(),
							e);
				} catch (FileNotFoundException e) {
					Utiles.logError.errorLog(LecrimRunnableReceptionTask.class, "Invalid file path: " + e.getMessage(),
							e);
				}
				// catch (RdhiNoPropertyFoundException e) {
				// Utiles.logError.errorLog(LecrimRunnableReceptionTask.class, e.getMessage(),
				// e);
				// }
				catch (Exception e) {
					Utiles.logError.errorLog(LecrimRunnableReceptionTask.class,
							"Error en clase LecrimRunnableReceptionTask en el método startTask(): " + e.getMessage(),
							e);
					// Se trata de una tarea periódica y hay que capturar Throwable para que el
					// ciclo de ejecución no se rompa
				} catch (Throwable e) {
					Utiles.logError.errorLog(LecrimRunnableReceptionTask.class,
							"Error en clase LecrimRunnableReceptionTask en el método startTask(): " + e.getMessage(),
							new Exception(e.getMessage()));
				} finally {
					if (fileDown != null) {
						if (!fileDown.exists()) {
							if (file != null) {
								Utiles.log.debugLog("LecReception -- Intento borrar el fichero: " + file.getName());
								file.delete();
								file = null;
							}
						}
						fileDown = null;
					}
					if (iCreateLocked) {
						iCreateLocked = false;
						Utiles.log.debugLog("LecReception -- Intento deshacer lock el RN: " + lockFileName);
						sfu.unlock(lockFileName);
						Utiles.log.debugLog("LecReception -- Lock deshecho del fichero : " + lockFileName);
					}
				}
			}
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(LecrimRunnableReceptionTask.class,
					"Error en clase LecrimRunnableReceptionTask en el método startTask(): " + e.getMessage(), e);
		} catch (RdhiException e) {
			Utiles.logError.errorLog(LecrimRunnableReceptionTask.class,
					"Error en clase LecrimRunnableReceptionTask en el método startTask(): " + e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(LecrimRunnableReceptionTask.class,
					"Error en clase LecrimRunnableReceptionTask en el método startTask(): " + e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(LecrimRunnableReceptionTask.class,
					"Error en clase LecrimRunnableReceptionTask en el método startTask(): " + e.getMessage(), e);
			// Se trata de una tarea periódica y hay que capturar Throwable para que el
			// ciclo de ejecución no se rompa
		} catch (Throwable t) {
			Utiles.logError.errorLog(LecrimRunnableReceptionTask.class,
					"Error en clase LecrimRunnableReceptionTask en el método startTask(): " + t.getMessage(),
					new Exception(t.getMessage()));
		}
	}
}