package util;

import java.util.Comparator;

import org.apache.commons.io.FilenameUtils;

import files.Pair;

/**
 * 
 * @author DESA-AQC
 *
 *Nueva clase personalizada que ordena los pares (clase Pair) almacenados en un ArrayList
 */

public class PairComparator implements Comparator<Pair>{

	@Override
	public int compare(Pair p1, Pair p2) {
		int ret = 0;
		
		String s1= p1.getKey().toString();
		String s2 = p2.getKey().toString();
		
		String[] s1Parts = s1.split("_"); 
		String[] s2Parts = s2.split("_");
		
		// si no tiene el caracter _
		if(s1Parts.length == 1){
			ret = 1;
			
			//Utiles.log.infoLog("Comparando :<" + s1 + "> y <" + s2 + ">. Resultado defecto: "+ ret);
			
		}else{
			//Ordeno por el bloque 5 porque es el de la fecha
			String s1Date = s1Parts[s1Parts.length-1];
			String s2Date = s2Parts[s2Parts.length-1];
			
			ret=s1Date.compareTo(s2Date);
			
			//Utiles.log.infoLog("Comparando :<" + s1 + "> y <" + s2 + "> , Parte a comparar: <" + s1Date + "> y <" + s2Date + ">. Resultado: "+ ret);
		}
		
		return ret;
		
	}

}
