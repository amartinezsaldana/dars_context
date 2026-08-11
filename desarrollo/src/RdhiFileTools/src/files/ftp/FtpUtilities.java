package files.ftp;

import hibernateBeans.InfoFtpBean;
import hibernateDaos.InfoFtpDAO;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.Vector;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.output.ByteArrayOutputStream;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPFileFilter;
import org.apache.commons.net.ftp.FTPSClient;
import org.apache.commons.net.util.TrustManagerUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import files.FileUtilities;
import files.local.LocalFileUtilities;

public class FtpUtilities {
	
	/***************************************/
	/***********Metodos privados************/
	/***************************************/
	/**
	 * 
	 * @param ftpId
	 * @return
	 * @throws RdhiDAOException 
	 */
	private static InfoFtpBean getInfoFTPBean(int ftpId) throws RdhiDAOException{
		InfoFtpDAO ifDao = new InfoFtpDAO();
		ifDao.setINFO_FTP_ID(ftpId);
		
		InfoFtpBean ifBean = (InfoFtpBean) ifDao.getBeanObject(ifDao.getSelect(), 0);
		
		return ifBean;
	}
	
	/**
	 * 
	 * @return
	 * @throws IOException 
	 * @throws SocketException 
	 * @throws NumberFormatException 
	 */
	private static FTPClient getFtpClientByInfoFtpBean(InfoFtpBean ifBean) throws IOException{
		FTPClient client = null;
		try {
			//FTPClient client = new FTPClient();
			client = new FTPClient();
			
			if("ftps".equals(ifBean.getPROTOCOL())){
				FTPSClient ftps;
				ftps = new FTPSClient(true);
				ftps.setTrustManager(TrustManagerUtils.getAcceptAllTrustManager());
				client = ftps;
			}
			
			if(!"".equals(ifBean.getPORT_NUMBER())){
				client.connect(ifBean.getURL_DATA(),Integer.parseInt(ifBean.getPORT_NUMBER()));
			}else{
				client.connect(ifBean.getURL_DATA());
			}
			
			
			client.login(ifBean.getUSER_FTP(),ifBean.getPASS_FTP());
		
			client.enterLocalPassiveMode();
			
			return client;
		} catch (NumberFormatException e) {
			throw new IOException(e.getMessage()); 
		} catch (SocketException e) {
			throw new IOException(e.getMessage());
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		}
	}
	/**
	 * 
	 * @param client
	 * @param sPath
	 * @return
	 * @throws IOException
	 */
	private static boolean createFtpPath(FTPClient client,String sPath) throws IOException{
		
		if(!sPath.isEmpty()){
			ArrayList<String> alPath = new ArrayList<String>();
			File f = new File (FilenameUtils.getFullPathNoEndSeparator(sPath));
			do{
				
				alPath.add(f.getName());
				f=f.getParentFile();
			}while(f != null);
			
			Collections.reverse(alPath);
			
			String fullPath="";
			for(String part : alPath){
				if(!part.equals("")){
					fullPath+="/"+part;
					client.makeDirectory(fullPath);
				}
			}
			return true;
		}else{
			return true;
		}
	}
	
	/***************************************/
	/***********Metodos publicos************/
	/***************************************/
	
	/*****************PUT*******************/
	/**Metodos de escritura**/
	
	/**
	 * TODO
	 * @param hmFiles
	 * @param sLocalPath
	 * @throws RdhiDAOException 
	 * @throws IOException 
	 * @throws SocketException 
	 */
	public static void writeFileToFTPPath(HashMap<String,byte[]> hmFiles, String sPath, int ftpId) throws IOException {
		InputStream fis=null;
		Utiles.log.debugLog("Inicio writeFileToFTPPath...");
		FTPClient client = null;
		try{
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);
			/* Es necesario indicar el tipo de archivo que procesaremos para subir al FTP para evitar ficheros zips corruptos */
			client.setFileType(FTPClient.BINARY_FILE_TYPE);
			
			Utiles.log.debugLog("Creando path FTP: "+sPath);
			createFtpPath(client,sPath);
			
			Set<String> ssFilesNames = hmFiles.keySet();
			if(!sPath.substring(sPath.length()-1, sPath.length()).equals("/")){
				sPath+="/";
			}
			
			for(String sFileName : ssFilesNames) {
				Utiles.log.debugLog("Se va a escribir "+sFileName+" en "+sPath);
				fis = new ByteArrayInputStream(hmFiles.get(sFileName));
				boolean storedOk = client.storeFile(sPath+sFileName, fis);
				Utiles.log.infoLog("Descarga realizada: "+storedOk);
				fis.close();
				fis = null;
			}
			
	
			client.logout();
		}catch(RdhiDAOException e){
			throw new IOException(e.getMessage());
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		}finally{
			if(fis != null){
				fis.close();
			}
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}

