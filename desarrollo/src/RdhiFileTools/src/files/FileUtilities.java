package files;

import hibernateBeans.InfoPathBean;
import hibernateBeans.ReceptionMcSourcesBean;
import hibernateDaos.InfoPathDAO;
import hibernateDaos.ReceptionMcSourcesDAO;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.FileExistsException;
import org.apache.commons.net.ftp.FTPFileFilter;

import utilities.FiltroRDHI;
import utilities.Utiles;
import utilities.constants.PathConstants;
import exceptions.IoFileAlreadyExistsException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiSQLConnectionException;
import files.ftp.FtpUtilities;
import files.local.LocalFileUtilities;
import files.Pair;

public class FileUtilities {
	/***************************************/
	/***************Variables***************/
	/***************************************/
	private InfoPathBean ipb = null;
	/***************************************/
	/**************Constructor**************/
	/***************************************/
	
	public FileUtilities(){
		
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
	public InfoPathBean getInfoPathBeanByPathType(int cPathType) throws RdhiSQLConnectionException,RdhiDAOException{
		InfoPathDAO ipd = new InfoPathDAO();
		InfoPathBean ipb;
		Vector<FiltroRDHI> filtros = new Vector<FiltroRDHI>();
		
		FiltroRDHI f = new FiltroRDHI("PATH_TYPE_ID", cPathType);
		filtros.add(f);
		
		ipb = (InfoPathBean) ipd.getBeanObject(0, filtros);
		
		return ipb;		
	}
	
	/**
	 * 
	 * @param cPathType
	 * @return
	 * @throws RdhiDAOException 
	 */
	private InfoPathBean getInfoPathBeanByInfoPathId(int ipId) throws RdhiDAOException{
		InfoPathDAO ipd = new InfoPathDAO();
		InfoPathBean ipb;
		Vector<FiltroRDHI> filtros = new Vector<FiltroRDHI>();
		
		FiltroRDHI f = new FiltroRDHI("INFO_PATH_ID", ipId);
		filtros.add(f);
		
		ipb = (InfoPathBean) ipd.getBeanObject(0, filtros);
		
		return ipb;		
	}
	
	/**Aplicacion de cambios de ruta**/
	
	/**
	 * 
	 * @param ipb
	 * @param pi
	 * @return
	 */
	private InfoPathBean applyPathItems(InfoPathBean ipb, PathItem pi){
		
		if(pi != null){
			String path = ipb.getPATH_STRING();
			
			if(pi.getYear() != null){
				path=path.replace(PathConstants.PI_YEAR,pi.getYear());
			}
			if(pi.getCsp() != null){
				path=path.replace(PathConstants.PI_CSP,pi.getCsp());
			}
			if(pi.getIdWarrant() != null){
				path=path.replace(PathConstants.PI_ID_WARRANT,pi.getIdWarrant());
			}
			if(pi.getReqNum() != null){
				path=path.replace(PathConstants.PI_REQ_NUMBER,pi.getReqNum());
			}
			if(pi.getDate() != null){
				path=path.replace(PathConstants.PI_DATE,pi.getDate());
			}
			if(pi.getMonth()!=null){
				path=path.replace(PathConstants.PI_MONTH,pi.getMonth());
			}
			if(pi.getCodGrupo() != null){
				path=path.replace(PathConstants.PI_COG_GRUPO,pi.getCodGrupo());
			}
			if(pi.getLe() != null){
				path=path.replace(PathConstants.PI_LE,pi.getLe());
			}
			if(pi.getDvdId() != null){
				path=path.replace(PathConstants.PI_DVD,pi.getDvdId());
			}
			if(pi.getDiligenciaPrevia() != null){
				path=path.replace(PathConstants.PI_DILIGENCIAPREVIA,pi.getDiligenciaPrevia());
			}
			if(pi.getMandamiento() != null){
				path=path.replace(PathConstants.PI_MANDAMIENTO,pi.getMandamiento());
			}
			if(pi.getSolicitud() != null){
				path=path.replace(PathConstants.PI_SOLICITUD,pi.getSolicitud());
			}
			if(pi.getRespuesta() != null) {
				path=path.replace(PathConstants.PI_RESPUESTA,pi.getRespuesta());
			}
			if(pi.getDay() != null) {
				path=path.replace(PathConstants.PI_DAY,pi.getDay());
			}
			if(pi.getId() != null) {
				path=path.replace(PathConstants.PI_ID,pi.getId());
			}
			if(pi.getLeaRoot() != null) {
				path=path.replace(PathConstants.PI_LEA_ROOT,pi.getLeaRoot());
			}
			if(pi.getMc() != null) {
				path=path.replace(PathConstants.PI_MC,pi.getMc());
			}
			if(pi.getTimeStamp() != null){
				path=path.replace(PathConstants.PI_TIMESTAMP, pi.getTimeStamp());
			}
			if(pi.getLecNumber() != null) {
				path=path.replace(PathConstants.PI_LEC_NUMBER, pi.getLecNumber());
			}
			if(pi.getIdOficio() != null) {
				path=path.replace(PathConstants.PI_ID_OFICIO, pi.getIdOficio());
			}
			if(pi.getOrganization() != null) {
				path=path.replace(PathConstants.PI_ORGANIZATION, pi.getOrganization());
			}
			ipb.setPATH_STRING(path);
		}
		return ipb;
	}
	
	/**Metodos comunes**/
	
	/**
	 * 
	 * @param cPathType
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 */
	private InfoPathBean basicAtionsFileToPathByPathType(int cPathType,PathItem pi) throws RdhiSQLConnectionException,RdhiDAOException{
		/*Obtenemos el dao del path*/
		InfoPathBean ipb = getInfoPathBeanByPathType(cPathType);
		
		/*Sustituimos en la ruta los items que correspondan*/
		ipb = applyPathItems(ipb,pi);
		
		return ipb;
	}
	
	/**
	 * 
	 * @param cPathType
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 */
	private InfoPathBean basicAtionsFileToPathByInfoPathId(int pathId,PathItem pi) throws RdhiDAOException{
		/*Obtenemos el dao del path*/
		InfoPathBean ipb = getInfoPathBeanByInfoPathId(pathId);
		/*Sustituimos en la ruta los items que correspondan*/
		ipb = applyPathItems(ipb,pi);
		
		return ipb;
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
	public void loadPathByPathType(int cPathType,PathItem pi) throws RdhiSQLConnectionException,RdhiDAOException{
		ipb = basicAtionsFileToPathByPathType(cPathType,pi);
	}
	
	/**
	 * 
	 * @param iInfoPathId
	 * @param pi
	 * @throws RdhiDAOException 
	 */
	public void loadPathByInfoPathId(int iInfoPathId,PathItem pi) throws RdhiDAOException{
		ipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
	}
	
	/**
	 * 
	 * @return
	 * @throws RdhiDAOException
	 */
	public boolean isLoaded() throws RdhiDAOException{
		if(ipb == null){
			return false;
		}else{
			if (ipb.getINFO_PATH_ID() == 0){
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Metodo para consultar la tabla RECEPTION_MC_SOURCES y obtener los ids de las rutas 
	 * desde la que se descargaran los xmls 
	 * 
	 * @return
	 * @throws RdhiDAOException
	 */
	public Vector<ReceptionMcSourcesBean> loadReceptionMcSources() throws RdhiDAOException{
		Vector<ReceptionMcSourcesBean> recMcList = new Vector<ReceptionMcSourcesBean>();
		
		Utiles.log.debugLog("Obteniendo las rutas para descargar ficheros para el API...");
		ReceptionMcSourcesDAO receptionMcSourcesDAO = new ReceptionMcSourcesDAO();
		recMcList = receptionMcSourcesDAO.getBeans(0);
		
		return recMcList;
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
		InfoPathBean ipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		return ipb.getPATH_STRING();
	}
	/**
	 * 
	 * @param iInfoPathId
	 * @param pi
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getPathByInfoPathId(int iInfoPathId,PathItem pi) throws RdhiDAOException{
		InfoPathBean ipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		return ipb.getPATH_STRING();
	}


	/**
	 * 
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getPathAfterLoad(){
		return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPath(hmFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPath(hmFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPathByInputStream(hmFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPathByInputStream(hmFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPath(hmFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPath(hmFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPathByInputStream(hmFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPathByInputStream(hmFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		if(ipb == null){
			throw new RdhiException("writeFilesAfterLoad -- Datos no cargados");
		}
		Utiles.log.debugLog("Inicio writeFilesAfterLoad...");
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPath(hmFiles,ipb.getPATH_STRING());
			Utiles.log.debugLog("Fin writeFilesAfterLoad");
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPath(hmFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			Utiles.log.debugLog("Fin writeFilesAfterLoad");
			return ipb.getPATH_STRING();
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
		if(ipb == null){
			throw new RdhiException("writeFilesISAfterLoad -- Datos no cargados");
		}
		Utiles.log.debugLog("Inicio de writeFilesISAfterLoad...");
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.writeFilesToLocalPathByInputStream(hmFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.writeFileToFTPPathByInputStream(hmFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
		}
	}
	
	public String createEmptyFileAfterLoad(String fileName) throws RdhiException, IoFileAlreadyExistsException, IOException{
		if(ipb == null){
			throw new RdhiException("createEmptyFileAfterLoad -- Datos no cargados");
		}
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.createEmptyLocalFileAfterLoad(fileName,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			/*FIXME: para los ftp no se lanza IoFileAlreadyExistsException, habria que lanzarlo*/
			FtpUtilities.createEmptyFTPFileAfterLoad(fileName, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.moveFilesToLocalPath(vfFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.moveFileToFTPPath(vfFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.moveFilesToLocalPath(vfFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.moveFileToFTPPath(vfFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		if(ipb == null){
			throw new RdhiException("moveFilesAfterLoad -- Datos no cargados");
		}
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.moveFilesToLocalPath(vfFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.moveFileToFTPPath(vfFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.copyFilesToLocalPath(vfFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.copyFileToFTPPath(vfFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByInfoPathId(iInfoPathId,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.copyFilesToLocalPath(vfFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.copyFileToFTPPath(vfFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		if(ipb == null){
			throw new RdhiException("copyFilesAfterLoad -- Datos no cargados");
		}
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			LocalFileUtilities.copyFilesToLocalPath(vfFiles,ipb.getPATH_STRING());
			return ipb.getPATH_STRING();
		}else{/*Si se trata de un ftp*/
			FtpUtilities.copyFileToFTPPath(vfFiles, ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
			return ipb.getPATH_STRING();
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
		InfoPathBean ipb = basicAtionsFileToPathByPathType(cPathType,pi);
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			
			LocalFileUtilities.copyDirectoryToLocalPath(sourcePath,new File(ipb.getPATH_STRING()));
			return ipb.getPATH_STRING();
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
		if(ipb == null){
			throw new RdhiException("getFileByNameAfterLoad -- Datos no cargados");
		}
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.existLocalFilebyName(ipb.getPATH_STRING(),name);
		}else{/*Si se trata de un ftp*/
			return FtpUtilities.existFTPFilebyName(ipb.getPATH_STRING(), name, ipb.getINFO_FTP_ID());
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
		if(ipb == null){
			throw new RdhiException("getFileByNameAfterLoad -- Datos no cargados");
		}
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.getLocalFilebyName(ipb.getPATH_STRING(),name);
		}else{/*Si se trata de un ftp*/
			//TODOreturn FtpUtilities.getFilesNamesFromFTPPath(ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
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
		if(ipb == null){
			throw new RdhiException("getFileNamesAfterLoad -- Datos no cargados");
		}
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.getFilesNamesFromLocalPath(ipb.getPATH_STRING());
		}else{/*Si se trata de un ftp*/
			return FtpUtilities.getFilesNamesFromFTPPath(ipb.getPATH_STRING(), ipb.getINFO_FTP_ID());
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
		if(ipb == null){
			throw new RdhiException("getFileNamesRecursivityAfterLoad -- Datos no cargados");
		}
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.getFilesNamesRecursivityFromLocalPath(ipb.getPATH_STRING(),"");
		}else{/*Si se trata de un ftp*/
			return FtpUtilities.getFilesNamesRecursivityFromFTPPath(ipb.getPATH_STRING(),"", ipb.getINFO_FTP_ID());
		}
	}
	
	/*Mismo método que el anterior aplicando un filtro*/
	
	public Vector<String> getFileNamesRecursivityAfterLoadWithFilter(FilenameFilter fileNameFilter, FTPFileFilter ftpFileFilter) throws RdhiException, IOException{
		if(ipb == null){
			throw new RdhiException("getFileNamesRecursivityAfterLoadWithFilter -- Datos no cargados");
		}
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			return LocalFileUtilities.getFilesNamesRecursivityFromLocalPathWithFilter(ipb.getPATH_STRING(),"", fileNameFilter);
		}else{/*Si se trata de un ftp*/
			return FtpUtilities.getFilesNamesRecursivityFromFTPPathWithFilter(ipb.getPATH_STRING(),"", ipb.getINFO_FTP_ID(), ftpFileFilter);
		}
	}
	


	public TreeMap<String, FileUtilities> getFileNamesRecursivityToHashMap() throws RdhiException, IOException{
		if(ipb == null){
			throw new RdhiException("getFileNamesRecursivityToHashMap -- Datos no cargados");
		}
		
		Vector<String> listFileNames = new Vector<String>();
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			listFileNames = LocalFileUtilities.getFilesNamesRecursivityFromLocalPath(ipb.getPATH_STRING(),"");
		}else{/*Si se trata de un ftp*/
			listFileNames = FtpUtilities.getFilesNamesRecursivityFromFTPPath(ipb.getPATH_STRING(),"", ipb.getINFO_FTP_ID());
		}
		
		TreeMap<String, FileUtilities> fileList = new TreeMap<String, FileUtilities>();
		for (int i = 0; i < listFileNames.size(); ++i){
			fileList.put(listFileNames.get(i), this);
		}
		
		return fileList;
	}
	
	
	/*Mismo método que el anterior aplicando un filtro*/
	
	public ArrayList<Pair<String, FileUtilities>> getFileNamesRecursivityToHashMapWithFilter(FilenameFilter fileNameFilter, FTPFileFilter ftpFileFilter) throws RdhiException, IOException{
		if(ipb == null){
			throw new RdhiException("getFileNamesRecursivityToHashMap -- Datos no cargados");
		}
		
		Vector<String> listFileNames = new Vector<String>();
		
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			listFileNames = LocalFileUtilities.getFilesNamesRecursivityFromLocalPathWithFilter(ipb.getPATH_STRING(),"", fileNameFilter);
		}else{/*Si se trata de un ftp*/
			listFileNames = FtpUtilities.getFilesNamesRecursivityFromFTPPathWithFilter(ipb.getPATH_STRING(),"", ipb.getINFO_FTP_ID(), ftpFileFilter);
		}
		
		ArrayList<Pair<String, FileUtilities>> listPair = new ArrayList<Pair<String, FileUtilities>>();
		//TreeMap<String, FileUtilities> fileList = new TreeMap<String, FileUtilities>(new FileApiNameComparator());
		for (int i = 0; i < listFileNames.size(); ++i){
			Pair<String, FileUtilities> pair = new Pair<String, FileUtilities>(listFileNames.get(i), this);
			listPair.add(pair);
			//fileList.put(listFileNames.get(i), this);
		}
		
		return listPair;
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
		if(ipb == null){
			throw new RdhiException("deleteFileAfterLoad -- Datos no cargados");
		}
		
		Utiles.log.debugLog("Inicio de deleteFileAfterLoad...");
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			Utiles.log.debugLog("borrado local");
			LocalFileUtilities.deleteLocalFileByPathAndName(ipb.getPATH_STRING(), filename);
		}else{/*Si se trata de un ftp*/
			Utiles.log.debugLog("borrado FTP");
			FtpUtilities.deleteFtpFile(ipb.getPATH_STRING(), filename,ipb.getINFO_FTP_ID());
		}
	}
	
	/****************************/
	/***Movimiento de ficheros***/
	/****************************/
	/**
	 * @throws RdhiException 
	 * @throws IOException 
	 * 
	 */
	public boolean getFileToFileUtilitiesAfterLoad(FileUtilities fuDestFile,String sourceFileName) throws RdhiException, IOException{
		if(ipb == null){
			throw new RdhiException("getFileToFileUtilitiesAfterLoad -- Datos no cargados");
		}
		
		Utiles.log.debugLog("Inicio de getFileToFileUtilitiesAfterLoad...");
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			Utiles.log.debugLog("Descarga local");
			return LocalFileUtilities.getFileFromLocalPathToFileUtilitiesAfterLoad(ipb.getPATH_STRING(), sourceFileName, fuDestFile);
		}else{/*Si se trata de un ftp*/
			Utiles.log.debugLog("Descarga FTP");
			return FtpUtilities.getFileFromFTPPathToFileUtilitiesAfterLoad(ipb.getINFO_FTP_ID(), ipb.getPATH_STRING(), sourceFileName, fuDestFile);
		}
	}
	
	
	/**
	 * Movimiento de ficheros (Solo LECRIM)
	 * 
	 * @param fuDestFile
	 * @param sourceFileName
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 */
	public boolean getLecFileToFileUtilitiesAfterLoad(FileUtilities fuDestFile,String sourceFileName, String fileNameWithExt) throws RdhiException, IOException{
		if(ipb == null){
			throw new RdhiException("getFileToFileUtilitiesAfterLoad -- Datos no cargados");
		}
		
		Utiles.log.debugLog("Inicio de getFileToFileUtilitiesAfterLoad...");
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			Utiles.log.debugLog("Descarga local");
			return LocalFileUtilities.getLecFileFromLocalPathToFileUtilitiesAfterLoad(ipb.getPATH_STRING(), sourceFileName, fileNameWithExt, fuDestFile);
		}else{/*Si se trata de un ftp*/
			Utiles.log.debugLog("Descarga FTP");
			return FtpUtilities.getLecFileFromFTPPathToFileUtilitiesAfterLoad(ipb.getINFO_FTP_ID(), ipb.getPATH_STRING(), sourceFileName, fileNameWithExt, fuDestFile);
		}
	}
	
	
	/********************/
	/***Nombre fichero***/
	/********************/
	
	public void renameFileAfterLoad(String oldFileName, String newFileName) throws RdhiException, IOException{
		if(ipb == null){
			throw new RdhiException("renameFileAfterLoad -- Datos no cargados");
		}
		
		Utiles.log.debugLog("Inicio de renameFileAfterLoad...");
		if(ipb.getINFO_FTP_ID()==0){/*Si se trata de una ruta local*/
			Utiles.log.debugLog("Descarga local");
			LocalFileUtilities.renameFileFromLocalPathToFileUtilitiesAfterLoad(ipb.getPATH_STRING(), oldFileName, newFileName);
		}else{/*Si se trata de un ftp*/
			Utiles.log.debugLog("Descarga FTP");
			//TODO hacer el renombre de ficheros para FTP
		}
	}
	
	
	
	/**
	 * Metodo que devuelve una copia de un InputStream pasado por parametro
	 * 
	 * @param is
	 * @return
	 * @throws Exception
	 */
	public InputStream copyInputStream(InputStream is) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		byte[] buffer = new byte[1024];	
		int len;
		
		try {
			while ((len = is.read(buffer)) > -1 ) {
			    baos.write(buffer, 0, len);
			}
			baos.flush();
			
			return new ByteArrayInputStream(baos.toByteArray()); 
		}
		catch(Exception e) {
			throw e;
		}
	}
	
}
