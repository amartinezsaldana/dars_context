package managers;

import hibernateBeans.AdHierarchyNodesBean;

import javax.servlet.http.HttpServletRequest;
import exceptions.ADException;

import utilities.ADUtiles;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import adBeans.ADUsersBean;

public class UserSessionMgr extends AbstractMgr {

	private static String userSessionName= "user";
	private static String userNameSessionName= "userName";
	private static String userDNSessionName= "userDn";
	private static String userCodGrupoSessionName= "userCodGupo";
	private static String userRolNameSessionName= "userRoleName";

	//Atributos para utilizar los valores de nodos del directorio activo almacenados en la BBDD
	private static String userHNodeId = "userNodeId";
	private static String userHNodeCode = "userNodeCode";
	
	public static void initUserSession(HttpServletRequest req){
		ADMgr adMgr = null;
		try{
			String userName = Utiles.getParameter(req, "uname");
			String rol = Utiles.getParameter(req, "urol");
			Utiles.log.infoLog("Iniciando la sesión del usuario "+userName);
			
			//Recuperamos los datos de conexion para el AD
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			//Recuperamos los datos del usuario con el rol elegido en el inicio de sesion.
			ADUsersBean userBean = adMgr.getUserData(userName, rol);
			
			Utiles.setSessionAttribute(req, userSessionName, userBean);
			Utiles.setSessionAttribute(req, userDNSessionName, userBean.getDN());
			Utiles.setSessionAttribute(req, userNameSessionName, userBean.getUSER_NAME());
			Utiles.setSessionAttribute(req, userCodGrupoSessionName, userBean.getCOD_GRUPO());
			Utiles.setSessionAttribute(req, userRolNameSessionName, userBean.getUSER_ROLE_NAME());
			
			ADDBMgr adDbMgr = new ADDBMgr();
			String HNodeCode = null;
			//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
			//Para GC la información del nodo del usuario en sesión será la correspondiente con su ubicación en el nodo del arbol del AD
//			if( Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_GC)){
//				HNodeCode =  ADUtiles.getHierarchyNodeFromDN(userBean.getDN());
//			}else if(Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_DGP)){
//				HNodeCode = userBean.getCOD_GRUPO();
//			}			
			HNodeCode = userBean.getCOD_GRUPO();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(HNodeCode);
			//Datos de los nodos del AD del usuario.
			Utiles.setSessionAttribute(req, userHNodeId, String.valueOf(adHNodeBean.getAD_H_NODE_PK_ID()) );
			Utiles.setSessionAttribute(req, userHNodeCode, adHNodeBean.getAD_H_NODE_STR());

		}
		catch(Exception e){
			Utiles.logError.errorLog(UserSessionMgr.class,"Se ha producido un error al cargar los datos del usuario en la sesión", e);
			Utiles.logError.errorLog(UserSessionMgr.class, e.getMessage(), e);
		}finally {
			//Cerramos la conexion con el AD
			if(adMgr != null) {
				try {
					adMgr.close();
				} catch (ADException e) {
					Utiles.logError.errorLog(UserSessionMgr.class, e.getMessage(), e);
				}
			}
			
		}
	}

	public static String getCodGrupo(HttpServletRequest req){
		
		return (String) Utiles.getSessionAttribute(req, userCodGrupoSessionName);
	}
	
	public static ADUsersBean getUserBean(HttpServletRequest req){
		
		ADUsersBean ub = (ADUsersBean) Utiles.getSessionAttribute(req, userSessionName);
		
		return ub;
	}
	
	public static String getUserName(HttpServletRequest req){
		
		return (String) Utiles.getSessionAttribute(req, userNameSessionName);
	}
	
	public static String getUserDN(HttpServletRequest req){
		
		return (String) Utiles.getSessionAttribute(req, userDNSessionName);
	}
	
	public static String getUserRoleName(HttpServletRequest req){
		
		return (String) Utiles.getSessionAttribute(req, userRolNameSessionName);
	}
	
	public static String getUserHNodeId(HttpServletRequest req) {
		
		return (String) Utiles.getSessionAttribute(req, userHNodeId);
	}

	public static String getUserHNodeCode(HttpServletRequest req) {
		
		return (String) Utiles.getSessionAttribute(req, userHNodeCode);
	}
	
	
	/**
	 * Método para recuperar el nombre del codGrupo de la cadena obtenida del directorio activo.
	 * Ejemplo:
	 * String Inicial => OU=PATRIMONIO,OU=PJ,OU=BARCELONA,OU=AI,OU=RootGC,DC=dars,DC=es
	 * String obtenido => PATRIMONIO;
	 * @param req
	 * @return
	 */
	public static String getCodGrupoFormated(HttpServletRequest req){
		return ADUtiles.getCodGrupo((String) Utiles.getSessionAttribute(req, userCodGrupoSessionName));
	}
	
	public static String getUserSessionName() {
		return userSessionName;
	}

//	public static void setUserSessionName(String userSessionName) {
//		UserSessionMgr.userSessionName = userSessionName;
//	}

	public static String getUserNameSessionName() {
		return userNameSessionName;
	}

//	public static void setUserNameSessionName(String userNameSessionName) {
//		UserSessionMgr.userNameSessionName = userNameSessionName;
//	}
	
	public static String getUserDNSessionName() {
		return userDNSessionName;
	}

//	public static void setUserDNSessionName(String userDNSessionName) {
//		UserSessionMgr.userDNSessionName = userDNSessionName;
//	}

	public static String getUserCodGrupoSessionName() {
		return userCodGrupoSessionName;
	}

//	public static void setUserCodGrupoSessionName(String userCodGrupoSessionName) {
//		UserSessionMgr.userCodGrupoSessionName = userCodGrupoSessionName;
//	}

//	public static void setUserRolNameSessionName(String userRolNameSessionName) {
//		UserSessionMgr.userRolNameSessionName = userRolNameSessionName;
//	}
	
	public static String getUserRolNameSessionName() {
		return userRolNameSessionName;
	}

	public static String getUserHNodeIdSessionName() {
		return userHNodeId;
	}

	public static String getUserHNodeCodeSessionName() {
		return userHNodeCode;
	}

	
}