	/**
	 * TODO
	 * @param hmFiles
	 * @param sLocalPath
	 * @throws RdhiDAOException 
	 * @throws IOException 
	 * @throws SocketException 
	 */
	public static void writeFileToFTPPathByInputStream(HashMap<String,InputStream> hmFiles, String sPath, int ftpId) throws IOException {
		FTPClient client = null;
		try{
			Utiles.log.debugLog("Inicio writeFileToFTPPathByInputStream...");
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);
			
			Utiles.log.debugLog("Creando path FTP: "+sPath);
			createFtpPath(client,sPath);
			
			Set<String> ssFilesNames = hmFiles.keySet();
			if(!sPath.substring(sPath.length()-1, sPath.length()).equals("/")){
				sPath+="/";
			}
			
			for(String sFileName : ssFilesNames) {	
				Utiles.log.debugLog("Se va a escribir "+sFileName+" en "+sPath);
				boolean storedOk = client.storeFile(sPath+sFileName, hmFiles.get(sFileName));
				Utiles.log.infoLog("Descarga realizada: "+storedOk);
			}
			
	
			client.logout();
		}catch(RdhiDAOException e){
			throw new IOException(e.getMessage());
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		}finally{
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}
	
	/**
	 * Pte revision
	 * @param hmFiles
	 * @param sLocalPath
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public static void createEmptyFTPFileAfterLoad(String sFileName, String sPath, int ftpId) throws IOException{
		InputStream is = null;
		FTPClient client = null;
		try{
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);
			
			createFtpPath(client,sPath);
			
			is = new ByteArrayInputStream( "".getBytes() );
	
			client.storeFile(sPath.concat(sFileName), is);
			
	
			client.logout();
		}catch(RdhiDAOException e){
			throw new IOException(e.getMessage());
		} catch (IOException e) {
			throw e;
		}catch(Throwable t){
			Utiles.logError.errorLog(FtpUtilities.class, t.getMessage(), new Exception(t));
		}finally{
			if(is != null){
				is.close();
			}
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}
	
	/**Metodos de movimiento de ficheros**/

	/**
	 * TODO
	 * @param vfFiles
	 * @param sLocalPath
	 * @throws IOException 
	 * @throws RdhiDAOException 
	 */
	public static void moveFileToFTPPath(Vector<File> vfFiles,String sPath,int ftpId) throws IOException {
		InputStream fis=null;
		FTPClient client = null;
		try {
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);
			
			createFtpPath(client,sPath);
			
			for(File fFile : vfFiles) {		
				fis = new FileInputStream(fFile);
				client.storeFile(sPath+fFile.getName(), fis);
				fis.close();
				fis = null;
				LocalFileUtilities.deleteLocalFileByFile(fFile);
			}
			client.logout();
			
		}catch(RdhiDAOException e){
			throw new IOException(e.getMessage());
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		}finally{
			if(fis != null){
				fis.close();
			}
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}
	
	/**Metodos de copiado**/

	/**
	 * TODO
	 * @param vfFiles
	 * @param sLocalPath
	 * @throws IOException 
	 * @throws RdhiDAOException 
	 */
	public static void copyFileToFTPPath(Vector<File> vfFiles,String sPath,int ftpId) throws IOException {
		InputStream fis=null;
		FTPClient client = null;
		try {
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);
			
			createFtpPath(client,sPath);
			
			for(File fFile : vfFiles) {		
				fis = new FileInputStream(fFile);
				client.storeFile(sPath+fFile.getName(), fis);
				fis.close();
				fis = null;
			}

			client.logout();
			
		}catch(RdhiDAOException e){
			throw new IOException(e.getMessage());
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		}finally{
			if(fis != null){
				fis.close();
			}
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}
	
	/**Metodos de borrado**/
	/**
	 * 
	 * @param filename
	 * @param sPath
	 * @param ftpId
	 * @throws IOException 
	 */
	public static void deleteFtpFile(String filename,String sPath,int ftpId) throws IOException{
		FTPClient client = null;
		try{
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);
			
			client.deleteFile(sPath.concat(filename));
			
			client.logout();
		}catch(RdhiDAOException e){
			throw new IOException(e.getMessage());
		} catch (IOException e) {
			throw e;
		}finally{
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
		
		
		
		
	}
	
