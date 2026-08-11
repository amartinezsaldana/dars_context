package managers.hi1;

import generatedAPIClasses.IntegrationDataMessage;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.SentRequestsDAO;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import managers.HistoricalFlowStateMgr;

import org.apache.commons.io.FilenameUtils;

import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomSentRequestsDAO;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;

public class Hi1RequestsFileMgr extends AbstractMgr {
	
	/**
	 * Método para enviar todos los ficheros de un mandamiento.
	 * @param warrantIdXml
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	public void moveRequestFiles(String warrantIdXml, String liid, int fileTypeId, String requestId, int leaId) throws RdhiCopyFileException, RdhiManagerException{
		
		Hi1RequestsMgr hi1RequestsMgr = new Hi1RequestsMgr();
		
			try {				
	
				int hi1PkId = hi1RequestsMgr.getHi1RequestPkIdByRequestId(requestId);
				
				Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
				hi1ReqDao.setHI1_REQUEST_PK_ID(hi1PkId);
				hi1ReqDao.select(null, 0);

				String fileName = hi1ReqDao.getFILE_NAME();
				File file = new File(hi1ReqDao.getFILE_PATH().concat(fileName));
				
				/*Actualizamos el estado de la peticion. 
				 *Al ser HI1, cada vez que generemos el archivo, lo enviamos, por lo que actualizaremos el estado a ENVIADO A LA OPERADORA*/
				Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
				hi1ReqMgr.updateHi1State(hi1PkId, Constants.CONFIRMED);
				
				/*Actualizamos el estado del Mandamiento Judicial
				 * Se realiza con el warrantIdXml porque la variable de entrada del método en CSP estandars es el WarrantIdXml*/
				Hi1WarrantModuleMgr warrantModuleMgr = new Hi1WarrantModuleMgr();
				warrantModuleMgr.updateWarrantStateFromRequestsConfirmed(warrantIdXml);
				
