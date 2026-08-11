package utilities.fileTools.ftp;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Vector;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPSClient;
import org.apache.commons.net.util.TrustManagerUtils;

import utilities.Utiles;
import utilities.fileTools.cspFtpItem;
import utilities.fileTools.local.LocalFileUtilities;

public class FtpFileUtilities {

	/***************************************/
	/***********Metodos privados************/
	/***************************************/

	/**
	 * Clase que nos inicializar� el cliente con el que nos conectaremos a un ftp.
	 * 
	 * NOTA: siempre tendremos que cerrar la conexion
	 * 
	 * @param cfi Datos necesarios para la conexion
	 * @return cliente ya conectado al Ftp
	 * @throws IOException cuando no se pueda realizar la conexion
	 */
	private static FTPClient getFtpClientByCspFtpItem(cspFtpItem cfi) throws IOException{
		try {
			FTPClient client = new FTPClient();


			if(!cfi.getProtocol().isEmpty() && cfi.getProtocol().equals("ftps")){
				FTPSClient ftps;
				ftps = new FTPSClient(true);
				ftps.setTrustManager(TrustManagerUtils.getAcceptAllTrustManager());
				client = ftps;
			}

			if(!"".equals(cfi.getPort())){
				client.connect(cfi.getUrl(),Integer.parseInt(cfi.getPort()));
			}else{
				client.connect(cfi.getUrl());
			}


			client.login(cfi.getUser(),cfi.getPass());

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
	 * Funcion que nos creara una ruta donde dejaremos los ficheros de la tarea
	 * 
	 * @param client cliente ftp ya conectado donde crearemos la carpeta a partir de la carpeta en la que nos encontremos
	 * @param sPath ruta que queremos crear
	 * 
	 * @throws IOException si hubo algun problema durante la creacion de la ruta
	 */
	private static void createFtpPath(FTPClient client,String sPath) throws IOException{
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
					fullPath+=part;
					client.makeDirectory(fullPath);
					fullPath+="/";
				}
			}
		}
	}

	/***************************************/
	/***********Metodos publicos************/
	/***************************************/

	/*****************PUT*******************/
	/**Metodos de movimiento de ficheros**/


	/**
	 * Metodo que nos movera los archivos de vfFiles a el ftp descrito en cfi.
	 * 
	 * @param vfFiles vector con todos los File que queremos enviar
	 * @param cfi Datos necesarios para la conexion
	 * 
	 * @throws IOException en caso de que ocurra cualquier problema durante el movimiento de los ficheros.
	 */
	public static void moveFileToFTPPath(Vector<File> vfFiles,cspFtpItem cfi) throws IOException {
		InputStream fis=null;
		FTPClient client = null;
		String finalFileName = null;
		String originalFileName = null;
		String ext = null;
		
		try {

			Utiles.log.debugLog(" -- intentamos enviar a ftp "+cfi.getCsp());

			client = getFtpClientByCspFtpItem(cfi);
			/* Es necesario indicar el tipo de archivo que procesaremos para subir al FTP para evitar ficheros zips corruptos */
			client.setFileType(FTPClient.BINARY_FILE_TYPE);
			Utiles.log.debugLog(" -- conexion creada correctamente url:"+cfi.getUrl()+"--user:"+cfi.getUser()+"--pass:"+cfi.getPass()+"--isConected:"+client.isConnected());
			createFtpPath(client,cfi.getFtpPath());
			Utiles.log.debugLog(" -- ruta creada "+cfi.getFtpPath());
			for(File fFile : vfFiles) {	
				Utiles.log.debugLog("Procedemos a crear el fichero el inputStream: "+ fFile.getAbsolutePath());
				fis = new FileInputStream(fFile);
				Utiles.log.debugLog("Fichero creado: "+ fFile.getAbsolutePath());
				
				finalFileName = FilenameUtils.getName(fFile.getName());
				Utiles.log.debugLog("Comprobamos si la operadora tiene habilitado el env�o de ficheros temporales");
				if(cfi.getAllowTempName()){
					if(!cfi.getTempNameExt().isEmpty()){
						Utiles.log.debugLog("Obtenemos el tipo de extensi�n para ficheros temporales de la operadora");
						ext = cfi.getTempNameExt();
						Utiles.log.debugLog("Renombramos el fichero con la extensión: "+ext);
						originalFileName = finalFileName;
						finalFileName += ext;
					}
				}
				
				if(client.storeFile(cfi.getFtpPath()+finalFileName, fis)){
					Utiles.log.debugLog("Procedemos a cerrar el inputStream: "+ fFile.getAbsolutePath());
					fis.close();
					fis = null;
					Utiles.log.debugLog("InputStream cerrado: "+ fFile.getAbsolutePath());
					
					if(cfi.getAllowTempName()){
						Utiles.log.debugLog("Procedemos a renombrar el fichero con su nombre original: "+originalFileName);
						client.rename(cfi.getFtpPath()+finalFileName, cfi.getFtpPath()+originalFileName);

					}
					
					Utiles.log.debugLog(" -- Se va a proceder a borrar el archivo : " + fFile.getAbsolutePath());
					LocalFileUtilities.deleteLocalFileByFile(fFile);
					Utiles.log.debugLog(" -- " + fFile.getAbsolutePath() + " borrado");
				}else{
					fis.close();
					fis = null;
					Utiles.logError.errorLog(FtpFileUtilities.class, "Error al subir el archivo:"+client.getReplyString(), new Exception());
				}
			}
		}catch (IOException e) {
			Utiles.log.debugLog("Se ha producido un error al mover ficheros al FTP: "+e.getLocalizedMessage());
			Utiles.log.debugLog("Se ha producido un error al mover ficheros al FTP: "+e.getMessage());
			throw new IOException(e.getMessage());
		}catch(Exception e){
			Utiles.log.debugLog("Se ha producido un error al mover ficheros al FTP: "+e.getLocalizedMessage());
			Utiles.log.debugLog("Se ha producido un error al mover ficheros al FTP: "+e.getMessage());
			throw new IOException(e.getMessage());
		}finally{
			if(client != null){
				client.logout();
				if(client.isConnected()){
					client.disconnect();
				}
			}
			if(fis != null){
				fis.close();
			}
		}
	}
}