	/*****************GET*******************/
	
	/**Metodos de lectura**/
	
	/**
	 * TODO
	 * @param path
	 * @param name
	 * @param ftpId
	 * @return
	 * @throws IOException 
	 */
	public static boolean existFTPFilebyName(String path,String name, int ftpId) throws IOException{
		boolean ret = false;
		FTPClient client = null;
		try {
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			
			String ftpPath = path.concat(FilenameUtils.getPath(name));
			
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);

			String[] files = client.listNames(ftpPath);

		    ret =  Arrays.asList(files).contains(ftpPath.concat(FilenameUtils.getName(name)));

			client.logout();

			return ret;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiDAOException e) {
			throw new IOException(e.getMessage());
		}finally{
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}
	
	/**
	 * TODO
	 * @param path
	 * @param name
	 * @param ftpId
	 * @return
	 * @throws IOException 
	 */
	public static File getFTPFilebyName(String path,String name, int ftpId) throws IOException{
//		InputStream is = null;
//		try {
//			Vector<String> filesNames = new Vector<String>();
//			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
//
//			FTPClient client = getFtpClientByInfoFtpBean(ifBean);
//
//
//			is = client.retrieveFileStream(path.concat(name));
//
//			client.logout();
//
			return null;
//		} catch (IOException e) {
//			throw new IOException(e.getMessage());
//		} catch (RdhiDAOException e) {
//			throw new IOException(e.getMessage());
//		}
	}
	/**
	 * 
	 * @param path
	 * @return
	 * @throws IOException 
	 */
	public static Vector<String> getFilesNamesFromFTPPath(String path,int ftpId) throws IOException{
		FTPClient client = null;
		try {
			Vector<String> filesNames = new Vector<String>();
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);

			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);

			FTPFile[] ffiles = client.listFiles(path);

			for(FTPFile fFile : ffiles) {	
				filesNames.add(fFile.getName());
			}

			client.logout();

