package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ADMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetLeaFromUserGroupServlet
 */
public class GetLeaFromUserGroupServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a recuperar el LEA_ALIAS del grupo del usuario ");
			
			String dnCodGrupo = Utiles.getParameter(req, "cod_grupo");
			
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			ADMgr admgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			String lea_alias = admgr.getLeaFromUserGroup(dnCodGrupo);

			Parametro param = new Parametro ("lea_alias" , lea_alias);
			ret.addParametro(param);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al recuperar el LEA_ALIAS del directorio activo --- "+ e.getMessage(),e);
		}
		catch (Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al recuperar el LEA_ALIAS del directorio activo --- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}   

}
