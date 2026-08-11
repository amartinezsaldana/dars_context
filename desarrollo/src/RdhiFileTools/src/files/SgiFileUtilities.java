package files;

import hibernateBeans.SgiInfoPathBean;
import hibernateDAOs.SgiInfoPathDAO;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.FileExistsException;
import org.apache.commons.io.FileUtils;

import utilities.Utiles;
import utilities.constants.PathConstants;
import utilities.filters.FilterObject;
import exceptions.IoFileAlreadyExistsException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import files.ftp.FtpUtilities;
import files.local.LocalFileUtilities;

/*
 * FIXME pendiente revisar las operaciones con FTP ya que actualmente no deberia ser necesario mover adjuntos de incidencias 
 * fuera del sistema, pero no sabemos que cambio puede ser requerido en un futuro.
 */

public class SgiFileUtilities {
	/***************************************/
	/***************Variables***************/
	/***************************************/
	private SgiInfoPathBean sipb = null;
	/***************************************/
	/**************Constructor**************/
	/***************************************/
	
	public SgiFileUtilities(){
		
	}
	
	/***************************************/
	/***********Metodos privados************/
	/***************************************/
	
	/**Obtencion del bean de path info**/
	
	/**
	 * 
	 * @param cPathType
	 * @return
	 * @throws RdhiDAOException 
	 */
	public SgiInfoPathBean getInfoPathBeanByPathType(int cPathType) throws RdhiDAOException{
		ArrayList <FilterObject> listaFiltros = new ArrayList<FilterObject>();
		SgiInfoPathDAO sipd = new SgiInfoPathDAO();
		SgiInfoPathBean sipb = new SgiInfoPathBean();
		
		FilterObject filtroId = new FilterObject("SGI_PATH_TYPE_ID", String.valueOf(cPathType), "number", FilterObject.IGUAL , ":SGI_PATH_TYPE_ID", sipd.getTabla(), sipd.getAlias(), "", null);
		listaFiltros.add(filtroId);
		
		String query = sipd.getFilterQueryString(sipd.getQuerySelectAllData(), listaFiltros, null, null, null);
		sipb = (SgiInfoPathBean) sipd.selectObjectWithHash(query, sipb);
		
		return sipb;
	}
	
	/**
	 * 
	 * @param cPathType
	 * @return
	 * @throws RdhiDAOException 
	 */
	private SgiInfoPathBean getInfoPathBeanByInfoPathId(int ipId) throws RdhiDAOException{
		ArrayList <FilterObject> listaFiltros = new ArrayList<FilterObject>();
		SgiInfoPathDAO sipd = new SgiInfoPathDAO();
		SgiInfoPathBean sipb = new SgiInfoPathBean();
		
		FilterObject filtroId = new FilterObject("SGI_INFO_PATH_ID", String.valueOf(ipId), "number", FilterObject.IGUAL , ":SGI_INFO_PATH_ID", sipd.getTabla(), sipd.getAlias(), "", null);
		listaFiltros.add(filtroId);
		
		String query = sipd.getFilterQueryString(sipd.getQuerySelectAllData(), listaFiltros, null, null, null);
		sipb = (SgiInfoPathBean) sipd.selectObjectWithHash(query, sipb);
		
		return sipb;		
	}
	
	/**Aplicacion de cambios de ruta**/
	
	/**
	 * 
	 * @param sipb
	 * @param pi
	 * @return
	 */
	private SgiInfoPathBean applyPathItems(SgiInfoPathBean sipb, PathItem pi){
		
		if(pi != null){
			String path = sipb.getSGI_PATH_STRING();
			
			if(pi.getRefNumber() != null){
				path=path.replace(PathConstants.PI_INC_REF_NUMBER,pi.getRefNumber());
			}
			if(pi.getAttachType() != null){
				path=path.replace(PathConstants.PI_INC_ATTACH_TYPE,pi.getAttachType());
			}
			if(pi.getDate() != null){
				path=path.replace(PathConstants.PI_DATE,pi.getDate());
			}
			
			sipb.setSGI_PATH_STRING(path);
		}
		return sipb;
	}
	
