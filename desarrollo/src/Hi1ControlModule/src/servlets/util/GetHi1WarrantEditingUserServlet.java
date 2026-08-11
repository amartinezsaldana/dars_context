package servlets.util;

import hibernateDaos.WarrantsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import adBeans.ADUsersBean;

import managers.ADMgr;
import managers.UserSessionMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class GetHi1WarrantEditingUserServlet
 */
public class GetHi1WarrantEditingUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		String editUserName="";
		boolean userFound = false;
				
		try
		{
			infoLog("-- Comprobamos si hay algún usuario editando el mandamiento.");
			
			//String rol = Utiles.getParameter(req, "user_rol");
			
			WarrantsDAO warrantDao = new WarrantsDAO();
			int warrantId = Utiles.getParameterInt(req, "warrant_pk_id", 0);
			
			warrantDao.setWARRANT_PK_ID(warrantId);
			warrantDao.select(null,0);
			editUserName = warrantDao.getEDITING_USER_NAME(); 
			
			if(null != editUserName && !editUserName.isEmpty()){
				if(!editUserName.toLowerCase().equals(UserSessionMgr.getUserName(req).toLowerCase())){
					//Recuperamos los datos de conexion para el AD
					String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
					String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
					String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
					String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
					
					ADMgr adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
					/*Sera necesario añadir el rol de usuario recuperado de la request en lugar de pasar cadena vacia
					 * ticket: 0002507*/
					ADUsersBean userBean = adMgr.getUserData(editUserName, "");

					
					//Cerramos la conexion con el AD
					adMgr.close();
					userFound = true;
					String editingUserName = userBean.getUSER_NAME();
		
					Parametro param = new Parametro("editingUserName", editingUserName);
					ret.addParametro(param);
				}								
			}			
			
			ret.setSuccess(userFound);
						
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}			
	}	
		
}
