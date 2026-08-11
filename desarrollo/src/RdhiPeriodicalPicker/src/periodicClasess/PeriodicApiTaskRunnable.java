package periodicClasess;

import hibernateBeans.ReceptionMcSourcesBean;

import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.net.ftp.FTPFileFilter;

import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import files.FileUtilities;
import files.semaphores.SemaphoreFileUtilities;
import hibernateBeans.ReceptionMcSourcesBean;
import util.FileNameApiComparator;
import util.PairComparator;
import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utilities.constants.PathConstants;
import utilities.semaphores.SemaphoreUtils;
import exceptions.IoFileAlreadyExistsException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import files.FileUtilities;
import files.local.FileFilterMgr;
import files.semaphores.SemaphoreFileUtilities;
import files.Pair;

public class PeriodicApiTaskRunnable extends AbstractRunnableMgr {
	private static FileUtilities fuEntradaDMZ = null;
	private static FileUtilities fuDescargaDMZ = null;
	private static FileUtilities fuEntrada = null;
	private static SemaphoreFileUtilities sfu = null;

	private static boolean iCreateLocked = false;
	
	public PeriodicApiTaskRunnable(String keyMapExecutor) {
		super(keyMapExecutor);
		fuEntradaDMZ = null;
		fuDescargaDMZ = null;
		fuEntrada = null;
	}
	@Override
	public void startTask() {

		try{
			Utiles.log.debugLog("***************************************************************************");
			Utiles.log.debugLog("************************ Comenzamos la iteracion ILC **************************");
			
			Vector<FileUtilities> listFu = new Vector<FileUtilities>();
			fuEntradaDMZ = new FileUtilities();
			Vector<ReceptionMcSourcesBean> listMcPaths = fuEntradaDMZ.loadReceptionMcSources();
			for (int i = 0; i < listMcPaths.size(); ++i){
				fuEntradaDMZ = new FileUtilities();
				//TODO Anadir el path para CD
				if (listMcPaths.get(i).getINT_DEST_SYSTEM_PATH_ILC() != 0){
					fuEntradaDMZ.loadPathByInfoPathId(listMcPaths.get(i).getINT_DEST_SYSTEM_PATH_ILC(), null);
					listFu.add(fuEntradaDMZ);
				}
			}
			
			
			/*Se crean los filtros necesarios para restringir los ficheros recogidos (ruta local y FTP)*/
			/*La función readConfig devolverá null si no existe la propiedad*/
			String filterStart = Utiles.readConfig("restringedNameStartWith");
			String filterEnd = Utiles.readConfig("restringedNameEndWith");
			
			FileFilterMgr fileNameFilterMgr = new FileFilterMgr();
			
			FilenameFilter fileNameFilter = fileNameFilterMgr.fileFilterRejectStartOrEndWith(filterStart, filterEnd);
			FTPFileFilter ftpFileFilter = fileNameFilterMgr.ftpFileFilterRejectStartOrEndWith(filterStart, filterEnd);
			
			//Listamos los ficheros de todos los FileUtilities
			//Path, FileUtilities(Datos de conexion)
			

			ArrayList<Pair<String, FileUtilities>> finalListPair = new ArrayList<Pair<String, FileUtilities>>();

			for (int i = 0; i < listFu.size(); ++i){
				finalListPair.addAll(listFu.get(i).getFileNamesRecursivityToHashMapWithFilter(fileNameFilter, ftpFileFilter));
			}
			
			
			/*inicializo las clases que guarden los datos de a donde me tengo que conectar en caso de que sea necesario*/
			/*if(fuEntradaDMZ == null){
				Utiles.log.infoLog("Obtenemos la ruta entrada DMZ");
				fuEntradaDMZ = new FileUtilities();
				fuEntradaDMZ.loadPathByPathType(PathConstants.PT_HIA_REC_ENTRADA_DMZ, null);
			}else if (!fuEntradaDMZ.isLoaded()){
				fuEntradaDMZ.loadPathByPathType(PathConstants.PT_HIA_REC_ENTRADA_DMZ, null);
			}*/

			if(fuDescargaDMZ == null){
				Utiles.log.infoLog("Obtenemos la ruta descarga DMZ");
				fuDescargaDMZ = new FileUtilities();
				fuDescargaDMZ.loadPathByPathType(PathConstants.PT_API_REC_DESCARGA_DMZ, null);
			}else if (!fuDescargaDMZ.isLoaded()){
				fuDescargaDMZ.loadPathByPathType(PathConstants.PT_API_REC_DESCARGA_DMZ, null);
			}

			if(fuEntrada == null){
				Utiles.log.infoLog("Obtenemos la ruta de entrada");
				fuEntrada = new FileUtilities();
				fuEntrada.loadPathByPathType(PathConstants.PT_API_REC_ENTRADA, null);
			}else if (!fuEntrada.isLoaded()){
				fuEntrada.loadPathByPathType(PathConstants.PT_API_REC_ENTRADA, null);
			}
			
			if(sfu == null){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA_DMZ);
	        }
			/*FIXME Version 2.1.6 - Rev*/
			else if (!sfu.isLoaded()){
	        	sfu = new SemaphoreFileUtilities(PathConstants.PT_HIA_REC_SMF_ENTRADA_DMZ);
	        }
			/*FIXME Version 2.1.6 - Rev*/

			/*Listo los ficheros*/
			if(finalListPair.size() > 0){
				Utiles.log.infoLog("************************Iniciamos la descarga******************************");
				Utiles.log.infoLog("Rutas Obtenidas: " + finalListPair.size());
			}

			
			/*Los ordeno*/
			Collections.sort(finalListPair, new PairComparator());
			Utiles.log.debugLog("Ficheros ordenados");
			
			String lockFileName;

			/* para cada fichero*/
			for( int i=0 ; i<finalListPair.size() && !isShutingDown() ; i++ ){
				String name = finalListPair.get(i).getKey();
				String fileName = FilenameUtils.getName(name);
				lockFileName=SemaphoreUtils.obtainIdLockNameFromFilename(fileName);
				try{
					
					Utiles.log.debugLog("Intento hacer lock el RN: "+ lockFileName);
					
					if(sfu.tryLock(lockFileName)){
						
	        			iCreateLocked=true;
	        			
	        			Utiles.log.infoLog("Comprobando que el fichero "+name+" exsite en el servidor FTP");
	        			
	        			if(finalListPair.get(i).getValue().existFileByNameAfterLoad(name)){
							
	        				Utiles.log.infoLog("Comprobando que el fichero "+name+" no existe en apiXmlDescargaDMZ");
	        				
							if(!fuDescargaDMZ.existFileByNameAfterLoad(name)){
								Utiles.log.infoLog("Iniciando descarga "+name);
								
								/*actualizo el fichero maestro esclavo*/
								
								/* obtengo el fichero a mi ruta de descarga*/
								if(finalListPair.get(i).getValue().getFileToFileUtilitiesAfterLoad(fuDescargaDMZ, name)){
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
							else{
								throw new IoFileAlreadyExistsException();
							}
							
	        			}
					}else{
						Utiles.log.debugLog("Me salto el fichero: "+ fileName);
					}

				}catch(IoFileAlreadyExistsException e) {
					/*Cuando se produce este error continua la descarga de los ficheros restantes*/
					Utiles.log.infoLog("WARNING: El fichero "+name+" ya existe en apiXmlDescargaDMZ. Se continuar� la descarga de los ficheros restantes");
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


			if(finalListPair.size() > 0){
				Utiles.log.infoLog("*************************Descarga finalizada*******************************");
			}else{
				Utiles.log.debugLog("**************** No se encontraron ficheros a descargar *******************");
			}
			
			Utiles.log.debugLog("************************ Finalizamos la iteraci�n *************************");
			Utiles.log.debugLog("***************************************************************************");
			

		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(PeriodicApiTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		} catch (RdhiException e) {
			Utiles.logError.errorLog(PeriodicApiTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(PeriodicApiTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		}catch (Exception e){
			Utiles.logError.errorLog(PeriodicApiTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		}catch (Throwable t){
			Utiles.logError.errorLog(PeriodicApiTaskRunnable.class, "Error en la tarea periodica: "+t.getMessage(), new Exception(t.getMessage()));
		}finally{

		}
	}
}
