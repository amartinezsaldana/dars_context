package servlets;

import java.security.Principal;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.Utiles;
import utilities.UtilesRestConexion;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPassExpirationTimeServlet
 * @author LHC
 *
 */
@WebServlet(name = "LoadPassExpirationTime", urlPatterns = { "/LoadPassExpirationTime" })
public class LoadPassExpirationTimeServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		JSONObject jsoRestResponse = new JSONObject();
		try{
			log.infoLog("Procedemos a cargar el tiempo de expiracion de la pass");
			Principal p = req.getUserPrincipal();
			String user = p.getName();
			
			UtilesRestConexion urc = new UtilesRestConexion(Utiles.readConfig("GetPassExpirationTimeUrl")+user);
			jsoRestResponse = (JSONObject) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);			
			log.infoLog("Validacion: "+ jsoRestResponse.getBoolean("success"));
			
		} catch (Exception e) {
			jsoRestResponse = new JSONObject();
			jsoRestResponse.put("success", false);
			jsoRestResponse.put("resMsg", "Error al cargar el tiempo de expiracion de la pass");
		} finally {
			returnUTF(res, jsoRestResponse.toString());
		}
	}
}
