package utilities;

import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Vector;

import org.apache.commons.net.ftp.FTPFileFilter;

import utilities.semaphores.SemaphoreUtils;
import exceptions.RdhiException;
import files.FileUtilities;
import files.local.FileFilterMgr;
import files.semaphores.SemaphoreFileUtilities;

public class FileNameExtractor {
	/**
	 * Obtener el primero fichero a ser procesado que no esté bloqueado por un semaforo
	 * @param fileUtil
	 * @param sfu
	 * @return
	 * @throws IOException 
	 * @throws RdhiException 
	 */
	public static Vector<String> getFirstElementFile(FileUtilities fileNameUtilities, SemaphoreFileUtilities sfu) throws RdhiException, IOException, Exception {		
			FileFilterMgr fileNameFilterMgr = new FileFilterMgr();
			
			try {
				// Creamos el filtro para ignorar los ficheros con extension .bin
				String filterEnd = Utiles.readConfig("restringedNameEndWith");
				FTPFileFilter ftpFileFilter = fileNameFilterMgr.ftpFileFilterRejectStartOrEndWith(null, filterEnd);
				FilenameFilter filenameFilter = fileNameFilterMgr.fileFilterRejectStartOrEndWith(null, filterEnd);				
				Vector<String> vsFilesBeforeStart = fileNameUtilities.getFileNamesRecursivityAfterLoadWithFilter(filenameFilter, ftpFileFilter);
				
				 /*Ordenamos la lista de ficheros por fecha de modificacion, de forma que los ultimos en haber sido
		         modificados o añadidos sean los ultimos en procesarse.
		         */
				Utiles.log.debugLog("Ordenando ficheros...");
		        Collections.sort(vsFilesBeforeStart, new FileNameComparator());
		        Utiles.log.debugLog("Recorriendo vsFilesBeforeStart...");
				while(vsFilesBeforeStart.size() > 0) {
					Utiles.log.debugLog("Contiene elementos Recogemos el primero");
					String fileName = vsFilesBeforeStart.firstElement();
					Utiles.log.debugLog("Intento Lock del fichero");
		        	String lockFileName = SemaphoreUtils.obtainRNLockNameFormFilename(fileName);
		        	if(sfu.tryLock(lockFileName)){
		        		Vector<String> fileContent = new Vector<String>();
		        		Utiles.log.debugLog("Añadimos el nombre del fichero al array");
		        		fileContent.add(fileName);
		        		Utiles.log.debugLog("añadimos el nombre del lock");
		        		fileContent.add(lockFileName);
		        		
		        		return fileContent;
		        	}else {
		        		Utiles.log.debugLog("No se ha podido obtener el lock del fichero");
		        		vsFilesBeforeStart.remove(0);
		        	}
				}	
			}catch(Exception e) {
				Utiles.log.infoErrorLog("Error al obtener el primer fichero. " + e.getMessage());
				throw e;
			}
			
			return null;
	}
}
