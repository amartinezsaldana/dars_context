package servlets.frontEnd;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import adBeans.ADUsersBean;
import es.dars.core.OficiosMgr;
import managers.ADMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetOficioEditingUserServlet
 */
@WebServlet(name = "GetOficioEditingUser", urlPatterns = { "/GetOficioEditingUser" })
public class GetOficioEditingUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {		
			OficiosMgr oficiosMgr = new OficiosMgr();
			Respuesta ret = new Respuesta();
			String editingUserName = null;
			
			try
			{
				long oficioId = Utiles.getParameterInt(httpReq, "oficio_id", 0);
				String loggedUserName = Utiles.getParameter(httpReq, "userName");
				
				infoLog("-- Comprobando si existe algún usuario modificando el Oficio " + oficioId);
				editingUserName = oficiosMgr.getOficioEditingUserName(oficioId);
				
				if(editingUserName != null && !editingUserName.isEmpty()){
					if(!editingUserName.equals(loggedUserName)){
						//Recuperamos los datos de conexion para el AD
						String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
						String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
						String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
						String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
						
						ADMgr adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
						/*Sera necesario añadir el rol de usuario recuperado de la request en lugar de pasar cadena vacia
						 * ticket: 0002507*/
						ADUsersBean userBean = adMgr.getUserData(editingUserName, "");
						
						//Cerramos la conexion con el AD
						//Guardamos el USER_NAME de la persona que estamos editando en un parametro para usarlo luego en frontend
						editingUserName = userBean.getUSER_NAME();
						Parametro param = new Parametro("editingUserName", editingUserName);
						ret.addParametro(param);
					}
				}
		
				ret.setSuccess(true);
			}
			catch (Exception e)
			{
				ret.setSuccess(false);
				errorLog("Error en clase "+getServletName()+" al comprobar si un usuario se encuentra editando el Oficio -- "+ e.getMessage(),e);
			}finally {
				returnUTF(httpRes, ObjectSerializer.BeanToJSON(ret));
			}
		
	}
}
