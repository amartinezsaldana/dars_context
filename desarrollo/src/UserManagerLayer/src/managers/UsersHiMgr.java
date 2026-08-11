package managers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;

import javax.servlet.http.HttpServletRequest;

import adBeans.ADUsersBean;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomRoleActionPermissionDAO;
import exceptions.ADException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class UsersHiMgr extends AbstractMgr {
	/**
	 * Método encargado de recuperar los datos de la petición para el Grid de peticiones multiples.
	 * 
	 * @param req
	 * @return
	 */
	public int checkUserRolePermission(HttpServletRequest req) throws RdhiManagerException{
		
		int roleActionPermissionId = 0;
		int userRoleId = Integer.parseInt(Utiles.getParameter(req, "USER_ROLE"));
		int actionDefined = Integer.parseInt(Utiles.getParameter(req, "ACTION_CODE"));
		
		try 
		{
			CustomRoleActionPermissionDAO customRolPermissionDAO = new CustomRoleActionPermissionDAO();
			//FIXME cambiar por checkUserRolePermission(String action, String role)
//			customRolPermissionDAO.setUSER_ROLE_ID(userRoleId);
//			customRolPermissionDAO.setUSER_ACTION_ID(actionDefined);
			
			String query = customRolPermissionDAO.getSelectByActionIdRoleId();
			customRolPermissionDAO.getBean(null, query, 0);
			roleActionPermissionId = customRolPermissionDAO.getROLE_ACTION_PERMISSION_ID();
			
		}  
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return roleActionPermissionId;
	}
	
	public static int checkUserRolePermission(String actionName, String roleName) throws RdhiManagerException{
		int roleActionPermissionValue = 0;

		try {
			CustomRoleActionPermissionDAO customRolPermissionDAO = new CustomRoleActionPermissionDAO();
			customRolPermissionDAO.setACTION_ATTR_NAME(actionName);
			customRolPermissionDAO.setROLE_NAME(roleName);
			
			String query = customRolPermissionDAO.getSelectByActionIdRoleId();
			customRolPermissionDAO.getBean(null, query, 0);
		
			roleActionPermissionValue = customRolPermissionDAO.getVALUE();
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(UsersHiMgr.class, e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(UsersHiMgr.class, e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return roleActionPermissionValue;
	}
	
	public static boolean canUserRoleDoAction(String actionName, String roleName) throws RdhiManagerException{
		
		int isActionPerm = checkUserRolePermission(actionName, roleName);
		if (isActionPerm == 1){
			return true;
		}
		return false;
	}
	
	public static boolean canUserRoleDoAction(String actionName,HttpServletRequest req) throws RdhiManagerException{
		
		String roleName = Utiles.getParameter(req, "urol");
		
		int isActionPerm = checkUserRolePermission(actionName, roleName);
		if (isActionPerm == 1){
			return true;
		}
		return false;
	}
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar los usuarios pertenecientes a un grupo
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
//	public String loadUsers(HttpServletRequest req) throws RdhiManagerException {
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
//			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
//			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
//			
//			infoLog("Cargando usuarios de la BBDD que pertenecen al grupo "+codGrupo);
//			inicio = Utiles.getParameterInt(req, "start", 0);
//			limit = Utiles.getParameterInt(req, "limit", -1);
//	
//			CustomUsersDAO customUsersDAO = new CustomUsersDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customUsersDAO.getTabla());
//			
//			//Obtenemos el filtro
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			FiltroRDHI f = new FiltroRDHI(SupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE,"+GruposDAO.ALIAS+".COD_GRUPO,"+UsersDAO.ALIAS+".USER_NAME", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE);
//			filtros.add(f);
//			
//			f = new FiltroRDHI(UsersDAO.ALIAS+".COD_GRUPO", codGrupo);
//			filtros.add(f);
//			
//			f = new FiltroRDHI(UsersDAO.ALIAS+".ROLE_ID", String.valueOf(connectedUser.getROLE_ID()), FiltroRDHI.NUMERIC, FiltroRDHI.MAYOR);
//			filtros.add(f);
//			
////			beans = usersDAO.getBeans(0, inicio, limit, filtros,sort, dir);
////			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			String queryUsers = customUsersDAO.getSelectForUsers(filtros);
//			//Cargar los valores desde la base de datos
//			beans = customUsersDAO.getVectorBeans(queryUsers, 0);
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			infoLog("Usuarios cargados correctamente");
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
	
	public ADUsersBean loadUser(String userName, String userRol) throws RdhiManagerException {
		ADUsersBean userBean = new ADUsersBean();
		Utiles.log.infoLog("Cargando información del usuario "+userName);
		ADMgr adMgr = null;
		try {
			//Recuperamos los datos de conexion para el AD
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			userBean = adMgr.getUserData(userName, userRol);
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (ADException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} finally {
			if(adMgr != null) {
				//Cerramos la conexion con el AD
				try {
					adMgr.close();
				} catch (ADException e) {
					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}	
			}
		}
		
		return userBean;
	}
	
	/**
	 * Metodo que que cargará los usuarios del arbol con raiz organizacion
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
//	public String loadUsersFromOrgTree(HttpServletRequest req) throws RdhiManagerException {
//		
//		Vector<?> beans = new Vector<Object>();
//		String responseMgr = null;
//		
//		try 
//		{
//			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
//			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
//			
//			infoLog("Cargando usuarios de la BBDD que pertenecen al grupo "+codGrupo);
//			CustomUsersDAO customUsersDAO = new CustomUsersDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customUsersDAO.getTabla());
//			
//			//Obtenemos el filtro
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			FiltroRDHI f = new FiltroRDHI(CustomOrganizacionDAO.ALIAS+".ORGANIZACION_NOMBRE,UNIDAD.UNIDAD_NOMBRE,ESPECIALIDAD.ESPECIALIDAD_NOMBRE," +
//					"SUPERGRUPOS.SUPERGRUPO_NOMBRE,GRUPOS.COD_GRUPO,USERS.USER_NAME", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE);
//			filtros.add(f);
//			
//			f = new FiltroRDHI(UsersDAO.ALIAS+".COD_GRUPO", codGrupo);
//			filtros.add(f);
//			
//			f = new FiltroRDHI(UsersDAO.ALIAS+".ROLE_ID", String.valueOf(connectedUser.getROLE_ID()), FiltroRDHI.NUMERIC, FiltroRDHI.MAYOR);
//			filtros.add(f);
//			
//			String queryUsers = customUsersDAO.getSelectForUsersFromOrgTree(filtros);
//			//Cargar los valores desde la base de datos
//			beans = customUsersDAO.getVectorBeans(queryUsers, 0);
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			infoLog("Usuarios cargados correctamente");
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
