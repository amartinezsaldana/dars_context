package managers.hi1;

import hibernateBeans.AdUsersBean;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import managers.ADDBMgr;
import managers.UserSessionMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;
import adBeans.ADUsersBean;
import customBeans.CustomHI1GridViewBean;
import customDaos.CustomHI1GridViewDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

public class Hi1GridMgr extends AbstractMgr {
	
	/**
	 * Método donde se cargan los datos del Grid de HI1
	 */
	public String loadGridHi1Requests(HttpServletRequest req) throws RdhiManagerException {
		
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			ADUsersBean userBean = UserSessionMgr.getUserBean(req);
			
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);
			/*Para asegurarnos de que la ordenación se hace siempre en la misma tabla y evitar ambigüedades de columnas
			 * añadimos la vista de la que tenemos que obtener los datos*/
			if(ordenation.getPropertyColumn()!=null && !ordenation.getPropertyColumn().isEmpty()){
				String propertyTable = CustomHI1GridViewDAO.TABLA+"."+ordenation.getPropertyColumn();
				ordenation.setPropertyColumn(propertyTable);
			}
			
			CustomHI1GridViewDAO Hi1GridViewDao = new CustomHI1GridViewDAO();
			CustomHI1GridViewBean Hi1GridViewBean = new CustomHI1GridViewBean();
			
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr adDbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = adDbMgr.getUser(userBean.getUSER_NAME());
			
			/**Seteamos los bindparams que usamos para lose filtros de peticiones en función de los permisos especiales*/
			Hi1GridViewDao.setHashMapValue("P_USER_NAME",userBean.getUSER_NAME());
			Hi1GridViewDao.setHashMapValue("P_VISIBILITY", 1);
			Hi1GridViewDao.setHashMapValue("P_DELETED", 0);
			Hi1GridViewDao.setHashMapValue("P_MODULE", AuditConstants.HI1_MODULE);
			Hi1GridViewDao.setHashMapValue("P_USER_ID", dbUserBean.getAD_USER_PK_ID());
			
//			CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
//			String groupList = cacheUserGroupsMgr.getUserGroupList(userBean.getUSER_NAME());
			
			//Obtener query con los filtros, ordenado y para paginar
			//String query = Hi1GridViewDao.getFilterQueryString(Hi1GridViewDao.queryLoadHi1GridViewData(userBean, groupList), listaFiltros, ordenation, pagination, null);
			String query = Hi1GridViewDao.getFilterQueryString(Hi1GridViewDao.queryLoadHi1GridViewData(), listaFiltros, ordenation, pagination, null);
			ArrayList<?> beans = Hi1GridViewDao.selectItemsFromDDBB(query, Hi1GridViewBean, Hi1GridViewDao.getHashMap());

			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
			//String countQuery =  Hi1GridViewDao.getFilterQueryString(Hi1GridViewDao.queryCountHi1GridViewData(userBean, groupList), listaFiltros, ordenation, null, null);
			String countQuery =  Hi1GridViewDao.getFilterQueryString(Hi1GridViewDao.queryCountHi1GridViewData(), listaFiltros, ordenation, null, null);
			numReg = Hi1GridViewDao.executeSelectCount(countQuery, Hi1GridViewDao.getHashMap());
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
	/**
	 * Método donde se cargan los datos del Grid de HI1
	 */
	public String loadGridChildHi1Requests(HttpServletRequest req) throws RdhiManagerException {
		
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			ADUsersBean userBean = UserSessionMgr.getUserBean(req);
			
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);
			/*Para asegurarnos de que la ordenación se hace siempre en la misma tabla y evitar ambigüedades de columnas
			 * añadimos la vista de la que tenemos que obtener los datos*/
			if(ordenation.getPropertyColumn()!=null && !ordenation.getPropertyColumn().isEmpty()){
				String propertyTable = CustomHI1GridViewDAO.TABLA+"."+ordenation.getPropertyColumn();
				ordenation.setPropertyColumn(propertyTable);
			}
			
