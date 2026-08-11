package servlets;

import java.net.URLEncoder;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.Utiles;
import utilities.UtilesRestConexion;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class CheckPasswordServlet
 */
public class CheckPasswordServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
	
	JSONObject jsoRestResponse = new JSONObject();

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws  Exception {
		
		
		try {
			
			String userName = (String) Utiles.getSessionAttribute(req, "userName");
			//String disName = (String) Utiles.getSessionAttribute(req, "userDn");
			String pass = Utiles.getParameter(req, "pass");
			pass = URLEncoder.encode(pass, "UTF-8");
			String rolName = (String) Utiles.getSessionAttribute(req, "userRoleName");
			
			Utiles.log.infoLog("Procedemos a comprobar la contraseña del usuario: "+ userName);
			UtilesRestConexion urc = new UtilesRestConexion(Utiles.readConfig("CheckPwdAD")+userName+"/"+pass+"/"+rolName);
			jsoRestResponse = (JSONObject) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);
				
		}
		catch (Exception e) 
		{
			jsoRestResponse = new JSONObject();
			jsoRestResponse.put("success", false);
			jsoRestResponse.put("resMsg", "Error al intentar comprobar la contraseña" );
			logError.errorLog(CheckPasswordServlet.class, " Error al cambiar la contraseña "+e.getMessage(), e);
		}
		finally
		{
			returnUTF(res, jsoRestResponse.toString());
		}
		
		
	}

}
