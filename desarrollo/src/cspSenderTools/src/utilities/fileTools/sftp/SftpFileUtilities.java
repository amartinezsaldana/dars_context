package utilities.fileTools.sftp;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Vector;

import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import utilities.fileTools.cspFtpItem;
import utilities.fileTools.local.LocalFileUtilities;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;

public class SftpFileUtilities {

	/***************************************/
	/***********Metodos privados************/
	/***************************************/
	/**
	 * Clase que nos inicializar� la sesion con el que nos conectaremos a un sftp.
	 * 
	 * NOTA: siempre tendremos que desconectarnos de la sesion
	 * 
	 * @param cfi  Datos necesarios para la conexion
	 * @return sesion ya conectado al sFtp
	 * @throws IOException si ocurre cualquier problema durante la conexion
	 */
	private static Session getSessionByCspFtpItem(cspFtpItem cfi) throws IOException{
		try {
			JSch sshClient = new JSch();
			Session session =  null;
			
			sshClient.setKnownHosts(cfi.getKnownHosts());
			
			
			if(cfi.getPort().equals("")){
				if(cfi.getIsKey()){
					sshClient.addIdentity(cfi.getPass());

					session = sshClient.getSession(cfi.getUser(), cfi.getUrl());
				}else {
					session = sshClient.getSession(cfi.getUser(), cfi.getUrl());

					session.setPassword(cfi.getPass());
				}
			}else{
				if(cfi.getIsKey()){
					sshClient.addIdentity(cfi.getPass());

					session = sshClient.getSession(cfi.getUser(), cfi.getUrl(), Integer.parseInt(cfi.getPort()));
				}else {
					session = sshClient.getSession(cfi.getUser(), cfi.getUrl(), Integer.parseInt(cfi.getPort()));

					session.setPassword(cfi.getPass());
				}
			}
						
			session.connect();

			return session;
		} catch (NumberFormatException e) {
			throw new IOException(e.getMessage()); 
		} catch (Throwable e){
			throw new IOException(e.getMessage()); 
		}
	}
	
	/**
	 * Funcion que nos creara una ruta donde dejaremos los ficheros de la tarea
	 * 
	 * @param session session que tenemos con el sftp
	 * @param sPath ruta que crearemos a partir de donde nos encontremos
	 * @throws IOException si hay cualquier problema en la creacion de la ruta
	 */
	private static void createSFtpPath(Session session,String sPath) throws IOException{
		ChannelSftp sftpChannel = null;
		
		try{
			if(!sPath.isEmpty()){
				sftpChannel = (ChannelSftp) session.openChannel("sftp");
				sftpChannel.connect();
	
				ArrayList<String> alPath = new ArrayList<String>();
				File f = new File (FilenameUtils.getFullPathNoEndSeparator(sPath));
				do{
					
					alPath.add(f.getName());
					f=f.getParentFile();
				}while(f != null);
				
				Collections.reverse(alPath);
	
				for(String part : alPath){
					if(!part.equals("")){
						try {
							sftpChannel.cd( part );
				        }
				        catch ( SftpException e ) {
				        	sftpChannel.mkdir( part );
				        	sftpChannel.cd( part );
				        }
					}
				}
			}
		}catch(Exception e){
			throw new IOException(e.getMessage());
		}finally{
			if (sftpChannel != null) {
				sftpChannel.disconnect();
			}
		}

	}
	
	
	/***************************************/
	/***********Metodos publicos************/
	/***************************************/

	/*****************PUT*******************/
	/**Metodos de movimiento de ficheros**/

	/**
	 * Metodo que nos movera los archivos de vfFiles a el sftp descrito en cfi.
	 * 
	 * @param vfFiles vector con todos los File que queremos enviar
	 * @param cfi Datos necesarios para la conexion
	 * 
	 * @throws IOException en caso de que ocurra cualquier problema durante el movimiento de los ficheros.
	 */
	public static void moveFileToSFTPPath(Vector<File> vfFiles,cspFtpItem cfi) throws IOException {
		InputStream fis=null;
		ChannelSftp sftpChannel = null;
		Session session = null;
		String finalFileName = null;
		String ext = null;
		String originalFileName = null;
		
		try{
			Utiles.log.debugLog("-- Entrada a: moveFileToSFTPPath");
			session = getSessionByCspFtpItem(cfi);
			
			createSFtpPath(session, cfi.getFtpPath());
			Utiles.log.debugLog("-- Ruta en el sftp creada:"+cfi.getFtpPath());
			
			sftpChannel = (ChannelSftp) session.openChannel("sftp");
			sftpChannel.connect();
			Utiles.log.debugLog("-- Conectado al SFTP");
			for(File fFile : vfFiles) {
				
				finalFileName = FilenameUtils.getName(fFile.getName());
				Utiles.log.debugLog("Comprobamos si la operadora tiene habilitado el env�o de ficheros temporales");
				if(cfi.getAllowTempName()){
					if(!cfi.getTempNameExt().isEmpty()){
						Utiles.log.debugLog("Obtenemos el tipo de extensi�n para ficheros temporales de la operadora");
						ext = cfi.getTempNameExt();
						Utiles.log.debugLog("Renombramos el fichero con la extensi�n: "+ext);
						originalFileName = finalFileName;
						finalFileName += ext;
					}
				}
				
				Utiles.log.debugLog("-- Se va a enviar el archivo:"+finalFileName);
				fis = new FileInputStream(fFile);
				sftpChannel.put(fis, cfi.getFtpPath()+finalFileName);
				Utiles.log.debugLog("-- Enviado el archivo:" + finalFileName );
				
				fis.close();
				fis = null;
				Utiles.log.debugLog("-- InputStream cerrado:" + finalFileName );
				
				if(cfi.getAllowTempName()){
					Utiles.log.debugLog("Procedemos a renombrar el fichero con su nombre original: "+originalFileName);
					sftpChannel.rename(cfi.getFtpPath()+finalFileName, cfi.getFtpPath()+originalFileName);

				}
				
				LocalFileUtilities.deleteLocalFileByFile(fFile);
				
				Utiles.log.debugLog("-- Archivo borrado" );
				
			}
		}catch(Exception e){
			throw new IOException(e.getMessage());
		}finally{
			if (sftpChannel != null) {
				sftpChannel.disconnect();
			}
			if(session != null){
				session.disconnect();
			}
			if(fis != null){
				fis.close();
			}
		}
	}
}
