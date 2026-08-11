package managers.warrantModule;

import hibernateBeans.AdUsersBean;
import hibernateBeans.Hi1RequestsBean;
import hibernateBeans.SentRequestsBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import managers.ADDBMgr;
import managers.UserSessionMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.GroupByObject;
import utilities.filters.GroupFilter;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;
import adBeans.ADUsersBean;
import customBeans.CustomDRGridViewBean;
import customBeans.CustomHI1GridViewBean;
import customBeans.CustomWarrantGridViewBean;
import customBeans.CustomWarrantsDataBean;
import customDaos.CustomDRGridViewDAO;
import customDaos.CustomHI1GridViewDAO;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomWarrantGridViewDAO;
import customDaos.CustomWarrantsDAO;
import customDaos.CustomWarrantsDataDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import exceptions.RdhiSQLConnectionException;

public class WarrantsModuleMgr extends AbstractMgr {

	/**
	 * Método que obtiene los Mandamientos Judiciales
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadWarrants(HttpServletRequest req) throws RdhiManagerException {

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
				String propertyTable = CustomWarrantGridViewDAO.TABLA+"."+ordenation.getPropertyColumn();
				ordenation.setPropertyColumn(propertyTable);
			}
			
			CustomWarrantGridViewDAO warrantGridViewDao = new CustomWarrantGridViewDAO();
			CustomWarrantGridViewBean warrantGridViewBean = new CustomWarrantGridViewBean();
			
			/*CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
			String groupList = cacheUserGroupsMgr.getUserGroupList(userBean.getUSER_NAME());*/
			
			GroupFilter groupBy = warrantGridViewDao.getGroupByLoadGridFilter();
			
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(userBean.getUSER_NAME());
			
			warrantGridViewDao.setHashMapValue("P_USER_NAME",userBean.getUSER_NAME());
			warrantGridViewDao.setHashMapValue("P_VISIBILITY", 1);
			warrantGridViewDao.setHashMapValue("P_MODULE_HIA", AuditConstants.HIA_MODULE);
			warrantGridViewDao.setHashMapValue("P_MODULE_HI1", AuditConstants.HI1_MODULE);
			warrantGridViewDao.setHashMapValue("P_DELETED", 0);
			warrantGridViewDao.setHashMapValue("P_USER_ID", dbUserBean.getAD_USER_PK_ID());
			//El warrantRootId de los mandamientos que se muestren serán 0 por defecto
			warrantGridViewDao.setHashMapValue("WARRANT_ROOT_ID", 0);
					
