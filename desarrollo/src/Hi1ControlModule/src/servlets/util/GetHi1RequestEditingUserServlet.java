package servlets.util;

import hibernateDaos.Hi1RequestsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ADMgr;
import managers.UserSessionMgr;
import adBeans.ADUsersBean;

import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetHi1RequestEditingUserServlet
 */
public class GetHi1RequestEditingUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		String editUserName=null;
		String editingUserName = "";
		boolean userFound = false;
		ADMgr adMgr = null;
		
		try
		{
			infoLog("-- Comprobamos si hay algun usuario editando la peticion.");
			
			int hi1RequestPkId = Utiles.getParameterInt(req, "hi1RequestPkId");
			Hi1RequestsDAO hi1RequestDAO = new Hi1RequestsDAO();
			hi1RequestDAO.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1RequestDAO.select(null,0);
			
			editUserName = hi1RequestDAO.getEDITING_USER_NAME(); 
			//Hay algun usuario editando la peticion
			if(null != editUserName && !editUserName.isEmpty()){
				if(!editUserName.equals(UserSessionMgr.getUserName(req))){
					//Recuperamos los datos de conexion para el AD
					String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
					String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
					String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
					String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
					
					adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
					/*Sera necesario añadir el rol de usuario recuperado de la request en lugar de pasar cadena vacia
					 * ticket: 0002507*/
					ADUsersBean userBean = adMgr.getUserData(editUserName, "");
	
					//Cerramos la conexion con el AD
					userFound = true;
					editingUserName = userBean.getUSER_NAME();
		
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
			if(adMgr != null){
				adMgr.close();
			}
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
}