package servlets;

import java.security.Principal;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.Utiles;
import utilities.UtilesRestConexion;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadUserRolesServlet
 */
public class LoadUserRolesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		JSONObject jsoRestResponse = new JSONObject();
		try{
			log.infoLog(">>>>> Cargamos el combo de roles de usuarios");
			Principal p = req.getUserPrincipal();
			String user = p.getName();
			
			UtilesRestConexion urc = new UtilesRestConexion(Utiles.readConfig("GetRolesUrl")+user);
			jsoRestResponse = (JSONObject) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);			
			log.infoLog("Validacion: "+ jsoRestResponse.getBoolean("success"));
			
		}catch (Exception e) 
		{
			jsoRestResponse = new JSONObject();
			jsoRestResponse.put("success", false);
			jsoRestResponse.put("resMsg", "Error al cargar los roles del usuario");
			logError.errorLog(DpLoginServlet.class, "Error al cargar los roles del usuario >>> "+e.getMessage(), e);
		}
		finally
		{
			returnUTF(res, jsoRestResponse.toString());
		}
	}
}
