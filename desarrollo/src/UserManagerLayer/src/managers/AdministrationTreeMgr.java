package managers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Vector;

import javax.naming.directory.SearchControls;
import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.UtilesJson;
import utilities.manager.AbstractMgr;
import adBeans.ADOrgUnitBean;
import adBeans.ADUsersBean;
import exceptions.ADException;
import exceptions.RdhiManagerException;

public class AdministrationTreeMgr extends AbstractMgr {


	/**
	 * Método para cargar los datos correspondientes al arbol de los usuarios y generar el json para mostrarlo.
	 * @param req
	 * @param level
	 * @param connectedUserBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public JSONArray loadUsersHierarchyTreeByLevel(HttpServletRequest req,  ADUsersBean connectedUserBean)throws RdhiManagerException{
		Utiles.log.infoLog("Cargando árbol de usuarios...");
		
		JSONArray jArrayRes = new JSONArray();
		String userOU = "";
		String responseMgr = null;
		String userResponseMgr = null;
		Vector<ADOrgUnitBean> ouList = new Vector<ADOrgUnitBean>();
		Vector<ADUsersBean> usuarios = new Vector<ADUsersBean>();
		ADMgr adMgr = null;
		try {
			//Recuperamos los datos de conexion para el AD
			Utiles.log.debugLog("Leyendo properties de DwmsConfig");
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			//Valdra 0 si es el nodo inicial
			//Nivel del nodo seleccionado
			int level = Utiles.getParameterInt(req, "level", 0);
			//Obtenemos el filtro
			String filtro = Utiles.getParameter(req, "filterParam", "");
			
			Utiles.log.infoLog("Conectando al directorio activo");
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			
			ADUsersBean connectedUser = UserSessionMgr.getUserBean(req);
			
			if (null != filtro && !filtro.isEmpty()){
				//Cargamos una lista de usuarios
				userOU = connectedUser.getDN();//adMgr.getUserOU(connectedUserBean.getUSER_NAME());
				userOU = userOU.substring(userOU.indexOf(",")+1, userOU.length());
				Utiles.log.infoLog("Cargando usuarios filtrados para la OU: "+userOU);
				usuarios = adMgr.loadUsersFromOU(userOU, connectedUser.getUSER_NAME(), filtro);
				responseMgr = ObjectSerializer.getJsonStore("registros", ouList, ouList.size());
				userResponseMgr = ObjectSerializer.getJsonStore("registros", usuarios, usuarios.size());
			}
			else{
				//Si level = 0 cargamos la OU del usuario
				//else cargamos las OUs o los usuarios
				
				if (level == 0){
					Utiles.log.infoLog("Cargando nodo inicial para el usuario "+connectedUser.getUSER_NAME());
					userOU = connectedUser.getDN();//adMgr.getUserOU(connectedUserBean.getUSER_NAME());
					userOU = userOU.substring(userOU.indexOf(",")+1, userOU.length());
	
					//Cargamos los datos de la OU
					Utiles.log.infoLog("Obteniendo información de la OU ("+userOU+") del usuario");
					ouList = adMgr.getOUs(userOU, SearchControls.OBJECT_SCOPE, level, filtro);
					
					responseMgr = ObjectSerializer.getJsonStore("registros", ouList, ouList.size());
					userResponseMgr = ObjectSerializer.getJsonStore("registros", usuarios, usuarios.size());
				}
				else {
					if (level == Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig"))){
						//cargamos los usuarios
						//String nodeName = Utiles.getParameter(req, "nodeName");
						String dnName = Utiles.getParameter(req, "nodeId");//adMgr.getOuDnName(nodeName);
						Utiles.log.infoLog("Cargando usuarios para la OU: "+dnName);
						usuarios = adMgr.loadUsersFromOU(dnName, connectedUser.getUSER_NAME(), filtro);
						responseMgr = ObjectSerializer.getJsonStore("registros", ouList, ouList.size());
						userResponseMgr = ObjectSerializer.getJsonStore("registros", usuarios, usuarios.size());
					}
					else {
						//String nodeName = Utiles.getParameter(req, "nodeName");
						String dnName = Utiles.getParameter(req, "nodeId");//adMgr.getOuDnName(nodeName);
						Utiles.log.infoLog("Cargando ous hijas de "+dnName);
						ouList = adMgr.getOUs(dnName, SearchControls.ONELEVEL_SCOPE, level, filtro);
						Utiles.log.infoLog("Cargando usuarios de este nivel");
						usuarios = adMgr.loadUsersFromOU(dnName, connectedUser.getUSER_NAME(), filtro);
						responseMgr = ObjectSerializer.getJsonStore("registros", ouList, ouList.size());
						userResponseMgr = ObjectSerializer.getJsonStore("registros", usuarios, usuarios.size());
					}
				}
			}
			
			
			Utiles.log.infoLog("Creando JSON de los datos recuperados");
			jArrayRes = UtilesJson.beanToJsonArrayForUsersHierarchy(responseMgr, userResponseMgr, level);
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			//Cerramos la conexion con el AD
			if(adMgr != null) {
				try {
					adMgr.close();
				} catch (ADException e) {
					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}

		return jArrayRes;
	}



	/**
	 * Método para cargar los datos de las peticiones disponibles para el usuario y generar el json necesario para mostrar el arbol
	 * @param req
	 * @param level
	 * @param connectedUserBean
	 * @param selectedTreeUserBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public JSONArray loadRequestTreeByLevel(HttpServletRequest req, ADUsersBean connectedUserBean) throws RdhiManagerException {
		Utiles.log.debugLog("Cargando árbol de peticiones disponibles...");
		
		JSONArray jArrayRes = new JSONArray();
		String userOU = "";
		String responseMgr = null;
		UserMgrDiligenciasPreviasMgr diligPrevMgr = new UserMgrDiligenciasPreviasMgr();
		WarrantsMgrForAD warrantsMgrForAD = new WarrantsMgrForAD();
		CustomTreeNodeMgr customTreeNodeMgr = new CustomTreeNodeMgr();
		SentRequestsTreeMgr sentRequestsMgr = new SentRequestsTreeMgr();
		Hi1RequestsTreeMgr hi1RequestsMgr = new Hi1RequestsTreeMgr();
		ADMgr adMgr = null;
		
		try {
			//Recuperamos los datos de conexion para el AD
			Utiles.log.debugLog("Leyendo properties de DwmsConfig");
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			//Valdra 0 si es el nodo inicial
			int level = Utiles.getParameterInt(req, "level", 0);
			//Obtenemos el filtro
			String filtro = Utiles.getParameter(req, "filterParam", "");
			String connectedUserName = UserSessionMgr.getUserName(req);
			
			Utiles.log.infoLog("Conectando al directorio activo");
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			
			if (null != filtro && !filtro.isEmpty()){
				//Carga filtrada de los elementos
				//Hace falta la lista de grupos para el usuario
				if (level == 0){
					//cargamos las diligencias previas
					level = Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig"));
					responseMgr = diligPrevMgr.loadDiligenciasPreviasForTree(req, connectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelDiligPrev", "DwmsConfig")) == level){
					//cargamos los mandamientos
					responseMgr = warrantsMgrForAD.loadWarrants(req);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")) == level){
					//cargamos los nodos ficticios
					responseMgr = customTreeNodeMgr.loadFictNode(req, connectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig")) == level){
					//cargamos las peticiones HIA
					responseMgr = sentRequestsMgr.loadSentRequestsForTree(req, connectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig")) == level){
					responseMgr = hi1RequestsMgr.loadIlcRequestsForTree(req, connectedUserName);
				}
			}
			else{
				//Si level = 0 cargamos la OU del usuario
				//else cargamos las OUs o los usuarios
				
				if (level == 0){
					//Obtenemos la OU del usuario conectado
					userOU = connectedUserBean.getDN();//adMgr.getUserOU(connectedUserBean.getUSER_NAME());
					userOU = userOU.substring(userOU.indexOf(",")+1, userOU.length());//adMgr.getUserOU(connectedUserBean.getUSER_NAME());
					//Cargamos los datos de la OU
					Utiles.log.infoLog("Obteniendo información de la OU ("+userOU+") del usuario");
					Vector<ADOrgUnitBean> ouList = adMgr.getOUs(userOU, SearchControls.OBJECT_SCOPE, level, filtro);
					responseMgr = ObjectSerializer.getJsonStore("registros", ouList, ouList.size());
				}
				else {
					if (Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig")) == level){
						//cargamos las diligencias previas
						responseMgr = diligPrevMgr.loadDiligenciasPreviasForTree(req, connectedUserName);
					}
					else if (Integer.parseInt(Utiles.readConfig("LevelDiligPrev", "DwmsConfig")) == level){
						//cargamos los mandamientos
						responseMgr = warrantsMgrForAD.loadWarrants(req);
					}
					else if (Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")) == level){
						//cargamos los nodos ficticios
						responseMgr = customTreeNodeMgr.loadFictNode(req, connectedUserName);
					}
					else if (Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig")) == level){
						//cargamos las peticiones HIA
						responseMgr = sentRequestsMgr.loadSentRequestsForTree(req, connectedUserName);
					}
					else if (Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig")) == level){
						responseMgr = hi1RequestsMgr.loadIlcRequestsForTree(req, connectedUserName);
					}
					else {
						//String nodeName = Utiles.getParameter(req, "nodeName");
						String dnName = Utiles.getParameter(req, "nodeId");//adMgr.getOuDnName(nodeName);
						Vector<ADOrgUnitBean> ouList = adMgr.getOUs(dnName, SearchControls.ONELEVEL_SCOPE, level, filtro);
						responseMgr = ObjectSerializer.getJsonStore("registros", ouList, ouList.size());
						//FIXME Comprobar si hay diligencias previas en BBDD
					}
				}
			}

			Utiles.log.infoLog("Creando JSON de los datos recuperados");
			jArrayRes= UtilesJson.beanToJsonArrayForRequests(responseMgr, level);
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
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
		
		return jArrayRes;
	}

	public JSONArray loadRequestTreeByLevelWithPermissions(HttpServletRequest req, ADUsersBean connectedUserBean) throws RdhiManagerException {
		Utiles.log.debugLog("Cargando árbol de peticiones disponibles con permisos especiales...");
		
		JSONArray jArrayRes = new JSONArray();
		String userOU = "";
		String responseMgr = null;
		UserMgrDiligenciasPreviasMgr diligPrevMgr = new UserMgrDiligenciasPreviasMgr();
		WarrantsMgrForAD warrantsMgrForAD = new WarrantsMgrForAD();
		CustomTreeNodeMgr customTreeNodeMgr = new CustomTreeNodeMgr();
		SentRequestsTreeMgr sentRequestsMgr = new SentRequestsTreeMgr();
		RequestsTreeMgr requestsTreeMgr = new RequestsTreeMgr();
		Hi1RequestsTreeMgr hi1RequestsMgr = new Hi1RequestsTreeMgr();
		ADMgr adMgr = null;
		
		try {
			//Recuperamos los datos de conexion para el AD
			Utiles.log.debugLog("Leyendo properties de DwmsConfig");
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			//Valdra 0 si es el nodo inicial
			int level = Utiles.getParameterInt(req, "level", 0);
			
			Utiles.log.infoLog("Conectando al directorio activo");
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			
			//Si level = 0 cargamos la OU del usuario
			//else cargamos las OUs o los usuarios
			
			if (level == 0){
				//Cargamos los grupos para los q hay permisos especiales
				//responseMgr = sentRequestsMgr.loadGroupsFromSentRequestWithPermissions(req, connectedUserBean.getUSER_NAME());
				responseMgr = requestsTreeMgr.loadGroupsFromRequestWithPermissions(req, connectedUserBean.getUSER_NAME());
			}
			else {
				if (Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig")) == level){
					//cargamos las diligencias previas
					responseMgr = diligPrevMgr.loadDiligenciasPreviasWithPermissions(req, connectedUserBean.getUSER_NAME());
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelDiligPrev", "DwmsConfig")) == level){
					//cargamos los mandamientos
					responseMgr = warrantsMgrForAD.loadWarrantsWithPermissions(req, connectedUserBean.getUSER_NAME());
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")) == level){
					//cargamos los nodos ficticios
					responseMgr = customTreeNodeMgr.loadFictNode(req, connectedUserBean.getUSER_NAME());
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig")) == level){
					//cargamos las peticiones HIA
					responseMgr = sentRequestsMgr.loadSentRequestsWithPermissions(req, connectedUserBean.getUSER_NAME());
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig")) == level){
					responseMgr = hi1RequestsMgr.loadIlcRequestsWithPermissions(req, connectedUserBean.getUSER_NAME());
				}
			}
			
			Utiles.log.infoLog("Creando JSON de los datos recuperados");
			jArrayRes= UtilesJson.beanToJsonArrayForRequests(responseMgr, level);
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			//Cerramos la conexion con el AD
			if(adMgr != null) {
				try {
					adMgr.close();
				} catch (ADException e) {
					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
		
		return jArrayRes;
	}

	public JSONArray loadAssignedRequestTreeByLevel(HttpServletRequest req) throws RdhiManagerException {
		Utiles.log.debugLog("Cargando árbol de peticiones asignadas...");
		
		JSONArray jArrayRes = new JSONArray();
		String userOU = "";
		String responseMgr = null;
		UserMgrDiligenciasPreviasMgr diligPrevMgr = new UserMgrDiligenciasPreviasMgr();
		WarrantsMgrForAD warrantsMgrForAD = new WarrantsMgrForAD();
		CustomTreeNodeMgr customTreeNodeMgr = new CustomTreeNodeMgr();
		SentRequestsTreeMgr sentRequestsMgr = new SentRequestsTreeMgr();
		Hi1RequestsTreeMgr hi1RequestsMgr = new Hi1RequestsTreeMgr();
		ADMgr adMgr = null;
		
		try {
			//Recuperamos los datos de conexion para el AD
			Utiles.log.debugLog("Leyendo properties de DwmsConfig");
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			//Valdra 0 si es el nodo inicial
			int level = Utiles.getParameterInt(req, "level", 0);
			//Obtenemos el filtro
			String filtro = Utiles.getParameter(req, "filterParam", "");
			String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
			
			Utiles.log.infoLog("Conectando al directorio activo");
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			
			if (null != filtro && !filtro.isEmpty()){
				//Carga filtrada de los elementos
				//Hace falta la lista de grupos para el usuario
				if (level == 0){
					//cargamos las diligencias previas
					level = Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig"));
					//cargamos las diligencias previas
					responseMgr = diligPrevMgr.loadDiligenciasPreviasForTree(req, selectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelDiligPrev", "DwmsConfig")) == level){
					//cargamos los mandamientos
					responseMgr = warrantsMgrForAD.loadWarrants(req);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")) == level){
					//cargamos los nodos ficticios
					responseMgr = customTreeNodeMgr.loadFictNode(req, selectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig")) == level){
					//cargamos las peticiones HIA
					responseMgr = sentRequestsMgr.loadSentRequestsForTree(req, selectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig")) == level){
					responseMgr = hi1RequestsMgr.loadIlcRequestsForTree(req, selectedUserName);
				}
			}
			else{
				//Si level = 0 cargamos la OU del usuario
				//else cargamos las OUs o los usuarios
				
				if (level == 0){
					//Obtenemos la OU del usuario conectado
					//String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
					userOU = adMgr.getUserOU(selectedUserName);
					//Cargamos los datos de la OU
					Vector<ADOrgUnitBean> ouList = adMgr.getOUs(userOU, SearchControls.OBJECT_SCOPE, level, filtro);
					responseMgr = ObjectSerializer.getJsonStore("registros", ouList, ouList.size());
				}
				else {
					if (Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig")) == level){
						//cargamos las diligencias previas
						responseMgr = diligPrevMgr.loadDiligenciasPreviasForTree(req, selectedUserName);
					}
					else if (Integer.parseInt(Utiles.readConfig("LevelDiligPrev", "DwmsConfig")) == level){
						//cargamos los mandamientos
						responseMgr = warrantsMgrForAD.loadWarrants(req);
					}
					else if (Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")) == level){
						//cargamos los nodos ficticios
						responseMgr = customTreeNodeMgr.loadFictNode(req, selectedUserName);
					}
					else if (Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig")) == level){
						//cargamos las peticiones HIA
						responseMgr = sentRequestsMgr.loadSentRequestsForTree(req, selectedUserName);
					}
					else if (Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig")) == level){
						responseMgr = hi1RequestsMgr.loadIlcRequestsForTree(req, selectedUserName);
					}
					else {
						//String nodeName = Utiles.getParameter(req, "nodeName");
						String dnName = Utiles.getParameter(req, "nodeId");//adMgr.getOuDnName(nodeName);
						Vector<ADOrgUnitBean> ouList = adMgr.getOUs(dnName, SearchControls.SUBTREE_SCOPE, level, filtro);
						responseMgr = ObjectSerializer.getJsonStore("registros", ouList, ouList.size());
						//FIXME Comprobar si hay diligencias previas en BBDD
					}
				}
			}
			
			Utiles.log.infoLog("Creando JSON de los datos recuperados");
			jArrayRes= UtilesJson.beanToJsonArrayForRequests(responseMgr, level);
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			//Cerramos la conexion con el AD
			if(adMgr != null) {
				try {
					adMgr.close();
				} catch (ADException e) {
					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}

		return jArrayRes;
	}
	
	public JSONArray loadAssignedRequestWithPermissionsTreeByLevel(HttpServletRequest req) throws RdhiManagerException {
		Utiles.log.debugLog("Cargando árbol de peticiones asignadas con permisos especiales...");
		
		JSONArray jArrayRes = new JSONArray();
		String userOU = "";
		String responseMgr = null;
		UserMgrDiligenciasPreviasMgr diligPrevMgr = new UserMgrDiligenciasPreviasMgr();
		WarrantsMgrForAD warrantsMgrForAD = new WarrantsMgrForAD();
		CustomTreeNodeMgr customTreeNodeMgr = new CustomTreeNodeMgr();
		SentRequestsTreeMgr sentRequestsMgr = new SentRequestsTreeMgr();
		RequestsTreeMgr requestsTreeMgr = new RequestsTreeMgr();
		Hi1RequestsTreeMgr hi1RequestsMgr = new Hi1RequestsTreeMgr();
		ADMgr adMgr = null;
		
		try {
			//Recuperamos los datos de conexion para el AD
			Utiles.log.debugLog("Leyendo properties de DwmsConfig");
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			//Valdra 0 si es el nodo inicial
			int level = Utiles.getParameterInt(req, "level", 0);
			//Obtenemos el filtro
			String filtro = Utiles.getParameter(req, "filterParam", "");
			
			Utiles.log.infoLog("Conectando al directorio activo");
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			
			String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
			
			//Si level = 0 cargamos la OU del usuario
			//else cargamos las OUs o los usuarios
			
			if (level == 0){
				//Cargamos los grupos para los q hay permisos especiales
				responseMgr = requestsTreeMgr.loadGroupsFromRequestWithPermissions(req, selectedUserName);
			}
			else {
				if (Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig")) == level){
					//cargamos las diligencias previas
					responseMgr = diligPrevMgr.loadDiligenciasPreviasWithPermissions(req, selectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelDiligPrev", "DwmsConfig")) == level){
					//cargamos los mandamientos
					responseMgr = warrantsMgrForAD.loadWarrantsWithPermissions(req, selectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")) == level){
					//cargamos los nodos ficticios
					responseMgr = customTreeNodeMgr.loadFictNode(req, selectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig")) == level){
					//cargamos las peticiones HIA
					responseMgr = sentRequestsMgr.loadSentRequestsWithPermissions(req, selectedUserName);
				}
				else if (Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig")) == level){
					responseMgr = hi1RequestsMgr.loadIlcRequestsWithPermissions(req, selectedUserName);
				}
			}
			
			Utiles.log.infoLog("Creando JSON de los datos recuperados");
			jArrayRes= UtilesJson.beanToJsonArrayForRequests(responseMgr, level);
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			//Cerramos la conexion con el AD
			if(adMgr != null) {
				try {
					adMgr.close();
				} catch (ADException e) {
					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}

		return jArrayRes;
	}
	
}
