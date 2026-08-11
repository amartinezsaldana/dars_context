package restResponses;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.UserActionsBean;
import hibernateDaos.UserActionsDAO;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import managers.ADDBMgr;
import managers.ADMgr;

import org.json.JSONException;
import org.json.JSONObject;

import restResponses.base.GenericResponse;
import utilities.Utiles;
import utilities.constants.ADConstants;
import adBeans.ADUsersBean;
import customDaos.CustomRoleActionPermissionDAO;
import exceptions.ADException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

/**
 * Tipo de respuesta del servicio rest para el Login
 * 
 * {
 * 	"success": true/false,
 * 	"resMsg": 
 * 		{
 * 			"user_id"		: id del usuario conectado,
 * 			"user_nombre"	: nombre del usuario conectado,
 * 			"rol_nombre"	: nombre del rol del usuario conectado,
 * 			"rol_id"   		: rol del usuario conectado
 * 		}
 * }	
 * 
 * @author Alvaro
 *
 */
public class LoginResponse extends GenericResponse{
	
	public LoginResponse(){
		super();
	}

	/**
	 * Metodo que recupera los datos del usuario del AD y actualiza las acciones que se pueden realizar con el rol
	 *  
	 * @param user
	 * @throws Exception 
	 */
	public void getUserAD(String user, String rol) throws Exception{
		ADMgr adMgr = null;
		Utiles.log.infoLog("Obteniendo datos del usuario "+user);
		
		try {
			//Recuperamos los datos de conexion para el AD
			Utiles.log.debugLog("Obteniendo datos de conexión para el directorio activo");
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			Utiles.log.infoLog("Conectando con el directorio activo");
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			Utiles.log.infoLog("Obteniendo información del usuario");
			//Sobreescribimos el rol del usuario para usar el pasado como parï¿½metro.
			ADUsersBean userBean = adMgr.getUserData(user, rol);
			
			//Obtener vector de acciones de la base de datos
			UserActionsDAO userActionsDao = new UserActionsDAO();
			Utiles.log.infoLog("Cargando lista de acciones de BBDD");
			Vector<UserActionsBean> acciones = userActionsDao.getBeans(0);
			
			List<String> actionNames = new ArrayList<String>();

			//Si no hay acciones sin atributo definido no es necesario el if para generar las lista de atributos
			//Creamos el array de atributos a recuperar sin aï¿½adir las acciones sin atributo definido
			//TODO cambiar por un HashMap
			Utiles.log.infoLog("Obteniendo el nombre de los atributos para las acciones");

			for (int i = 0; i < acciones.size(); ++i){
				if (null != acciones.get(i).getUSER_ACTION_ATTR_NAME() && !acciones.get(i).getUSER_ACTION_ATTR_NAME().isEmpty()){
					actionNames.add(acciones.get(i).getUSER_ACTION_ATTR_NAME());
				}
			}
			
			//Actualizamos los valores para el rol
			Utiles.log.infoLog("Obteniendo informaciÃ³n para el role: "+userBean.getUSER_ROLE_NAME());
			HashMap<String, Integer> accionesUsuario = adMgr.getUserActionsValue(userBean.getUSER_ROLE_NAME(), actionNames);
			
			//Actualizamos los valores en la tabla
			Utiles.log.infoLog("Actualizando tabla con los permisos para el role en BBDD");
			CustomRoleActionPermissionDAO cRoleActPermDao = new CustomRoleActionPermissionDAO();
			cRoleActPermDao.executeProcedureUpdateRoleActionPermissions(0, userBean.getUSER_ROLE_NAME(), accionesUsuario);
			
			//Actualizar los grupos que puede visualizar el usuario
			int ouLevel = Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig"));
			
			String dn = userBean.getDN();
			
			boolean showCodGrupoCombo = Boolean.parseBoolean(Utiles.readConfig("ShowCodGrupoCombo","DwmsConfig"));
			
			Utiles.log.infoLog("Obteniendo la lista de grupos visibles del usuario");
			List<String> groupList;
			//ADActionUtilizarJerarquia sera 1 para los roles. SuperAdmin, Admin, Jefe de Grupo
			//Cuando el ShowCodGrupoCombo valga 'false' indicara que estemos en GC.
			if (!showCodGrupoCombo || accionesUsuario.get(ADConstants.ADActionUtilizarJerarquia) == 1){
				//Eliminamos del dn la parte que corresponde al nombre de usuario
				groupList = adMgr.getVisibleListGroups(dn.substring(dn.indexOf(",")+1, dn.length()), ouLevel);
			//Operador.
			}else {
				//El usuario utilizarï¿½ la COD_GRUPO_LIST en el caso de que no utilice la jerarquia y la property estï¿½ activada.
				groupList = Arrays.asList(userBean.getCOD_GRUPO_LIST().substring(1, userBean.getCOD_GRUPO_LIST().length() -1).split("\",\""));
			}
			//Ordenamos la lista de grupos, en la carga se colocara el primero en el codGrupo. Para mas informacion LoadUserGroupsServlet
			Collections.sort(groupList);
			
			/*Se modifica la carga de grupos para eliminar la carga de la tabla CACHE_USER_GROUPS*/
			Utiles.log.infoLog("Actualizamos las tablas relativas a la relacion de grupos y usuarios.");
			ADDBMgr addbMgr = new ADDBMgr();
			int dbADUserPkId = addbMgr.checkUserThenInsert(userBean.getUSER_NAME());
			addbMgr.insertUserHierarchyRels(dbADUserPkId, groupList);
			Utiles.log.infoLog("Actualizacion de los grupos y usuarios realizada correctamente.");

			//Recuperamos los datos del usuario existentes en la BBDD
			ADDBMgr adDbMgr = new ADDBMgr();
			String HNodeCode = userBean.getCOD_GRUPO();			
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(HNodeCode);
			//Cargamos los datos del grupo en el usuario
			userBean.setH_NODE_ID(adHNodeBean.getAD_H_NODE_PK_ID());
			userBean.setH_NODE_CODE(adHNodeBean.getAD_H_NODE_STR());
			
			Utiles.log.infoLog("Se han recuperado los datos correctamente");
			setOKResponse(getLoginResponseObject(userBean));
		} catch (RdhiDAOException e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (ADException e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw e;
		} catch (JSONException e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (SQLException e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (RdhiManagerException e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw e;
		} catch (FileNotFoundException e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (IOException e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (URISyntaxException e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (Exception e) {
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw e;
		} finally {
			//Cerramos la conexion con ldap
			if (null != adMgr)
				adMgr.close();
		}
	}
	
/*	public void checkUser(String user, String pass) throws Exception{

		CustomUsersDAO cud = new CustomUsersDAO();

		Vector<FiltroRDHI> filtros = new Vector<FiltroRDHI>();
		
		FiltroRDHI f = new FiltroRDHI("USER_NAME", user);
		filtros.add(f);
		f = new FiltroRDHI("USER_PASS", pass);
		filtros.add(f);
		cud.getVerifySelect();
		
		@SuppressWarnings("unchecked")
		Vector<ADUsersBean> userBeans = (Vector<ADUsersBean>) cud.getBeans(0, 0, -1, filtros,null, null);
		
		if(userBeans.size() != 1){
			Exception e = new Exception("Error en la validacion del usuario");
			logError.errorLog(LoginResponse.class, "Numero de usuarios distinto de 1 : " + userBeans.size(), e);
			throw e;
		}else{
			setOKResponse(getLoginResponseObject(userBeans.get(0)));
		}
	}*/
	
	private JSONObject getLoginResponseObject(ADUsersBean cub) throws JSONException{
		JSONObject jsoEl = new JSONObject();
//		jsoEl.put("user_id", cub.getUSER_ID());
		jsoEl.put("user_nombre", cub.getUSER_NAME());
		jsoEl.put("rol_nombre", cub.getUSER_ROLE_NAME());
		jsoEl.put("cod_grupo", cub.getCOD_GRUPO());
		jsoEl.put("dn", cub.getDN());

		jsoEl.put("user_node_id", cub.getH_NODE_ID());
		jsoEl.put("user_node_str", cub.getH_NODE_CODE());		
//		jsoEl.put("rol_id", cub.getROLE_ID());
		
		return jsoEl;
	}
	
	public String getLoginResponse() throws Exception{
		return getResponse();
	}
}
