package restResponses;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.SQLException;

import org.json.JSONException;
import org.json.JSONObject;

import exceptions.ADException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import managers.ADMgr;
import restResponses.base.GenericResponse;
import utilities.Utiles;

/**
 * Clase encargada de conectar con el AD y obtener el tiempo de expiración de la pass de un usuario
 * @author LHC
 *
 */
public class GetPassExpirationTimeResponse extends GenericResponse {

	public void getPassExpirationTimeFromAD(String user) throws Exception {
		ADMgr adMgr = null;
		Utiles.log.infoLog("Obteniendo datos del usuario "+user);
		String expTime = "";
		int expTimeInt;
		try {
			//Recuperamos los datos de conexion para el AD
			Utiles.log.debugLog("Obteniendo datos de conexión para el directorio activo");
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			Utiles.log.infoLog("Conectando con el directorio activo");
			adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			Utiles.log.infoLog("Obteniendo el tiempo de expiracion de la pass del usuario");			
			expTimeInt = adMgr.getPassExpirationTimeFromUser(user);
			expTime = Integer.toString(expTimeInt);
			
			Utiles.log.infoLog("Se ha recuperado el tiempo de expiracion de la pass");
			setOKResponse(getExpTimeResponseObject(expTime));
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
	
	private JSONObject getExpTimeResponseObject(String expTime) throws JSONException{
		JSONObject jsoEl = new JSONObject();
		jsoEl.put("expTime", expTime);		
		return jsoEl;
	}
}
