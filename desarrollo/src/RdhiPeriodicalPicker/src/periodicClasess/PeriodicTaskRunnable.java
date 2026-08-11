package periodicClasess;

import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Vector;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.net.ftp.FTPFileFilter;

import util.FileNameComparator;
import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utilities.constants.PathConstants;
import utilities.semaphores.SemaphoreUtils;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import files.FileUtilities;
import files.semaphores.SemaphoreFileUtilities;
import files.local.FileFilterMgr;

public class PeriodicTaskRunnable extends AbstractRunnableMgr {
	private static FileUtilities fuEntradaDMZ = null;
	private static FileUtilities fuDescargaDMZ = null;
	private static FileUtilities fuEntrada = null;
	private static SemaphoreFileUtilities sfu = null;

	private static boolean iCreateLocked = false;
	
	public PeriodicTaskRunnable(String keyMapExecutor) {
		super(keyMapExecutor);
		fuEntradaDMZ = null;
		fuDescargaDMZ = null;
		fuEntrada = null;
	}
	@Override
	public void startTask() {

		try{
			Utiles.log.debugLog("***************************************************************************");
			Utiles.log.debugLog("************************ Comenzamos la iteracion DR **************************");

			/*inicializo las clases que guarden los datos de a donde me tengo que conectar en caso de que sea necesario*/
			if(fuEntradaDMZ == null){
				Utiles.log.infoLog("Obtenemos la ruta entrada DMZ");
				fuEntradaDMZ = new FileUtilities();
				fuEntradaDMZ.loadPathByPathType(PathConstants.PT_HIA_REC_ENTRADA_DMZ, null);
			}else if (!fuEntradaDMZ.isLoaded()){
				fuEntradaDMZ.loadPathByPathType(PathConstants.PT_HIA_REC_ENTRADA_DMZ, null);
			}

			if(fuDescargaDMZ == null){
				Utiles.log.infoLog("Obtenemos la ruta descarga DMZ");
				fuDescargaDMZ = new FileUtilities();
				fuDescargaDMZ.loadPathByPathType(PathConstants.PT_HIA_REC_DESCARGA_DMZ, null);
			}else if (!fuDescargaDMZ.isLoaded()){
				fuDescargaDMZ.loadPathByPathType(PathConstants.PT_HIA_REC_DESCARGA_DMZ, null);
			}

			if(fuEntrada == null){
				Utiles.log.infoLog("Obtenemos la ruta de entrada");
				fuEntrada = new FileUtilities();
				fuEntrada.loadPathByPathType(PathConstants.PT_HIA_REC_ENTRADA, null);
			}else if (!fuEntrada.isLoaded()){
				fuEntrada.loadPathByPathType(PathConstants.PT_HIA_REC_ENTRADA, null);
			}
			
			if(sfu == null){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA_DMZ);
	        }
			/*Fixme Version 2.1.6 - Rev*/
			else if (!sfu.isLoaded()){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA_DMZ);
	        }
			/*Fixme Version 2.1.6 - Rev*/
			
			/*Se crean los filtros necesarios para restringir los ficheros recogidos (ruta local y FTP)*/
			/*La función readConfig devolverá null si no existe la propiedad*/
			String filterStart = Utiles.readConfig("restringedNameStartWith");
			String filterEnd = Utiles.readConfig("restringedNameEndWith");
			
			FileFilterMgr fileNameFilterMgr = new FileFilterMgr();
			
			FilenameFilter fileNameFilter = fileNameFilterMgr.fileFilterRejectStartOrEndWith(filterStart, filterEnd);
			FTPFileFilter ftpFileFilter = fileNameFilterMgr.ftpFileFilterRejectStartOrEndWith(filterStart, filterEnd);
			
			/*Listo los ficheros*/
			Vector<String> fileNames = fuEntradaDMZ.getFileNamesRecursivityAfterLoadWithFilter(fileNameFilter, ftpFileFilter);
			if(fileNames.size() > 0){
				Utiles.log.infoLog("************************Iniciamos la descarga******************************");
				Utiles.log.infoLog("Rutas Obtenidas: " + fileNames.size());
			}

			/*Los ordeno*/
			Collections.sort(fileNames, new FileNameComparator());
			Utiles.log.debugLog("Ficheros ordenados: " + fileNames.size());
			
			String lockFileName;
			/* para cada fichero*/
			for( int i=0 ; i<fileNames.size() && !isShutingDown() ; i++ ){
				String name = fileNames.get(i);
				Utiles.log.infoLog("Indice I: " + i);
				String fileName = FilenameUtils.getName(name);
				lockFileName=SemaphoreUtils.obtainRNLockNameFormFilename(fileName);
				try{
					
					Utiles.log.debugLog("Intento hacer lock el RN: "+ lockFileName);
					if(sfu.tryLock(lockFileName)){
						
	        			iCreateLocked=true;
	        			if(fuEntradaDMZ.existFileByNameAfterLoad(name)){
							Utiles.log.infoLog("Iniciando descarga "+name);
							/*actualizo el fichero maestro esclavo*/
			
							/* obtengo el fichero a mi ruta de descarga*/
							if(fuEntradaDMZ.getFileToFileUtilitiesAfterLoad(fuDescargaDMZ, name)){
								Utiles.log.infoLog("Descarga "+name+" finalizada");
			
			
								/*Obtengo el nombre del fichero que me acabo de descargar*/
								String file_name = FilenameUtils.getName(name);
			
								/* creo un fichero en la ruta del pooler*/
								fuEntrada.createEmptyFileAfterLoad(file_name);
			
								Utiles.log.infoLog("Copia para pooler "+file_name+" realizada");
			
							}else{
								Utiles.log.infoLog("No se pudo realizar la descarga de "+name);
							}
	        			}
					}else{
						Utiles.log.debugLog("Me salto el fichero: "+ fileName);
					}
				}catch (RdhiException e) {
					throw e;
				}catch (IOException e) {
					throw e;
				}catch (Exception e){
					throw e;
				}catch (Throwable t){
					throw t;
				}finally{
					if(iCreateLocked){
						iCreateLocked=false;
						Utiles.log.debugLog("Intento deshacer lock el RN: "+ lockFileName);
						sfu.unlock(lockFileName);
						Utiles.log.debugLog("Lock deshecho");
					}
				}
				

			}


			if(fileNames.size() > 0){
				Utiles.log.infoLog("*************************Descarga finalizada*******************************");
			}else{
				Utiles.log.debugLog("**************** No se encontraron ficheros a descargar *******************");
			}
			
			Utiles.log.debugLog("************************ Finalizamos la iteraci�n *************************");
			Utiles.log.debugLog("***************************************************************************");
			

		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(PeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		} catch (RdhiException e) {
			Utiles.logError.errorLog(PeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(PeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		}catch (Exception e){
			Utiles.logError.errorLog(PeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		}catch (Throwable t){
			Utiles.logError.errorLog(PeriodicTaskRunnable.class, "Error en la tarea periodica: "+t.getMessage(), (Exception) t);
		}finally{

		}
	}
}
