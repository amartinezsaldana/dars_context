package utilities;

import java.io.File;

import utilities.constants.Constants;

public class FileCheckUtil {

	/**
	 * Método que comprueba si el fichero ha sido copiado del todo antes de procesarlo.
	 * @param file
	 * @param beforeSize
	 * @return
	 * @throws Exception
	 */
	public static boolean checkIfFileIsReady(File file, long beforeSize) throws Exception{
		try{
			Utiles.log.infoLog("Comprobamos el tamaño del fichero");
			//Si la propery no esta configurada cogeremos por defecto 10000 milisegundos.
			int time = Integer.parseInt((Utiles.readConfig("check_file_time", Constants.RDHI_RECEPTION_MODULE)));
			//Thread.sleep(time);
			long actualSize = file.length();
			
			while(beforeSize!=actualSize){
				Thread.sleep(time);
				//Actualizamos los valores a comparar para saber si el fichero ha cambiado.
				beforeSize = actualSize;
				actualSize = file.length();
			}

			Utiles.log.infoLog("El fichero tiene un tamaño de: " + actualSize);
			Utiles.log.infoLog("Terminamos de comprobar el tamaño del fichero");
			return true;
			
		}catch(Exception e){
			Utiles.log.infoLog("Se ha producido un error a la hora de comprobar el tamaño del fichero");
			throw new Exception(e);
		}
	}	
}
