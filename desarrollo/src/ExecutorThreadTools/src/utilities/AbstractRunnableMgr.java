package utilities;

public abstract class AbstractRunnableMgr implements Runnable{

	ExecutorThreadMgr executor;
	protected String keyMapExecutor;
	
	public AbstractRunnableMgr(String keyMap){
		this.keyMapExecutor = keyMap;
	}
	@Override
	public void run() {
		executor = HashMapExecutorThreadMgr.getExecutorThreadMgr(keyMapExecutor);
		
		//Incrementamos el contador de hilos activos
		executor.incrementActiveThreads();
		
		try{
			//Llamamos al metodo donde se encapsularán los metodos de los hilos
			startTask();
		}catch (Throwable e) {
			Utiles.log.infoErrorLog("Se ha producido un error al iniciar una tarea periodica: "+ e.getCause().getMessage());
		}finally{
			//Decrementamos el contador de hilos activos
			executor.decrementActiveThreads();
		}
	}

	/**
	 * Metodo que contendrá la funcionalidad de los hilos que extiendan de esta clase
	 */
	public abstract void startTask();
	
	/**
	 * Devuelve si se ha parado el executor 
	 * @return
	 */
	protected boolean isShutingDown(){
		//si está bloqueado ya se ha ordenado pararse al executor
		return executor.isLocked();
	}

}