	/**Metodos comunes**/
	
	/**
	 * 
	 * @param cPathType
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 */
	private SgiInfoPathBean basicAtionsFileToPathByPathType(int cPathType,PathItem pi) throws RdhiDAOException /*, Exception*/{
		/*Obtenemos el dao del path*/
		SgiInfoPathBean sipb = getInfoPathBeanByPathType(cPathType);
		
		/*Sustituimos en la ruta los items que correspondan*/
		sipb = applyPathItems(sipb,pi);
		
		return sipb;
	}
	
	/**
	 * 
	 * @param cPathType
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 */
	private SgiInfoPathBean basicAtionsFileToPathByInfoPathId(int pathId,PathItem pi) throws RdhiDAOException /*, Exception*/{
		/*Obtenemos el dao del path*/
		SgiInfoPathBean sipb = getInfoPathBeanByInfoPathId(pathId);
		
		/*Sustituimos en la ruta los items que correspondan*/
		sipb = applyPathItems(sipb,pi);
		
		return sipb;
	}
	
	/***************************************/
	/***********Metodos publicos************/
	/***************************************/
	
	/***************************/
	/**********Loaders**********/
	/***************************/
	/**
	 * 
	 * @param cPathType
	 * @param pi
	 * @throws RdhiDAOException 
	 */
	public void loadPathByPathType(int cPathType,PathItem pi) throws RdhiDAOException{
		sipb = basicAtionsFileToPathByPathType(cPathType,pi);
	}
	
	/**
	 * 
	 * @param iInfoPathId
	 * @param pi
	 * @throws RdhiDAOException 
	 */
	public void loadPathByInfoPathId(int iInfoPathId,PathItem pi) throws RdhiDAOException{
		sipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
	}
	
	/**
	 * 
	 * @return
	 * @throws RdhiDAOException
	 */
	public boolean isLoaded() throws RdhiDAOException{
		if(sipb == null){
			return false;
		}else{
			if (sipb.getSGI_INFO_PATH_ID() == 0){
				return false;
			}
		}
		return true;
	}
	
	/***************************/
	/***********Rutas***********/
	/***************************/
	
	/**
	 * 
	 * @param cPathType
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getPathByPathType(int cPathType,PathItem pi) throws RdhiDAOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		return sipb.getSGI_PATH_STRING();
	}
	/**
	 * 
	 * @param iInfoPathId
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getPathByInfoPathId(int iInfoPathId,PathItem pi) throws RdhiDAOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		return sipb.getSGI_PATH_STRING();
	}


	/**
	 * 
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getPathAfterLoad() throws RdhiDAOException{
		return sipb.getSGI_PATH_STRING();
	}


	/***************************/
	/*********Ficheros**********/
	/***************************/
	
	
	/*************/
	/**Escritura**/
	/*************/
	
