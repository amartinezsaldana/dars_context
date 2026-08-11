package periodicClasess;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Vector;

import org.json.JSONArray;

import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utilities.UtilesConfigurationReader;
import utilities.fileTools.FileUtilities;
import utilities.fileTools.cspFtpItem;
import utilities.fileTools.local.FileFilterMgr;
import utilities.fileTools.local.LocalFileUtilities;

public class cspPeriodicSenderRunnable extends AbstractRunnableMgr {

	private static String sEntrada = null;
	private static Vector<cspFtpItem> vcfi = null;

	public cspPeriodicSenderRunnable(String keyMapExecutor){
		super(keyMapExecutor);
		sEntrada = null;
		vcfi =null;
		
	}

	@Override
	public void startTask() {

		FileUtilities fu = new FileUtilities();
		cspFtpItem cfi = null;
		try{
			/*inicializo las clases que guarden los datos de a donde me tengo que conectar en caso de que sea necesario*/
			if(sEntrada == null){
				sEntrada = Utiles.readConfig("monitoringPath");
				Utiles.log.infoLog("Ruta entrada:\""+sEntrada+"\"");
			}

			/*Inicializamos el vector de operadoras que contendra la informacion de los Csp a los que me tengo que conectar*/
			if(vcfi == null){
				JSONArray jsacc = UtilesConfigurationReader.getJsaCspConfiguration();
				vcfi = new Vector<cspFtpItem>();
				for(int i= 0;i < jsacc.length();i++){
					vcfi.add(new cspFtpItem(jsacc.getJSONObject(i)));
				}

			}

			//0003052: cspPeriodicalSender colgado 
    		//Recibe el nombre de un fichero y devuelve si puede ser procesado basandose en el configuration.properties
    		 
    		//para añadir contains o endwith, añadir la property correspondiente y agregar al if
			FileFilterMgr fileNameFilterMgr = new FileFilterMgr();
			FilenameFilter fileNameFilter = fileNameFilterMgr.fileFilterRejectStartWith(Utiles.readConfig("restringedNameStartWith").split(" "));
			/*Listo los ficheros*/
			Vector<String> fileNames = LocalFileUtilities.getFilesNamesRecursivityFromLocalPath(sEntrada,"",fileNameFilter);
			//Vector<String> fileNames = LocalFileUtilities.getFilesNamesRecursivityFromLocalPath(sEntrada,"");
			if(fileNames.size() > 0){
				Utiles.log.infoLog("************************Iniciamos el envio******************************");
				Utiles.log.infoLog("Ficheros detectados: " + fileNames.size());

			}

			/* para cada fichero*/
			for(int i=0; i<fileNames.size() && !isShutingDown() ;i++){
				String name = fileNames.get(i);
				Utiles.log.infoLog("Iniciando envio "+sEntrada+name);
				/*actualizo el fichero maestro esclavo*/

				/*compruebo que el fichero se puede tratar*/
				if(LocalFileUtilities.isCompleteFile(sEntrada+name)){
					Utiles.log.debugLog("Archivo \""+sEntrada+name+"\" completo");
					/* envio el fichero*/
					cfi = fu.getCspFtpItemFromFileName(name, vcfi);
					if(cfi != null){
						fu.loadCspFtpItem(cfi);
						Vector<File> vfFilesToSend = new Vector<File>();
						vfFilesToSend.add(new File(sEntrada+name));
						if(fu.moveFilesAfterLoad(vfFilesToSend)){
							Utiles.log.infoLog("Envio "+name+" finalizado");						
						}else{
							Utiles.log.infoLog("No se pudo realizar el envío de "+sEntrada+name);
						}
					}else{
						Utiles.log.infoLog("No se pudo realizar el envío de "+sEntrada+name+", CSP no encontrado.");
					}

				}else{
					Utiles.log.debugLog("Nos saltamos el archivo \""+sEntrada+name+"\" porque esta incompleto");
				}
			}


			if(fileNames.size() > 0){
				Utiles.log.infoLog("*************************Envio finalizado*******************************");
			}
		} catch (IOException e) {
			Utiles.logError.errorLog(cspPeriodicSenderRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(cspPeriodicSenderRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(cspPeriodicSenderRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
		}catch (Throwable t) {
			Utiles.logError.errorLog(cspPeriodicSenderRunnable.class, "Error en la tarea periodica ", (Exception)t);
		}
		
	}

}
