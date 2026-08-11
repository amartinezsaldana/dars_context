package servlets.util;

import hibernateDaos.SentRequestsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ADMgr;
import managers.SentRequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import adBeans.ADUsersBean;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class GetRequestEditingUserServlet
 */
public class GetRequestEditingUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		String editUserName=null;
		String editingUserName = "";
		boolean userFound = false;
		SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		ADMgr adMgr = null;
		try
		{
			infoLog("-- Comprobamos si hay algún usuario editando la petición.");
			
			//String rol = Utiles.getParameter(req, "user_rol");
			
			String requestNumber = Utiles.getParameter(req, "request_number");
			
			int sentRequestId = sentRequestsMgr.getSentRequestIdPKByRequestNumber(requestNumber);
			sentReqDao.setSENT_REQUEST_PK_ID(sentRequestId);
			sentReqDao.select(null,0);
			editUserName = sentReqDao.getEDITING_USER_NAME(); 
			
			if(null != editUserName && !editUserName.isEmpty()){
				if(!editUserName.toLowerCase().equals(Utiles.getParameter(req, "connected_user").toLowerCase())){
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