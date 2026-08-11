package files.local;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
import java.util.Vector;

import org.apache.commons.io.FileExistsException;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import exceptions.IoFileAlreadyExistsException;
import exceptions.RdhiException;
import files.FileUtilities;

public class LocalFileUtilities {

	
	/**Metodos de escritura**/
	
	/**
	 * 
	 * @param hmFiles
	 * @param sLocalPath
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public static void writeFilesToLocalPath(HashMap<String,byte[]> hmFiles, String sLocalPath) throws RdhiException, IOException{
		Set<String> ssFilesNames = hmFiles.keySet();
		if(!File.separator.equals(sLocalPath.substring(sLocalPath.length()-1, sLocalPath.length()))){
			sLocalPath+=File.separator;
		}
		Utiles.log.debugLog("Creamos carpeta "+sLocalPath);
		FileUtils.forceMkdir(new File(sLocalPath));
		File f = null;
		for(String sFileName : ssFilesNames) {
			f = new File(sLocalPath+sFileName);
			if (!f.exists()){
				Utiles.log.debugLog("Creamos "+sFileName+" en "+sLocalPath);
				Utiles.createFileInPathByBytes(hmFiles.get(sFileName), sFileName, sLocalPath);
			}
			else{
				throw new IoFileAlreadyExistsException("Error el fichero "+sFileName+sLocalPath+" ya existe");
			}
		}
	}
	/**
	 * Metodo que permite copiar un directorio en una localizacion
	 */
	public static void copyDirectoryToLocalPath(File sourcePath, File destinationPath) throws IOException {
		FileUtils.forceMkdir(destinationPath);
	    FileUtils.copyDirectory(sourcePath, destinationPath);
	}
	/**
	 * 
	 * @param hmFiles
	 * @param sLocalPath
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public static void writeFilesToLocalPathByInputStream(HashMap<String,InputStream> hmFiles, String sLocalPath) throws RdhiException, IOException{
		Set<String> ssFilesNames = hmFiles.keySet();
		if(!File.separator.equals(sLocalPath.substring(sLocalPath.length()-1, sLocalPath.length()))){
			sLocalPath+=File.separator;
		}
		Utiles.log.debugLog("Creamos carpeta "+sLocalPath);
		FileUtils.forceMkdir(new File(sLocalPath));
		for(String sFileName : ssFilesNames) {	
			Utiles.log.debugLog("Creamos "+sFileName+" en "+sLocalPath);
			FileUtils.copyInputStreamToFile(hmFiles.get(sFileName), new File(sLocalPath.concat(sFileName)));
		}
	}
	
	/**
	 * 
	 * @param sLocalName
	 * @param sLocalPath
	 * @throws IoFileAlreadyExistsException
	 * @throws IOException
	 */
	public static void createEmptyLocalFileAfterLoad(String sLocalName, String sLocalPath) throws IoFileAlreadyExistsException,IOException{
//		FileUtils.write(new File(sLocalPath.concat(sLocalName)), "");
		File f = new File(sLocalPath.concat(sLocalName));
		if(!f.createNewFile()){
			throw new IoFileAlreadyExistsException("Error createEmptyLocalFileAfterLoad");
		}
	}
	
	/**Metodos de movimiento**/
	/**
	 * 
	 * @param vfFiles
	 * @param sLocalPath
	 * @throws IOException 
	 */
	public static void moveFilesToLocalPath(Vector<File> vfFiles,String sLocalPath) throws FileExistsException, IOException{
		
		for(File fFile : vfFiles) {
			File destFile = new File(sLocalPath);
			FileUtils.moveFileToDirectory(fFile,destFile , true);
		}
	}
	
	/**Metodos de copiado**/
	
