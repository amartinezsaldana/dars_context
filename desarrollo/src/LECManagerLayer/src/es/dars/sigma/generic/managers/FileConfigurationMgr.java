package es.dars.sigma.generic.managers;

import java.util.ArrayList;
import java.util.HashMap;

import hibernateLecBeans.Fc001FileGenerationBean;
import hibernateLecBeans.Fc002FileModesBean;
import hibernateLecBeans.Fc003DestinatariosBean;
import hibernateLecBeans.custom.CstFc004FileGenModesBean;
import hibernateLecDaos.Fc001FileGenerationDAO;
import hibernateLecDaos.Fc002FileModesDAO;
import hibernateLecDaos.Fc003DestinatariosDAO;
import hibernateLecDaos.custom.CstFc004FileGenModesDAO;
import hibernateLecDaos.custom.CustomFc001FileGenerationDAO;
import hibernateLecDaos.custom.CustomFc003DestinatariosDAO;
import utilities.manager.AbstractMgr;

public class FileConfigurationMgr extends AbstractMgr {

	/**
	 * Metodo que devuelve los modos de fichero a partir de su FC002_ID
	 * 
	 * @param fc002Id
	 * @return
	 * @throws Exception
	 */
	public Fc002FileModesBean getFileModesById(long fc002Id) throws Exception {
		Fc002FileModesDAO fc002FileModesDao = new Fc002FileModesDAO();
		Fc002FileModesBean fc002FileModesBean = new Fc002FileModesBean();

		try {
			fc002FileModesDao.setFC002_ID(fc002Id);
			fc002FileModesBean = (Fc002FileModesBean) fc002FileModesDao.SelectData(fc002FileModesBean);

			return fc002FileModesBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver los modos de fichero a partir de " + fc002Id + " : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve los destinatarios de un fichero a partir de su FC001_ID y
	 * su FC002_ID
	 * 
	 * @param fc001Id
	 * @param fc002Id
	 * @return
	 * @throws Exception
	 */
	public ArrayList<Fc003DestinatariosBean> getDestinatarioByFc001IdAndFc002Id(long fc001Id, long fc002Id)
			throws Exception {
		Fc003DestinatariosDAO fc003DestinatariosDao = new Fc003DestinatariosDAO();
		CustomFc003DestinatariosDAO customFc003DestinatariosDao = new CustomFc003DestinatariosDAO();
		ArrayList<Fc003DestinatariosBean> fc003DestinatariosBeanArray = new ArrayList<Fc003DestinatariosBean>();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();

		try {
			String query = customFc003DestinatariosDao.getSelectDestinatarioByFc001IdAndFc002Id();
			bindParams.put("P_FC001_ID", fc001Id);
			bindParams.put("P_FC002_ID", fc002Id);

			fc003DestinatariosBeanArray = (ArrayList<Fc003DestinatariosBean>) fc003DestinatariosDao
					.selectItemsFromDDBB(query, new Fc003DestinatariosBean(), bindParams);

			return fc003DestinatariosBeanArray;
		} catch (Exception e) {
			infoErrorLog("Error al devolver los destinatarios de un fichero a partir de " + fc001Id + " : "
					+ e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve los datos de generacion a partir del CSP_ID, LEA_ID,
	 * MODULE_ID y CATALOGUE_ID
	 * 
	 * @param cspId
	 * @param leaId
	 * @param catalogId
	 * @param moduleId
	 * @return
	 * @throws Exception
	 */
	public Fc001FileGenerationBean getFileGeneration(long cspId, long leaId, long catalogId, long moduleId)
			throws Exception {
		CustomFc001FileGenerationDAO customFc001FileGenerationDao = new CustomFc001FileGenerationDAO();
		Fc001FileGenerationDAO fc001FileGenerationDao = new Fc001FileGenerationDAO();
		Fc001FileGenerationBean fc001FileGenerationBean = new Fc001FileGenerationBean();

		try {
			String query = customFc001FileGenerationDao.getSelectFileGeneration();

			fc001FileGenerationDao.setHashMapValue("P_CSP_ID", cspId);
			fc001FileGenerationDao.setHashMapValue("P_LEA_ID", leaId);
			fc001FileGenerationDao.setHashMapValue("P_CATALOG_ID", catalogId);
			fc001FileGenerationDao.setHashMapValue("P_MODULE_ID", moduleId);
			fc001FileGenerationBean = (Fc001FileGenerationBean) fc001FileGenerationDao.selectObjectWithHash(query,
					fc001FileGenerationBean);

			return fc001FileGenerationBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver los datos de generación a partir de cspId , leaId , catalogId y moduleId : "
					+ e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve los modos de generacion de un fichero a partir de un
	 * FC001_ID con una configuracion extra especifica
	 * 
	 * @param fc001Id
	 * @param fc005Id
	 * @return
	 * @throws Exception
	 */
	public ArrayList<CstFc004FileGenModesBean> getFileGenModesByFc001IdWithExtraConfig(long fc001Id, long fc005Id)
			throws Exception {
		// CustomFc004FileGenModesDAO customFc004FileGenModesDao = new
		// CustomFc004FileGenModesDAO();
		// Fc004FileGenModesDAO fc004FileGenModesDao = new Fc004FileGenModesDAO();
		// ArrayList<Fc004FileGenModesBean> fc004FileGenModesBeanArray = new
		// ArrayList<Fc004FileGenModesBean>();
		CstFc004FileGenModesDAO cstFc004FileGenModesDao = new CstFc004FileGenModesDAO();
		ArrayList<CstFc004FileGenModesBean> cstFc004FileGenModesbeanArray = new ArrayList<CstFc004FileGenModesBean>();
		HashMap<String, Object> bindParams = new HashMap<String, Object>();

		try {
			String query = cstFc004FileGenModesDao.getSelectFileGenModesByFc001IdWithExtraConfig();
			bindParams.put("P_FC001_ID", fc001Id);
			bindParams.put("P_FC005_ID", fc005Id);
			cstFc004FileGenModesbeanArray = (ArrayList<CstFc004FileGenModesBean>) cstFc004FileGenModesDao
					.selectItemsFromDDBB(query, new CstFc004FileGenModesBean(), bindParams);

			return cstFc004FileGenModesbeanArray;
		} catch (Exception e) {
			infoErrorLog(
					"Error al devolver los modos de generación de un fichero a partir de un FC001_ID con una configuración extra específica: "
							+ e.getMessage());
			throw e;
		}
	}
}
