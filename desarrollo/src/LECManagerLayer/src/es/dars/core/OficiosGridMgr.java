package es.dars.core;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import adBeans.ADUsersBean;
import hibernateBeans.AdUsersBean;
import hibernateLecBeans.V002OficiosBean;
import hibernateLecBeans.custom.CustomV001LecrimRequestsBean;
import hibernateLecDaos.custom.CustomV001LecrimRequestsDAO;
import hibernateLecDaos.custom.CustomV002OficiosDAO;
import managers.ADDBMgr;
import managers.UserSessionMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;

public class OficiosGridMgr extends AbstractMgr {
	
	
	/**
	 * Metodo que devuelve los datos para cargar el grid de Oficios
	 * 
	 * @param req
	 * @return
	 * @throws Exception
	 */
	public String loadGridOficios(HttpServletRequest req) throws Exception{
		int numReg = 0;		
		String responseMgr = null;
		
			try
			{
				ADUsersBean userBean = UserSessionMgr.getUserBean(req);
				
				ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);
				PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
				OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);
				
				if(ordenation.getPropertyColumn()!=null && !ordenation.getPropertyColumn().isEmpty()){				
					String propertyTable = CustomV002OficiosDAO.TABLA+"."+ordenation.getPropertyColumn();
					ordenation.setPropertyColumn(propertyTable);
				}
				
				CustomV002OficiosDAO customOficiosGridViewDao = new CustomV002OficiosDAO();
				V002OficiosBean oficiosBean = new V002OficiosBean();
				
				AdUsersBean dbUserBean = new AdUsersBean();
				ADDBMgr addbMgr = new ADDBMgr();
				infoLog("Recuperamos el id de usuario de la tabla AD_USERS");
				dbUserBean = addbMgr.getUser(userBean.getUSER_NAME());
				
				/**Seteamos los bindparams que usamos para los filtros de peticiones en función de los permisos especiales*/
//				lecGridViewDao.setHashMapValue("P_USER_NAME",userBean.getUSER_NAME());
//				lecGridViewDao.setHashMapValue("P_VISIBILITY", 1);
				customOficiosGridViewDao.setHashMapValue("P_DELETED", 0);
//				lecGridViewDao.setHashMapValue("P_MODULE", AuditConstants.HIA_MODULE);
				customOficiosGridViewDao.setHashMapValue("P_USER_ID", dbUserBean.getAD_USER_PK_ID());
							
				Utiles.log.infoLog("Formamos la query del select");
				String query = customOficiosGridViewDao.getFilterQueryString(customOficiosGridViewDao.queryLoadGridViewData(), listaFiltros, ordenation, pagination, null);
				
				Utiles.log.infoLog("Ejecutamos la query del select");
				Utiles.log.infoLog(query);	
				ArrayList<?> beans = customOficiosGridViewDao.selectItemsFromDDBB(query, oficiosBean, customOficiosGridViewDao.getHashMap());			
				Utiles.log.infoLog("Select ejecutado");
				
				Utiles.log.infoLog("Formamos la query del select count");
				String countQuery =  customOficiosGridViewDao.getFilterQueryString(customOficiosGridViewDao.queryCountGridViewData(), listaFiltros, ordenation, null, null);
				
				Utiles.log.infoLog("Ejecutamos la query del select count");
				numReg = customOficiosGridViewDao.executeSelectCount(countQuery, customOficiosGridViewDao.getHashMap());
				Utiles.log.debugLog("Select count ejecutado");
				
				Utiles.log.infoLog("Serializamos los beans");
				responseMgr = ObjectSerializer.getGsonStore("registros", beans,numReg);
				Utiles.log.infoLog("Seralizacion terminada");
				
				return responseMgr;
			}
			catch(Exception e) {
				throw e;
			}
}

}
