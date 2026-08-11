package utilities.fileTools;

import java.io.File;
import java.io.IOException;
import java.util.Vector;

import org.apache.commons.io.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;

import utilities.Utiles;
import utilities.fileTools.ftp.FtpFileUtilities;
import utilities.fileTools.sftp.SftpFileUtilities;

public class FileUtilities {
	/***************************************/
	/***************Variables***************/
	/***************************************/
	private cspFtpItem cfi = null;
	/***************************************/
	/**************Constructor**************/
	/***************************************/
	
	public FileUtilities(){
		
	}
	
	/***************************************/
	/***********Metodos privados************/
	/***************************************/
	/**
	 * Funcion que nos dira que un cspFtpItem contiene un sftp o no
	 * @param cfi
	 * @return
	 */
	private boolean isSFTP(cspFtpItem cfi){
		if(cfi.getProtocol().equals("sftp")){
			return true;
		}
		return false;
	}
	
	/***************************************/
	/***********Metodos publicos************/
	/***************************************/
	
	/***************************/
	/**********Loaders**********/
	/***************************/
	/**
	 * funcion que nos cargara el cspFtpItem que utilizaremos en las funciones afterLoad
	 * @param jsoCfi
	 * @throws JSONException
	 */
	public void loadCspFtpItem(JSONObject jsoCfi) throws JSONException{
		cfi = new cspFtpItem(jsoCfi);
	}
	/**
	 * funcion que nos cargara el cspFtpItem que utilizaremos en las funciones afterLoad
	 * @param cfi
	 */
	public void loadCspFtpItem(cspFtpItem cfi){
		this.cfi = cfi;
	}
	
	/***************************/
	/***Acciones de ficheros****/
	/***************************/
	/**************/
	/**Movimiento**/
	/**************/
	/**
	 * Funcion que nos movera los ficheros al cspFtpItem que hayamos cargado previamente
	 * Sera necesario llamar previamente a los metodos de load para cargar el cspFtpItem
	 * @param vfFiles
	 * @return
	 */
	public boolean moveFilesAfterLoad(Vector<File> vfFiles) {
		try{
			if(cfi == null){
				throw new Exception("moveFilesAfterLoad -- Datos no cargados");
			}
			if(isSFTP(cfi)){/*Si se trata de un SFTP*/
				SftpFileUtilities.moveFileToSFTPPath(vfFiles,cfi);
			}else{/*Si se trata de un FTP o un FTPS*/
				FtpFileUtilities.moveFileToFTPPath(vfFiles, cfi);
			}
		}catch(Exception e){
			Utiles.logError.errorLog(FileUtilities.class,"Error al mover ficheros: "+ e.getMessage(), e);
			return false;
		}
		return true;
	}
	
	/***************************/
	/****Acciones de nombres****/
	/***************************/
	/**
	 * funcion que nos indicara que cspFtpItem tendremos que utilizar de un vector, dependiendo del nombre del fichero.
	 * @param fileName
	 * @param vcfi
	 * @return
	 */
	public cspFtpItem getCspFtpItemFromFileName(String fileName, Vector<cspFtpItem> vcfi){
		
		for(int i= 0;i < vcfi.size();i++){
			if(fileName.contains(vcfi.get(i).getCsp()+"/")){
				return vcfi.get(i);
			}
		}
		return null;
		
	}
	
	/***************************/
	/**Acciones de directorios**/
	/***************************/
	/**************/
	/****Borrado***/
	/**************/
	/**
	 * Funcion que eliminara un directorio si esta vacio.
	 * 
	 * @param file archivo a eliminar
	 * @throws IOException si ocurre cualquier problema al borrar el archivo
	 */
	public void deleteEmptyDirectory(File dir) throws IOException{
//		File file = new File(dirPath);

		if(dir.isDirectory()){
			if(dir.list().length == 0){
				FileUtils.forceDelete(dir);
			}
		}
	}
	
}
