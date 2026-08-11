package utilities;


public class ObjectRunnablePoolSize {

	private Runnable runnableItem = null;
	private int poolSizeItem = 0;
	/**
	 * Construye un ObjectRunnablePoolSize con un runnable y un Integer con las veces que se ejecutará concurrentemente el runnable
	 * @param runnableItem
	 * @param poolSizeItem
	 */
	public ObjectRunnablePoolSize( Runnable runnableItem, int poolSizeItem ){
		if( runnableItem != null && poolSizeItem != 0 ){
			this.runnableItem = runnableItem;
			this.poolSizeItem = poolSizeItem;
		}
	}
	/**
	 * devuelve el runnable
	 * @return
	 */
	public Runnable getRunnableItem() {
		return runnableItem;
	}
	/**
	 * devuelve PoolSize
	 * @return
	 */
	public int getPoolSizeItem() {
		return poolSizeItem;
	}
	
}
