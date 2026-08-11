package managers;

import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.TimeUnit;

import constants.ConstantsPeriodicalFileRelocator;

import runnables.PeriodicalSendTaskAPI;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectRunnablePoolSize;
import utilities.Utiles;

public class periodicalFileRelocatorLauncherMgr {

//	private static ExecutorThreadMgr executorThreadMgr;
	/**
	 * Funcion que iniciara la tarea de envio a las operadoras
	 */
	public void start() {
		
		Utiles.log.infoLog("***************************************************************************");
		Utiles.log.infoLog("**************************Iniciando tarea**********************************");
		Utiles.log.infoLog("***************************************************************************");
		
		//creamos el runnable con el que crearemos ObjectRunnablePoolSize
		final Runnable runnableSendAPI = new PeriodicalSendTaskAPI(ConstantsPeriodicalFileRelocator.KEY_TASK_SEND_HI1_API);
		//TODO se decide que para el apartado de HIA y su firma, se implementará en el futuro para solucionar el error del envio multiple.
		//A la espera de que se confirme con el cliente la solución, a pesar de si estar implementada para HI1
		/*final Runnable runnableSendHia = new PeriodicalSendTaskHIA(ConstantsPeriodicalFileRelocator.KEY_TASK_SEND_HIA);
		final Runnable runnableSignatureHia = new PeriodicalSignatureTaskHia(ConstantsPeriodicalFileRelocator.KEY_TASK_SIGNATURE_HIA);*/
		try {
			int initialDelaySenderTaskAPI = Integer.parseInt(Utiles.readConfig("initialDelay"));
			int executionDelaySenderTaskAPI = Integer.parseInt(Utiles.readConfig("executionDelay"));
			
			int numberOfThreadsSenderAPI = Integer.parseInt(Utiles.readConfig("numberOfThreadsSenderAPI"));
			//TODO se decide que para el apartado de HIA y su firma, se implementará en el futuro para solucionar el error del envio multiple.
			//A la espera de que se confirme con el cliente la solución, a pesar de si estar implementada para HI1
//			int numberOfThreadsSenderHia = Integer.parseInt(Utiles.readConfig("numberOfThreadsSenderHia"));
//			int numberOfThreadsSignatureHia = Integer.parseInt(Utiles.readConfig("numberOfThreadsSignatureHia"));
			
			Utiles.log.infoLog("Obtenemos la espera inicial "+ initialDelaySenderTaskAPI + " y la espera de ejecucion "+ initialDelaySenderTaskAPI);
			
			// ObjectRunnablePoolSize contiene el runnable a ejecutar y el numero de veces que queremos ejecutarlo de forma concurrente
			Vector<ObjectRunnablePoolSize> objRunnablePoolsizeSendApi = new Vector<ObjectRunnablePoolSize>();
			objRunnablePoolsizeSendApi.add(new ObjectRunnablePoolSize(runnableSendAPI, numberOfThreadsSenderAPI));
			
			//TODO se decide que para el apartado de HIA y su firma, se implementará en el futuro para solucionar el error del envio multiple.
			//A la espera de que se confirme con el cliente la solución, a pesar de si estar implementada para HI1
//			Vector<ObjectRunnablePoolSize> objRunnablePoolsizeSendHia = new Vector<ObjectRunnablePoolSize>();
//			objRunnablePoolsizeSendHia.add(new ObjectRunnablePoolSize(runnableSendHia, numberOfThreadsSenderHia));
//			
//			Vector<ObjectRunnablePoolSize> objRunnablePoolsizeSignatureHia = new Vector<ObjectRunnablePoolSize>();
//			objRunnablePoolsizeSignatureHia.add(new ObjectRunnablePoolSize(runnableSignatureHia, numberOfThreadsSignatureHia));
			
			//inicializamos el executorThreadMgr
			//Lo a�adimos al hashmap
			HashMapExecutorThreadMgr.put(ConstantsPeriodicalFileRelocator.KEY_TASK_SEND_HI1_API, new ExecutorThreadMgr( objRunnablePoolsizeSendApi, initialDelaySenderTaskAPI, executionDelaySenderTaskAPI, TimeUnit.SECONDS ));
			
			//TODO se decide que para el apartado de HIA y su firma, se implementara en el futuro para solucionar el error del envio multiple.
			//A la espera de que se confirme con el cliente la solución, a pesar de si estar implementada para HI1
			//TODO cambiar para tener un delay propio cada una
			//HashMapExecutorThreadMgr.put(ConstantsPeriodicalFileRelocator.KEY_TASK_SEND_HIA, new ExecutorThreadMgr( objRunnablePoolsizeSendHia, initialDelaySenderTaskAPI, executionDelaySenderTaskAPI, TimeUnit.SECONDS ));
			//TODO cambiar para tener un delay propio cada una
			//HashMapExecutorThreadMgr.put(ConstantsPeriodicalFileRelocator.KEY_TASK_SIGNATURE_HIA, new ExecutorThreadMgr( objRunnablePoolsizeSignatureHia, initialDelaySenderTaskAPI, executionDelaySenderTaskAPI, TimeUnit.SECONDS ));
			//			// Iniciamos la ejecuci�n de la tarea y devolvemos si se ha podido iniciar
			
			HashMap<String, ExecutorThreadMgr> hashMapExecutors = HashMapExecutorThreadMgr.getHashMap();
			//recogemos los executors del hasmap
//			for (ExecutorThreadMgr executorThreadMgr : hashMapExecutors.values()) {
//				//comprobamos si el executor ha sido iniciado 
//				boolean iniciado = executorThreadMgr.start();
//				if( iniciado==false ){
//					throw new Exception();
//				}
//			}
			
			
		} catch (Throwable t){
			Utiles.logError.errorLog(periodicalFileRelocatorLauncherMgr.class, "Error iniciando la tarea periodica  "+ t.getMessage(), new Exception(t));
		}
		
	}
	
	/**
	 * Funcion que finalizara la tarea de envio a las operadoras
	 */
	public void end(){
		try {
			HashMap<String, ExecutorThreadMgr> hashMapExecutors = HashMapExecutorThreadMgr.getHashMap();
			//recogemos los executors del hasmap
			for (ExecutorThreadMgr executorThreadMgr : hashMapExecutors.values()) {
				//comprobamos si el executor ha sido iniciado 
				if(executorThreadMgr.ExecutorThreadReady()){
					executorThreadMgr.shutDownNow();
				}
			}
			Utiles.log.infoLog("***************************************************************************");
			Utiles.log.infoLog("**************************Tarea finalizada*********************************");
			Utiles.log.infoLog("***************************************************************************");
    		
		} catch (Throwable e) {
			Utiles.logError.errorLog(periodicalFileRelocatorLauncherMgr.class, "Error finalizando la tarea periodica  "+ e.getMessage(), new Exception(e));
		}
	}
}
