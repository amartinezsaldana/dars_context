package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.Utiles;
import utilities.UtilesRestConexion;
import utilities.services.AbstractServlet;

import java.net.URLEncoder;

/**
 * Servlet implementation class ChangePasswordServlet
 */
public class ChangeOwnPasswordServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	JSONObject jsoRestResponse = new JSONObject();
	
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {		
		
		try {
			
			String userName = (String) Utiles.getSessionAttribute(req, "userName");
			//String disName = (String) Utiles.getSessionAttribute(req, "userDn");
			String newPass = Utiles.getParameter(req, "newPass");
			newPass = URLEncoder.encode(newPass, "UTF-8");
			String rolName = (String) Utiles.getSessionAttribute(req, "userRoleName");
			
			Utiles.log.infoLog("Procedemos a realizar el cambio de contraseña del usuario : "+ userName);
			UtilesRestConexion urc = new UtilesRestConexion(Utiles.readConfig("ChangePwdAD")+userName+"/"+newPass+"/"+rolName);
			jsoRestResponse = (JSONObject) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);
			
		}
		catch (Exception e) 
		{
			jsoRestResponse = new JSONObject();
			jsoRestResponse.put("success", false);
			jsoRestResponse.put("resMsg", "Error al intentar cambiar la contraseña" );
			logError.errorLog(ChangeOwnPasswordServlet.class, " Error al cambiar la contraseña "+e.getMessage(), e);
		}
		finally
		{
			returnUTF(res, jsoRestResponse.toString());
		}
		
	}

    

}
