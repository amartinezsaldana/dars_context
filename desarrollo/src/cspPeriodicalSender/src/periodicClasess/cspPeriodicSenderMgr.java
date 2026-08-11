package periodicClasess;

import java.util.Vector;
import java.util.concurrent.TimeUnit;

import constants.ConstantsCspPeriodicalSender;

import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectRunnablePoolSize;
import utilities.Utiles;

public class cspPeriodicSenderMgr {
	//public static ScheduledExecutorService ses = null;
	private ExecutorThreadMgr executorThreadMgr;
	/**
	 * Funcion que iniciara la tarea de envio a las operadoras
	 */
	public void start() {
		
		Utiles.log.infoLog("***************************************************************************");
		Utiles.log.infoLog("**************************Iniciando tarea**********************************");
		Utiles.log.infoLog("***************************************************************************");
		
		//creamos el runnable con el que crearemos ObjectRunnablePoolSize
		final Runnable picker = new cspPeriodicSenderRunnable(ConstantsCspPeriodicalSender.KEY_TASK_SENDER);
		try {
			int idelay = Integer.parseInt(Utiles.readConfig("initialDelay"));
			int edelay = Integer.parseInt(Utiles.readConfig("executionDelay"));
			
			Utiles.log.infoLog("Obtenemos la espera inicial "+ idelay + " y la espera de ejecucion "+ edelay);
			
			
			// ObjectRunnablePoolSize contiene el runnable a ejecutar y el numero de veces que queremos ejecutarlo de forma concurrente
			Vector<ObjectRunnablePoolSize> objRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			objRunnablePoolsize.add(new ObjectRunnablePoolSize(picker, 1));
			//inicializamos el executorThreadMgr
			executorThreadMgr = new ExecutorThreadMgr( objRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
			//Lo añadimos al hashmap
			HashMapExecutorThreadMgr.put(ConstantsCspPeriodicalSender.KEY_TASK_SENDER, executorThreadMgr);
			// Iniciamos la ejecución de la tarea y devolvemos si se ha podido iniciar
			boolean iniciado = executorThreadMgr.start();
			if( iniciado==false ){
				throw new Exception();
			}
			
		} catch (Throwable t){
			Utiles.logError.errorLog(cspPeriodicSenderMgr.class, "Error iniciando la tarea periodica  "+ t.getMessage(), new Exception(t));
		}
		
	}
	
	/**
	 * Funcion que finalizara la tarea de envio a las operadoras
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
		} catch (Throwable e) {
			Utiles.logError.errorLog(cspPeriodicSenderMgr.class, "Error finalizando la tarea periodica  "+ e.getMessage(), new Exception(e));
		}
	}
}
