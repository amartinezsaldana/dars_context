package sigma.core.mgr;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Vector;

import org.apache.commons.io.FileExistsException;

import es.dars.sigma.lecrim.managers.LecrimResponseManager;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import files.local.LocalFileUtilities;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.PathConstants;

public class LecFilePathMgr {

		/**
		 * Método para mover los ficheros al directorio de procesados correspondiente en funcion de la información contenido en el
		 * objeto pItems
		 * @param srcPath
		 * @param pItems
		 * @throws RdhiManagerException
		 */
		public synchronized void moveXmlToProcessedDir(String srcPath, PathItem pItems) throws RdhiManagerException
		{
			Utiles.log.infoLog("Moviendo xml al directorio de procesados");
			Vector<File> vFile = new Vector<File>();	
			FileUtilities fileUtil = new FileUtilities();
			try {
				
				vFile.add(fileUtil.getFileByPath(srcPath));
				String path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_LEC_REC_PROCESADOS, vFile, pItems);
				
				//Actualizamos la localizacion del fichero
				//ResponsesWithControlMgr responses = new ResponsesWithControlMgr();
				LecrimResponseManager responses = new LecrimResponseManager();
				responses.updateFilePath(srcPath, path);
				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
				Utiles.log.infoLog(srcPath+" movido correctamente al directorio de procesados.");

			} catch (FileNotFoundException ex) {
				//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
				Utiles.log.infoErrorLog("Invalid file path: " +ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			} catch (FileExistsException ex) {
				//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados, el fichero existe" +ex.getMessage());
				File f = vFile.get(0);
				try {
					LocalFileUtilities.deleteLocalFileByFile(f);
				} catch (IOException e) {
					Utiles.log.infoErrorLog("Error al mover " + srcPath + " al directorio de procesados correspondiente en función de la información contenido en el objeto pItems: " + e.getMessage());
					//No incluimos excepcion porque debe salir con una manager de todos modos
				}
				
				throw new RdhiManagerException(ex.getMessage());
			} catch (IOException ex) {
				//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados: " + ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			} catch (Exception ex) {
				Utiles.log.infoErrorLog("Error al mover" + srcPath+ " al directorio de procesados correspondiente en funcion de la información contenido en el objeto pItems: "+ex.getMessage());
				//Movemos al directorio de xmls erroneos
				moveXmlToErrorDir(srcPath, pItems);
				//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
			}
		}
		/**
		 * Método para mover los ficheros al directorio de procesados correspondiente en funcion de la información contenido en el
		 * objeto pItems recibiendo el path type por parametro
		 * 
		 * 0003246: SIGMA-CNP: Bucle de generación de errores en rdhiReceptionControlModule
		 * @param srcPath
		 * @param pItems
		 * @param pathConstant
		 * @throws RdhiManagerException
		 */
		public synchronized void moveXmlToProcessedDir(String srcPath, PathItem pItems, int pathConstant) throws RdhiManagerException
		{
			Utiles.log.infoLog("Moviendo xml al directorio de procesados");
			Vector<File> vFile = new Vector<File>();	
			FileUtilities fileUtil = new FileUtilities();
			try {
				
				vFile.add(fileUtil.getFileByPath(srcPath));
				String path = fileUtil.moveFilesToPathByPathType(pathConstant, vFile, pItems);
				
				//Actualizamos la localizacion del fichero
				LecrimResponseManager responses = new LecrimResponseManager();
				responses.updateFilePath(srcPath, path);
				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
				Utiles.log.infoLog(srcPath+" movido correctamente al directorio de procesados.");

			} catch (FileNotFoundException ex) {
				//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
				Utiles.log.infoErrorLog("Invalid file path: "+ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			} catch (FileExistsException ex) {
				//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados, el fichero existe: "+ex.getMessage());
				File f = vFile.get(0);
				try {
					fileUtil.deleteLocalFile(f.getPath(),f.getName());
				} catch (IOException e) {
					Utiles.log.infoErrorLog("Error de tipo IOException: "+e.getMessage());
					//No incluimos excepcion porque debe salir con una manager de todos modos
				}
				
				throw new RdhiManagerException(ex.getMessage());
			} catch (IOException ex) {
				//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
				Utiles.log.infoErrorLog("Error de tipo IOException: " + ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			} catch (Exception ex) {
				Utiles.log.infoErrorLog("Error al mover "+ srcPath + " al directorio de procesados correspondiente en funcion de la información contenido en "+pItems+ " recibiendo " +pathConstant+ " por parametro: "+ex.getMessage());
				//Movemos al directorio de xmls erroneos
				moveXmlToErrorDir(srcPath, pItems);
				//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
			}
		}
		
		
		//TODO IMPLEMENTACION PENDIENTE OMVS LECRIM
		
//		/**
//		 * Método para mover un fichero zip recibido al directorio de procesados.
//		 * @param srcPath
//		 * @param pItems
//		 * @return
//		 * @throws RdhiManagerException
//		 */
//		public synchronized String moveZipToProcessedDir(String srcPath, PathItem pItems) throws RdhiManagerException
//		{
//			Utiles.log.infoLog("Moviendo Zip al directorio de procesados");
//			Vector<File> vFile = new Vector<File>();	
//			FileUtilities fileUtil = new FileUtilities();
//			String path = "";
//			try {
//				
//				vFile.add(fileUtil.getFileByPath(srcPath));
//				path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_HIA_REC_PROCESADOS, vFile, pItems);
//				
//				//Actualizamos la localizacion del fichero
//				//ResponsesWithControlMgr responses = new ResponsesWithControlMgr();
//				LecrimResponseManager responses = new LecrimResponseManager();
//				responses.updateZipFilePath(srcPath, path);
//				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
//				Utiles.log.infoLog(srcPath+" movido correctamente al directorio de procesados.");
//
//			} catch (FileNotFoundException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (FileExistsException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados, el fichero existe");
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				File f = vFile.get(0);
//				try {
//					fileUtil.deleteLocalFile(f.getPath(),f.getName());
//				} catch (IOException e) {
//					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//					//No incluimos excepcion porque debe salir con una manager de todos modos
//				}
//				
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (IOException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados");
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (Exception ex) {
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				//Movemos al directorio de erroneos
//				moveXmlToErrorDir(srcPath, pItems);
//				//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
//			}
//			return path;
//		}
		
		
		//TODO IMPLEMENTACION OMVS LECRIM
		
//		/**
//		 * Método para mover un fichero zip recibido al directorio de procesados.
//		 * @param srcPath
//		 * @param pItems
//		 * @return
//		 * @throws RdhiManagerException
//		 */
//		public synchronized String moveFileToRejectedDir(String srcPath, PathItem pItems) throws RdhiManagerException
//		{
//			Utiles.log.infoLog("Moviendo Zip al directorio de rechazados OMV");
//			Vector<File> vFile = new Vector<File>();	
//			FileUtilities fileUtil = new FileUtilities();
//			String path = "";
//			try {
//				
//				vFile.add(fileUtil.getFileByPath(srcPath));
//				path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_HIA_REC_RECHAZADOS_OMV, vFile, pItems);
//				//Actualizamos la localizacion del fichero
//				//ResponsesWithControlMgr responses = new ResponsesWithControlMgr();
//				LecrimResponseManager responses = new LecrimResponseManager();
//				responses.updateZipFilePath(srcPath, path);
//				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
//				Utiles.log.infoLog(srcPath+" movido correctamente al directorio de rechazados OMV.");
//
//			} catch (FileNotFoundException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (FileExistsException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de rechazados OMV, el fichero existe");
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				File f = vFile.get(0);
//				try {
//					fileUtil.deleteLocalFile(f.getPath(),f.getName());
//				} catch (IOException e) {
//					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//					//No incluimos excepcion porque debe salir con una manager de todos modos
//				}
//				
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (IOException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de rechazados OMV");
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (Exception ex) {
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				//Movemos al directorio de erroneos
//				moveXmlToErrorDir(srcPath, pItems);
//				//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
//			}
//			return path;
//		}
//		/**
//		 * Método para mover un fichero zip recibido a la carpeta de procesados almacenandolo en BBDD como adjunto de la petición.
//		 * @param srcPath
//		 * @param pItems
//		 * @return
//		 * @throws RdhiManagerException
//		 */
//		public synchronized String moveAttachZipToDir(String srcPath, PathItem pItems) throws RdhiManagerException
//		{
//			Utiles.log.infoLog("Moviendo Zip como adjunto al directorio de procesados");
//			Vector<File> vFile = new Vector<File>();	
//			FileUtilities fileUtil = new FileUtilities();
//			String path= "";
//			try {
//				
//				vFile.add(fileUtil.getFileByPath(srcPath));
//				/*La firma se debe mover a la vez*/
//				path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_LEC_REC_PROCESADOS, vFile, pItems);
//				
//				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
//				Utiles.log.infoLog(srcPath+" movido correctamente al directorio de procesados.");
//
//			} catch (FileNotFoundException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (FileExistsException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados, el fichero existe");
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				File f = vFile.get(0);
//				try {
//					fileUtil.deleteLocalFile(f.getPath(),f.getName());
//				} catch (IOException e) {
//					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//					//No incluimos excepcion porque debe salir con una manager de todos modos
//				}
//				
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (IOException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados");
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (Exception ex) {
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				//Movemos al directorio de erroneos
//				moveXmlToErrorDir(srcPath, pItems);
//				//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
//			}
//			
//			return path;
//		}
		
		/**
		 * Método para mover los ficheros al directorio de error
		 * 
		 * @param srcPath
		 * @param pItems
		 * @throws RdhiManagerException
		 */
		public synchronized void moveXmlToErrorDir(String srcPath, PathItem pItems) throws RdhiManagerException
		{
			Utiles.log.infoLog("Moviendo xml al directorio de error");
			Vector<File> vFile = new Vector<File>();
			
			try {
				FileUtilities fileUtil = new FileUtilities();
				vFile.add(fileUtil.getFileByPath(srcPath));
				
				//0003246: SIGMA-CNP: Bucle de generación de errores en rdhiReceptionControlModule
				//cuando el fichero ya existe, entra en bucle por lo que hay se hace un nuevo nivel de carpetas
				String timeStamp = Utiles.formatDateToMil(Calendar.getInstance().getTime());
				pItems.setTimeStamp(timeStamp);
				
				String path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_LEC_REC_ERROR, vFile, pItems);

				//Actualizamos la localizacion del fichero
				//ResponsesWithControlMgr responses = new ResponsesWithControlMgr();
				LecrimResponseManager responses = new LecrimResponseManager();
				responses.updateFilePath(srcPath, path);
				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
				Utiles.log.infoLog(srcPath+" movido correctamente al directorio de error");			
				
			} catch (FileNotFoundException ex) {
				Utiles.log.infoErrorLog("Invalid file path: "+ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			} catch (IOException ex) {
				Utiles.log.infoErrorLog("Error de tipo IOException: " + ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			} catch (Exception ex) {
				Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de error: " + ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			}
		}
		
		
		
		/**
		 * Método para mover los ficheros al directorio de error sin actualizar la bd
		 * @param srcPath
		 * @param pItems
		 * @throws RdhiManagerException
		 */
		public synchronized void moveXmlToErrorDirWithoutBDUpdate(String srcPath) throws RdhiManagerException
		{
			Utiles.log.infoLog("Moviendo xml al directorio de error");
			Vector<File> vFile = new Vector<File>();
			
			try {			
				FileUtilities fileUtil = new FileUtilities();
				vFile.add(fileUtil.getFileByPath(srcPath));
				PathItem pi = new PathItem();
				//0003246: SIGMA-CNP: Bucle de generación de errores en rdhiReceptionControlModule
				//cuando el fichero ya existe, entra en bucle por lo que hay se hace un nuevo nivel de carpetas
				String timeStamp = Utiles.formatDateToMil(Calendar.getInstance().getTime());
				pi.setTimeStamp(timeStamp);				
				String path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_LEC_REC_ERROR, vFile, pi);
				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
				Utiles.log.infoLog(srcPath+" movido correctamente al directorio de error");			
				
			} catch (FileNotFoundException ex) {
				Utiles.log.infoErrorLog("Invalid file path: "+ ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			} catch (IOException ex) {
				Utiles.log.infoErrorLog("Error de tipo IOException: " + ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			} catch (Exception ex) {
				Utiles.log.infoErrorLog("Error al mover " + srcPath + " al directorio de error sin actualizar la bd: "+ ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());
			}
		}
		
		/**
		 * Método encargado de mover ficheros al directorio pendiente de resultado.
		 * @param srcPath
		 * @param pItems
		 * @throws RdhiManagerException
		 */
		public synchronized void moveXmlToPendingResultsDir(String srcPath, PathItem pItems) throws RdhiManagerException
		{
			Utiles.log.infoLog("Moviendo xml al directorio de PteResultado");
			Vector<File> vFile = new Vector<File>();
			
			try {
				FileUtilities fileUtil = new FileUtilities();
				vFile.add(fileUtil.getFileByPath(srcPath));
				
				String path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_LEC_REC_PTE_RESULTADO, vFile, pItems);
				
				//Actualizamos la localizacion del fichero
				LecrimResponseManager responses = new LecrimResponseManager();
				responses.updateFilePath(srcPath, path);
				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
				Utiles.log.infoLog(srcPath+" movido correctamente al directorio de pendientes de resultado");
				
			} catch (FileNotFoundException ex) {
				//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
				Utiles.log.infoErrorLog("Invalid file path: "+ ex.getMessage());
				throw new RdhiManagerException(ex.getMessage());		
			} catch (IOException ex) {
				Utiles.log.infoLog("Error moviendo "+srcPath+" al directorio de pendiente de resultados :" + ex.getMessage());
				//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
				throw new RdhiManagerException(ex.getMessage());
			} catch (Exception ex) {
				Utiles.log.infoErrorLog("Error al mover " + srcPath + " al directorio pendiente de resultado: "+ ex.getMessage());
				//Movemos al directorio de xmls erroneos
				moveXmlToErrorDir(srcPath, pItems);
				//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
			}
		}
		
		//TODO  FIXME PENDIENTE IMPLEMENTACION OMV LECRIM
//		/**
//		 * Método para mover un fichero zip recibido a la carpeta de procesados almacenandolo en BBDD como adjunto de la petición.
//		 * @param srcPath
//		 * @param pItems
//		 * @return
//		 * @throws RdhiManagerException
//		 */
//		public synchronized String moveSignatureFileToDir(PathItem pItems,File signFile) throws RdhiManagerException
//		{
//			Utiles.log.infoLog("Moviendo firma al directorio de firmas");
//			Vector<File> vFile = new Vector<File>();	
//			FileUtilities fileUtil = new FileUtilities();
//			String path= "";
//			try {
//				
//				/*La firma se debe mover a la vez*/
//				vFile.add(signFile);			
//				path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_HIA_REC_FIRMAS_OMV, vFile, pItems);
//				
//				//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
//				Utiles.log.infoLog(signFile.getAbsolutePath()+" movido correctamente al directorio de firmas.");
//
//			} catch (FileNotFoundException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (FileExistsException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.log.infoErrorLog("Error moviendo "+signFile.getAbsolutePath()+" al directorio de firmas, el fichero existe");
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				File f = vFile.get(0);
//				try {
//					fileUtil.deleteLocalFile(f.getPath(),f.getName());
//				} catch (IOException e) {
//					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//					//No incluimos excepcion porque debe salir con una manager de todos modos
//				}
//				
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (IOException ex) {
//				//No intentamos mover al directorio de erroneos por el tipo de excepcion
//				Utiles.log.infoErrorLog("Error moviendo "+signFile.getAbsolutePath()+" al directorio de firmas");
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			} catch (Exception ex) {
//				Utiles.logError.errorLog(this.getClass(), ex.getMessage(), ex);
//				//Movemos al directorio de erroneos
//				moveXmlToErrorDir(signFile.getAbsolutePath(), pItems);
//				//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
//			}
//			
//			return path;
//		}
	
		//TODO revisar si se puede mejorar la funcion
		/**
		 * Método para recuperar la extension de tipo de fichero XML a partir del nombre del mismo.
		 * @param rspfileName
		 * @return
		 * @throws Exception
		 */
		public static String getXmlTypeFromFile(File rspfileName) throws Exception{
			
			try {
				String xmlType = rspfileName.getName().substring(rspfileName.getName().lastIndexOf("_"),rspfileName.getName().lastIndexOf("."))+"."+Constants.XML_EXTENSION;
				return xmlType;
			}catch(Exception e) {
				Utiles.log.infoErrorLog("Error al recuperar la extensión de tipo de fichero XML a partir de " + rspfileName + " : " + e.getMessage());
				throw e;
			}
		}		
}
