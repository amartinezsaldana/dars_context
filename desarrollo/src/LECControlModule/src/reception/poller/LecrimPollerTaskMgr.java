package reception.poller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Vector;
import java.util.concurrent.TimeUnit;

import reception.constants.ConstantsLecControlModule;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectRunnablePoolSize;
import utilities.Utiles;

public class LecrimPollerTaskMgr {

	ExecutorThreadMgr executorThreadMgr;

	/**
	 * 
	 */
	public void start() {

		Utiles.log.infoLog(
				"********************************************************************************************");
		Utiles.log.infoLog(
				"************************** LecReception -- Iniciando tareas*********************************");

		// creamos los runnables con los que crearemos los ObjectRunnablePoolSize
		final Runnable lecReceptRun = new LecrimRunnableReceptionTask(ConstantsLecControlModule.KEY_LEC_CONTROL_MODULE);
		int idelay = 10;
		int edelay = 60;

		try {
			idelay = Integer.parseInt(Utiles.readConfig("initialDelay"));
			edelay = Integer.parseInt(Utiles.readConfig("executionDelay"));
			Utiles.log.infoLog("************************** LecReception -- delay: " + idelay + ", Espera: " + edelay);

			try {
				// ObjectRunnablePoolSize contiene el runnable a ejecutar y el numero de veces
				// que queremos ejecutarlo de forma concurrente
				Vector<ObjectRunnablePoolSize> objRunnablePoolsize = new Vector<ObjectRunnablePoolSize>();
				objRunnablePoolsize.add(new ObjectRunnablePoolSize(lecReceptRun, 1));

				executorThreadMgr = new ExecutorThreadMgr(objRunnablePoolsize, idelay, edelay, TimeUnit.SECONDS);
				HashMapExecutorThreadMgr.put(ConstantsLecControlModule.KEY_LEC_CONTROL_MODULE, executorThreadMgr);
				// Iniciamos la ejecución de la tarea y devolvemos si se ha podido iniciar
				boolean iniciado = executorThreadMgr.start();
				if (iniciado == false) {
					throw new Exception(
							"LecReception -- No se ha iniciado correctamente el executorThreadManager de Recepción de LECRIM");
				}

				Utiles.log.infoLog(
						"********************* LecReception -- Iniciada tarea de recepción***************************");
			} catch (Exception e) {
				Utiles.logError.errorLog(LecrimPollerTaskMgr.class,
						"LecReception -- Error iniciando la tarea periódica de recepción: " + e.getMessage(), e);
			}
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(LecrimPollerTaskMgr.class,
					"LecReception -- Error iniciando la tarea periódica  " + e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(LecrimPollerTaskMgr.class,
					"LecReception -- Error iniciando la tarea periódica  " + e.getMessage(), e);
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(LecrimPollerTaskMgr.class,
					"LecReception -- Error iniciando la tarea periódica  " + e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(LecrimPollerTaskMgr.class,
					"LecReception -- Error iniciando la tarea periódica, no se pudieron obtener los properties: "
							+ e.getMessage(),
					e);
			// Se trata de una tarea periódica y hay que capturar Throwable para que el
			// ciclo de ejecución no se rompa
		} catch (Throwable t) {
			Utiles.logError.errorLog(LecrimPollerTaskMgr.class, t.getMessage(), new Exception(t.getMessage()));
		}
		Utiles.log.infoLog("***************************************************************************");
	}

	/** 
	 * 
	 */
	public void end() {
		try {
			Utiles.log.infoLog("***************************************************************************");
			// comprobamos si el executor ha sido iniciado
			if (executorThreadMgr.ExecutorThreadReady()) {
				executorThreadMgr.shutDownNow();
				Utiles.log.infoLog(
						"********************LecReception -- Tarea de recepción finalizada**************************");
			}

			Utiles.log.infoLog(
					"**************************LecReception -- Tarea finalizada********************************");
			Utiles.log.infoLog("***************************************************************************");
		} catch (Exception e) {
			Utiles.logError.errorLog(LecrimPollerTaskMgr.class,
					"LecReception -- Error finalizando la tarea periódica  " + e.getMessage(), e);
		}
	}
}
