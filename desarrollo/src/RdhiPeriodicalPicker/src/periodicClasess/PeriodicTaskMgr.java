package periodicClasess;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Vector;
import java.util.concurrent.TimeUnit;

import constants.ConstantsRdhiPeriodicalPiker;

import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectRunnablePoolSize;
import utilities.Utiles;


public class PeriodicTaskMgr {
	
	ExecutorThreadMgr executorThreadMgr;
	
	/**
	 * 
	 */
	public void start() {
		
		Utiles.log.infoLog("***************************************************************************");
		Utiles.log.infoLog("**************************Iniciando tarea**********************************");
		Utiles.log.infoLog("***************************************************************************");	
		
		//creamos el runnable con el que crearemos ObjectRunnablePoolSize
		final Runnable picker = new PeriodicTaskRunnable(ConstantsRdhiPeriodicalPiker.KEY_PERIODICAL_PICKER);
		final Runnable apiPicker = new PeriodicApiTaskRunnable(ConstantsRdhiPeriodicalPiker.KEY_PERIODICAL_PICKER);
		final Runnable lecPicker = new PeriodicLecTaskRunnable(ConstantsRdhiPeriodicalPiker.KEY_PERIODICAL_PICKER);
		try {
			int idelay = Integer.parseInt(Utiles.readConfig("initialDelay"));
			int edelay = Integer.parseInt(Utiles.readConfig("executionDelay"));
			
			Utiles.log.infoLog("Obtenemos la espera inicial "+ idelay + " y la espera de ejecucion "+ edelay);
			// ObjectRunnablePoolSize contiene el runnable a ejecutar y el numero de veces que queremos ejecutarlo de forma concurrente
			Vector<ObjectRunnablePoolSize> objRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			objRunnablePoolsize.add(new ObjectRunnablePoolSize(picker, 1));
			objRunnablePoolsize.add(new ObjectRunnablePoolSize(apiPicker, 1));
			objRunnablePoolsize.add(new ObjectRunnablePoolSize(lecPicker, 1));
			
			executorThreadMgr = new ExecutorThreadMgr(objRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS);
			HashMapExecutorThreadMgr.put(ConstantsRdhiPeriodicalPiker.KEY_PERIODICAL_PICKER, executorThreadMgr);
			// Iniciamos la ejecución de la tarea y devolvemos si se ha podido iniciar
			boolean iniciado = executorThreadMgr.start();
			if( iniciado==false ){
				throw new Exception();
			}
			
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(PeriodicTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(PeriodicTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(PeriodicTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(PeriodicTaskMgr.class, "Error iniciando la tarea periodica  "+ e.getMessage(), e);
		} catch (Throwable t){
			Utiles.logError.errorLog(PeriodicTaskMgr.class, "Error iniciando la tarea periodica  "+ t.getMessage(), new Exception(t.getMessage()));
		}
		
	}
	
	/**
	 * 
	 */
	public void end(){
		try {
			//comprobamos si el executor ha sido iniciado 
			if( executorThreadMgr.ExecutorThreadReady()){
    			executorThreadMgr.shutDownNow();
				Utiles.log.infoLog("***************************************************************************");
				Utiles.log.infoLog("**************************Tarea finalizada*********************************");
				Utiles.log.infoLog("***************************************************************************");
    		}
		} catch (Exception e) {
			Utiles.logError.errorLog(PeriodicTaskMgr.class, "Error finalizando la tarea periodica  "+ e.getMessage(), e);
		}
	}
}
