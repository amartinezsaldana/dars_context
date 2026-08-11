package interfaces.implement;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.commons.io.FilenameUtils;

import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomLi500RequestFilesDAO;
import es.dars.sigma.generic.factories.ControlFileFactory;
import es.dars.sigma.generic.interfaces.ControlFileInterface;
import es.dars.sigma.generic.managers.FileConfigurationMgr;
import files.FileUtilities;
import files.PathItem;
import hibernateBeans.Hi1RequestsBean;
import hibernateBeans.custom.CstLi500RequestFilesBean;
import hibernateDaos.custom.CstLi500RequestFilesDAO;
import hibernateLecBeans.Fc002FileModesBean;
import hibernateLecBeans.Fc003DestinatariosBean;
import interfaces.SFIInterface;
import managers.HistoricalFlowStateMgr;
import managers.hi1.Hi1RequestsMgr;
import messageTypes.SFIMessage;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.PathConstants;
import utilities.constants.SFIConstants;

public class SFIIlcImp implements SFIInterface{

		public void sendRequests(SFIMessage msg) throws Exception {
			ArrayList<CstLi500RequestFilesBean> cstLi500RequestFilesBeanArray = new ArrayList<CstLi500RequestFilesBean>();
			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
			HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
			CustomHi1RequestsDAO customHi1RequestsDao = new CustomHi1RequestsDAO();
			Hi1RequestsBean hi1ReqBean = new Hi1RequestsBean();
			ControlFileFactory controlFileFactory = new ControlFileFactory();
			FileConfigurationMgr fileConfigMgr = new FileConfigurationMgr();
			int hi1AltaPkId = 0;
			
			try {
				/* Obtenemos los ficheros en PENDIENTE DE ENVIAR de la petición */
				cstLi500RequestFilesBeanArray = hi1ReqMgr.getHi1RequestFilesByHi1ReqPkIdAndCo001ProcessId(msg.getPayloadId(), Constants.CO001_PENDING_SEND);
				
				if(!cstLi500RequestFilesBeanArray.isEmpty()) {
					for(CstLi500RequestFilesBean requestFileBean : cstLi500RequestFilesBeanArray) {
						/* Obtenemos la lista de destinatarios donde se debe enviar el fichero */
						ArrayList<Fc003DestinatariosBean> fc003DestinatariosBeanArray = 
								fileConfigMgr.getDestinatarioByFc001IdAndFc002Id(requestFileBean.getLI500_FC001_ID(), requestFileBean.getLI500_FC002_ID());
										
						File reqFile = new File(requestFileBean.getLI500_FILE_PATH() + requestFileBean.getLI500_FILE_NAME());
						
						/* Llamamos a la implementacion de envio correspondiente (XML o PDF) */
						ControlFileInterface controlFileInterface = controlFileFactory.getMgr((int)requestFileBean.getLI500_FC002_ID());
						controlFileInterface.sendRequestFile(reqFile, fc003DestinatariosBeanArray);
						
						/* -- Movemos el fichero a la ruta de Enviados y actualizamos su ruta en BBDD -- */
												
						/* Obtenemos los datos de sustitucion de la ruta */
						Fc002FileModesBean modesBean = fileConfigMgr.getFileModesById(requestFileBean.getLI500_FC002_ID());
						PathItem pi = new PathItem();
						pi.loadApiPathItem((int)requestFileBean.getLI500_HI1_REQUEST_PK_ID());
						
						/* Cargamos la ruta de Enviados */
						FileUtilities fuEnviado = new FileUtilities();
						fuEnviado.loadPathByInfoPathId((int)modesBean.getFC002_INFO_PATH_BACKUP(), pi);
						
						/* Creamos el vector con el fichero que vamos a mover */
						Vector<File> vFile = new Vector<File>();
						vFile.add(reqFile);
						
						/* Movemos el fichero a la ruta de Enviados */
						fuEnviado.moveFilesAfterLoad(vFile);
						
						/* Actualizamos el CO001_ID y la ruta del fichero en BBDD a Enviados */
						hi1ReqMgr.updateCo001IdByHi1ReqPkIdAndFc002Id(requestFileBean.getLI500_HI1_REQUEST_PK_ID(), requestFileBean.getLI500_FC002_ID(), Constants.CO001_SENT);		
						hi1ReqMgr.updateFilePathByHi1ReqPkIdAndFc002Id(requestFileBean.getLI500_HI1_REQUEST_PK_ID(), requestFileBean.getLI500_FC002_ID(), fuEnviado.getPathAfterLoad());	
					}
					
					/* Actualizamos el estado de la peticion a ENVIADO */
					customHi1RequestsDao.getBeanObject(customHi1RequestsDao.getUpdateCo001ProcessIdByPkId(msg.getPayloadId(), Constants.CO001_SENT), 0);
					customHi1RequestsDao.getBeanObject(customHi1RequestsDao.updateHi1State(msg.getPayloadId(), Constants.SENT_TO_CSP), 0);
					
					
					/* Actualizamos el historico de la peticion a ENVIADO */
					hi1ReqBean = hi1ReqMgr.getHi1RequestByPkId((int)msg.getPayloadId());
					hFlowMgr.updateHistoricalStatusByHiStateForHi1(msg.getPayloadId(), Constants.SENT_TO_CSP, "","", AuditConstants.HI1_MODULE, hi1ReqBean.getHI1_FILE_TYPE_ID());
					
					/*Actualizamos la peticion de ALTA a ENVIADO, en caso de que estemos generando el archivo de prorroga o cese*/
					if (hi1ReqBean.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE) {			
						hi1AltaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1ReqBean.getLIID());
					} else if (hi1ReqBean.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE) {
						hi1AltaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1ReqBean.getLIID());
					}	
					
					if (hi1AltaPkId != 0){
						/*Pasamos a estado enviado*/
						hFlowMgr.updateHistoricalStatusByHiStateForHi1(hi1AltaPkId, Constants.SENT_TO_CSP, "","", AuditConstants.HI1_MODULE, hi1ReqBean.getHI1_FILE_TYPE_ID());
					}	
					
					
					/* Movemos e lfichero de historico a la ruta de ENVIADOS */
					hi1ReqMgr.moveHi1HistoricalFile(msg.getPayloadId(), SFIConstants.ILC_MODULE_ID, PathConstants.PT_HI1_ENV_ENVIADOS);
					
				}
				else {
					throw new Exception("No se han encontrado ficheros PENDIENTES DE ENVIAR para la peticion: " + msg.getPayloadId());
				}
		
			}
			catch(Exception e) {
				throw e;
			}		
		}
		
		
		public void signRequests(SFIMessage msg) throws Exception {
			ArrayList<CstLi500RequestFilesBean> cstLi500RequestFilesBeanArray = new ArrayList<CstLi500RequestFilesBean>();
			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
			CstLi500RequestFilesDAO cstLi500RequestFilesDao = new CstLi500RequestFilesDAO();
			CustomLi500RequestFilesDAO customLi500RequestFilesDao = new CustomLi500RequestFilesDAO();
			HashMap<String, Object> bindParams = new HashMap<String, Object>();
			
			try {
				/* Obtenemos los ficheros en PENDIENTE DE FIRMAR de la petición */
				cstLi500RequestFilesBeanArray = hi1ReqMgr.getHi1RequestFilesByHi1ReqPkIdAndCo001ProcessId(msg.getPayloadId(), Constants.CO001_PENDING_SIGNATURE);
				
				if(!cstLi500RequestFilesBeanArray.isEmpty()) {
					for(CstLi500RequestFilesBean requestFileBean : cstLi500RequestFilesBeanArray) {
						/* Actualizamos todos los ficheros a PENDIENTE DE ENVIAR directamente ya que no se firma en ILC*/
						bindParams.put("P_LI500_HI1_REQUEST_PK_ID", requestFileBean.getLI500_HI1_REQUEST_PK_ID());
						bindParams.put("P_LI500_FC002_ID", requestFileBean.getLI500_FC002_ID());
						bindParams.put("P_LI500_CO001_ID", Constants.CO001_PENDING_SEND);
						
						cstLi500RequestFilesDao.executeUpdateDDBB(customLi500RequestFilesDao.getUpdateCo001IdByHi1ReqPkIdAndFc002Id(), bindParams);
					}	
					
					hi1ReqMgr.updateCo001ProcessIdFromHi1Requests(msg.getPayloadId(), Constants.CO001_PENDING_SEND);
				}
				else{
					throw new Exception("No se han encontrado ficheros PENDIENTES DE FIRMAR para la peticion: " + msg.getPayloadId());
				}
			}
			catch(Exception e) {
				throw e;
			}
		}

	}