	/**
	 * 
	 * @param cPathType
	 * @param vfFiles
	 * @param pi
	 * @return
	 * @throws RdhiDAOException 
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public String writeFilesToPathByPathType(int cPathType,HashMap<String,byte[]> hmFiles,PathItem pi) throws RdhiDAOException, RdhiException, IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPath(hmFiles, sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPath(hmFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
		
	}

	/**
	 * 
	 * @param cPathType
	 * @param vfFiles
	 * @param pi
	 * @return
	 * @throws RdhiDAOException 
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public String writeFilesISToPathByPathType(int cPathType,HashMap<String,InputStream> hmFiles,PathItem pi) throws RdhiDAOException, RdhiException, IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPathByInputStream(hmFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPathByInputStream(hmFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
		
	}
	
	/**
	 * 
	 * @param cPathType
	 * @param vfFiles
	 * @param pi
	 * @return
	 * @throws RdhiDAOException 
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public String writeFilesToPathByInfoPathId(int iInfoPathId,HashMap<String,byte[]> hmFiles,PathItem pi) throws RdhiDAOException, RdhiException, IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPath(hmFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPath(hmFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
		
	}
	/**
	 * 
	 * @param cPathType
	 * @param vfFiles
	 * @param pi
	 * @return
	 * @throws RdhiDAOException 
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public String writeFilesISToPathByInfoPathId(int iInfoPathId,HashMap<String,InputStream> hmFiles,PathItem pi) throws RdhiDAOException, RdhiException, IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPathByInputStream(hmFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPathByInputStream(hmFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
		
	}
	/**
	 * Sera necesario llamar previamente a los metodos de load
	 * @param hmFiles
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public String writeFilesAfterLoad(HashMap<String,byte[]> hmFiles) throws RdhiException, IOException{
		if(sipb == null){
			throw new RdhiException("writeFilesAfterLoad -- Datos no cargados");
		}
		Utiles.log.debugLog("Inicio writeFilesAfterLoad...");
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPath(hmFiles,sipb.getSGI_PATH_STRING());
			Utiles.log.debugLog("Fin writeFilesAfterLoad");
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPath(hmFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			Utiles.log.debugLog("Fin writeFilesAfterLoad");
			return sipb.getSGI_PATH_STRING();
		}
	}
	/**
	 * Sera necesario llamar previamente a los metodos de load
	 * @param hmFiles
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public String writeFilesISAfterLoad(HashMap<String,InputStream> hmFiles) throws RdhiException, IOException{
		if(sipb == null){
			throw new RdhiException("writeFilesISAfterLoad -- Datos no cargados");
		}
		Utiles.log.debugLog("Inicio de writeFilesISAfterLoad...");
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPathByInputStream(hmFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPathByInputStream(hmFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
	}
	
	public String createEmptyFileAfterLoad(String fileName) throws RdhiException, IoFileAlreadyExistsException, IOException{
		if(sipb == null){
			throw new RdhiException("createEmptyFileAfterLoad -- Datos no cargados");
		}
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.createEmptyLocalFileAfterLoad(fileName,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			/*FIXME: para los ftp no se lanza IoFileAlreadyExistsException, habria que lanzarlo*/
			FtpUtilities.createEmptyFTPFileAfterLoad(fileName, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
	}
	
	/**************/
	/**Movimiento**/
	/**************/
	/**
	 * 
	 * @param cPathType
	 * @param vfFile
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 * @throws IOException 
	 */
	public String moveFilesToPathByPathType(int cPathType,Vector<File> vfFiles,PathItem pi) throws RdhiDAOException,FileExistsException,IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.moveFilesToLocalPath(vfFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.moveFileToFTPPath(vfFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
	}

	/**
	 * 
	 * @param cPathType
	 * @param vfFile
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 * @throws IOException 
	 */
	public String moveFilesToPathByInfoPathId(int iInfoPathId,Vector<File> vfFiles,PathItem pi) throws RdhiDAOException, IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.moveFilesToLocalPath(vfFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.moveFileToFTPPath(vfFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
	}
	
	/**
	 * Sera necesario llamar previamente a los metodos de load
	 * @param hmFiles
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public String moveFilesAfterLoad(Vector<File> vfFiles) throws RdhiException, IOException{
		if(sipb == null){
			throw new RdhiException("moveFilesAfterLoad -- Datos no cargados");
		}
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.moveFilesToLocalPath(vfFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.moveFileToFTPPath(vfFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
	}
	/*********/
	/**Copia**/
	/*********/
	/**
	 * 
	 * @param cPathType
	 * @param vfFile
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public String copyFilesToPathByPathType(int cPathType,Vector<File> vfFiles,PathItem pi) throws RdhiDAOException, RdhiException, IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.copyFilesToLocalPath(vfFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.copyFileToFTPPath(vfFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
	}
	
	/**
	 * 
	 * @param cPathType
	 * @param vfFile
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public String copyFilesToPathByInfoPathId(int iInfoPathId,Vector<File> vfFiles,PathItem pi) throws RdhiDAOException, RdhiException, IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.copyFilesToLocalPath(vfFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.copyFileToFTPPath(vfFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
	}
	
	/**
	 * Sera necesario llamar previamente a los metodos de load
	 * @param hmFiles
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public String copyFilesAfterLoad(Vector<File> vfFiles) throws RdhiException, IOException{
		if(sipb == null){
			throw new RdhiException("copyFilesAfterLoad -- Datos no cargados");
		}
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.copyFilesToLocalPath(vfFiles,sipb.getSGI_PATH_STRING());
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.copyFileToFTPPath(vfFiles, sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return sipb.getSGI_PATH_STRING();
		}
	}
	
	/**
	 * Metodo para copiar un directorio.
	 * @param cPathType
	 * @param sourcePath Fichero de origen
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public String copyDirectoryToPathByInfoPathType(int cPathType,File sourcePath,PathItem pi) throws RdhiDAOException, RdhiException, IOException{
		SgiInfoPathBean sipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			
			LocalFileUtilities.copyDirectoryToLocalPath(sourcePath,new File(sipb.getSGI_PATH_STRING()));
			return sipb.getSGI_PATH_STRING();
		}else{/*Si se trata de un ftp*/
			//TODO
			return null;
		}
	}
	
