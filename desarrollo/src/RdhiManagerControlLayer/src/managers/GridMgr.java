package managers;

import hibernateBeans.AdUsersBean;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;
import adBeans.ADUsersBean;
import customBeans.CustomDRGridViewBean;
import customDaos.CustomDRGridViewDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

public class GridMgr extends AbstractMgr {

	/**
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadGridSentRequests(HttpServletRequest req) throws RdhiManagerException {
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
				String propertyTable = CustomDRGridViewDAO.TABLA+"."+ordenation.getPropertyColumn();
				ordenation.setPropertyColumn(propertyTable);
			}
			
			CustomDRGridViewDAO DRgridViewDao = new CustomDRGridViewDAO();
			CustomDRGridViewBean DRgridViewBean = new CustomDRGridViewBean();			
			
			//CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
			//String groupList = cacheUserGroupsMgr.getUserGroupList(userBean.getUSER_NAME());
			
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(userBean.getUSER_NAME());
			
			/**Seteamos los bindparams que usamos para los filtros de peticiones en función de los permisos especiales*/
			DRgridViewDao.setHashMapValue("P_USER_NAME",userBean.getUSER_NAME());
			DRgridViewDao.setHashMapValue("P_VISIBILITY", 1);
			DRgridViewDao.setHashMapValue("P_DELETED", 0);
			DRgridViewDao.setHashMapValue("P_MODULE", AuditConstants.HIA_MODULE);
			DRgridViewDao.setHashMapValue("P_USER_ID", dbUserBean.getAD_USER_PK_ID());
			
			
			Utiles.log.debugLog("Formamos la query del select");
			//Obtener query con los filtros, ordenado y para paginar
			//String query = DRgridViewDao.getFilterQueryString(DRgridViewDao.queryLoadGridViewData(groupList), listaFiltros, ordenation, pagination, null);
			String query = DRgridViewDao.getFilterQueryString(DRgridViewDao.queryLoadGridViewData(), listaFiltros, ordenation, pagination, null);
			Utiles.log.debugLog("Ejecutamos la query del select");
			Utiles.log.debugLog(query);
			//Utiles.log.debugLog("Parametros de la query (bindparams): "+ DRgridViewDao.getHashMap().toString());
			
			ArrayList<?> beans = DRgridViewDao.selectItemsFromDDBB(query, DRgridViewBean, DRgridViewDao.getHashMap());			
			Utiles.log.debugLog("Select ejecutado");
			
			Utiles.log.debugLog("Formamos la query del select count");
			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
			String countQuery =  DRgridViewDao.getFilterQueryString(DRgridViewDao.queryCountGridViewData(), listaFiltros, ordenation, null, null);
			Utiles.log.debugLog("Ejecutamos la query del select count");
			numReg = DRgridViewDao.executeSelectCount(countQuery, DRgridViewDao.getHashMap());
			Utiles.log.debugLog("Select count ejecutado");
			
