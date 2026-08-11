package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ADMgr;

import adBeans.ADUsersBean;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class ChangePasswordServlet
 */
public class ChangePasswordServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			
			String userName = Utiles.getParameter(req, "userName");
			String newPass = Utiles.getParameter(req, "newPass");
			
			String[] ldapServer =  Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig"); 
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			ADMgr adMgr = new ADMgr(ldapUserName, ldapUserPwd , ldapServer, ldapSearchBase);
			
			ADUsersBean bean = adMgr.getUserDataToChangePwd(userName);
			
			String disName = bean.getDN();
			
			boolean change = adMgr.changePwd(disName, newPass);
			
			if (change){
				ret.setSuccess(true);
			} else {
				ret.setSuccess(false);
			}
			
		}
		catch (Exception e) 
		{
			ret.setSuccess(false);
			logError.errorLog(ChangePasswordServlet.class, " Error al cambiar la contraseña "+e.getMessage(), e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
	}

}