	/**
	 * 
	 * @param vfFiles
	 * @param sLocalPath
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public static void copyFilesToLocalPath(Vector<File> vfFiles,String sLocalPath) throws RdhiException, IOException{
		if(!File.separator.equals(sLocalPath.substring(sLocalPath.length()-1, sLocalPath.length()))){
			sLocalPath+=File.separator;
		}
		File destDir=new File(sLocalPath);
		FileUtils.forceMkdir(destDir);
		for(File fFile : vfFiles) {
//			String absolutePath = fFile.getAbsolutePath();
//
//    	    String filePath = absolutePath.
//    	    	     substring(0,absolutePath.lastIndexOf(File.separator));
//			cum.copyFile(filePath, sLocalPath, fFile.getName());
			
            FileUtils.copyFileToDirectory(fFile, destDir);
		}
		
	}
	
	/**Metodos de Lectura **/
	
	/**
	 * 
	 * @param path
	 * @return
	 */
	public static boolean existLocalFilebyName(String path,String name){
		File f = new File(path.concat(name));
		
		return f.exists();
	}
	
	/**
	 * 
	 * @param path
	 * @return
	 */
	public static File getLocalFilebyName(String path,String name){
		File f = new File(path.concat(name));
		
		return f;
	}
	
	
	/**
	 * 
	 * @param path
	 * @return
	 */
	public static Vector<String> getFilesNamesFromLocalPath(String path){
		File folder = new File(path);
		Vector<String> fileNames = new Vector<String>();
		// create new filename filter
        FilenameFilter fileNameFilter = new FilenameFilter() {
  
           @Override
           public boolean accept(File dir, String name) {
              if(name.lastIndexOf('.')>0)/*solo los ficheros contendran . en el nombre*/
              {
                 return true;
              }
              return false;
           }
        };
        
        File[] files =  folder.listFiles(fileNameFilter);
        for(File f : files){
        	fileNames.add(f.getName());
        }
		return fileNames;
	}
	
