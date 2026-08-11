package manager;

import java.util.Vector;
import java.util.concurrent.TimeUnit;

import constants.SFITaskConstants;
import periodicClasses.SFIErrorRunnable;
import periodicClasses.SFISendRunnable;
import periodicClasses.SFISignRunnable;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectRunnablePoolSize;
import utilities.Utiles;
import utilities.constants.SFIConstants;

public class SFITaskMgr {

	ExecutorThreadMgr signExecutorThreadMgr;
	ExecutorThreadMgr sendExecutorThreadMgr;
	ExecutorThreadMgr signLecExecutorThreadMgr;
	ExecutorThreadMgr sendLecExecutorThreadMgr;
	ExecutorThreadMgr signIlcExecutorThreadMgr;
	ExecutorThreadMgr sendIlcExecutorThreadMgr;
	ExecutorThreadMgr errorExecutorThreadMgr;
	
	public void start() {
		
		Utiles.log.infoLog("***************************************************************************");
		Utiles.log.infoLog("**************************Iniciando tareas*********************************");
		
		/* Creamos los Runnable de los proceesos de firma, envio y errores para los distintos modulos */
		
		final Runnable sfiSignRunnable = new SFISignRunnable(SFITaskConstants.KEY_TASK_SIGN_CD, SFIConstants.CD_MODULE_NAME);
		final Runnable sfiSendRunnable = new SFISendRunnable(SFITaskConstants.KEY_TASK_SEND_CD, SFIConstants.CD_MODULE_NAME);
		final Runnable sfiLecSignRunnable = new SFISignRunnable(SFITaskConstants.KEY_TASK_SIGN_LECRIM, SFIConstants.LECRIM_MODULE_NAME);
		final Runnable sfiLecSendRunnable = new SFISendRunnable(SFITaskConstants.KEY_TASK_SEND_LECRIM, SFIConstants.LECRIM_MODULE_NAME);
		final Runnable sfiIlcSignRunnable = new SFISignRunnable(SFITaskConstants.KEY_TASK_SIGN_ILC, SFIConstants.ILC_MODULE_NAME);
		final Runnable sfiIlcSendRunnable = new SFISendRunnable(SFITaskConstants.KEY_TASK_SEND_ILC, SFIConstants.ILC_MODULE_NAME);
		final Runnable sfiErrorRunnable = new SFIErrorRunnable(SFITaskConstants.KEY_TASK_ERROR);
		
		try {
			/* Obtenemos los tiempos de delay y la cantidad de hilos a ejecutar por cada proceso */
			int signHiaThreads = Integer.parseInt(Utiles.readConfig("signHiaThreads"));
			int sendHiaThreads = Integer.parseInt(Utiles.readConfig("sendHiaThreads"));
			int signLecThreads = Integer.parseInt(Utiles.readConfig("signLecThreads"));
			int sendLecThreads = Integer.parseInt(Utiles.readConfig("sendLecThreads"));
			int signHi1Threads = Integer.parseInt(Utiles.readConfig("signHi1Threads"));
			int sendHi1Threads = Integer.parseInt(Utiles.readConfig("sendHi1Threads"));
			int errorThreads = Integer.parseInt(Utiles.readConfig("errorThreads"));
			
			int idelay = Integer.parseInt(Utiles.readConfig("initialDelay"));
			int edelay = Integer.parseInt(Utiles.readConfig("executionDelay"));
			
			int errorIdelay = Integer.parseInt(Utiles.readConfig("errorInitialDelay"));
			int errorEdelay = Integer.parseInt(Utiles.readConfig("errorExecutionDelay"));
			Utiles.log.infoLog("**************************delay: " + idelay + ", Espera: "+ edelay);
			
			
			/** FIRMA **/
			/* Conservacionde Datos */
			Vector<ObjectRunnablePoolSize> signObjRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			signObjRunnablePoolsize.add(new ObjectRunnablePoolSize(sfiSignRunnable, signHiaThreads));
			
			signExecutorThreadMgr = new ExecutorThreadMgr( signObjRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
			HashMapExecutorThreadMgr.put(SFITaskConstants.KEY_TASK_SIGN_CD, signExecutorThreadMgr);			
			
			
			/* LECRIM */
			Vector<ObjectRunnablePoolSize> signLecObjRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			signLecObjRunnablePoolsize.add(new ObjectRunnablePoolSize(sfiLecSignRunnable, signLecThreads));
			
			signLecExecutorThreadMgr = new ExecutorThreadMgr( signLecObjRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
			HashMapExecutorThreadMgr.put(SFITaskConstants.KEY_TASK_SIGN_LECRIM, signLecExecutorThreadMgr);		
			
			
			/* Intervencion */
			Vector<ObjectRunnablePoolSize> signIlcObjRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			signIlcObjRunnablePoolsize.add(new ObjectRunnablePoolSize(sfiIlcSignRunnable, signHi1Threads));
			
			signIlcExecutorThreadMgr = new ExecutorThreadMgr( signIlcObjRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
			HashMapExecutorThreadMgr.put(SFITaskConstants.KEY_TASK_SIGN_ILC, signIlcExecutorThreadMgr);	
			/***********/
			
			
			/** ENVIO **/
			/* Conservacion de Datos */
			Vector<ObjectRunnablePoolSize> sendObjRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			sendObjRunnablePoolsize.add(new ObjectRunnablePoolSize(sfiSendRunnable, sendHiaThreads));
			
			sendExecutorThreadMgr = new ExecutorThreadMgr( sendObjRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
			HashMapExecutorThreadMgr.put(SFITaskConstants.KEY_TASK_SEND_CD, sendExecutorThreadMgr);		
			
			
			/* LECRIM */
			Vector<ObjectRunnablePoolSize> sendLecObjRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			sendLecObjRunnablePoolsize.add(new ObjectRunnablePoolSize(sfiLecSendRunnable, sendLecThreads));
			
			sendLecExecutorThreadMgr = new ExecutorThreadMgr( sendLecObjRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
			HashMapExecutorThreadMgr.put(SFITaskConstants.KEY_TASK_SEND_LECRIM, sendLecExecutorThreadMgr);
			
			
			/* Intervencion */
			Vector<ObjectRunnablePoolSize> sendIlcObjRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			sendIlcObjRunnablePoolsize.add(new ObjectRunnablePoolSize(sfiIlcSendRunnable, sendHi1Threads));
			
			sendIlcExecutorThreadMgr = new ExecutorThreadMgr( sendIlcObjRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS );
			HashMapExecutorThreadMgr.put(SFITaskConstants.KEY_TASK_SEND_ILC, sendIlcExecutorThreadMgr);	
			/***********/
			
			
			/** ERRORES **/			
			Vector<ObjectRunnablePoolSize> errorObjRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
			errorObjRunnablePoolsize.add(new ObjectRunnablePoolSize(sfiErrorRunnable, errorThreads));
			
			errorExecutorThreadMgr = new ExecutorThreadMgr( errorObjRunnablePoolsize, errorIdelay, errorEdelay, TimeUnit.SECONDS );
			HashMapExecutorThreadMgr.put(SFITaskConstants.KEY_TASK_ERROR, errorExecutorThreadMgr);		
			/***********/
			
			
			if(!signExecutorThreadMgr.start()) {
				throw new Exception();
			}
			
			if(!sendExecutorThreadMgr.start()) {
				throw new Exception();
			}
			
			if(!signLecExecutorThreadMgr.start()) {
				throw new Exception();
			}
			
			if(!sendLecExecutorThreadMgr.start()) {
				throw new Exception();
			}
			
			if(!signIlcExecutorThreadMgr.start()) {
				throw new Exception();
			}
			
			if(!sendIlcExecutorThreadMgr.start()) {
				throw new Exception();
			}
			
			if(!errorExecutorThreadMgr.start()) {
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
			if( signExecutorThreadMgr.ExecutorThreadReady()){
				signExecutorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de firma Conservacion de Datos finalizada**************************");
    		}
			
			if( sendExecutorThreadMgr.ExecutorThreadReady()){
				sendExecutorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de envío Conservacion de Datos finalizada**************************");
    		}
			
			if( signLecExecutorThreadMgr.ExecutorThreadReady()){
				signLecExecutorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de firma LECRIM finalizada**************************");
    		}
			
			if( sendLecExecutorThreadMgr.ExecutorThreadReady()){
				sendLecExecutorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de envío LECRIM finalizada**************************");
    		}
			
			if( signIlcExecutorThreadMgr.ExecutorThreadReady()){
				signIlcExecutorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de firma Intervencion finalizada**************************");
    		}
			
			if( sendIlcExecutorThreadMgr.ExecutorThreadReady()){
				sendIlcExecutorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de envío Intervencion finalizada**************************");
    		}
			
			if( errorExecutorThreadMgr.ExecutorThreadReady()){
				errorExecutorThreadMgr.shutDownNow();
				Utiles.log.infoLog("********************Tarea de errores finalizada**************************");
    		}
    		
    		Utiles.log.infoLog("**************************Tareas finalizadas********************************");
    		Utiles.log.infoLog("***************************************************************************");
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error finalizando la tarea periodica  "+ e.getMessage(), e);
		}
	}
}
