package utilities;
import java.util.Vector;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class ExecutorThreadMgr {
	
	private boolean locked = true;
	private int activeThreads = 0;
	private ScheduledExecutorService ses = null;
	private Vector<ObjectRunnablePoolSize> runnablePoolSizeVector = null;
	private int idelay = 0;
	private int edelay = 0;
	private TimeUnit timeUnit = null;
	private int poolThreadSize = 0;
	private String PARADO="parado";
	private String PARANDO="en proceso de parada";
	private String INICIADO="iniciado";

	public ExecutorThreadMgr( Vector<ObjectRunnablePoolSize> runnablePoolSizeVector,int idelay,int edelay,TimeUnit timeUnit ){
		this.idelay = idelay;
		this.edelay = edelay;
		this.timeUnit = timeUnit;
		this.runnablePoolSizeVector = runnablePoolSizeVector;
		for (ObjectRunnablePoolSize objectRunnablePoolSize : runnablePoolSizeVector) {
			//recogemos el tamaño de todos los poolSizes para saber el tamaño total que debemos crear
			this.poolThreadSize += objectRunnablePoolSize.getPoolSizeItem();
		}
	}
	
	/**
	 * inicializa el ScheduledExecutorService y llama al creador de hilos para llenar el threadpool
	 * 
	 * @return boolean
	 */
	public boolean start(){
		//se hace la comprobación de parado porque no hace falta iniciarlo si ya está iniciado ya que si no se para se quedaría algun hilo en ejecución
		//y la de ExecutorThreadReady porque necesita tener todas las variables para poder iniciarse
		if( getState().equals(PARADO) && ExecutorThreadReady() ){
			//indicamos que la tarea no está bloqueada
			locked = false;
			activeThreads = 0;
			//creamos el threadPool con el total requerido
			ses = Executors.newScheduledThreadPool(poolThreadSize);
			//recorremos objectRunnablePoolSize y creamos 1 hilo por cada 
			for (ObjectRunnablePoolSize objectRunnablePoolSize : runnablePoolSizeVector) {
				
				for(int i=0;i<objectRunnablePoolSize.getPoolSizeItem();i++){
					createNewScheduleWithFixedDelay(objectRunnablePoolSize.getRunnableItem());
				}
				
			}
				
			return true;
		}else{
			return false;
		}
		
	}
	
	
	/**
	 * Crea los hilos con scheduleWithFixedDelay y el valor de las variables de esta libreria
	 */
	private void createNewScheduleWithFixedDelay(Runnable objRunnale){
		ses.scheduleWithFixedDelay(objRunnale, idelay, edelay, timeUnit);
	}
	/**
	 * Devuelve el estado actual de ScheduledExecutorService
	 * @return
	 */
	public String getState(){
		if( locked == false ){
			return INICIADO;
		}else if( locked && activeThreads>0){
			return PARANDO;
		}else{
			return PARADO;
		}
		
	}
	/**
	 * Metodo que comprueba si se tiene la suficiente informacion para lanzar la tarea periodica
	 * @return
	 */
	public boolean ExecutorThreadReady(){
		//está listo para iniciarse si tiene todos los parametros inicializados
		if( runnablePoolSizeVector!=null && runnablePoolSizeVector.firstElement().getRunnableItem()!=null && timeUnit != null && poolThreadSize>0 ){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * acaba la ejecucion de ScheduledExecutorService despues de que terminen todos los hilos que ya estan en proceso
	 */
	public void stop(){
		if(!getState().equals(PARADO)){
			locked = true;
			ses.shutdown();
		}
		
	}
	/**
	 * acaba la ejecucion de ScheduledExecutorService sin esperar a que finalicen los hilos
	 */
	public void shutDownNow(){
		if(!getState().equals(PARADO)){
			ses.shutdownNow();
		}
		
	}
	
	public void restart(){
			
		if(getState().equals(INICIADO)){
			
			ses.shutdown();
		
			//cambiamos el delay inicial a 0 para que comience instantáneamente ya que no necesitamos esperar a desplegar nada
			idelay=0;
			
			//creamos el threadPool con el total requerido
			ses = Executors.newScheduledThreadPool(poolThreadSize);
			//recorremos objectRunnablePoolSize y creamos 1 hilo por cada 
			for (ObjectRunnablePoolSize objectRunnablePoolSize : runnablePoolSizeVector) {
				
				for(int i=0;i<objectRunnablePoolSize.getPoolSizeItem();i++){
					createNewScheduleWithFixedDelay(objectRunnablePoolSize.getRunnableItem());
				}
				
			}
			
		}
			
	}
	/**
	 * incrementa en 1 el contador de hilos activos
	 */
	public void incrementActiveThreads(){
		activeThreads++;
	}
	/**
	 * decrementa en 1 el contador de hilos activos
	 */
	public void decrementActiveThreads(){
		activeThreads--;
	}
	
	public int getIdelay() {
		return idelay;
	}

	public int getEdelay() {
		return edelay;
	}

	public TimeUnit getTimeUnit() {
		return timeUnit;
	}

	public int getPoolThreadSize() {
		return poolThreadSize;
	}

	public Vector<ObjectRunnablePoolSize> getRunnablePoolSizeVector() {
		return runnablePoolSizeVector;
	}
	
	public boolean isLocked(){
		return locked;
	}
	
}
