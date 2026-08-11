package files;
/**
 * 
 * @author DESA-AQC
 *
 * @param <K>
 * @param <V>
 * 
 * Nueva clase personalizada para almacenar los ficheros provenientes de los MC (key) y sus FileUtilities correspondientes (value)
 */
public class Pair<K,V> {
	
	public final K key;
	public final V value;
	
	public Pair(K key, V value){
		this.key = key;
		this.value = value;
	}
	
	public K getKey(){
		return key;
	}
	
	public V getValue(){
		return value;
	}
	
}