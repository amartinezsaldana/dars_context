package utilities.semaphores;

import java.util.HashMap;
import java.util.concurrent.Semaphore;

import exceptions.RdhiException;

import utilities.Utiles;

/**
 * Clase para manejar todos los semaforos. Se definira como singleton 
 * para que todos los semaforos utilicen los mismos semaforos.
 * 
 * @author Alvaro Soler
 * 
 */
public class SemaphoreAdmin {
	/***************************************************/
	/**************Definicion de variables**************/
	/***************************************************/
	
	private static SemaphoreAdmin instance = null;
	
	private static HashMap<Integer, Semaphore> smfrs = new HashMap<Integer, Semaphore>();
	private static Semaphore smfrControl = new Semaphore(1, true);
	
	/***************************************************/
	/********Definicion de clase como singleton*********/
	/***************************************************/
	
	protected SemaphoreAdmin() {
		// Solo para la instanciacion.
	}

	public static SemaphoreAdmin getInstance() throws RdhiException { 
		try{
			if (instance == null) {
				smfrControl.acquire();
				if (instance == null) {
					instance = new SemaphoreAdmin();
				}
				smfrControl.release();
			}
			return instance;
		} catch (InterruptedException e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}
	}
	/***************************************************/
	/*****************Metodos Publicos******************/
	/***************************************************/
	
	/**
	 * Metodo para usar un semaforo identificado por un key. 
	 * Si no existe, el semaforo se creara por defecto como semaforo binario,
	 * el cual solo permitirá el paso de uno a la vez.
	 * 
	 * @param smfrKey key que identificara el semaforo. Debera contenerse en la clase SemaphoreConstans
	 * @throws RdhiException 
	 */
	public void useSmfr(int smfrKey) throws RdhiException{

		try {
			Semaphore smfr = getSemaphore(smfrKey,1);
			smfr.acquire();
		} catch (InterruptedException e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}
	}
	
	/**
	 * Metodo para usar un semaforo identificado por un key. 
	 * Si no existe, el semaforo se creara con un numero de accesos igual a el parametro value,
	 * el cual solo permitirá el paso de tantos procesos a la vez como lo indicado en value.
	 * 
	 * 
	 * @param smfrKey key que identificara el semaforo. Debera contenerse en la clase SemaphoreConstans
	 * @param value Valor al que se inicializara el semaforo en caso de no existir. Este valor debe ser positivo
	 * @throws RdhiException en caso de ocurrir cualquier error
	 */
	public void useSmfr(int smfrKey, int value) throws RdhiException{

		try {
			Semaphore smfr = getSemaphore(smfrKey,value);
			smfr.acquire();
		} catch (InterruptedException e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}
	}
	
	/**
	 * Metodo para liberar un semaforo. Previamente deberá llamarse a la funcion useSmfr para el correcto funcionamiento 
	 * 
	 * @param smfrKey key que identificara el semaforo. Debera contenerse en la clase SemaphoreConstans
	 * @throws RdhiException 
	 */
	public void releaseSmfr(int smfrKey) throws RdhiException{

		try {
			Semaphore smfr = getSemaphore(smfrKey);
			smfr.release();
		} catch (Exception e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}
	}
	
	/***************************************************/
	/*****************Metodos Privados******************/
	/***************************************************/
	
	/**
	 * Metodo para obtener un semaforo de los almacenados en smfrs
	 * En caso de no existir lo creará
	 * 
	 * @param smfrKey key que identificara el semaforo. Debera contenerse en la clase SemaphoreConstans
	 * @param value Valor que se le dara al semaforo en caso de que no exista y tengamos que crearlo
	 * 
	 * @return semaforo que debemos utilizar con esa clave. 
	 * @throws RdhiException si se produce cualquier error
	 */
	private Semaphore getSemaphore(int smfrKey, int value) throws RdhiException{
		
		try {
			Semaphore smfr = null;
			
			//Solo dejamos el acceso a la obtencion de semaforos a 1 a la vez para que no se creen dos semaforos con el mismo valor
			//Para ello utilizamos el semaforo de control
			smfrControl.acquire();
			
			//Obtenemos el semaforo concreto para el key
			smfr = smfrs.get(smfrKey);
			if(smfr==null){
				//Si no lo encontramos  tendremos que crearlo y añadirlo
				smfr = new Semaphore(value, true);
				smfrs.put(smfrKey, smfr);
			}
			
			//Liberamos el semaforo de control
			smfrControl.release();
			
			return smfr;
		} catch (InterruptedException e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException("Error en la obtención del semaforo " + smfrKey + " con valor " + value);
		}catch (Exception e) {
			Utiles.logError.errorLog(SemaphoreAdmin.class, e.getMessage(), e);
			throw new RdhiException("Error en la obtención del semaforo " + smfrKey + " con valor " + value);
		}
	}
	
	/**
	 * Metodo para obtener un semaforo de los almacenados en smfrs
	 * 
	 * @param smfrKey key que identificara el semaforo. Debera contenerse en la clase SemaphoreConstans
	 * 
	 * @return semaforo que debemos utilizar con esa clave. 
	 * @throws RdhiException si no se encuentra el semaforo
	 */
	private Semaphore getSemaphore(int smfrKey) throws RdhiException{
		
		Semaphore smfr = null;

		//Obtenemos el semaforo concreto para el key
		smfr = smfrs.get(smfrKey);
		if(smfr==null){
			throw new RdhiException("Error en la obtención del semaforo " + smfrKey);
		}else{
			return smfr;
		}
		
	}
	
}