	/*************/
	/***Lectura***/
	/*************/
	
	/**
	 * Método para saber si un fichero existe
	 * @param completePath
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public boolean existFileByNameAfterLoad(String name)throws RdhiException, IOException, FileNotFoundException{
		if(sipb == null){
			throw new RdhiException("getFileByNameAfterLoad -- Datos no cargados");
		}
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.existLocalFilebyName(sipb.getSGI_PATH_STRING(),name);
		}else{/*Si se trata de un ftp*/
			return FtpUtilities.existFTPFilebyName(sipb.getSGI_PATH_STRING(), name, sipb.getSGI_INFO_FTP_ID());
		}
	}
	
	/**
	 * Método para obtener el fichero a partir de una ruta
	 * @param completePath
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public File getFileByNameAfterLoad(String name)throws RdhiException, IOException, FileNotFoundException{
		if(sipb == null){
			throw new RdhiException("getFileByNameAfterLoad -- Datos no cargados");
		}
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.getLocalFilebyName(sipb.getSGI_PATH_STRING(),name);
		}else{/*Si se trata de un ftp*/
			//TODOreturn FtpUtilities.getFilesNamesFromFTPPath(sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
			return null;
		}
	}
	
	/**
	 * Método para obtener el fichero de una ruta formada por el path más nombre fichero
	 * @param filePath
	 * @param fileName
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public Vector<String> getFileNamesAfterLoad() throws RdhiException, IOException{
		if(sipb == null){
			throw new RdhiException("getFileNamesAfterLoad -- Datos no cargados");
		}
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.getFilesNamesFromLocalPath(sipb.getSGI_PATH_STRING());
		}else{/*Si se trata de un ftp*/
			return FtpUtilities.getFilesNamesFromFTPPath(sipb.getSGI_PATH_STRING(), sipb.getSGI_INFO_FTP_ID());
		}
	}
	
	/**
	 * Método para obtener el fichero de una ruta formada por el path más nombre fichero
	 * @param filePath
	 * @param fileName
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public Vector<String> getFileNamesRecursivityAfterLoad() throws RdhiException, IOException{
		if(sipb == null){
			throw new RdhiException("getFileNamesRecursivityAfterLoad -- Datos no cargados");
		}
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.getFilesNamesRecursivityFromLocalPath(sipb.getSGI_PATH_STRING(),"");
		}else{/*Si se trata de un ftp*/
			return FtpUtilities.getFilesNamesRecursivityFromFTPPath(sipb.getSGI_PATH_STRING(),"", sipb.getSGI_INFO_FTP_ID());
		}
	}
	
	public TreeMap<String, SgiFileUtilities> getFileNamesRecursivityToHashMap() throws RdhiException, IOException{
		if(sipb == null){
			throw new RdhiException("getFileNamesRecursivityToHashMap -- Datos no cargados");
		}
		
		Vector<String> listFileNames = new Vector<String>();
		
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			listFileNames = LocalFileUtilities.getFilesNamesRecursivityFromLocalPath(sipb.getSGI_PATH_STRING(),"");
		}else{/*Si se trata de un ftp*/
			listFileNames = FtpUtilities.getFilesNamesRecursivityFromFTPPath(sipb.getSGI_PATH_STRING(),"", sipb.getSGI_INFO_FTP_ID());
		}
		
		TreeMap<String, SgiFileUtilities> fileList = new TreeMap<String, SgiFileUtilities>();
		for (int i = 0; i < listFileNames.size(); ++i){
			fileList.put(listFileNames.get(i), this);
		}
		
		return fileList;
	}
	
	
	/**
	 * Método para obtener el fichero de una ruta formada por el path más nombre fichero
	 * @param filePath
	 * @param fileName
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public byte[] getFileContentByPath(String filePath, String fileName)throws RdhiException, IOException, FileNotFoundException{
		
		return LocalFileUtilities.getFileContentByLocalPath(filePath, fileName);
	}
	
	/**
	 * Método para obtener el fichero a partir de una ruta
	 * @param completePath
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public File getFileByPath(String completePath)throws RdhiException, IOException, FileNotFoundException{
		
		return LocalFileUtilities.getFileByLocalPath(completePath);
	}
	
	/*************/
	/***Borrado***/
	/*************/
	/**
	 * 
	 * @param filePath
	 * @param fileName
	 * @return
	 * @throws IOException 
	 */
	public void deleteLocalFile(String filePath, String fileName) throws IOException{
		LocalFileUtilities.deleteLocalFileByPathAndName(filePath, fileName);
	}
	/**
	 * 
	 * @param filename
	 * @throws IOException 
	 * @throws RdhiException 
	 */
	public void deleteFileAfterLoad(String filename) throws IOException, RdhiException{
		if(sipb == null){
			throw new RdhiException("deleteFileAfterLoad -- Datos no cargados");
		}
		
		Utiles.log.debugLog("Inicio de deleteFileAfterLoad...");
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			Utiles.log.debugLog("borrado local");
			LocalFileUtilities.deleteLocalFileByPathAndName(sipb.getSGI_PATH_STRING(), filename);
		}else{/*Si se trata de un ftp*/
			Utiles.log.debugLog("borrado FTP");
			FtpUtilities.deleteFtpFile(sipb.getSGI_PATH_STRING(), filename,sipb.getSGI_INFO_FTP_ID());
		}
	}
	
	/****************************/
	/***Movimiento de ficheros***/
	/****************************/
