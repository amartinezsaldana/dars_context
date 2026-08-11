package es.dars.lecrim.managers;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import adBeans.ADUsersBean;
import hibernateBeans.AdUsersBean;
import hibernateLecBeans.custom.CustomV001LecrimRequestsBean;
import hibernateLecDaos.custom.CustomV001LecrimRequestsDAO;
import managers.ADDBMgr;
import managers.UserSessionMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;

public class LecGridMgr extends AbstractMgr {

	public String loadGridLecRequests(HttpServletRequest req) throws Exception {
		int numReg = 0;
		String responseMgr = null;

		try {
			ADUsersBean userBean = UserSessionMgr.getUserBean(req);

			ArrayList<FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			if (ordenation.getPropertyColumn() != null && !ordenation.getPropertyColumn().isEmpty()) {
				String propertyTable = CustomV001LecrimRequestsDAO.TABLA + "." + ordenation.getPropertyColumn();
				ordenation.setPropertyColumn(propertyTable);
			}

			CustomV001LecrimRequestsDAO customLecGridViewDao = new CustomV001LecrimRequestsDAO();
			CustomV001LecrimRequestsBean customLecGridViewBean = new CustomV001LecrimRequestsBean();

			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			infoLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(userBean.getUSER_NAME());

			/**
			 * Seteamos los bindparams que usamos para los filtros de peticiones en función
			 * de los permisos especiales
			 */
			// lecGridViewDao.setHashMapValue("P_USER_NAME",userBean.getUSER_NAME());
			// lecGridViewDao.setHashMapValue("P_VISIBILITY", 1);
			customLecGridViewDao.setHashMapValue("P_DELETED", 0);
			// lecGridViewDao.setHashMapValue("P_MODULE", AuditConstants.HIA_MODULE);
			customLecGridViewDao.setHashMapValue("P_USER_ID", dbUserBean.getAD_USER_PK_ID());

			infoLog("Formamos la query del select");
			String query = customLecGridViewDao.getFilterQueryString(customLecGridViewDao.queryLoadGridViewData(),
					listaFiltros, ordenation, pagination, null);

			infoLog("Ejecutamos la query del select");
			infoLog(query);
			ArrayList<?> beans = customLecGridViewDao.selectItemsFromDDBB(query, customLecGridViewBean,
					customLecGridViewDao.getHashMap());
			infoLog("Select ejecutado");

			infoLog("Formamos la query del select count");
			String countQuery = customLecGridViewDao.getFilterQueryString(customLecGridViewDao.queryCountGridViewData(),
					listaFiltros, ordenation, null, null);

			infoLog("Ejecutamos la query del select count");
			numReg = customLecGridViewDao.executeSelectCount(countQuery, customLecGridViewDao.getHashMap());
			debugLog("Select count ejecutado");

			infoLog("Serializamos los beans");
			responseMgr = ObjectSerializer.getGsonStore("registros", beans, numReg);
			infoLog("Seralizacion terminada");

			return responseMgr;
		} catch (Exception e) {
			infoErrorLog("Error al cargar las peticiones de LECRIM en el grid: " + e.getMessage());
			throw e;
		}
	}

}
