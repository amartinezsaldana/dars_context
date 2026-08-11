package utilities;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
/**
 * Clase para el manejo de las funciones recurrentes sobre usuarios
 * 
 * @author DARS
 *
 */
public class UserUtil {
	
	/**
	 * Funcion para saber si un rol es administrador
	 * 
	 * @param userRol id numerico del rol a consultar
	 * @return true si es administrador
	 * @throws Exception 
	 */
	//FIXME AS
	public static boolean isAdminRol(String userRol) throws Exception{
		try {
			String rolAdmin = Utiles.readConfig("RolAdmin", "DwmsConfig");
			String rolSuperAdmin = Utiles.readConfig("RolSuperAdmin", "DwmsConfig");
		
			if(userRol.equalsIgnoreCase(rolAdmin) || userRol.equalsIgnoreCase(rolSuperAdmin)){
				return true;
			}
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(UserUtil.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(UserUtil.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(UserUtil.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(UserUtil.class, e.getMessage(), e);
			throw e;
		}
		
		return false;
	}
}
