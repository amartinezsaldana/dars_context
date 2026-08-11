package periodicClasses;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Vector;

import managers.FileToSignMgr;

import org.apache.commons.lang.SystemUtils;
import org.apache.commons.vfs2.FileSystemException;

import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utils.ShellComunicationMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiNoPropertyFoundException;
import files.local.LocalFileUtilities;

public class DwmsSignatureRunnableToSignTask extends AbstractRunnableMgr {
	private static String fileUtil = null;

	public DwmsSignatureRunnableToSignTask(String keyMapExecutor) {
		super(keyMapExecutor);
		fileUtil = null;
	}

	@Override
	public void startTask() {
		int isCompleteUnix;
		try {
			// Solo iniciamos las variables referenetes a las carpetas en caso
			// de que sea la primera ejecucion
			if (fileUtil == null) {
				fileUtil = Utiles.readConfig("monitoringPath");
				Utiles.log.infoLog("Ruta entrada:\"" + fileUtil + "\"");
			}

			File toSignDirectoryFile = new File(fileUtil);
			if (!toSignDirectoryFile.exists() || !toSignDirectoryFile.isDirectory()) {
				throw new Exception("La property monitoringPath no esta correctamente definida, no es un directorio existente");
			}
			/*
			 * Ordenamos la lista de ficheros por fecha de modificacion, de
			 * forma que los ultimos en haber sido modificados o añadidos sean
			 * los ultimos en procesarse. FIFO.
			 */
			/* Listo los ficheros */
			Vector<String> fileNames = LocalFileUtilities.getFilesNamesRecursivityFromLocalPath(fileUtil, "");
			if (fileNames.size() > 0) {
				Utiles.log.infoLog("************************Iniciamos el procesamiento de ficheros******************************");
				Utiles.log.infoLog("Ficheros detectados: " + fileNames.size());
			}

			/* para cada fichero */
			for(int i=0; i<fileNames.size() && !isShutingDown() ;i++){
				String name = fileNames.get(i);
				
				try {
					Utiles.log.infoLog("Iniciando el procesamiento " + fileUtil + name);
					/* Compruebo que el fichero se puede tratar */
					isCompleteUnix = 0;

					if (!SystemUtils.IS_OS_WINDOWS) {
						isCompleteUnix = Integer.parseInt(ShellComunicationMgr.isFileBlockedInLinux(fileUtil + name));
						Utiles.log.debugLog("Estado del fichero en Linux " + fileUtil + name + " : " + isCompleteUnix);
					}
					if (LocalFileUtilities.isCompleteFile(fileUtil + name) && isCompleteUnix == 0) {
						FileToSignMgr.fileCreatedEvent(new File(fileUtil + name));
					} else {
						Utiles.log.debugLog("El fichero " + fileUtil + name + " no esta completo, esperaremos a que se complete para realizar la firma");
					}
				} catch (FileSystemException e) {
					Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,e.getMessage(), e);
				} catch (FileNotFoundException e) {
					Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,e.getMessage(), e);
				} catch (RdhiNoPropertyFoundException e) {
					Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,e.getMessage(), e);
				} catch (Exception e) {
					Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,e.getMessage(), e);
				}
			}
			if (fileNames.size() > 0) {
				Utiles.log.infoLog("*************************Recepcion finalizada*******************************");
			}

		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,e.getMessage(), e);
		} catch (RdhiException e) {
			Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,e.getMessage(), e);
		} catch (Throwable t) {
			Utiles.logError.errorLog(DwmsSignatureRunnableToSignTask.class,t.getMessage(), new Exception(t.getMessage()));
		}
	}
}