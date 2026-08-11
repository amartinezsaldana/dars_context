package es.dars.sigma.lecrim.interfaces.implement;

import java.util.ArrayList;

import es.dars.core.OficiosMgr;
import es.dars.lecrim.managers.LecRequestMgr;
import es.dars.sigma.generic.interfaces.FileGenerationInterface;
import es.dars.sigma.generic.managers.FileConfigurationMgr;
import es.dars.utiles.UtilesMgr;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import files.FileUtilities;
import files.PathItem;
import generatedClasses.RetainedDataMessage;
import hibernateLecBeans.Fc001FileGenerationBean;
import hibernateLecBeans.Fc002FileModesBean;
import hibernateLecBeans.Lc002OficiosBean;
import hibernateLecBeans.Lc003RequestsBean;
import hibernateLecBeans.custom.CstFc004FileGenModesBean;
import hibernateLecDaos.Lc003RequestsDAO;
import hibernateLecDaos.custom.CustomLc003RequestsDAO;
import managers.xml.LecXmlGenerationMgr;
import utilities.Utiles;
import utilities.constants.AQConstants;
import utilities.constants.Constants;
import utilities.constants.SFIConstants;

public class LecFileGenerationImp implements FileGenerationInterface {


	public ArrayList<String> generateRequestFiles(long lc003Id) throws Exception {

		RetainedDataMessage retDataMsg = new RetainedDataMessage();
		Lc003RequestsBean lc003RequestsBean = new Lc003RequestsBean();
		Lc002OficiosBean lc002OficiosBean = new Lc002OficiosBean();
		Fc001FileGenerationBean fc001FileGenerationBean = new Fc001FileGenerationBean();
		ArrayList<CstFc004FileGenModesBean> cstFc004FileGenModesbeanArray = new ArrayList<CstFc004FileGenModesBean>();
		LecRequestMgr lecReqMgr = new LecRequestMgr();
		FileConfigurationMgr fileConfigMgr = new FileConfigurationMgr();
		LecXmlGenerationMgr lecXmlGenMgr = new LecXmlGenerationMgr();
		OficiosMgr oficioMgr = new OficiosMgr();
		PathItem pi = new PathItem();
		FileUtilities fu = new FileUtilities();
		ArrayList<String> fileNameArray = new ArrayList<String>();
		String fileName = null;
		String filePath = null;
		String fullPath = null;

		try {
			// Mapeamos los datos en un objeto RetainedDataMessage
			retDataMsg = lecXmlGenMgr.mapJaxBDataFromDB(lc003Id);
			Utiles.log.infoLog("Mapeo de los datos realizado con éxito");

			// Obtenemos los datos de la peticion desde BBDD
			lc003RequestsBean = lecReqMgr.getRequestBeanById(lc003Id);
			Utiles.log.infoLog("Obtención de los datos de la petición desde BBDD realizada con éxito");

			// Obtenemos los datos del oficio desde BBDD
			lc002OficiosBean = oficioMgr.getOficioById(lc003RequestsBean.getLC003_LC002_ID());
			Utiles.log.infoLog("Obtención de los datos del oficio desde BBDD realizado con éxito");

			// Obtenemos los datos para la generacion del fichero de BBDD
			fc001FileGenerationBean = fileConfigMgr.getFileGeneration(lc002OficiosBean.getLC002_CSP_ID(),
					lc002OficiosBean.getLC002_LEA_ID(), lc003RequestsBean.getLC003_LC009_ID(), 9);
			Utiles.log.infoLog("Obtención de los datos para la generación del fichero de BBDD realizado con éxito");

			//Obtenemos la lista de los modos de generacion de ficheros
			cstFc004FileGenModesbeanArray = fileConfigMgr.getFileGenModesByFc001IdWithExtraConfig(fc001FileGenerationBean.getFC001_ID(), 1);
			if(!cstFc004FileGenModesbeanArray.isEmpty()) {
				//Realizamos el proceso de generacion de ficheros por cada configuracion existente
				for(CstFc004FileGenModesBean fileGenMode : cstFc004FileGenModesbeanArray) {
					Fc002FileModesBean fc002FileModesBean = fileConfigMgr.getFileModesById(fileGenMode.getFC004_FC002_ID());

					// Obtenemos la fecha actual formateada
					String currentDate = UtilesMgr.getTodayDateString("yyyyMMddHHmmss");

					// Construimos el nombre del fichero xml
					String lecNumber = retDataMsg.getRetainedDataHeader().getRequestID().getRequestNumber();
					fileName = lecNumber+"_"+currentDate+"_"+"rqmsg"+fc002FileModesBean.getFC002_FILE_TYPE();
					fileNameArray.add(fileName);
					
					// Cargamos la ruta por defecto donde se guardara el fichero
					pi.loadLecPathItembyLecNum(lecNumber);
					fu.loadPathByInfoPathId((int)fc002FileModesBean.getFC002_INFO_PATH_ID(), pi);
					filePath = fu.getPathAfterLoad();

					// Generamos el fichero xml
					fullPath = lecXmlGenMgr.generateXmlOnPath(retDataMsg, fileName, filePath);

					// Insertamos el fichero en BBDD
					lecReqMgr.insertLecFile(lc003Id, fileGenMode.getFC004_FC002_ID(),
							fc001FileGenerationBean.getFC001_ID(), fileName, filePath,
							Constants.CO001_PENDING_SIGNATURE);
				}

				// Actualizamos el estado de la peticion a Confirmado y Pendiente de firma
				Lc003RequestsDAO lc003RequestsDao = lecReqMgr.getRequestDaoById(lc003Id);
				lc003RequestsDao.setLC003_CO001_ID(Constants.CO001_PENDING_SIGNATURE);
				lc003RequestsDao.setLC003_HI_STATE_ID(Constants.CONFIRMED);
				lc003RequestsDao.updateData();

				// Comprobamos si todas las peticiones del Oficio están confirmadas
				int totalRequests = lc003RequestsDao
						.executeSelectCount(new CustomLc003RequestsDAO().getSelectCountRequestsFromOficio());
				int confirmedRequests = lecReqMgr.getCountRequestsFromOficioByState(lc002OficiosBean.getLC002_ID(),
						Constants.CONFIRMED, Constants.CO001_PENDING_SIGNATURE);

				if (totalRequests == confirmedRequests) {
					// Publicamos el oficio en la cola de firma
					oficioMgr.publishOficio((int) lc002OficiosBean.getLC002_ID(), AQConstants.QN_SFI_SIGN,
							SFIConstants.PROCESS_SFI_SIGN);
				}
			} else {
				throw new Exception(
						"Error al cargar las configuraciones para generar el fichero de LECRIM para la petición: "
								+ lc003Id + " con los parámetros: " + "cspId: " + lc002OficiosBean.getLC002_CSP_ID()
								+ " leaId: " + lc002OficiosBean.getLC002_LEA_ID() + " catalogId: "
								+ lc003RequestsBean.getLC003_LC009_ID());
			}

			return fileNameArray;
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error al generar el fichero para la petición " + lc003Id + " : " + e.getMessage());
			throw e;
		}
	}
}

