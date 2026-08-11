package runnables;

import files.FileUtilities;
import files.PathItem;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.io.File;
import java.util.Vector;

import managers.HistoricalFlowStateMgr;
import managers.hi1.Hi1RequestsMgr;
import managers.send.SendRequestFileMgr;

import org.apache.commons.io.FilenameUtils;

import customDaos.CustomHi1RequestAbstractDAO;
import customDaos.CustomHi1RequestsDAO;

import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.PathConstants;

public class PeriodicalSendTaskAPI extends AbstractRunnableMgr {
	
	public PeriodicalSendTaskAPI(String keyMap) {
		super(keyMap);
	}

	@Override
	public void startTask() {
		try{
			
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			WarrantsDAO warrantDao = new WarrantsDAO();
			CustomHi1RequestsDAO chi1Dao = new CustomHi1RequestsDAO();
			
			//CustomHi1RequestAbstractDAO auxHi1ReqAbsDao = new CustomHi1RequestAbstractDAO();
			
			int hi1ReqPkIdFromProcedure;
			Utiles.log.infoLog(" -- Comprobamos si existen peticiones pendientes de enviar. -- ");
			
			while( (hi1ReqPkIdFromProcedure = chi1Dao.executeProcedureHi1RequestsToSend()) > 0 && !isShutingDown() ){
				CustomHi1RequestAbstractDAO custHi1ReqAbsDao = new CustomHi1RequestAbstractDAO();
				try{
					hi1Dao.setHI1_REQUEST_PK_ID(hi1ReqPkIdFromProcedure);
					hi1Dao.select(null, 0);
					custHi1ReqAbsDao.setHI1_REQUEST_PK_ID(hi1ReqPkIdFromProcedure);
					
					warrantDao.setWARRANT_PK_ID(hi1Dao.getWARRANT_ID());
					warrantDao.select(null, 0);					
	
					String fileName = hi1Dao.getFILE_NAME();
					File file = new File(hi1Dao.getFILE_PATH().concat(fileName));					
					
					Vector<File> vfFiles_loop;
					int cPathType_integration = 0;
					int cPathType_default = 0;
					PathItem pi_integration = new PathItem();
					PathItem pi_default = new PathItem();
					int altaPkId = 0;
					
					FileUtilities fuIntegracion = new FileUtilities();
					FileUtilities fuDefecto = new FileUtilities();
					FileUtilities fuEnviado = new FileUtilities();
					LeasDAO leasDAO = new LeasDAO();
					HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
		
					
					/*Cargamos los datos del PathItems mediante el LIID*/
					pi_integration.loadHi1PathItembyLiid(hi1Dao.getREQUEST_ID());
					
					/*Creamos un objeto Path Item diferente para el DEFECTO debido a que el Monitoring Center es diferente*/
					pi_default.loadHi1PathItembyDefault(pi_integration);
					
					//lea = file.getName().split("_")[1];
					//TODO-los leas deberian ser iguales
					/*Obtenemos los pathType del lea correspondiente*/
					
					leasDAO.setLEA_ID(warrantDao.getLEA_ID());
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
					
					vfFiles_loop.add(file);  //------------------aqui ya aparece la ruta xml_pendiente para enviar 
					
					/*Copiamos a Integracion*/
					if(cPathType_integration != 0){
						//El movimiento de los archivos a la ruta de integracion solo se hace si realmente tiene
	//					infoLog("-- Enviando fichero " + file.getName() + " a la ruta de integracion.");
						fuIntegracion.copyFilesAfterLoad(vfFiles_loop);	
					}		
					
					/* copiamos a Defecto*/
	//				infoLog("-- Enviando fichero " + file.getName() + " a la ruta por defecto.");
					fuDefecto.copyFilesAfterLoad(vfFiles_loop);
					
					/****************************************************/
	
	//				infoLog("-- Enviado "+file.getName()+" satisfactoriamente al Monitoring Center correspondiente.");
					
					/*Actualizamos el estado de la peticion. 
					 *Al ser HI1, cada vez que generemos el archivo, lo enviamos, por lo que actualizaremos el estado a ENVIADO A LA OPERADORA*/
					Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
					//int hi1PkId = hi1ReqMgr.getHi1RequestPkIdByRequestId(requestId);
					hi1ReqMgr.updateHi1State(hi1ReqPkIdFromProcedure, Constants.SENT_TO_CSP);
					fuEnviado.loadPathByInfoPathId(PathConstants.PT_HI1_ENV_ENVIADOS, pi_default);	
					
					
						/*FICHERO HISTORICO*/		
						if (hi1Dao.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE) {			
							altaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1Dao.getLIID());
						} else if (hi1Dao.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE) {
							 altaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1Dao.getLIID());
						}	
						/********************************************************************/
					    /*Actualizamos el historico de la peticion a CONFIRMADO*/
						hFlowMgr.updateHistoricalStatusForHi1ByUserAction(hi1ReqPkIdFromProcedure, ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, FilenameUtils.getName(file.getName()),"", AuditConstants.HI1_MODULE, hi1Dao.getHI1_FILE_TYPE_ID());
						
						/*Actualizamos la peticion de ALTA a CONFIRMADO, en caso de que estemos generando el archivo de prorroga o cese*/
						if (altaPkId != 0){
							/*Pasamos a estado confirmado*/
							hFlowMgr.updateHistoricalStatusForHi1ByUserAction(altaPkId, ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, FilenameUtils.getName(file.getName()),"", AuditConstants.HI1_MODULE, hi1Dao.getHI1_FILE_TYPE_ID());
						}			
						/********************************************************************/
						
						/*Relocalizamos el fichero de historico y actualizamos su localizacion en la BBDD*/
						File currentHistorical = new File(hFlowMgr.getHistoricalFlowStatePath(hi1ReqPkIdFromProcedure, AuditConstants.HI1_MODULE));
						String newJsonName = FilenameUtils.getBaseName(file.getName()) + ".json";
			
						File newHistorical = new File(currentHistorical.getParent() + "/" + newJsonName);
						boolean rename = currentHistorical.renameTo(newHistorical);
						if(!rename) {
							throw new Exception("No se ha podido modificar el nombre del fichero de historico");
						}
						vfFiles_loop.add(newHistorical);
						String currentPath = fuEnviado.moveFilesAfterLoad(vfFiles_loop);
						
						//Actualizamos la ruta del fichero en BBDD
						hi1ReqMgr.updateHi1RequesPathByRequestId(currentPath, fileName, hi1Dao.getREQUEST_ID());
						
						hFlowMgr.setHistoricalFlowStatePath(hi1ReqPkIdFromProcedure, AuditConstants.HI1_MODULE, currentPath, newJsonName);
						
						/*Actualizamos el estado a enviado en el historico*/
						hFlowMgr.updateHistoricalStatusByHiStateForHi1(hi1ReqPkIdFromProcedure, Constants.SENT_TO_CSP, "", file.getName(), AuditConstants.HI1_MODULE, hi1Dao.getHI1_FILE_TYPE_ID());
						

					
						/*Actualizamos el estado a enviado en la ALTA en caso de que estemos en prorrogas o ceses*/
						if (altaPkId != 0){
							hFlowMgr.updateHistoricalStatusByHiStateForHi1(altaPkId, Constants.SENT_TO_CSP, "", file.getName(), AuditConstants.HI1_MODULE, hi1Dao.getHI1_FILE_TYPE_ID());
						}
						
						//Actualizamos el estado a enviado
						//CustomHi1RequestAbstractDAO auxHi1ReqAbsDao = new CustomHi1RequestAbstractDAO();
						//auxHi1ReqAbsDao.setHI1_REQUEST_PK_ID(hi1ReqPkIdFromProcedure);
						custHi1ReqAbsDao.setCO001_PROCESS_ID(Constants.CO001_SENT);
						//custHi1ReqAbsDao.executeUpdateDDBB(custHi1ReqAbsDao.getUpdateCO001ProcessIdByPkId());
						
				}catch(Exception e){
					Utiles.logError.errorLog(PeriodicalSendTaskAPI.class, e.getStackTrace().toString(), e);
					//CustomHi1RequestAbstractDAO auxHi1ReqAbsDao = new CustomHi1RequestAbstractDAO();
					//auxHi1ReqAbsDao.setHI1_REQUEST_PK_ID(hi1ReqPkIdFromProcedure);
					custHi1ReqAbsDao.setCO001_PROCESS_ID(Constants.CO001_SENT_ERROR);
					//custHi1ReqAbsDao.updateData();
				
				}catch(Throwable t){
					Utiles.logError.errorLog(PeriodicalSendTaskAPI.class, t.getStackTrace().toString(), (Exception) t);
					//CustomHi1RequestAbstractDAO auxHi1ReqAbsDao = new CustomHi1RequestAbstractDAO();
					//auxHi1ReqAbsDao.setHI1_REQUEST_PK_ID(hi1ReqPkIdFromProcedure);
					custHi1ReqAbsDao.setCO001_PROCESS_ID(Constants.CO001_SENT_ERROR);
					//custHi1ReqAbsDao.updateData();
					
				}finally {
					//Actualizamos el estado de la petición en funcion de si todo ha ido OK (CO001_SENT) o se ha producido un error CO001_SENT_ERROR
					custHi1ReqAbsDao.executeUpdateDDBB(custHi1ReqAbsDao.getUpdateCO001ProcessIdByPkId());
				}
			}
			//Fin del bucle while
		}catch(Exception e){
			Utiles.logError.errorLog(PeriodicalSendTaskAPI.class, e.getStackTrace().toString(), e);
		}
		catch(Throwable t){
			Utiles.logError.errorLog(PeriodicalSendTaskAPI.class, t.getStackTrace().toString(), (Exception) t);
		}	
	}
}
