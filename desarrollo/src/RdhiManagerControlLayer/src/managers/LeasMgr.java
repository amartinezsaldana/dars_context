package managers;

import hibernateBeans.AdUsersBean;
import hibernateBeans.LeaDepartmentMappingBean;
import hibernateBeans.LeasBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.LeaDepartmentMappingDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

import utilities.ADUtiles;
import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import adBeans.ADUsersBean;
import customDaos.CustomLeaDeparmentDAO;
import customDaos.CustomLeasDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

public class LeasMgr extends AbstractMgr {
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadLeas(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");
		String[] moduleList;
		int inicio;
		int limit;
		Vector<?> beans = new Vector<Object>();
		String responseMgr = null;
		
		try 
		{
			moduleList = Utiles.getParameterValues(req, "module");
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
			//String userName = UserSessionMgr.getUserName(req);
			String userName = Utiles.getParameter(req, "userName");
			
			//Cargamos la organización del usuario
			ADUsersBean adBean = loadUserDataFromAD(userName, "");
			String department = ADUtiles.getOrganizacionFromUserDN(adBean.getDN());
			LeasDAO leasDAO = new LeasDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, leasDAO.getTabla());
						
			String organization = Utiles.readConfig("organization", "DwmsConfig");
			if(Constants.ORG_GC.equals(organization)) {
				String listAsString = "'"+StringUtils.join(moduleList, "','")+"'";
				FiltroRDHI filtroGc = new FiltroRDHI("LEAS.MODULE_ID", listAsString, FiltroRDHI.NUMERIC, FiltroRDHI.IN);
				filtros.add(filtroGc);
			}
			/*Si hemos recuperado del usuario el nodo organizacion, añadiremos el filtro al combo, en otro 
			 caso cargaremos todos los registros de LEAS */
			if(department!= null && !department.isEmpty()){
				//Recuperamos el ID de la organizacion de la tabla LEAS_DEPARTMENT
				CustomLeaDeparmentDAO customLeaDepartmentDao = new CustomLeaDeparmentDAO();
				String query = customLeaDepartmentDao.getQuerySelectByOrganizationStr(department);
				LeaDepartmentMappingDAO leaDepartmentDao = new LeaDepartmentMappingDAO();
				leaDepartmentDao.setSelect(query);
				LeaDepartmentMappingBean leaDepBean = (LeaDepartmentMappingBean) leaDepartmentDao.getBeanObject(0);
				//String departmentId = String.valueOf(leaDepartmentDao.getLEA_DEPARTMENT_ID());
				//Añadimos un filtro adicional en el caso de la carga de LEAS para filtrar en funcion de la especialidad del usuario.
				FiltroRDHI filtroGcLea = new FiltroRDHI("LEAS.LEA_DEPARTMENT_ID", leaDepBean.getLEA_DEPARTMENT_ID());
				filtros.add(filtroGcLea);
			}
			beans = leasDAO.getBeans(0, inicio, limit, filtros,sort, dir);
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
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
	 * Metodo que comprueba si el alias recibido existe en BBDD
	 * 
	 * @param leaAlias
	 * @return
	 * @throws RdhiManagerException 
	 */
	public boolean existLea(String leaAlias) throws RdhiManagerException
	{
		boolean existLea = false;
		
		try 
		{
			CustomLeasDAO leasDAO = new CustomLeasDAO();
			
			String queryLeas = leasDAO.getSelectFromAlias(leaAlias);
			LeasBean leasBean = (LeasBean) leasDAO.getBeanObject(queryLeas, 0);
			if (leasBean != null)
				existLea = true;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return existLea;
	}
	
	
	//BorrComent
//	public String loadLeasByUser(HttpServletRequest req) throws RdhiManagerException {
//		
//		String sort = Utiles.getParameter(req, "sort", null);
//		String dir = Utiles.getParameter(req, "dir");
//		int inicio;
//		int limit;
//		Vector<?> beans = new Vector<Object>();
//		String responseMgr = null;
//		
//		try 
//		{
//			inicio = Utiles.getParameterInt(req, "start", 0);
//			limit = Utiles.getParameterInt(req, "limit", -1);
//
//			LeasDAO leasDAO = new LeasDAO();
//			CustomLeasDAO customLeasDao = new CustomLeasDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, leasDAO.getTabla());
//			
//			if(UserSessionMgr.getRolId(req) == UserManagementConstants.HIA_SUPER_ADMINISTRATOR ){	
//				FiltroRDHI f = new FiltroRDHI("LEAS.LEA_ID", "99", FiltroRDHI.STRING, FiltroRDHI.NOT_IN);
//				filtros.add(f);
//				beans = leasDAO.getBeans(0, inicio, limit, filtros,sort, dir);
//			}else{
//				String queryLEA = customLeasDao.getSelectByUserSuperGrupo(filtros, UserSessionMgr.getUserBean(req).getSUPERGRUPO_ID());
//				beans = leasDAO.getVectorBeans(queryLEA, 0);
//			}
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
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
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo de LEAS del arbol de administración de sistemas (LEAS) en función del usuario conectado.
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadLeasByUser(HttpServletRequest req) throws RdhiManagerException {
		
		int module;
		Vector<?> beans = new Vector<Object>();
		String responseMgr = null;
		String userName;
		
		try 
		{
			module = Utiles.getParameterInt(req, "module");
			LeasDAO leasDAO = new LeasDAO();
			
			CustomLeasDAO customLeasDao = new CustomLeasDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, leasDAO.getTabla());
			
			String organization = Utiles.readConfig("organization");
			
			if(Constants.ORG_GC.equals(organization) && (AuditConstants.HIA_MODULE == module || AuditConstants.HI1_MODULE == module)) {
				FiltroRDHI filtroGc = new FiltroRDHI("LEAS.MODULE_ID", module);
				filtros.add(filtroGc);
			}
			
		
			userName = Utiles.getParameter(req, "userName");
			
			//Anadimos el filtro por lista de codigos de grupo
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS para la carga de LEAS");
			dbUserBean = addbMgr.getUser(userName);
			
			String queryLEA = customLeasDao.getSelectByUserSuperGrupo(filtros, dbUserBean.getAD_USER_PK_ID());
			
			beans = leasDAO.getVectorBeans(queryLEA, 0);
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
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
	 * Método que devuelve los modulos disponibles para un LEA
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getModuleIdFromWarrantPkId(int warrantPkId) throws RdhiManagerException{
		String moduleString ="[";
		try {
			
			WarrantsMgr warrantMgr = new WarrantsMgr();
			WarrantsBean warrantBean = warrantMgr.getWarrantBeanByWarrantPkId(warrantPkId);
			int leaId = warrantBean.getLEA_ID();
			//0003115: Se puede añadir una petición a un LEA que no le corresponde
			CustomLeasDAO customLeasDAO = new CustomLeasDAO();
			String query = customLeasDAO.getSelectByLeaId(leaId);
			Vector<LeasBean> vectorLeas = customLeasDAO.getVectorBeans(query, 0);
			
			for(LeasBean lea : vectorLeas){
				moduleString = moduleString.concat(lea.getMODULE_ID()+ ",");
			}
		
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return moduleString.substring(0, moduleString.length() - 1) + "]";
		
	}
	
	/**
	 * Método para recuperar los datos de un LEA de BBDD a partir del request number que pasamos como parámetro.
	 * @param reqNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public LeasBean getLeaByRequestInfo(String reqNumber) throws RdhiManagerException{
		try{
			LeasBean leaBean = null;
			LeasDAO leaDao = new LeasDAO();
			WarrantsMgr warrantMgr = new WarrantsMgr();
			WarrantsDAO wDao = warrantMgr.getWarrantFromRequestNumber(reqNumber);
			leaDao.setLEA_ID(wDao.getLEA_ID());
			leaDao.select(null, 0);
			leaBean = leaDao.toBean();
			return leaBean;
			
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para cargar los datos del usuario del AD
	 * @return
	 * @throws RdhiManagerException 
	 */
	private ADUsersBean loadUserDataFromAD(String userName, String userRole) throws RdhiManagerException{
		
		try{
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			ADMgr adUserMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			
			ADUsersBean userBean = adUserMgr.getUserData(userName, userRole);
			
			return userBean;
		}catch(Exception e){
			errorLog("Se ha producido un error al cargar los datos del usuario para el filtrado del LEA", e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
}
