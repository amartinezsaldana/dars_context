package utilities.fileTools.local;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Vector;

import org.apache.commons.io.FileUtils;

public class LocalFileUtilities {

	/**
	 * Funcion que nos dara todos los nombres de archivos, y sus rutas 
	 * relativas desde la carpeta que indiquemos, de una ruta. 
	 * Esto se ejecutara recursivamente para carpetas internas.
	 * 
	 * @param basePath carpeta que monitorizaremos
	 * @param currentPath variable auxiliar que se utilizara para la recursividad,
	 * cuando llamemos a esta funcion deberá ser cadena vacía
	 * 
	 * @return Vector con las cadenas que contienen las rutas relativas al 
	 * basePath de los archivos que contiene
	 */
	public static Vector<String> getFilesNamesRecursivityFromLocalPath(String basePath,String currentPath){
		File folder = new File(basePath.concat(currentPath));
		Vector<String> fileNames = new Vector<String>();

        File[] files =  folder.listFiles();
        for(File f : files){
        	if(f.isDirectory()){
        		fileNames.addAll(getFilesNamesRecursivityFromLocalPath(basePath,currentPath+f.getName()+"/"));
        	}else{
        		fileNames.add(currentPath+f.getName());
        	}
        }
        
		return fileNames;
	}
	
	/**
	 * Funcion que nos dara todos los nombres de archivos, y sus rutas 
	 * relativas desde la carpeta que indiquemos, de una ruta. 
	 * Esto se ejecutara recursivamente para carpetas internas.
	 * 
	 * @param basePath carpeta que monitorizaremos
	 * @param currentPath variable auxiliar que se utilizara para la recursividad,
	 * cuando llamemos a esta funcion deberá ser cadena vacía
	 * @param fileNameFilter *** este fileNameFilter puede ser custom para rechazar ciertos archivos ( mirar el caller )
	 * 
	 * @return Vector con las cadenas que contienen las rutas relativas al 
	 * basePath de los archivos que contiene
	 */
	public static Vector<String> getFilesNamesRecursivityFromLocalPath(String basePath,String currentPath, FilenameFilter fileNameFilter){
        File folder = new File(basePath.concat(currentPath));
		Vector<String> fileNames = new Vector<String>();

        File[] files =  folder.listFiles(fileNameFilter);
        for(File f : files){
        	if(f.isDirectory()){
        		fileNames.addAll(getFilesNamesRecursivityFromLocalPath(basePath,currentPath+f.getName()+"/", fileNameFilter));
        	}else{
        		fileNames.add(currentPath+f.getName());
        	}
        }
		return fileNames;
	}
	/**
	 * Funcion que eliminara un archivo local.
	 * 
	 * @param file archivo a eliminar
	 * @throws IOException si ocurre cualquier problema al borrar el archivo
	 */
	public static void deleteLocalFileByFile(File file) throws IOException{
		FileUtils.forceDelete(file);
	}
	
	/**
	 * Funcion para comprobar si un archivo esta completo
	 * @param filePath
	 * @return
	 */
	public static boolean isCompleteFile(String filePath){
        
	    String fileStr = filePath;
	    File ff = new File(fileStr);
	     
	    boolean copyCompleted = false;
	 
	    if(ff.exists()) {

	    	RandomAccessFile ran = null;

	    	try {
	    		ran = new RandomAccessFile(ff, "rw");
	    		copyCompleted = true;
	    	} catch (Exception ex) {
	    		
	    	} finally {
	    		if(ran != null) try {
	    			ran.close();
	    		} catch (IOException ex) {

	    		}
	    	}
	    }
	    return copyCompleted;
	}
}
