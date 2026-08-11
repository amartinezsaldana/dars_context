package utilities;

import java.util.HashMap;

public class HashMapExecutorThreadMgr {

	private static HashMap<String, ExecutorThreadMgr> hashMap = new HashMap<String, ExecutorThreadMgr>();

	public static void put(String key, ExecutorThreadMgr executorThreadMgr){
		hashMap.put(key, executorThreadMgr);
	}

	public static HashMap<String, ExecutorThreadMgr> getHashMap() {
		return hashMap;
	}
	
	public static ExecutorThreadMgr getExecutorThreadMgr(String key){
		
		return hashMap.get(key);
		
	}
}
