package periodicClasses;

import java.util.Vector;
import java.util.concurrent.TimeUnit;

import constants.ExcelRequestTaskConstants;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectRunnablePoolSize;
import utilities.Utiles;
import utilities.constants.SFIConstants;

public class ExcelRequestTaskMgr {

	ExecutorThreadMgr excelRequestExecutorThreadMgr;
	//TODO hacer flujo de error, leyendo de la misma tabla pero con un consumidor distinto.
	//ExecutorThreadMgr errorExecutorThreadMgr;
	
	public void start() {
		
		Utiles.log.infoLog("***************************************************************************");
		Utiles.log.infoLog("**************************Iniciando tareas*********************************");
		
		/* Creamos los Runnable de los proceesos de firma, envio y errores para los distintos modulos */
		
		final Runnable excelRequestRunnable = new ExcelRequestRunnable(ExcelRequestTaskConstants.KEY_TASK_EXCEL_PROCESSING, SFIConstants.PREALTA_MODULE_NAME);
		
		try {
			/* Obtenemos los tiempos de delay y la cantidad de hilos a ejecutar por cada proceso */
			int requestGenerationThreads = Integer.parseInt(Utiles.readConfig("requestGenerationThreads"));
			/**int errorThreads = Integer.parseInt(Utiles.readConfig("errorThreads"));*/
			
			//Tiempo antes de leer en envio
			int idelay = Integer.parseInt(Utiles.readConfig("initialDelay"));
			int edelay = Integer.parseInt(Utiles.readConfig("executionDelay"));
			
			
			/*Tiempo antes de leer en error*/
			/**int errorIdelay = Integer.parseInt(Utiles.readConfig("errorInitialDelay"));
			int errorEdelay = Integer.parseInt(Utiles.readConfig("errorExecutionDelay"));*/
			
			Utiles.log.infoLog("**************************delay: " + idelay + ", Espera: "+ edelay);
			
			/** GENERACION MASIVA **/			
			Vector<ObjectRunnablePoolSize> excelLoadObjRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			excelLoadObjRunnablePoolsize.add(new ObjectRunnablePoolSize(excelRequestRunnable, requestGenerationThreads));
			
			excelRequestExecutorThreadMgr = new ExecutorThreadMgr( excelLoadObjRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
			HashMapExecutorThreadMgr.put(ExcelRequestTaskConstants.KEY_TASK_EXCEL_PROCESSING, excelRequestExecutorThreadMgr);		
			/***********/		
			
			if(!excelRequestExecutorThreadMgr.start()) {
				throw new Exception();
			}
			
			Utiles.log.infoLog("*********************Iniciadas las tareas de SFI***************************");
		

		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error iniciando la tarea periodica "+ e.getMessage(), e);
		} catch (Throwable t) {
			Utiles.logError.errorLog(this.getClass(), t.getMessage(), new Exception(t));
		}
	}
	
	
	public void end(){
		try {
			Utiles.log.infoLog("***************************************************************************");
			//comprobamos si el executor ha sido iniciado 
			if( excelRequestExecutorThreadMgr.ExecutorThreadReady()){
				excelRequestExecutorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de generacion masiva de peticion finalizada**************************");
    		}
    		
    		Utiles.log.infoLog("**************************Tareas finalizadas********************************");
    		Utiles.log.infoLog("***************************************************************************");
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error finalizando la tarea periodica  "+ e.getMessage(), e);
		}
	}
}