			Utiles.log.debugLog("Serializamos los beans");
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
			Utiles.log.debugLog("Seralizacion terminada");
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
	
//	/**
//	 * 
//	 * @param req
//	 * @return
//	 * @throws RdhiManagerException
//	 */
//	public String loadGridSentRequests(HttpServletRequest req) throws RdhiManagerException {
//		int numReg = 0;
//		String responseMgr = null;
//		
//		try 
//		{
//			ADUsersBean userBean = UserSessionMgr.getUserBean(req);
//	
//			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);
//			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
//			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);
//			/*Para asegurarnos de que la ordenación se hace siempre en la misma tabla y evitar ambigüedades de columnas
//			 * añadimos la vista de la que tenemos que obtener los datos*/
//			if(ordenation.getPropertyColumn()!=null && !ordenation.getPropertyColumn().isEmpty()){				
//				String propertyTable = CustomDRGridViewDAO.TABLA+"."+ordenation.getPropertyColumn();
//				ordenation.setPropertyColumn(propertyTable);
//			}
//			
//			CustomDRGridViewDAO DRgridViewDao = new CustomDRGridViewDAO();
//			CustomDRGridViewBean DRgridViewBean = new CustomDRGridViewBean();
//			
//			CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
//			String groupList = cacheUserGroupsMgr.getUserGroupList(userBean.getUSER_NAME());
//			//String groupList = "";
//			
//			/**Seteamos los bindparams que usamos para los filtros de peticiones en función de los permisos especiales*/
//			DRgridViewDao.setHashMapValue("P_USER_NAME",userBean.getUSER_NAME());
//			DRgridViewDao.setHashMapValue("P_VISIBILITY", 1);
//			DRgridViewDao.setHashMapValue("P_DELETED", 0);
//			DRgridViewDao.setHashMapValue("P_MODULE", AuditConstants.HIA_MODULE);
//			
//			Utiles.log.debugLog("Formamos la query del select");
//			//Obtener query con los filtros, ordenado y para paginar
//			String query = DRgridViewDao.getFilterQueryString(DRgridViewDao.queryLoadGridViewData(groupList), listaFiltros, ordenation, pagination, null);
//			Utiles.log.debugLog("Ejecutamos la query del select");
//			ArrayList<?> beans = DRgridViewDao.selectItemsFromDDBB(query, DRgridViewBean, DRgridViewDao.getHashMap());			
//			Utiles.log.debugLog("Select ejecutado");
//			
//			Utiles.log.debugLog("Formamos la query del select count");
//			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
//			String countQuery =  DRgridViewDao.getFilterQueryString(DRgridViewDao.queryCountGridViewData(groupList), listaFiltros, ordenation, null, null);
//			Utiles.log.debugLog("Ejecutamos la query del select count");
//			numReg = DRgridViewDao.executeSelectCount(countQuery, DRgridViewDao.getHashMap());
//			Utiles.log.debugLog("Select count ejecutado");
//			
//			Utiles.log.debugLog("Serializamos los beans");
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
//			Utiles.log.debugLog("Seralizacion terminada");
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
	
//	public String loadGridSentRequests(HttpServletRequest req) throws RdhiManagerException {
//		Vector beans = new Vector();
//		int numReg = 0;
//		String responseMgr = null;
//		
//		try 
//		{
//			int inicio = Utiles.getParameterInt(req, "start");
//			int limit = Utiles.getParameterInt(req, "limit");
//			String ordenacion = Utiles.getParameter(req, "sort");
//			//String tabla = Utiles.getParameter(req, "tabla");
//			String tabla = "SENT_REQUESTS";
//			ADUsersBean userBean = UserSessionMgr.getUserBean(req);
//			
//			//Obtener las propiedades para ordenar
//			JSONArray arrayFilters;
//			arrayFilters = (JSONArray) JSONSerializer.toJSON(ordenacion);
//			JSONObject objFilter = arrayFilters.getJSONObject(0); 
//			
//			//ordenamos por tabla.columna y se pasa todo en el campor sort
//			String sort = tabla+"."+String.valueOf(objFilter.get("property"));
//			if(".READABLE_COD_GRUPO".equals(sort)) {
//				 sort = "COD_GRUPO";
//			}
//			
//			String dir = String.valueOf(objFilter.get("direction"));
//			
//			//Obtener las peticiones
//			CustomSentRequestsDAO sentRequestsDAO = new CustomSentRequestsDAO();
//			//Cargar filtros del grid
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, sentRequestsDAO.getTabla());
//			for(FiltroRDHI filtro : filtros) {
//				if("READABLE_COD_GRUPO".equals(filtro.getNombre())) {
//					filtro.setNombre("COD_GRUPO");
//					break;
//				}
//			}
//			CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
//			String groupList = cacheUserGroupsMgr.getUserGroupList(userBean.getUSER_NAME());
//			
//			//Obtener query con los filtros, ordenado y para paginar
//			String querySentRequest = sentRequestsDAO.getSelectSentRequestsForGrid(inicio, inicio+limit, sort, dir, filtros, userBean, groupList);
//			//Cargar los valores desde la base de datos
//			beans = sentRequestsDAO.getVectorBeans(querySentRequest, 0);				
//			
//			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
//			sentRequestsDAO.getSelectCountSentRequestsForGrid(filtros, userBean, groupList);
//			numReg = sentRequestsDAO.getNumRegistros(0);
//			
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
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
