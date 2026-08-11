package utilities.semaphores;

import utilities.constants.XmlFileConstants;

public class SemaphoreUtils {

	/**
	 * Funcion que utilizaremos en SemaphoreFileUtilities para aplicar semaforos sobre los request number de los ficheros.
	 * @param fileName
	 * @return
	 */
	public static String obtainRNLockNameFormFilename(String fileName){
		if(fileName.length() == XmlFileConstants.RDHI_RESPONSE_LENGTH){
			fileName=fileName.substring(0, 25);
		}
		return fileName;
	}
	
	public static String obtainIdLockNameFromFilename(String fileName){
//		if (fileName.contains("_")){
//			fileName = fileName.substring(fileName.indexOf("_")+1, fileName.lastIndexOf("_"));
//		}
		
		// Se cambia para el ticket 4960
		if (fileName.contains("_")) {
			fileName = fileName.substring(0,fileName.lastIndexOf("_"));
		}
		
		return fileName;
	}
}
