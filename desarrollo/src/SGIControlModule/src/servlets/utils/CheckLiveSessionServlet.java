package servlets.utils;



import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet  para comprobar la sesion actual
 */
@WebServlet("/CheckLiveSession")
public class CheckLiveSessionServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		//Si el usuario ya está en sesión
		JSONObject jso = new JSONObject();
		try
		{
			if( Utiles.getSessionAttribute(req, "userName")!= null && !Utiles.getSessionAttribute(req, "userName").toString().isEmpty()){
				jso.put("user_nombre", Utiles.getSessionAttribute(req, "userName"));
				jso.put("userDn", Utiles.getSessionAttribute(req, "userDn"));
				jso.put("userCodGupo", Utiles.getSessionAttribute(req, "userCodGupo"));
				jso.put("rol_nombre", Utiles.getSessionAttribute(req, "userRoleName"));
				jso.put("success", true);
			}else{
				if(Utiles.readConfig("LoginUrl").equals("")){
					jso.put("success", true);
				}else{
					jso.put("success", false);
				}
			}
		}
		catch (Exception e) 
		{
			
			jso.put("success", false);
			logError.errorLog(CheckLiveSessionServlet.class, "Error al comprobar la sesion >>> "+e.getMessage(), e);
		}
		finally
		{
			returnUTF(res, jso.toString());
		}
		
	}
}