package periodicClasses;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Vector;
import java.util.concurrent.TimeUnit;

import constants.ConstantsDwmsPeriodicalSignature;

import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectRunnablePoolSize;
import utilities.Utiles;


public class DwmsSignatureToSignTaskMgr {
	
	private static ExecutorThreadMgr executorThreadMgr;
	
	/**
	 * 
	 */
	public void start() {
		
		Utiles.log.infoLog("***************************************************************************");
		Utiles.log.infoLog("**************************Iniciando tareas*********************************");
		
		
		//creamos el runnable con el que crearemos ObjectRunnablePoolSize
		final Runnable dwmsSignRun = new DwmsSignatureRunnableToSignTask(ConstantsDwmsPeriodicalSignature.KEY_TASK_SIGNATURE);
		int idelay = 0;
		int edelay = 10;
		 
		try {
			idelay = Integer.parseInt(Utiles.readConfig("initialDelay"));
			edelay = Integer.parseInt(Utiles.readConfig("executionDelay"));
			Utiles.log.infoLog("**************************delay: " + idelay + ", Espera: "+ edelay);
			
			try{
				// ObjectRunnablePoolSize contiene el runnable a ejecutar y el numero de veces que queremos ejecutarlo de forma concurrente
				Vector<ObjectRunnablePoolSize> objRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
				objRunnablePoolsize.add(new ObjectRunnablePoolSize(dwmsSignRun, 1));
				// Iniciamos la ejecución de la tarea y devolvemos si se ha podido iniciar
				executorThreadMgr = new ExecutorThreadMgr(objRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS);
				//Lo añadimos al hashmap
				HashMapExecutorThreadMgr.put(ConstantsDwmsPeriodicalSignature.KEY_TASK_SIGNATURE, executorThreadMgr);
				boolean iniciado = executorThreadMgr.start();
				if( iniciado==false ){
					throw new Exception();
				}
				
				Utiles.log.infoLog("*********************Iniciada tarea de recepcion***************************");
			} catch (Exception e) {
				Utiles.logError.errorLog(DwmsSignatureToSignTaskMgr.class, "Error iniciando la tarea periodica de recepcion: "+ e.getMessage(), e);
			}
			
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(DwmsSignatureToSignTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(DwmsSignatureToSignTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(DwmsSignatureToSignTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(DwmsSignatureToSignTaskMgr.class, "Error iniciando la tarea periodica, no se pudieron obtener los properties: "+ e.getMessage(), e);
		} catch (Throwable t) {
			Utiles.logError.errorLog(DwmsSignatureToSignTaskMgr.class, t.getMessage(), new Exception(t.getMessage()));
		}
		
		
		Utiles.log.infoLog("***************************************************************************");
	}
	
	/**
	 * 
	 */
	public void end(){
		try {
			Utiles.log.infoLog("***************************************************************************");
			//comprobamos si el executor ha sido iniciado 
			if( executorThreadMgr.ExecutorThreadReady()){
    			executorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de recepcion finalizada**************************");
    		}
    		
    		Utiles.log.infoLog("**************************Tareas finalizada********************************");
    		Utiles.log.infoLog("***************************************************************************");
		} catch (Exception e) {
			Utiles.logError.errorLog(DwmsSignatureToSignTaskMgr.class, "Error finalizando la tarea periodica  "+ e.getMessage(), e);
		}
	}
}