	/**
	 * 
	 * @param path
	 * @return
	 */
	public static Vector<String> getFilesNamesRecursivityFromLocalPath(String basePath,String currentPath){
		File folder = new File(basePath.concat(currentPath));
		Vector<String> fileNames = new Vector<String>();
		// create new filename filter

        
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
	 * 
	 * @param path
	 * @param fileNameFilter
	 * @return
	 */
	public static Vector<String> getFilesNamesRecursivityFromLocalPathWithFilter(String basePath,String currentPath, FilenameFilter fileNameFilter){
		File folder = new File(basePath.concat(currentPath));
		Vector<String> fileNames = new Vector<String>();
		
		/*Se aplica el filtro a los ficheros*/
        File[] files =  folder.listFiles(fileNameFilter);
        

	        for(File f : files){
	        	if(f.isDirectory()){
	        		fileNames.addAll(getFilesNamesRecursivityFromLocalPathWithFilter(basePath,currentPath+f.getName()+"/", fileNameFilter));
	        	}else{
	        		fileNames.add(currentPath+f.getName());
	        	}
	        }
        
		return fileNames;
	}
	
	/**
	 * 
	 * @param path
	 * @return
	 */
	public Vector<File> getFilesAndDirFromLocalPath(String path){
		File folder = new File(path);        
		return new Vector<File>(Arrays.asList(folder.listFiles()));
	}
	
	/**
	 * Método para obtener el fichero a partir de una ruta
	 * @param completePath
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 */
	public static File getFileByLocalPath(String completePath) throws FileNotFoundException,IOException{
		File file = new File(completePath);
		return file;
	}
	
	
	/**
	 * 
	 * @param filePath
	 * @param fileName
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 */
	public static byte[] getFileContentByLocalPath(String filePath, String fileName) throws FileNotFoundException,IOException{
		byte[] fileContent = null;
		FileInputStream fInputStream = null;
		try {
			
			
			String completePath = filePath +"/"+fileName;
			File file = new File(completePath);
			byte[] fileByteStream = new byte[(int) file.length()];
			
			fInputStream = new FileInputStream(file);
			
			fInputStream.read(fileByteStream);
			
			fileContent =  fileByteStream;			
			
			return fileContent;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		}finally{
			if(fInputStream!= null){
				fInputStream.close();
			}
		}
	}
	
	/**
	 * 
	 * @param ftpId
	 * @param ftpFilePath
	 * @param ftpFileName
	 * @param fuDestFile
	 * @throws IOException
	 */
	public static boolean getFileFromLocalPathToFileUtilitiesAfterLoad(String localFilePath, String localFileName, FileUtilities fuDestFile) throws IOException{
		try {
			//localFileName = FilenameUtils.getName(localFileName);
			byte[] bytes = getFileContentByLocalPath(localFilePath, localFileName);
			Utiles.log.debugLog("Se han leído "+bytes.length+" bytes");
			
			HashMap<String, byte[]> filesToWrite = new HashMap<String, byte[]>();
			filesToWrite.put(FilenameUtils.getName(localFileName), bytes);
			String destPath = fuDestFile.writeFilesAfterLoad(filesToWrite);
			
			//FIXME Crear funcion para cumplir todos los casos (ftp-ftp, local- ftp, local-local, ftp-local)
			if (Utiles.log.isDebugLevel()){
				File f = fuDestFile.getFileByNameAfterLoad(FilenameUtils.getName(localFileName));
				Utiles.log.debugLog("Se han guardado "+f.length()+" bytes");
			}
			
			deleteLocalFileByPathAndName(localFilePath, localFileName);
			
			return true;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiException e) {
			throw new IOException(e.getMessage());
		}
	}
	
	
	/**
	 *  Metodo para escribir los ficheros con extension temporal en DescargaDMZ desde una carpeta local (Solo LECRIM)
	 * 
	 * @param localFilePath
	 * @param localFileName
	 * @param fuDestFile
	 * @return
	 * @throws IOException
	 */
	public static boolean getLecFileFromLocalPathToFileUtilitiesAfterLoad(String localFilePath, String localFileName, String localFileNameWithExt, FileUtilities fuDestFile) throws IOException{
		try {
			//localFileName = FilenameUtils.getName(localFileName);
			byte[] bytes = getFileContentByLocalPath(localFilePath, localFileName);
			Utiles.log.debugLog("Se han leído "+bytes.length+" bytes");
			
			HashMap<String, byte[]> filesToWrite = new HashMap<String, byte[]>();
			filesToWrite.put(localFileNameWithExt, bytes);
			String destPath = fuDestFile.writeFilesAfterLoad(filesToWrite);
			
			//FIXME Crear funcion para cumplir todos los casos (ftp-ftp, local- ftp, local-local, ftp-local)
			if (Utiles.log.isDebugLevel()){
				File f = fuDestFile.getFileByNameAfterLoad(FilenameUtils.getName(localFileName));
				Utiles.log.debugLog("Se han guardado "+f.length()+" bytes");
			}
			
			deleteLocalFileByPathAndName(localFilePath, localFileName);
			
			return true;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiException e) {
			throw new IOException(e.getMessage());
		}catch(Exception e) {
			throw new IOException(e.getMessage());
		}
	}
	
	
	/**Metodos de Borrado **/
	/**
	 * 
	 * @param filePath
	 * @param fileName
	 * @throws IOException
	 */
	public static void deleteLocalFileByPathAndName(String filePath, String fileName) throws IOException{
		FileUtils.forceDelete(new File(filePath.concat(fileName)));
	}
	
	/**
	 * 
	 * @param filePath
	 * @param fileName
	 * @throws IOException
	 */
	public static void deleteLocalFileByFile(File file) throws IOException{
		FileUtils.forceDelete(file);
	}
	
	/**Metodos para renombrar*/
	
	/**
	 * Método para renombrar un fichero de una ruta concreta. 
	 * @param path
	 * @param oldFileName
	 * @param newFileName
	 * @throws IOException
	 */
	public static void renameFileFromLocalPathToFileUtilitiesAfterLoad(String path, String oldFileName, String newFileName) throws IOException{
		
		File oldfile =new File(path+oldFileName);
		File newfile =new File(path+newFileName);
		
		oldfile.renameTo(newfile);
	}
	
	/** Métodos de comprobación */
	
	/**
	 * Método que comprueba si un fichero de una ruta determinada existe
	 * @param path
	 * @param fileName
	 * @return
	 * @throws IOException
	 */
	public static boolean checkFileExists(String path, String fileName) throws IOException{
		boolean exist = false;
		
		exist = new File(path.concat(fileName)).exists();
		
		return exist;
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