//	/**
//	 * @throws RdhiException 
//	 * @throws IOException 
//	 * 
//	 */
//	public boolean getFileToFileUtilitiesAfterLoad(SgiFileUtilities fuDestFile,String sourceFileName) throws RdhiException, IOException{
//		if(sipb == null){
//			throw new RdhiException("getFileToFileUtilitiesAfterLoad -- Datos no cargados");
//		}
//		
//		Utiles.log.debugLog("Inicio de getFileToFileUtilitiesAfterLoad...");
//		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
//			Utiles.log.debugLog("Descarga local");
//			return LocalFileUtilities.getFileFromLocalPathToFileUtilitiesAfterLoad(sipb.getSGI_PATH_STRING(), sourceFileName, fuDestFile);
//		}else{/*Si se trata de un ftp*/
//			Utiles.log.debugLog("Descarga FTP");
//			return FtpUtilities.getFileFromFTPPathToFileUtilitiesAfterLoad(sipb.getSGI_INFO_FTP_ID(), sipb.getSGI_PATH_STRING(), sourceFileName, fuDestFile);
//		}
//	}
	
	/********************/
	/***Nombre fichero***/
	/********************/
	
	public void renameFileAfterLoad(String oldFileName, String newFileName) throws RdhiException, IOException{
		if(sipb == null){
			throw new RdhiException("renameFileAfterLoad -- Datos no cargados");
		}
		
		Utiles.log.debugLog("Inicio de renameFileAfterLoad...");
		if(sipb.getSGI_INFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			Utiles.log.debugLog("Descarga local");
			LocalFileUtilities.renameFileFromLocalPathToFileUtilitiesAfterLoad(sipb.getSGI_PATH_STRING(), oldFileName, newFileName);
		}else{/*Si se trata de un ftp*/
			Utiles.log.debugLog("Descarga FTP");
			//TODO hacer el renombre de ficheros para FTP
		}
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
