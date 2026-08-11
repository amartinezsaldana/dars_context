package interfaces.implement;

import java.io.File;
import java.util.ArrayList;
import java.util.Vector;

import es.dars.lecrim.managers.LecRequestMgr;
import es.dars.sigma.generic.factories.ControlFileFactory;
import es.dars.sigma.generic.interfaces.ControlFileInterface;
import es.dars.sigma.generic.managers.FileConfigurationMgr;
import files.FileUtilities;
import files.PathItem;
import hibernateLecBeans.Fc002FileModesBean;
import hibernateLecBeans.Fc003DestinatariosBean;
import hibernateLecBeans.Lc003RequestsBean;
import hibernateLecBeans.Lc004RequestFilesBean;
import hibernateLecBeans.custom.CstLc004RequestFilesBean;
import hibernateLecDaos.Lc003RequestsDAO;
import hibernateLecDaos.Lc004RequestFilesDAO;
import hibernateLecDaos.Lc004RequestFilesDAOID;
import hibernateLecDaos.custom.CstLc004RequestFilesDAO;
import interfaces.SFIInterface;
import messageTypes.SFIMessage;
import utilities.constants.Constants;

public class SFILecImp implements SFIInterface{

	public void sendRequests(SFIMessage msg) throws Exception {
		ArrayList<Lc003RequestsBean> lc003RequestsBeanArray = new ArrayList<Lc003RequestsBean>();
		LecRequestMgr lecReqMgr = new LecRequestMgr();
		ControlFileFactory controlFileFactory = new ControlFileFactory();
		FileConfigurationMgr fileConfigMgr = new FileConfigurationMgr();
					
		try {
			/* Obtenemos las peticiones en Pendiente de firmar del Oficio */
			lc003RequestsBeanArray = lecReqMgr.getRequestsFromOficioByState(msg.getPayloadId(), Constants.CONFIRMED, Constants.CO001_PENDING_SEND);
			
			for(Lc003RequestsBean requestBean : lc003RequestsBeanArray) {
				ArrayList<CstLc004RequestFilesBean> cstLc004RequestFilesBeanArray = new ArrayList<CstLc004RequestFilesBean>();
				
				/* Obtenemos los ficheros correspondientes a la peticion */
				cstLc004RequestFilesBeanArray = lecReqMgr.getFileDataByLc003Id(requestBean.getLC003_ID());
				
				for(CstLc004RequestFilesBean fileBean : cstLc004RequestFilesBeanArray) {	
					/* Obtenemos la lista de destinatarios donde se debe enviar el fichero */
					ArrayList<Fc003DestinatariosBean> fc003DestinatariosBeanArray = 
							fileConfigMgr.getDestinatarioByFc001IdAndFc002Id(fileBean.getLC004_FC001_ID(), fileBean.getLC004_FC002_ID());
									
					File reqFile = new File(fileBean.getLC004_FILE_PATH() + fileBean.getLC004_FILE_NAME());
					
					/* Llamamos a la implementacion de envio correspondiente (XML o PDF) */
					ControlFileInterface controlFileInterface = controlFileFactory.getMgr((int)fileBean.getLC004_FC002_ID());
					controlFileInterface.sendRequestFile(reqFile, fc003DestinatariosBeanArray);
					
					
					/* -- Movemos el fichero a la ruta de Enviados y actualizamos su ruta en BBDD -- */
					
					/* Obtenemos los datos de sustitucion de la ruta */
					Fc002FileModesBean modesBean = fileConfigMgr.getFileModesById(fileBean.getLC004_FC002_ID());
					PathItem pi = new PathItem();
					pi.loadLecPathItembyLecNum(requestBean.getLC003_LEC_NUMBER());
					
					/* Cargamos la ruta de Enviados */
					FileUtilities fuEnviado = new FileUtilities();
					fuEnviado.loadPathByInfoPathId((int)modesBean.getFC002_INFO_PATH_BACKUP(), pi);
					
					/* Creamos el vector con el fichero que vamos a mover */
					Vector<File> vFile = new Vector<File>();
					vFile.add(reqFile);
					
					/* Movemos el fichero a la ruta de Enviados */
					fuEnviado.moveFilesAfterLoad(vFile);
					
					/* Actualizamos la ruta del fichero en BBDD a Enviados */					
					CstLc004RequestFilesDAO cstLc004RequestFilesDao = lecReqMgr.getRequestFileDaoById(fileBean.getLC004_LC003_ID(), fileBean.getLC004_FC002_ID());
					cstLc004RequestFilesDao.setLC004_FILE_PATH(fuEnviado.getPathAfterLoad());
					cstLc004RequestFilesDao.setLC004_CO001_ID(Constants.CO001_SENT);
					cstLc004RequestFilesDao.updateData();
				}	
						
				/* Actualizamos el estado de la peticion a Enviado */
				Lc003RequestsDAO lc003RequestsDao = lecReqMgr.getRequestDaoById(requestBean.getLC003_ID());
				lc003RequestsDao.setLC003_CO001_ID(Constants.CO001_SENT);
				lc003RequestsDao.setLC003_HI_STATE_ID(Constants.SENT_TO_CSP);
				lc003RequestsDao.setLC003_FLOW_STATE_ID(Constants.SENT_STATE);
				lc003RequestsDao.updateData();
			}	
		}
		catch(Exception e) {
			throw e;
		}		
	}
	
	
	public void signRequests(SFIMessage msg) throws Exception {
		ArrayList<Lc003RequestsBean> lc003RequestsBeanArray = new ArrayList<Lc003RequestsBean>();
		LecRequestMgr lecReqMgr = new LecRequestMgr();
		ControlFileFactory controlFileFactory = new ControlFileFactory();
		
		try {
			/* Obtenemos las peticiones en Pendiente de firmar del Oficio */
			lc003RequestsBeanArray = lecReqMgr.getRequestsFromOficioByState(msg.getPayloadId(), Constants.CONFIRMED, Constants.CO001_PENDING_SIGNATURE);
			
			for(Lc003RequestsBean requestBean : lc003RequestsBeanArray) {
				ArrayList<CstLc004RequestFilesBean> cstLc004RequestFilesBeanArray = new ArrayList<CstLc004RequestFilesBean>();
				
				/* Obtenemos los ficheros correspondientes a la peticion */
				cstLc004RequestFilesBeanArray = lecReqMgr.getFileDataByLc003Id(requestBean.getLC003_ID());
				
				for(CstLc004RequestFilesBean fileBean : cstLc004RequestFilesBeanArray) {
					String fileName = fileBean.getLC004_FILE_NAME();
					String filePath = fileBean.getLC004_FILE_PATH();
					
					//TODO Añadir comprobacion de ficheros firmados para no repetir la firma sobre ficheros validos
					
					/* Llamamos a la implementacion de firma correspondiente (XML o PDF) */
					ControlFileInterface controlFileInterface = controlFileFactory.getMgr((int)fileBean.getLC004_FC002_ID());
					controlFileInterface.signRequestFile(fileName, filePath);
					
					/* Actualizamos el estado a Pendiente de enviar */
					CstLc004RequestFilesDAO cstLc004RequestFilesDao = lecReqMgr.getRequestFileDaoById(fileBean.getLC004_LC003_ID(), fileBean.getLC004_FC002_ID());
					cstLc004RequestFilesDao.setLC004_CO001_ID(Constants.CO001_PENDING_SEND);
					cstLc004RequestFilesDao.updateData();
				}
				
				/* Actualizamos el estado de la peticion a Pendiente de enviar */
				Lc003RequestsDAO lc003RequestsDao = lecReqMgr.getRequestDaoById(requestBean.getLC003_ID());
				lc003RequestsDao.setLC003_CO001_ID(Constants.CO001_PENDING_SEND);
				lc003RequestsDao.updateData();
			}	
		}
		catch(Exception e) {
			throw e;
		}
	}

}
