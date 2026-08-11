package restResponses;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.SQLException;
import java.util.ArrayList;

import managers.ADMgr;

import org.json.JSONException;
import org.json.JSONObject;

import restResponses.base.GenericResponse;
import utilities.Utiles;
import exceptions.ADException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

/**
 * Clase encargada de obtener la lista de roles del AD a los que pertenece un usuario para cargarlos en el
 * combo de selección de roles.
 * @author Fernando
 *
 */
public class GetUserRolesResponse extends GenericResponse{

	
	public void getUserRolesFromAD(String user) throws Exception{
		ADMgr adMgr = null;
		Utiles.log.infoLog("Obteniendo datos del usuario "+user);
		ArrayList<String> userRolList = new ArrayList<String>();
		try {
			//Recuperamos los datos de conexion para el AD
			Utiles.log.debugLog("Obteniendo datos de conexión para el directorio activo");
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			Utiles.log.infoLog("Conectando con el directorio activo");
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			Utiles.log.infoLog("Obteniendo la lista de roles del usuario");			
			userRolList = adMgr.getUserRoles(user);
			
			Utiles.log.infoLog("Se han recuperado los datos de roles correctamente");
			setOKResponse(getRolesResponseObject(userRolList));
		} catch (RdhiDAOException e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (ADException e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw e;
		} catch (JSONException e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (SQLException e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (RdhiManagerException e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw e;
		} catch (FileNotFoundException e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (IOException e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (URISyntaxException e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (Exception e) {
			logError.errorLog(GetUserRolesResponse.class, e.getMessage(), e);
			throw e;
		} finally {
			//Cerramos la conexion con ldap
			if (null != adMgr)
				adMgr.close();
		}
	}
	
	
	private JSONObject getRolesResponseObject(ArrayList<String> userRolList) throws JSONException{
		JSONObject jsoEl = new JSONObject();
		jsoEl.put("listaRoles", userRolList);		
		return jsoEl;
	}
}