			return filesNames;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiDAOException e) {
			throw new IOException(e.getMessage());
		}finally{
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}
	

	/**
	 * 
	 * @param path
	 * @return
	 * @throws IOException 
	 */
	public static Vector<String> getFilesNamesRecursivityFromFTPPathWithFilter(String basePath,String currentPath,int ftpId, FTPFileFilter ftpFileFilter) throws IOException{
		FTPClient client = null;
		try {
			Vector<String> filesNames = new Vector<String>();
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);

			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);

			filesNames.addAll(getFilesNamesDoRecursivityFromFTPPathWithFilter(basePath,currentPath, client, ftpFileFilter));

			client.logout();

			return filesNames;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiDAOException e) {
			throw new IOException(e.getMessage());
		}finally{
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}
	
	/**
	 * 
	 * @param path
	 * @return
	 * @throws IOException 
	 */
	public static Vector<String> getFilesNamesRecursivityFromFTPPath(String basePath,String currentPath,int ftpId) throws IOException{
		FTPClient client = null;
		try {
			Vector<String> filesNames = new Vector<String>();
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);

			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);

			filesNames.addAll(getFilesNamesDoRecursivityFromFTPPath(basePath,currentPath, client));

			client.logout();

			return filesNames;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiDAOException e) {
			throw new IOException(e.getMessage());
		}finally{
			if(client!= null && client.isConnected()){
				client.disconnect();
			}
		}
	}
	
	/**
	 * 
	 * @param path
	 * @param client
	 * @return
	 * @throws IOException
	 */
	private static Vector<String> getFilesNamesDoRecursivityFromFTPPath(String basePath,String currentPath,FTPClient client) throws IOException{
		try {
			Vector<String> filesNames = new Vector<String>();

			FTPFile[] fDirectories =client.listDirectories(basePath.concat(currentPath));

			for(FTPFile fDir : fDirectories) {	
				if(fDir.isDirectory()){
					filesNames.addAll(getFilesNamesDoRecursivityFromFTPPath(basePath,currentPath+fDir.getName()+"/",client));
				}
			}
			
			FTPFile[] ffiles = client.listFiles(basePath.concat(currentPath));

			for(FTPFile fFile : ffiles) {	
				if(fFile.isFile()){
					filesNames.add(currentPath+fFile.getName());
				}
			}

			return filesNames;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		}
	}
	
	
	/**
	 * 
	 * @param path
	 * @param client
	 * @return
	 * @throws IOException
	 */
	private static Vector<String> getFilesNamesDoRecursivityFromFTPPathWithFilter(String basePath,String currentPath,FTPClient client, FTPFileFilter ftpFileFilter) throws IOException{
		try {
			Vector<String> filesNames = new Vector<String>();

			FTPFile[] fDirectories =client.listDirectories(basePath.concat(currentPath));

			for(FTPFile fDir : fDirectories) {	
				if(fDir.isDirectory()){
					filesNames.addAll(getFilesNamesDoRecursivityFromFTPPathWithFilter(basePath,currentPath+fDir.getName()+"/",client, ftpFileFilter));
				}
			}
			
			FTPFile[] ffiles = client.listFiles(basePath.concat(currentPath), ftpFileFilter);
			
			for(FTPFile fFile : ffiles) {	
				if(fFile.isFile()){
					filesNames.add(currentPath+fFile.getName());
				}
			}

			return filesNames;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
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
	public static boolean getFileFromFTPPathToFileUtilitiesAfterLoad(int ftpId, String ftpFilePath, String ftpFileName, FileUtilities fuDestFile) throws IOException{
		InputStream is = null;
		ByteArrayOutputStream outSt = null;
		boolean ret =  true;
		FTPClient client = null;
		Utiles.log.debugLog("Inicio getFileFromFTPPathToFileUtilitiesAfterLoad...");
		try {
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);
			
//			FTPFile file = client.mlistFile(ftpFilePath.concat(ftpFileName));
//			long size = file.getSize();
			
			client.sendCommand("SIZE", ftpFilePath.concat(ftpFileName));
			String reply = client.getReplyString();
			Utiles.log.debugLog("El fichero tiene un tamaño de: "+reply.trim());
			//boolean success = client.retrieveFile(ftpFilePath.concat(ftpFileName), outputStream1);
			
			//Utiles.log.debugLog("Obtenemos inputStream");
			//is = client.retrieveFileStream(ftpFilePath.concat(ftpFileName));
			//byte[] bytes = IOUtils.toByteArray(is);
			
			outSt = new ByteArrayOutputStream();
			Utiles.log.debugLog("Obtenemos el byteOutputStream a traves del retrieveFile");
			boolean retreivedFileOk = client.retrieveFile(ftpFilePath.concat(ftpFileName), outSt);
			Utiles.log.debugLog("Cerramos el outputStream");
			outSt.close();			
			Utiles.log.debugLog("Convertimos el byteOutputStream a un inputStream");
			is = new ByteArrayInputStream(outSt.toByteArray());
			
			
			Utiles.log.debugLog("Escribimos el fichero obtenido del ftp");
			HashMap<String, InputStream> filesToWrite = new HashMap<String, InputStream>();
			filesToWrite.put(FilenameUtils.getName(ftpFileName), is);
			String destPath = fuDestFile.writeFilesISAfterLoad(filesToWrite);
			Utiles.log.debugLog("Fichero escrito en la ruta:"+destPath);
			
			//FIXME Crear funcion para cumplir todos los casos (ftp-ftp, local- ftp, local-local, ftp-local)
			if (Utiles.log.isDebugLevel()){
				File f = fuDestFile.getFileByNameAfterLoad(FilenameUtils.getName(ftpFileName));
				Utiles.log.debugLog("Se han guardado "+f.length()+" bytes");
			}
			
			if(retreivedFileOk){
				Utiles.log.debugLog("Procedemos a borrar el fichero del ftp al recibir la respuesta OK ="+retreivedFileOk);
				if(!client.deleteFile(ftpFilePath.concat(ftpFileName))){
					throw new IOException("Error al intentar borrar el archivo "+ftpFileName);
				}
			}else{
				ret = false;
			}	
			
//			if(client.completePendingCommand()){
//				if(!client.deleteFile(ftpFilePath.concat(ftpFileName))){
//					throw new IOException("Error al intentar borrar el archivo "+ftpFileName);
//				}
//			}else{
//				ret = false;
//			}
			Utiles.log.debugLog("Realizamos logOut del FTP");
			client.logout();
			
			Utiles.log.debugLog("Fin getFileFromFTPPathToFileUtilitiesAfterLoad");
			
			return ret;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiDAOException e) {
			throw new IOException(e.getMessage());
		}catch (Throwable t){
			throw new IOException(t.getMessage());
		}finally{
			if(is != null){
				Utiles.log.debugLog("Cerramos el inputStream");
				is.close();
			}
//			if(outSt !=null){
//				Utiles.log.debugLog("Cerramos el outputStream");
//				outSt.close();
//			}
			if(client!= null && client.isConnected()){
				Utiles.log.debugLog("Desconectamos del FTP");
				client.disconnect();
			}
		}
	}
	
	
	/**
	 * Metodo para escribir los ficheros con extension temporal en DescargaDMZ desde el FTP (Solo LECRIM)
	 * 
	 * @param ftpId
	 * @param ftpFilePath
	 * @param ftpFileName
	 * @param fuDestFile
	 * @return
	 * @throws IOException
	 */
	public static boolean getLecFileFromFTPPathToFileUtilitiesAfterLoad(int ftpId, String ftpFilePath, String ftpFileName, String ftpFileNameWithExt, FileUtilities fuDestFile) throws IOException{
		InputStream is = null;
		ByteArrayOutputStream outSt = null;
		boolean ret =  true;
		FTPClient client = null;
		Utiles.log.debugLog("Inicio getFileFromFTPPathToFileUtilitiesAfterLoad...");
		try {
			InfoFtpBean ifBean = getInfoFTPBean(ftpId);
			
			//FTPClient client = getFtpClientByInfoFtpBean(ifBean);
			client = getFtpClientByInfoFtpBean(ifBean);
			
//			FTPFile file = client.mlistFile(ftpFilePath.concat(ftpFileName));
//			long size = file.getSize();
			
			client.sendCommand("SIZE", ftpFilePath.concat(ftpFileName));
			String reply = client.getReplyString();
			Utiles.log.debugLog("El fichero tiene un tamaño de: "+reply.trim());
			//boolean success = client.retrieveFile(ftpFilePath.concat(ftpFileName), outputStream1);
			
			//Utiles.log.debugLog("Obtenemos inputStream");
			//is = client.retrieveFileStream(ftpFilePath.concat(ftpFileName));
			//byte[] bytes = IOUtils.toByteArray(is);
			
			outSt = new ByteArrayOutputStream();
			Utiles.log.debugLog("Obtenemos el byteOutputStream a traves del retrieveFile");
			boolean retreivedFileOk = client.retrieveFile(ftpFilePath.concat(ftpFileName), outSt);
			Utiles.log.debugLog("Cerramos el outputStream");
			outSt.close();			
			Utiles.log.debugLog("Convertimos el byteOutputStream a un inputStream");
			is = new ByteArrayInputStream(outSt.toByteArray());
			
			Utiles.log.debugLog("Escribimos el fichero obtenido del ftp");
			HashMap<String, InputStream> filesToWrite = new HashMap<String, InputStream>();
			filesToWrite.put(ftpFileNameWithExt, is);
			String destPath = fuDestFile.writeFilesISAfterLoad(filesToWrite);
			Utiles.log.debugLog("Fichero escrito en la ruta:"+destPath);
			
			//FIXME Crear funcion para cumplir todos los casos (ftp-ftp, local- ftp, local-local, ftp-local)
			if (Utiles.log.isDebugLevel()){
				File f = fuDestFile.getFileByNameAfterLoad(FilenameUtils.getName(ftpFileName));
				Utiles.log.debugLog("Se han guardado "+f.length()+" bytes");
			}
			
			if(retreivedFileOk){
				Utiles.log.debugLog("Procedemos a borrar el fichero del ftp al recibir la respuesta OK ="+retreivedFileOk);
				if(!client.deleteFile(ftpFilePath.concat(ftpFileName))){
					throw new IOException("Error al intentar borrar el archivo "+ftpFileName);
				}
			}else{
				ret = false;
			}	
			
//			if(client.completePendingCommand()){
//				if(!client.deleteFile(ftpFilePath.concat(ftpFileName))){
//					throw new IOException("Error al intentar borrar el archivo "+ftpFileName);
//				}
//			}else{
//				ret = false;
//			}
			Utiles.log.debugLog("Realizamos logOut del FTP");
			client.logout();
			
			Utiles.log.debugLog("Fin getFileFromFTPPathToFileUtilitiesAfterLoad");
			
			return ret;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiException e) {
			throw new IOException(e.getMessage());
		} catch (RdhiDAOException e) {
			throw new IOException(e.getMessage());
		}catch(Exception e) {
			throw new IOException(e.getMessage());
		}catch (Throwable t){
			throw new IOException(t.getMessage());
		}finally{
			if(is != null){
				Utiles.log.debugLog("Cerramos el inputStream");
				is.close();
			}
//			if(outSt !=null){
//				Utiles.log.debugLog("Cerramos el outputStream");
//				outSt.close();
//			}
			if(client!= null && client.isConnected()){
				Utiles.log.debugLog("Desconectamos del FTP");
				client.disconnect();
			}
		}
	}
}