			CustomHI1GridViewDAO Hi1GridViewDao = new CustomHI1GridViewDAO();
			CustomHI1GridViewBean Hi1GridViewBean = new CustomHI1GridViewBean();
			
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr adDbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = adDbMgr.getUser(userBean.getUSER_NAME());
			
			/**Seteamos los bindparams que usamos para lose filtros de peticiones en función de los permisos especiales*/
			Hi1GridViewDao.setHashMapValue("P_USER_NAME",userBean.getUSER_NAME());
			Hi1GridViewDao.setHashMapValue("P_VISIBILITY", 1);
			Hi1GridViewDao.setHashMapValue("P_DELETED", 0);
			Hi1GridViewDao.setHashMapValue("P_MODULE", AuditConstants.HI1_MODULE);
			Hi1GridViewDao.setHashMapValue("P_USER_ID", dbUserBean.getAD_USER_PK_ID());


			String query = Hi1GridViewDao.getFilterQueryString(Hi1GridViewDao.queryLoadHi1GridChildViewData(), listaFiltros, ordenation, pagination, null);
			ArrayList<?> beans = Hi1GridViewDao.selectItemsFromDDBB(query, Hi1GridViewBean, Hi1GridViewDao.getHashMap());

			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
			String countQuery =  Hi1GridViewDao.getFilterQueryString(Hi1GridViewDao.queryCountHi1GridChildViewData(), listaFiltros, ordenation, null, null);
			numReg = Hi1GridViewDao.executeSelectCount(countQuery, Hi1GridViewDao.getHashMap());
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
//	public String loadGridHi1Requests(HttpServletRequest req) throws RdhiManagerException {
//		Vector beans = new Vector();
//		int numReg = 0;
//		String responseMgr = null;
//		
//		try 
//		{
//			int inicio = Utiles.getParameterInt(req, "start");
//			int limit = Utiles.getParameterInt(req, "limit");
//			String ordenacion = Utiles.getParameter(req, "sort");
//			String tabla = Utiles.getParameter(req, "tabla");
//			ADUsersBean hi1UserBean = UserSessionMgr.getUserBean(req);
//			
//			//Obtener las propiedades para ordenar
//			JSONArray arrayFilters;
//			arrayFilters = (JSONArray) JSONSerializer.toJSON(ordenacion);
//			JSONObject objFilter = arrayFilters.getJSONObject(0); 
//			
//			//ordenamos por tabla.columna y se pasa todo en el campo sort
//			String sort = tabla+"."+String.valueOf(objFilter.get("property"));
//			if(".COD_GRUPO".equals(sort)) {
//				sort = ("HI1_REQUESTS.COD_GRUPO");
//			}
//			String dir = String.valueOf(objFilter.get("direction"));
//			
//			CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
//			String groupList = cacheUserGroupsMgr.getUserGroupList(hi1UserBean.getUSER_NAME());
//			
//			//Obtener las peticiones
//			CustomHi1RequestsDAO hi1RequestsDAO = new CustomHi1RequestsDAO();
//			//Cargar filtros del grid
//			Vector<FiltroHI1> filtros = cargarFiltrosHI1(req, hi1RequestsDAO.getTabla());
//			for(FiltroHI1 filtro : filtros) {
//				if("COD_GRUPO".equals(filtro.getNombre())) {
//					filtro.setNombre("HI1_REQUESTS.COD_GRUPO");
//					break;
//				}
//			}
//			//Obtener query con los filtros, ordenado y para paginar
//			String querySentRequest = hi1RequestsDAO.getSelectHi1RequestsForGrid(inicio, inicio+limit, sort, dir, filtros, hi1UserBean, groupList);
//			//Cargar los valores desde la base de datos
//			beans = hi1RequestsDAO.getVectorBeans(querySentRequest, 0);				
//			
//			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
//			hi1RequestsDAO.getSelectCountHi1RequestsForGrid(filtros, hi1UserBean, groupList);
//			numReg = hi1RequestsDAO.getNumRegistros(0);
//			
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans, numReg);
//				
//		} 
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiException e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		
//		return responseMgr;
//	}

}
