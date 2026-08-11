package pollerClasses;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Vector;
import java.util.concurrent.TimeUnit;

import constants.ConstantsRdhiReceptionControlModule;

import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectRunnablePoolSize;
import utilities.Utiles;


public class PollerTaskMgr {
	
	ExecutorThreadMgr executorThreadMgr;
	
	/**
	 * 
	 */
	public void start() {
		
		Utiles.log.infoLog("***************************************************************************");
		Utiles.log.infoLog("**************************Iniciando tareas*********************************");
		
		
		//creamos los runnables con los que crearemos los ObjectRunnablePoolSize
		final Runnable receptRun = new RunnableReceptionTask(ConstantsRdhiReceptionControlModule.KEY_RECEPTION_CONTROL_MODULE);
		final Runnable pendingRun = new RunnablePendingResultsTask(ConstantsRdhiReceptionControlModule.KEY_RECEPTION_CONTROL_MODULE);
		//FIXME Comentamos el poller de la API hasta que vayamos a utilizar dicha funcionalidad
		final Runnable receptApiRun = new RunnableReceptionApiTask(ConstantsRdhiReceptionControlModule.KEY_RECEPTION_CONTROL_MODULE);
		int idelay = 10;
		int edelay = 60;
		 
		try {
			idelay = Integer.parseInt(Utiles.readConfig("initialDelay"));
			edelay = Integer.parseInt(Utiles.readConfig("executionDelay"));
			Utiles.log.infoLog("**************************delay: " + idelay + ", Espera: "+ edelay);
			
			try{
				// ObjectRunnablePoolSize contiene el runnable a ejecutar y el numero de veces que queremos ejecutarlo de forma concurrente
				Vector<ObjectRunnablePoolSize> objRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
				objRunnablePoolsize.add(new ObjectRunnablePoolSize(receptRun, 1));
				objRunnablePoolsize.add(new ObjectRunnablePoolSize(pendingRun, 1));
				objRunnablePoolsize.add(new ObjectRunnablePoolSize(receptApiRun, 1));
				
				executorThreadMgr = new ExecutorThreadMgr( objRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
				HashMapExecutorThreadMgr.put(ConstantsRdhiReceptionControlModule.KEY_RECEPTION_CONTROL_MODULE, executorThreadMgr);
				// Iniciamos la ejecución de la tarea y devolvemos si se ha podido iniciar
				boolean iniciado = executorThreadMgr.start();
				if( iniciado==false ){
					throw new Exception();
				}
				
				Utiles.log.infoLog("*********************Iniciada tarea de recepcion***************************");
			} catch (Exception e) {
				Utiles.logError.errorLog(PollerTaskMgr.class, "Error iniciando la tarea periodica de recepcion: "+ e.getMessage(), e);
			}
			
			
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(PollerTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(PollerTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(PollerTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(PollerTaskMgr.class, "Error iniciando la tarea periodica, no se pudieron obtener los properties: "+ e.getMessage(), e);
		} catch (Throwable t) {
			Utiles.logError.errorLog(PollerTaskMgr.class, t.getMessage(), new Exception(t.getMessage()));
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
			Utiles.logError.errorLog(PollerTaskMgr.class, "Error finalizando la tarea periodica  "+ e.getMessage(), e);
		}
	}
}