				//Ya tenemos el fichero
				moveRelatedRequestMsg(file, liid, fileTypeId, requestId, leaId);
	
			} catch (RdhiDAOException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			} catch (RdhiException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			} catch (IOException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			} catch (RdhiManagerException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			}catch (Exception e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			}
	}
	
	/**
	 * Funcion para mover uno de los ficheros  asociados a un warrant id.
	 * @param fFile
	 * @throws Exception 
	 */
	public void moveRelatedRequestMsg(File file, String liid, int fileTypeId, String requestId, int leaId) throws Exception{
		
		try{
			
			Vector<File> vfFiles_loop;
			int cPathType_integration = 0;
			int cPathType_default = 0;
			PathItem pi_integration = new PathItem();;
			PathItem pi_default = new PathItem();
			int altaPkId = 0;
			
			//String request_number = getRequestNumberByFileName(file.getName());
			FileUtilities fuIntegracion = new FileUtilities();
			FileUtilities fuDefecto = new FileUtilities();
			FileUtilities fuEnviado = new FileUtilities();
			LeasDAO leasDAO = new LeasDAO();
			HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
			
			/*Cargamos los datos del PathItems mediante el LIID*/
			pi_integration.loadHi1PathItembyLiid(requestId);
			
			/*Creamos un objeto Path Item diferente para el DEFECTO debido a que el Monitoring Center es diferente*/
			pi_default.loadHi1PathItembyDefault(pi_integration);
			
			//lea = file.getName().split("_")[1];
			//TODO-los leas deberian ser iguales
			/*Obtenemos los pathType del lea correspondiente*/
			
			leasDAO.setLEA_ID(leaId);
			leasDAO.select(null, 0);
			
			if (leasDAO != null){
				cPathType_default = leasDAO.getLEA_HI1_ID_PATH_DEFAULT();
				cPathType_integration = leasDAO.getLEA_HI1_ID_PATH_INTEGRATION();
			}
			
			/**Carga de datos**/
			/*cargamos los datos de integracion*/
			if(cPathType_integration != 0){
				fuIntegracion.loadPathByInfoPathId(cPathType_integration, pi_integration);
				fuEnviado.loadPathByInfoPathId(PathConstants.PT_HI1_ENV_ENVIADOS, pi_integration);	
			} else {
				/*FileUtilities de XmlEnviados se tiene que generar siempre. Si tenemos ruta de integracion (BAE o DARS), 
				 *el fichero ira dirigido a esa ruta, si no, el fichero ira al de por defecto (VERINT). */
				fuEnviado.loadPathByInfoPathId(PathConstants.PT_HI1_ENV_ENVIADOS, pi_default);	
			}
			
			/*Enviamos el archivo a la ruta por defecto*/
			fuDefecto.loadPathByInfoPathId(cPathType_default, pi_default);
				
			/****************************************************/
			
			vfFiles_loop = new Vector<File>();
			
			vfFiles_loop.add(file);
			
			/*Copiamos a Integracion*/
			if(cPathType_integration != 0){
				//El movimiento de los archivos a la ruta de integracion solo se hace si realmente tiene
				infoLog("-- Enviando fichero " + file.getName() + " a la ruta de integracion.");
				fuIntegracion.copyFilesAfterLoad(vfFiles_loop);	
			}		
			
			/* copiamos a Defecto*/
			infoLog("-- Enviando fichero " + file.getName() + " a la ruta por defecto.");
			fuDefecto.copyFilesAfterLoad(vfFiles_loop);
			
			/****************************************************/

			infoLog("-- Enviado "+file.getName()+" satisfactoriamente al Monitoring Center correspondiente.");
			
			/*Actualizamos el estado de la peticion. 
			 *Al ser HI1, cada vez que generemos el archivo, lo enviamos, por lo que actualizaremos el estado a ENVIADO A LA OPERADORA*/
			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
			int hi1PkId = hi1ReqMgr.getHi1RequestPkIdByRequestId(requestId);
			hi1ReqMgr.updateHi1State(hi1PkId, Constants.SENT_TO_CSP);
//			0002922: Error en el control de errores al confirmar una peticion HIA
			try{
				/*FICHERO HISTORICO*/		
				if (fileTypeId == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE) {			
					altaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(liid);
				} else if (fileTypeId == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE) {
					 altaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(liid);
				}	
				
			    /*Actualizamos el historico de la peticion a CONFIRMADO*/
				hFlowMgr.updateHistoricalStatusForHi1ByUserAction(hi1PkId, ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, FilenameUtils.getName(file.getName()),"", AuditConstants.HI1_MODULE, fileTypeId);
				
				/*Actualizamos la peticion de ALTA a CONFIRMADO, en caso de que estemos generando el archivo de prorroga o cese*/
				if (altaPkId != 0){
					/*Pasamos a estado confirmado*/
					hFlowMgr.updateHistoricalStatusForHi1ByUserAction(altaPkId, ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, FilenameUtils.getName(file.getName()),"", AuditConstants.HI1_MODULE, fileTypeId);
				}			
				
				/*Relocalizamos el fichero de historico y actualizamos su localizacion en la BBDD*/
				File currentHistorical = new File(hFlowMgr.getHistoricalFlowStatePath(hi1PkId, AuditConstants.HI1_MODULE));
				String newJsonName = FilenameUtils.getBaseName(file.getName()) + ".json";
	
				File newHistorical = new File(currentHistorical.getParent() + "/" + newJsonName);
				boolean rename = currentHistorical.renameTo(newHistorical);
				if(!rename) {
					throw new Exception("No se ha podido modificar el nombre del fichero de historico");
				}
				vfFiles_loop.add(newHistorical);
				String currentPath = fuEnviado.moveFilesAfterLoad(vfFiles_loop);
				
				hFlowMgr.setHistoricalFlowStatePath(hi1PkId, AuditConstants.HI1_MODULE, currentPath, newJsonName);
	
				infoLog("-- Cambio de estado y ruta "+file.getName()+" realizado");	
				
				/*Actualizamos el estado a enviado en el historico*/
				hFlowMgr.updateHistoricalStatusByHiStateForHi1(hi1PkId, Constants.SENT_TO_CSP, "", file.getName(), AuditConstants.HI1_MODULE, fileTypeId);
				
			
				/*Actualizamos el estado a enviado en la ALTA en caso de que estemos en prorrogas o ceses*/
				if (altaPkId != 0){
					hFlowMgr.updateHistoricalStatusByHiStateForHi1(altaPkId, Constants.SENT_TO_CSP, "", file.getName(), AuditConstants.HI1_MODULE, fileTypeId);
				}
			}catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			}
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Acciones a realizar en caso de que la generacion falle
	 * @throws RdhiManagerException 
	 */
	public void onFailRollBack(String filePath, String fileName, IntegrationDataMessage idm) throws RdhiManagerException{
		File genFile = new File(filePath.concat(fileName));
		FileUtilities fu = new FileUtilities();
		if(genFile.exists()){
			infoErrorLog("-- Borramos el archivo " + filePath.concat(fileName) + " al producirse un error en la generacion");
			try{
				fu.deleteLocalFile(filePath, fileName);
				infoLog("-- Archivo borrado correctamente");
			}catch(Exception e){
				infoErrorLog("-- ERROR al borrar archivo ");
				errorLog("-- ERROR al borrar archivo ",new RdhiManagerException("Error al borrar el archivo "));
				throw new RdhiManagerException("-- ERROR al borrar archivo ");
			}
		}
		
		//Editamos el estado de monitorizacion a Visto al Administrador para que este revise la peticion que ha fallado.
		try{	
			if (idm != null){
				infoErrorLog("-- Modificando el estado de la  peticion a Enviado al Administrador");
				Hi1RequestsMgr hi1RequestMgr = new Hi1RequestsMgr();
				int hi1RequestPkId = hi1RequestMgr.getHi1RequestPkIdByRequestId(idm.getRequestID());
				hi1RequestMgr.updateHi1State(hi1RequestPkId, Constants.SEEN_BY_ADMIN);
			}
		}
		catch(RdhiManagerException e)
		{
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	
	/**
	 * Metodo que realizara el rollback de una lista de peticiones de HI1
	 * 
	 * @param hi1RequestPkIdArray
	 * @throws Exception
	 */
	public void onFailRollbackHi1RequestPkIdList(ArrayList<Integer> hi1RequestPkIdArray) throws Exception{
		Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		FileUtilities fu = new FileUtilities();
		
		try {
			for(int hi1ReqPkId : hi1RequestPkIdArray) {
				hi1ReqDao.setHI1_REQUEST_PK_ID(hi1ReqPkId);
				hi1ReqDao.select(null, 0);
				
				String fileName = hi1ReqDao.getFILE_NAME();
				String filePath = hi1ReqDao.getFILE_PATH();
				
				File hi1ReqFile = new File(filePath.concat(fileName));
				
				//Eliminamos el fichero de la peticion si existe
				
				if(hi1ReqFile.exists()) {
					infoErrorLog("-- Borramos el archivo " + filePath.concat(fileName) + " al producirse un error en la generacion");
					
					try{
						fu.deleteLocalFile(filePath, fileName);
						infoLog("-- Archivo borrado correctamente");
					}catch(Exception e){
						infoErrorLog("-- ERROR al borrar archivo ");
						throw e;
					}
				}
				
				//Actualizamos la peticion para devolverla a su estado inicial
				
				hi1ReqDao.setHI_STATE_ID(Constants.SENT_TO_ADMIN);
				hi1ReqDao.setCO001_PROCESS_ID(Constants.CO001_INITIAL_STATE);
				hi1ReqDao.setFILE_NAME("");
				hi1ReqDao.setFILE_PATH("");
				
				hi1ReqMgr.updateHi1Requests(hi1ReqDao);
			}
		}
		catch(Exception e) {
			infoErrorLog("Error en clase "+this.getClass()+" en el rollback de las peticiones de HI1 -- "+ e.getMessage());
			throw e;
		}
	}

}
