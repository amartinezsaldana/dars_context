package managers;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import org.apache.commons.io.FileExistsException;

import customBeans.CustomHI1GridViewBean;
import customDaos.CustomHI1GridViewDAO;
import customDaos.CustomHi1RequestsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import hibernateBeans.Hi1RequestsBean;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.HiIntegrationStatesDAO;
import managers.Reception.HiIntegrationStatesMgr;
import managers.Reception.ResponsesApiMgr;
import utilities.Utiles;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;

public class IntegrationMgr extends AbstractMgr {
	public void updateHi1Requests(HiIntegrationStatesDAO hiIntDAO) throws RdhiManagerException{
		int rootReceptionState = 0;
		
		try {
			infoLog("Actualizando estados de la petición de HI1");
			
			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
			customHi1RequestsDAO.setHI1_REQUEST_PK_ID(hiIntDAO.getREQUEST_INTEGRATION_ID());
			//customHi1RequestsDAO.select(null, 0);
			
			String update = customHi1RequestsDAO.updateRequestStatesFromApi(hiIntDAO);
		
			//hi1RequestsDAO.update(null, 0);
			customHi1RequestsDAO.getBeanObject(update, 0);
			
			/* Actualizamos el campo ROOT_RECEPTION_STATE */
			
			//Obtenemos el bean de la peticion
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			String selectRequestBean = customHi1RequestsDAO.getSelectFromRequestPkId(hiIntDAO.getREQUEST_INTEGRATION_ID());	
			Hi1RequestsBean requestBean = (Hi1RequestsBean)hi1RequestsDAO.getBeanObject(selectRequestBean, 0);
			
			if(requestBean.getHI1_ROOT_ID() != 0) {
					
					//Obtenemos los beans de todas peticiones hijas a traves del LIID 
					CustomHI1GridViewDAO Hi1GridViewDao = new CustomHI1GridViewDAO();
					CustomHI1GridViewBean Hi1GridViewBean = new CustomHI1GridViewBean();
					
					String selectChildBeansFromView = Hi1GridViewDao.getSelectFromLiid(requestBean.getLIID());
					ArrayList<CustomHI1GridViewBean> childBeans = (ArrayList<CustomHI1GridViewBean>) Hi1GridViewDao.selectItemsFromDDBB(selectChildBeansFromView, Hi1GridViewBean);
					
					//Determinamos el valor de ROOT_RECEPTION_STATE y actualizamos los datos
					for(CustomHI1GridViewBean bean : childBeans) {
						if(bean.getAPI_STATUS_ID() > rootReceptionState) {
							rootReceptionState = bean.getAPI_STATUS_ID();
						}
					}	
	
					String updateRootReceptionState = customHi1RequestsDAO.updateRootReceptionStateFromRequestPkId(rootReceptionState, requestBean.getHI1_ROOT_ID());
					customHi1RequestsDAO.getBeanObject(updateRootReceptionState, 0);
			}
			
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	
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
			String path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_API_REC_PROCESADOS, vFile, pItems);
			
			//Actualizamos la localizacion del fichero
			ResponsesApiMgr responses = new ResponsesApiMgr();
			responses.updateFilePath(srcPath, path);
			
			HiIntegrationStatesMgr hiIntegrationStatesMgr = new HiIntegrationStatesMgr();
			hiIntegrationStatesMgr.updateFilePath(srcPath, path);
			//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
			Utiles.log.infoLog(srcPath+" movido correctamente al directorio de procesados.");

		} catch (FileNotFoundException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (FileExistsException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados, el fichero existe");
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			File f = vFile.get(0);
			try {
				fileUtil.deleteLocalFile(f.getPath(),f.getName());
			} catch (IOException e) {
				Utiles.logError.errorLog(IntegrationMgr.class, e.getMessage(), e);
				//No incluimos excepcion porque debe salir con una manager de todos modos
			}
			
			throw new RdhiManagerException(ex.getMessage());
		} catch (IOException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados");
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (Exception ex) {
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			//Movemos al directorio de xmls erroneos
			moveXmlToErrorDir(srcPath, pItems);
			//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
		}
	}
	
	/**
	 * Método para mover los ficheros al directorio de procesados correspondiente en funcion de la información contenido en el
	 * objeto pItems
	 * @param srcPath
	 * @param pItems
	 * @throws RdhiManagerException
	 */
	public synchronized void moveXmlToProcessedErrorDir(String srcPath, PathItem pItems) throws RdhiManagerException
	{
		Utiles.log.infoLog("Moviendo xml al directorio de procesados");
		Vector<File> vFile = new Vector<File>();	
		FileUtilities fileUtil = new FileUtilities();
		try {
			
			vFile.add(fileUtil.getFileByPath(srcPath));
			String path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_API_REC_PROCESADOS_ERROR, vFile, pItems);
			
			//Actualizamos la localizacion del fichero
			ResponsesApiMgr responses = new ResponsesApiMgr();
			responses.updateFilePath(srcPath, path);
			
			HiIntegrationStatesMgr hiIntegrationStatesMgr = new HiIntegrationStatesMgr();
			hiIntegrationStatesMgr.updateFilePath(srcPath, path);
			//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
			Utiles.log.infoLog(srcPath+" movido correctamente al directorio de procesados.");

		} catch (FileNotFoundException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (FileExistsException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados, el fichero existe");
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			File f = vFile.get(0);
			try {
				fileUtil.deleteLocalFile(f.getPath(),f.getName());
			} catch (IOException e) {
				Utiles.logError.errorLog(IntegrationMgr.class, e.getMessage(), e);
				//No incluimos excepcion porque debe salir con una manager de todos modos
			}
			
			throw new RdhiManagerException(ex.getMessage());
		} catch (IOException ex) {
			//No intentamos mover al directorio de xmls erroneos por el tipo de excepcion
			Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de procesados");
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (Exception ex) {
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			//Movemos al directorio de xmls erroneos
			moveXmlToErrorDir(srcPath, pItems);
			//No lanzamos una excepcion, ya la lanza el metodo moveXmlToErrorDir
		}
	}
	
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
			
			String path = fileUtil.moveFilesToPathByPathType(PathConstants.PT_API_REC_ERROR, vFile, pItems);

			//Actualizamos la localizacion del fichero
			ResponsesApiMgr responses = new ResponsesApiMgr();
			responses.updateFilePath(srcPath, path);
			
			HiIntegrationStatesMgr hiIntegrationStatesMgr = new HiIntegrationStatesMgr();
			hiIntegrationStatesMgr.updateFilePath(srcPath, path);
			//Si no se ha producido una excepcion el fichero se habrá movido correctamente.
			Utiles.log.infoLog(srcPath+" movido correctamente al directorio de error");			
			
		} catch (FileNotFoundException ex) {
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (IOException ex) {
			Utiles.log.infoErrorLog("Error moviendo "+srcPath+" al directorio de error");
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		} catch (Exception ex) {
			Utiles.logError.errorLog(IntegrationMgr.class, ex.getMessage(), ex);
			throw new RdhiManagerException(ex.getMessage());
		}
	}
}
