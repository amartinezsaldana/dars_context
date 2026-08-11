package utils;

import java.util.HashMap;

/**
 * Clase para controlar las carpetas que se crean en la Le
 */
public class LePathElementCounter {

	private HashMap<String,Integer> hm_counter;
	
	public LePathElementCounter(){
		hm_counter = new HashMap<String, Integer>();
	}
	
	/**
	 * Esta funcion nos dara el id del elemento del que queremos crear la carpeta 
	 * y si no lo tenemos guardado, nos dara un nuevo id.
	 */
	public String getEl(String el_name){
		Integer a = hm_counter.get(el_name);
		if(a == null){
			a = hm_counter.keySet().size()+1;
			hm_counter.put(el_name, a);
		}
		return Integer.toString(a);
	}
	
}
