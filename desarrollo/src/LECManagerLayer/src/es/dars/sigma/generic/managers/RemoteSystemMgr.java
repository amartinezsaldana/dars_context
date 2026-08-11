package es.dars.sigma.generic.managers;

import customDaos.CustomCspsDAO;
import customDaos.CustomIntDestSystemsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import hibernateBeans.CspsBean;
import hibernateBeans.IntDestSystemsBean;
import hibernateBeans.LeasBean;
import hibernateDaos.IntDestSystemsDAO;
import hibernateDaos.LeasDAO;
import hibernateLecBeans.Co004ModuleCspConfigBean;
import hibernateLecDaos.Co004ModuleCspConfigDAO;
import hibernateLecDaos.custom.CustomCo004ModuleCspConfigDAO;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class RemoteSystemMgr extends AbstractMgr {

	/**
	 * Metodo que devuelve la configuracion de una CSP a partir de su CSP_ID
	 * 
	 * @param cspId
	 * @return
	 * @throws Exception
	 */
	public Co004ModuleCspConfigBean getCspConfigByCspId(long cspId) throws Exception {
		Co004ModuleCspConfigDAO co004ModuleCspConfigDao = new Co004ModuleCspConfigDAO();
		Co004ModuleCspConfigBean co004ModuleCspConfigBean = new Co004ModuleCspConfigBean();
		CustomCo004ModuleCspConfigDAO customCo004ModuleCspConfigDao = new CustomCo004ModuleCspConfigDAO();

		try {
			String query = customCo004ModuleCspConfigDao.getSelectCspConfigByCspId();
			co004ModuleCspConfigDao.setHashMapValue("P_CSP_ID", cspId);

			co004ModuleCspConfigBean = (Co004ModuleCspConfigBean) co004ModuleCspConfigDao.selectObjectWithHash(query,
					co004ModuleCspConfigBean);

			return co004ModuleCspConfigBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver la configuración de una CSP a partir de " + cspId + " : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve los datos del csp a partir de su CSP_ID
	 * 
	 * @param cspId
	 * @return
	 * @throws Exception
	 */
	public CspsBean getCspBeanFromId(int cspId) throws Exception {

		CspsBean cspsBean = new CspsBean();
		try {
			CustomCspsDAO cspsDAO = new CustomCspsDAO();

			String queryCsps = cspsDAO.getSelectFromCspId(cspId);
			cspsBean = (CspsBean) cspsDAO.getBeanObject(queryCsps, 0);

			return cspsBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver los datos del CSP a partir de " + cspId + " : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve el MC a partir del LEA_ID
	 * 
	 * @param leaId
	 * @return
	 * @throws Exception
	 */
	public String getMcByLeaId(int leaId) throws Exception {
		CustomIntDestSystemsDAO customMcDao = new CustomIntDestSystemsDAO();
		IntDestSystemsDAO mcDao = new IntDestSystemsDAO();
		IntDestSystemsBean mcBean = new IntDestSystemsBean();

		try {
			String query = customMcDao.getSelectMcByLeadId(leaId);
			mcBean = (IntDestSystemsBean) mcDao.getBeanObject(query, 0);

			return mcBean.getINT_MC_SYSTEM_PATH();
		} catch (Exception e) {
			infoErrorLog("Error al devolver el MC a partir de " + leaId + " : " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que devuelve el LEA a partir de su id
	 * 
	 * @param leaId
	 * @return
	 * @throws Exception
	 */
	public LeasBean getLeaBeanById(int leaId) throws Exception {
		LeasDAO leasDao = new LeasDAO();
		LeasBean leasBean = new LeasBean();

		try {
			leasDao.setLEA_ID(leaId);
			leasDao.select(null, 0);
			leasBean = leasDao.toBean();

			return leasBean;
		} catch (Exception e) {
			infoErrorLog("Error al devolver el LEA a partir de " + leaId + " : " + e.getMessage());
			throw e;
		}
	}
}