			//Obtener query con los filtros, ordenado y para paginar
			//String query = warrantGridViewDao.getFilterQueryString(warrantGridViewDao.queryLoadWarrantGridViewData(userBean, groupList), listaFiltros, ordenation, pagination, groupBy);
			String query = warrantGridViewDao.getFilterQueryString(warrantGridViewDao.queryLoadWarrantGridViewData(), listaFiltros, ordenation, pagination, groupBy);
			ArrayList<?> beans = warrantGridViewDao.selectItemsFromDDBB(query, warrantGridViewBean, warrantGridViewDao.getHashMap());

			
			/*GroupFilter groupByListTest = new GroupFilter();
			ArrayList<GroupByObject> list = new ArrayList<GroupByObject>();
			GroupByObject groupObjTest = new GroupByObject("WARRANT_PK_ID", warrantGridViewDao.TABLA);
			list.add(groupObjTest);
			groupByListTest.setGroupByList(list);*/
			
			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
			String countQuery =  warrantGridViewDao.getFilterQueryString(warrantGridViewDao.queryCountWarrantGridViewData(), listaFiltros, null, null, groupBy);
			//String countQuery =  warrantGridViewDao.getFilterQueryString(warrantGridViewDao.queryCountWarrantGridViewData(), listaFiltros, ordenation, null, groupBy);
//			String countQuery =  warrantGridViewDao.getFilterQueryString(warrantGridViewDao.queryCountWarrantGridViewData(userBean, groupList), listaFiltros, ordenation, null, groupBy);
			/*TODO al ejecutar un selecCount hacerlo como en este ejemplo en el resto de la aplicación, pero intentar incluirlo dentro del método 
			 * AbstractDAO.executeSelectCount(), de esta forma todos los counts de spring deberian de ejecutarse de la misma manera.*/
			String finalCountQuery = "SELECT COUNT(*) FROM ("+countQuery +")";
			numReg = warrantGridViewDao.executeSelectCount(finalCountQuery, warrantGridViewDao.getHashMap());
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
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
//	public String loadWarrants(HttpServletRequest req) throws RdhiManagerException {
//
//		String responseMgr = null;
//		Vector beans = new Vector();
//		Vector beansWarrantsNoPerm = new Vector();
//		int numReg = 0;
//
//		try {
//
//			int inicio = Utiles.getParameterInt(req, "start");
//			int limit = Utiles.getParameterInt(req, "limit");
//			String ordenacion = Utiles.getParameter(req, "sort");
//			String tabla = Utiles.getParameter(req, "tabla");
//			ADUsersBean userBean = UserSessionMgr.getUserBean(req);
//
//			//Obtener las propiedades para ordenar
//			JSONArray arrayFilters;
//			arrayFilters = (JSONArray) JSONSerializer.toJSON(ordenacion);
//			JSONObject objFilter = arrayFilters.getJSONObject(0); 
//
//			//ordenamos por tabla.columna y se pasa todo en el campor sort
//			String sort = tabla+"."+String.valueOf(objFilter.get("property"));
//			if(".COD_GRUPO".equals(sort)) {
//				sort = ("SENT_REQUESTS.COD_GRUPO|| HI1_REQUESTS.COD_GRUPO");
//			}
//			String dir = String.valueOf(objFilter.get("direction"));
//
//			//Obtenemos TODOS los Mandamientos Judiciales
//			CustomWarrantsForWarrantModuleDAO customWarrantsDAO = new CustomWarrantsForWarrantModuleDAO();
//
//			//Cargar filtros del grid
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customWarrantsDAO.getTabla());
//
//			for(FiltroRDHI filtro : filtros) {
//				if("COD_GRUPO".equals(filtro.getNombre())) {
//					filtro.setNombre("SENT_REQUESTS.COD_GRUPO|| HI1_REQUESTS.COD_GRUPO");
//					break;
//				}
//			}
//			//Recuperamos los grupos del usuario cacheados en la BBDD
//			CacheUserGroupsMgr cugMgr = new CacheUserGroupsMgr();
//			String groupList = cugMgr.getUserGroupList(userBean.getUSER_NAME());
//
//			//Obtener query con los filtros, ordenado y para paginar
//			String query = customWarrantsDAO.getSelectWarrants(inicio, inicio+limit, sort, dir, filtros, userBean,groupList);
//
//			//Cargar los valores desde la base de datos 
//			beans = customWarrantsDAO.getVectorBeans(query, 0);
//
//			//			//Cargamos los mandamientos para los que no tengo permisos de visualizacion
//			//			WarrantsDAO warrantsDAO = new WarrantsDAO();
//			//			String queryWarrantsNoPerm = customWarrantsDAO.getSelectWarrantsNoPerm(filtros, userBean, groupList);
//			//			//Cargar los valores desde la base de datos 
//			//			beansWarrantsNoPerm = warrantsDAO.getVectorBeans(queryWarrantsNoPerm, 0);
//			//			
//			//			//Eliminamos los mandamientos que no puedo visualizar
//			//			boolean findBean = false;
//			//			for (int j = 0; j < beansWarrantsNoPerm.size(); ++j){
//			//				findBean = false;
//			//				for (int i = 0; i < beans.size() && !findBean; ++i){
//			//					if (((CustomWarrantsForWarrantModuleBean) beans.get(i)).compare((WarrantsBean) beansWarrantsNoPerm.get(j))){
//			//						beans.remove(i);
//			//						findBean = true;
//			//					}
//			//				}
//			//			}
//
//			CustomWarrantsForWarrantModuleDAO customWarrantsDAOcount = new CustomWarrantsForWarrantModuleDAO();
//			customWarrantsDAOcount.getSelectCountWarrants(filtros, userBean,groupList);
//			numReg = customWarrantsDAOcount.getNumRegistros(0);
//			infoLog("Numero de Registros totales: "+numReg);
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans, numReg);
//
//		}
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiDAOException e) 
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
//
//	}

	/**
	 * Método que carga las peticiones HIA para el módulo de Mandamientos Judiciales
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	//	public String loadSentRequestForWarrantModule(HttpServletRequest req) throws RdhiManagerException {
	//		
	//		String responseMgr = null;
	//		Vector beans;
	////		Vector beans1;
	//		int numReg = 0;
	//		
	//		try {
	//			
	//			int inicio = Utiles.getParameterInt(req, "start");
	//			int limit = Utiles.getParameterInt(req, "limit");
	//			String ordenacion = Utiles.getParameter(req, "sort");
	//			String tabla = Utiles.getParameter(req, "tabla");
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
	//			String dir = String.valueOf(objFilter.get("direction"));
	//			
	//			//Obtenemos TODOS los Mandamientos Judiciales
	//			CustomSentRequestsDAO customSentRequestsDAO = new CustomSentRequestsDAO();
	//			
	//			//Cargar filtros del grid
	//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
	//			
	//			CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
	//			String groupList = cacheUserGroupsMgr.getUserGroupList(userBean.getUSER_NAME());
	//			
	//			//Obtener query con los filtros, ordenado y para paginar
	//			String query = customSentRequestsDAO.getSelectSentRequestsForWarrantModule(inicio, inicio+limit, sort, dir, filtros, userBean, groupList);
	//			
	//			//Cargar los valores desde la base de datos
	//			beans = customSentRequestsDAO.getVectorBeans(query, 0);
	//			
	//			CustomSentRequestsDAO customCountSentRequestsDAO = new CustomSentRequestsDAO();
	//			customCountSentRequestsDAO.getSelectCountSentRequestsForWarrantModule(inicio, inicio+limit, sort, dir, filtros, userBean, groupList);
	////			beans1 = customCountSentRequestsDAO.getVectorBeans(query1, 0);
	////			numReg = beans1.size();
	//			numReg = customCountSentRequestsDAO.getNumRegistros(0);
	//			
	//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
	//			
	//		}
	//		catch (ParamRequestException e)
	//		{
	//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	//			throw new RdhiManagerException(e.getMessage());
	//		} 
	//		catch (RdhiDAOException e) 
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
	//		
	//	}
	public String loadSentRequestForWarrantModule(HttpServletRequest req) throws RdhiManagerException {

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
			String query = DRgridViewDao.getFilterQueryString(DRgridViewDao.queryLoadGridViewData(), listaFiltros, ordenation, pagination, null);
			Utiles.log.debugLog("Ejecutamos la query del select");
			ArrayList<?> beans = DRgridViewDao.selectItemsFromDDBB(query, DRgridViewBean, DRgridViewDao.getHashMap());			
			Utiles.log.debugLog("Select ejecutado");
			
			Utiles.log.debugLog("Formamos la query del select count");
			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
			String countQuery =  DRgridViewDao.getFilterQueryString(DRgridViewDao.queryCountGridViewData(), listaFiltros, ordenation, null, null);
			Utiles.log.debugLog("Ejecutamos la query del select count");
			numReg = DRgridViewDao.executeSelectCount(countQuery, DRgridViewDao.getHashMap());
			Utiles.log.debugLog("Select count ejecutado");
			//Obtener query con los filtros, ordenado y para paginar
//			String query = DRgridViewDao.getFilterQueryString(DRgridViewDao.queryLoadGridViewData(userBean, groupList), listaFiltros, ordenation, pagination, null);
//			ArrayList<?> beans = DRgridViewDao.selectItemsFromDDBB(query, DRgridViewBean, DRgridViewDao.getHashMap());
//
//			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
//			String countQuery =  DRgridViewDao.getFilterQueryString(DRgridViewDao.queryCountGridViewData(userBean, groupList), listaFiltros, ordenation, null, null);
//			//DRgridViewDao.queryCountGridViewData(userBean, groupList);
//			numReg = DRgridViewDao.executeSelectCount(countQuery, DRgridViewDao.getHashMap());

			Utiles.log.debugLog("Serializamos los beans");
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
			Utiles.log.debugLog("Seralizacion terminada");
			
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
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
	 * Método que obtiene todas las peticiones HI1 para el modulo de Mandamientos Judiciales
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	//	public String loadHi1RequestForWarrantModule(HttpServletRequest req) throws RdhiManagerException {
	//		
	//		Vector beans = new Vector();
	//		Vector beans1 = new Vector();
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
	//			String warrantPkId = Utiles.getParameter(req, "warrantPkId");
	//			
	//			//Obtener las propiedades para ordenar
	//			JSONArray arrayFilters;
	//			arrayFilters = (JSONArray) JSONSerializer.toJSON(ordenacion);
	//			JSONObject objFilter = arrayFilters.getJSONObject(0); 
	//			
	//			//ordenamos por tabla.columna y se pasa todo en el campo sort
	//			String sort = String.valueOf(objFilter.get("property"));
	//			if ("FIELD_VALUE".equals(sort)){
	//				sort = "INPUT_FIELD_VALUE";
	//			}
	//			String dir = String.valueOf(objFilter.get("direction"));
	//			
	//			//Obtener las peticiones
	//			CustomHi1RequestsDAO hi1RequestsDAO = new CustomHi1RequestsDAO();
	//			//Cargar filtros del grid
	//			Vector<FiltroHI1> filtros = cargarFiltrosHI1(req, hi1RequestsDAO.getTabla());
	//			
	//			CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
	//			String groupList = cacheUserGroupsMgr.getUserGroupList(hi1UserBean.getUSER_NAME());
	//			
	//			//Obtener query con los filtros, ordenado y para paginar
	//			String querySentRequest = hi1RequestsDAO.getSelectHi1RequestsForWarrantModule(inicio, inicio+limit, sort, dir, filtros, hi1UserBean, groupList);
	//			//Cargar los valores desde la base de datos
	//			beans = hi1RequestsDAO.getVectorBeans(querySentRequest, 0);				
	//			
	//			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
	//			String query1 = customHi1RequestsDAO.getSelectCountHi1RequestsForWarrantModule(inicio, inicio+limit, sort, dir, filtros, hi1UserBean, groupList);
	//			beans1 = customHi1RequestsDAO.getVectorBeans(query1, 0);
	//			numReg = beans1.size();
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
	//		
	//	}
	public String loadHi1RequestForWarrantModule(HttpServletRequest req) throws RdhiManagerException {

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
	 * Método que verifica si una peticion es la ultima en ser confirmada o no
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int checkIfIsLastPetitionConfirmed(int warrantPkId) throws RdhiManagerException {

		int num = 0;
		Vector beans = new Vector();

		try {
			CustomSentRequestsDAO customSentRequestsDAO = new CustomSentRequestsDAO();
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();

			String query = customSentRequestsDAO.checkIfIsLastPetitionConfirmed(warrantPkId);
			beans = sentRequestsDAO.getVectorBeans(query, 0);

			num = beans.size();	

		} catch (Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return num;
	}

	/**
	 * Método que carga los datos del Mandamiento Judicial
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadWarrantData (HttpServletRequest req) throws RdhiManagerException {

		CustomWarrantsDataBean bean = new CustomWarrantsDataBean();		
		String responseMgr = null;

		try {	

			//Recogemos los parametros del grid
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");

			//Obtener las peticiones
			CustomWarrantsDataDAO warrantsDataDAO = new CustomWarrantsDataDAO();		// Creamos objeto customDao de los datos a mostrar			

			String query = warrantsDataDAO.getSelectWarrantData(warrantPkId);

			//Cargar los valores desde la base de datos
			bean = (CustomWarrantsDataBean) warrantsDataDAO.getBeanObject(query, 0);

			responseMgr = ObjectSerializer.BeanToJSON(bean);

		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), "Error en ParamRequest --> " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), "Error en RDHIException --> "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), "Error en Exception --> " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}


		return responseMgr;

	}

	/**
	 * Método que obtiene el WARRANT_ID_XML de el Id de una peticion
	 * @param sentRequestId
	 * @return
	 * @throws Exception
	 */
	public String getWarrantIdXmlfromSentRequestsId(int sentRequestId) throws Exception {

		String warrantIdXml = null;

		try {

			WarrantsDAO warrantsDao = new WarrantsDAO();
			CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
			String query = customWarrantsDAO.getIdXmlfromSentReq(sentRequestId);
			WarrantsBean bean = (WarrantsBean) warrantsDao.getBeanObject(query, 0);

			warrantIdXml = bean.getWARRANT_ID_XML();

		}
		catch (Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return warrantIdXml;
	}

	/**
	 * Método que verifica si el Mandamiento Judicial contiene peticiones por confirmar aún, 
	 * Actualizar o no el estado del Mandamiento
	 * @param warrantId
	 * @throws RdhiManagerException
	 */
	public void updateWarrantStateFromRequestsConfirmed(String warrantIdXml) throws RdhiManagerException {

		Vector beansHia = new Vector();
		Vector beansHi1 = new Vector();

		try {

			WarrantsDAO warrantsDao = new WarrantsDAO();
			CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
			String query00 = customWarrantsDAO.getWarrantPkIdfromWarrantIdXml(warrantIdXml);
			WarrantsBean beans = (WarrantsBean) warrantsDao.getBeanObject(query00, 0);

			/*Comprobamos si hay peticiones HIA sin confirmar*/
			CustomSentRequestsDAO customSentRequestsDAO = new CustomSentRequestsDAO();
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			String query = customSentRequestsDAO.checkIfIsLastPetitionConfirmed(beans.getWARRANT_PK_ID());
			beansHia = sentRequestsDAO.getVectorBeans(query, 0);

			/*Comprobamos si hay peticiones HI1 sin confirmar*/
			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			String query1 = customHi1RequestsDAO.checkIfIsLastHi1RequestConfirmed(beans.getWARRANT_PK_ID());
			beansHi1 = hi1RequestsDAO.getVectorBeans(query1, 0);

			/*Hacmeos la comprobacion y actualizamos*/
			if (beansHia.size() == 0){	//No hay peticiones HIA por confirmar
				if (beansHi1.size() == 0){
					WarrantsDAO warrDao = new WarrantsDAO();
					warrDao.setWARRANT_PK_ID(beans.getWARRANT_PK_ID());
					warrDao.select(null, 0);

					warrDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_TRAMITADO);
					warrDao.update(null, 0);
				} else {
					return;
				}
			} else {
				return;
			}

		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}


	}

	//	public String getWarrantIdXmlfromSentRequestsId(int sentRequestId) throws Exception {
	//		
	//		String warrantIdXml = null;
	//		
	//		try {
	//			
	//			WarrantsDAO warrantsDao = new WarrantsDAO();
	//			CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
	//			String query = customWarrantsDAO.getIdXmlfromSentReq(sentRequestId);
	//			WarrantsBean bean = (WarrantsBean) warrantsDao.getBeanObject(query, 0);
	//			
	//			warrantIdXml = bean.getWARRANT_ID_XML();
	//			
	//		}
	//		catch (Exception e){
	//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	//			throw new RdhiManagerException(e.getMessage());
	//		}
	//		
	//		return warrantIdXml;
	//	}

	/**
	 * Método que actualiza la columna WARRANT_REQUEST_TYPE_ID de la tabla de WARRANTS
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public void updateWarrantRequestTypeId (HttpServletRequest req) throws RdhiManagerException {


		try {

			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			int moduleId = Utiles.getParameterInt(req, "moduleId");

			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantPkId);
			warrantsDAO.select(null, 0);

			/*Para cambiar el WARRANT_REQUEST_TYPE_ID de la tabla de WARRANTS tenemos que comprobar si antes habia peticiones HIA o HI1
			 * dependiendo de eso, pondremos un valor u otro*/
			CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			String query = customSentReqDao.getSentRequestsFromWarrantPkId(warrantPkId);
			Vector beansHia = sentReqDao.getVectorBeans(query, 0);

			CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			//String query1 = customHi1ReqDao.getHi1RequestsFromWarrantPkId(warrantPkId);
			String query1 = customHi1ReqDao.getSelectFromWarrantPkId(warrantPkId);
			Vector beansHi1 = hi1ReqDao.getVectorBeans(query1, 0);

			/*Si añadimos peticiones HIA*/
			if (moduleId == AuditConstants.HIA_MODULE){
				if (beansHia.size() == 0){	
					warrantsDAO.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD_ILC);
				} else if (beansHi1.size() == 0){
					warrantsDAO.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD);
				}
			} else if (moduleId == AuditConstants.HI1_MODULE){
				if (beansHia.size() == 0){	
					warrantsDAO.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_ILC);
				} else if (beansHi1.size() == 0){
					warrantsDAO.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD_ILC);
				}
			}

			warrantsDAO.update(null, 0);

		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

	}

	/**
	 * Método que informa al usuario si cuelgan peticiones de ese Mandamiento en estado RECHAZADO tanto HIA como HI1
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean getRejectedRequests (int warrantPkId) throws RdhiManagerException {

		boolean rejected = false;

		try {

			CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			String query = customSentReqDao.getRejectRequests(warrantPkId);
			Vector beansHia = sentReqDao.getVectorBeans(query, 0);

			CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			String queryhi1 = customHi1ReqDao.getHi1RequestRejected(warrantPkId);
			Vector beansHi1 = hi1ReqDao.getVectorBeans(queryhi1, 0);

			if (beansHi1.size() != 0 || beansHia.size() != 0){
				rejected = true;
			}

		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return rejected;
	}


	/**
	 * Método que nos da el numero de peticiones rechazadas que tiene una Mandamiento Judicial
	 */
	public int getHiaRejectedRequests(int warrantPkId) throws RdhiManagerException {

		int rejected = 0;

		try {

			CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			String query = customSentReqDao.getRejectRequests(warrantPkId);
			Vector beansHia = sentReqDao.getVectorBeans(query, 0);

			rejected = beansHia.size();

		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return rejected;
	}
	
	
	/**
	 * Metodo que devuelve los datos del mandamiento a partir del campo WARRANT_ID_XML
	 * 
	 * @param warrantIdXml
	 * @return
	 * @throws RdhiManagerException
	 */
	public WarrantsBean getWarrantDataFromWarrantIdXml(String warrantIdXml) throws RdhiManagerException {
		WarrantsBean warrantBean = new WarrantsBean();
		
		try {
			CustomWarrantsDAO customWarrantsDAO = new  CustomWarrantsDAO();
			WarrantsDAO warrant = new WarrantsDAO();	
			warrantBean  =(WarrantsBean) warrant.getBeanObject(customWarrantsDAO.getSelectFromIdXml(warrantIdXml), 0);
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return warrantBean;
	}
	
	
	/**
	 * Metodo que devuelve los datos del mandamiento a partir del campo WARRANT_PK_ID
	 * 
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public WarrantsBean getWarrantDataFromWarrantPkId(int warrantPkId) throws RdhiManagerException {
		WarrantsBean warrantBean = new WarrantsBean();
		WarrantsDAO warrantDao = new WarrantsDAO();	
		
		try {		
			warrantDao.setWARRANT_PK_ID(warrantPkId);
			warrantDao.select(null, 0);
			warrantBean = warrantDao.toBean();
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return warrantBean;
	}
	

	/**
	 * Metodo que actualiza todas el campo CO001_STATE_ID de todas peticiones de un mandamiento de HIA 
	 * que se tengan un RDHI_STATE y un CO001_PROCESS_STATE determinados
	 * 
	 * @param warrantPkId
	 * @param rdhiStateId
	 * @param previousProcessId
	 * @param newProcessId
	 * @throws RdhiManagerException
	 */
	public void updateHiaCO001ProcessIdFromWarrant(int warrantPkId, int rdhiStateId, int previousProcessId, int newProcessId) throws Exception{
		CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		
		try {
			String update = customSentReqDao.getUpdateSentRequestsCO001ProcessIdFromWarrantPkId(warrantPkId, rdhiStateId, previousProcessId, newProcessId);
			sentReqDao.getBeanObject(update, 0);		
			
		}catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	
	
	/**
	 * Metodo que devuelve los datos de una lista de mandamientos
	 * 
	 * @param warrantPkIdList
	 * @return
	 * @throws RdhiManagerException
	 */
	public Vector<WarrantsBean> getWarrantsData(String warrantPkIdList) throws RdhiManagerException{
		CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
		WarrantsDAO warrantDao = new WarrantsDAO();
		Vector<WarrantsBean> warrantsData = new Vector();
		
		try {
			String select = customWarrantsDAO.getSelectWarrantsData(warrantPkIdList);
			warrantsData = (Vector<WarrantsBean>)warrantDao.getVectorBeans(select, 0);
		}catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return warrantsData;
	}
	
	/**
	 * Metodo que actualiza los mandamientos con el usuario que lo esta confirmando (Confirmacion Masiva)
	 * 
	 * @param warrantPkIdList
	 * @param userName
	 * @throws RdhiManagerException
	 */
	public void updateWarrantsEditingUser(String warrantPkIdList, String userName) throws RdhiManagerException{
		CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
		WarrantsDAO warrantDao = new WarrantsDAO();
		
		try {
			String update = customWarrantsDAO.getUpdateWarrantsEditingUser(warrantPkIdList, userName);
			warrantDao.getBeanObject(update, 0);			
		}catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Metodo que devuelve las peticiones de HIA de un mandamiento que podran ser confirmadas (Confirmacion Masiva)
	 * 
	 * @param warrantPkId
	 * @return
	 * @throws Exception
	 */
	public Vector<SentRequestsBean> getHiaRequestsToConfirm(int warrantPkId) throws Exception{
		Vector<SentRequestsBean> hiaRequests = new Vector<SentRequestsBean>();
		CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		
		try {
			String select = customSentReqDao.getSentRequestsToConfirmFromWarrantPkId(warrantPkId);
			hiaRequests = sentReqDao.getVectorBeans(select, 0);
		}
		catch (Exception e) {
			infoErrorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
			throw e;
		}
		
		return hiaRequests;
	}
	
	
	/**
	 * Metodo que devuelve las peticiones de HI1 de un mandamiento que podran ser confirmadas (Confirmacion Masiva)
	 * 
	 * @param warrantPkId
	 * @return
	 * @throws Exception
	 */
	public Vector<Hi1RequestsBean> getHi1RequestsToConfirm(int warrantPkId) throws Exception{
		Vector<Hi1RequestsBean> hi1Requests = new Vector<Hi1RequestsBean>();
		CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
		Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
		
		try {
			String select = customHi1ReqDao.getHi1RequestsToConfirmFromWarrantPkId(warrantPkId);
			hi1Requests = hi1ReqDao.getVectorBeans(select, 0);
		}
		catch (Exception e) {
			infoErrorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
			throw e;
		}
		
		return hi1Requests;
	}
}
