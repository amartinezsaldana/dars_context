package es.dars.sigma.generic.implement;

import java.util.ArrayList;

import es.dars.sigma.generic.factories.ControlFileFactory;
import es.dars.sigma.generic.interfaces.ControlFileInterface;
import es.dars.sigma.generic.interfaces.FileGenerationInterface;
import es.dars.sigma.generic.managers.FileConfigurationMgr;
import hibernateBeans.Hi1RequestsBean;
import hibernateLecBeans.Fc001FileGenerationBean;
import hibernateLecBeans.Fc002FileModesBean;
import hibernateLecBeans.custom.CstFc004FileGenModesBean;
import managers.HistoricalFlowStateMgr;
import managers.hi1.Hi1RequestsMgr;
import managers.hi1.Hi1WarrantModuleMgr;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.AQConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.FcConstants;
import utilities.constants.Hi1Constants;
import utilities.constants.SFIConstants;

public class IlcFileGenerationImp implements FileGenerationInterface {

	public ArrayList<String> generateRequestFiles(long hi1ReqPkId) throws Exception {
		FileConfigurationMgr fileConfigMgr = new FileConfigurationMgr();
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		Hi1WarrantModuleMgr hi1WarrantModuleMgr = new Hi1WarrantModuleMgr();
		HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
		ControlFileFactory controlFileFactory = new ControlFileFactory();
		Fc001FileGenerationBean fc001FileGenerationBean = new Fc001FileGenerationBean();
		Hi1RequestsBean hi1ReqBean = new Hi1RequestsBean();
		ArrayList<CstFc004FileGenModesBean> cstFc004FileGenModesbeanArray = new ArrayList<CstFc004FileGenModesBean>();
		ArrayList<String> fileNameArray = new ArrayList<String>();
		int hi1AltaPkId = 0;

		try {
			Utiles.log.infoLog(
					"******** Comenzando la generación de ficheros API para la petición: " + hi1ReqPkId + " ********");

			hi1ReqBean = hi1ReqMgr.getHi1RequestByPkId((int) hi1ReqPkId);

			/* Actualizamos la peticion a Confirmado */
			hi1ReqMgr.updateHi1State((int) hi1ReqPkId, Constants.CONFIRMED);

			/* Actualizamos el historico de la peticion a CONFIRMADO */
			hFlowMgr.updateHistoricalStatusForHi1ByUserAction((int) hi1ReqPkId,
					ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, "", "", AuditConstants.HI1_MODULE,
					hi1ReqBean.getHI1_FILE_TYPE_ID());

			/*
			 * Actualizamos la peticion de ALTA a ENVIADO, en caso de que estemos generando
			 * el archivo de prorroga o cese
			 */
			if (hi1ReqBean.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE) {
				hi1AltaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1ReqBean.getLIID());
			} else if (hi1ReqBean.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE) {
				hi1AltaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1ReqBean.getLIID());
			}

			if (hi1AltaPkId != 0) {
				/* Pasamos a estado enviado */
				hFlowMgr.updateHistoricalStatusForHi1ByUserAction((int) hi1ReqPkId,
						ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, "", "", AuditConstants.HI1_MODULE,
						hi1ReqBean.getHI1_FILE_TYPE_ID());
			}

			/* Obtenemos los datos para la generacion del fichero de BBDD */
			fc001FileGenerationBean = fileConfigMgr.getFileGeneration(hi1ReqBean.getCSP_ID(), hi1ReqBean.getLEA_ID(),
					hi1ReqBean.getCR_ID(), SFIConstants.ILC_MODULE_ID);

			/* Obtenemos la lista de los modos de generacion de ficheros */
			cstFc004FileGenModesbeanArray = fileConfigMgr.getFileGenModesByFc001IdWithExtraConfig(
					fc001FileGenerationBean.getFC001_ID(), FcConstants.DEFAULT_CONFIG);
			if (!cstFc004FileGenModesbeanArray.isEmpty()) {

				/*
				 * Realizamos el proceso de generacion de ficheros por cada configuracion
				 * existente
				 */
				for (CstFc004FileGenModesBean fileGenMode : cstFc004FileGenModesbeanArray) {
					String fileName = "";

					Fc002FileModesBean fc002FileModesBean = fileConfigMgr
							.getFileModesById(fileGenMode.getFC004_FC002_ID());

					/* Generamos el fichero de la peticion ya sea XML o PDF */
					ControlFileInterface controlFileInterface = controlFileFactory
							.getMgr((int) fc002FileModesBean.getFC002_ID());
					fileName = controlFileInterface.fileGeneration((int) hi1ReqPkId,
							fileGenMode.getFC004_CSP_INFO_VALUE(), (int) fc002FileModesBean.getFC002_INFO_PATH_ID(),
							fc002FileModesBean.getFC002_ID(), fileGenMode.getFC004_FC001_ID());
					fileNameArray.add(fileName);
				}

				Utiles.log.infoLog("******** Final de la generación de ficheros API para la petición: " + hi1ReqPkId
						+ " ********");

				/* Actualizamos el estado de la peticion a Confirmado y Pendiente de firma */
				hi1ReqMgr.updateCo001ProcessIdFromHi1Requests((int) hi1ReqPkId, Constants.CO001_PENDING_SIGNATURE);

				/* Publicamos la peticion en la cola de firma */
				hi1ReqMgr.publishHi1Request((int) hi1ReqPkId, AQConstants.QN_SFI_SIGN, SFIConstants.PROCESS_SFI_SIGN);

				/* Actualizamos el Mandamiento a Tramitados si procede */
				hi1WarrantModuleMgr.updateWarrantStateFromRequestsConfirmedByWarrantPkId(hi1ReqBean.getWARRANT_ID());

				/* Devolvemos la lista de ficheros creados */
				return fileNameArray;
			} else {
				throw new Exception(
						"Error al cargar las configuraciones para generar el fichero de HI1 API para la petición: "
								+ hi1ReqPkId + " con los parametros: " + "cspId: " + hi1ReqBean.getCSP_ID() + " leaId: "
								+ hi1ReqBean.getLEA_ID() + " catalogId: " + hi1ReqBean.getCR_ID());
			}
		} catch (Exception e) {
			/* Realizamos el rollback de los ficheros de la peticion */
			hi1ReqMgr.rollbackHi1RequestFiles(hi1ReqPkId);
			Utiles.log.infoErrorLog("Error al realizar el rollback de los ficheros de la petición " + hi1ReqPkId + " : "
					+ e.getMessage());
			throw e;
		}
	}
}
