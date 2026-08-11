package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.Utiles;
import utilities.UtilesRestConexion;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class ADActionCheckServlet
 */
public class ADActionCheckOwnPwdServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		JSONObject jsoRestResponse = new JSONObject();
		
		try {
			
			String userName = (String) Utiles.getSessionAttribute(req, "userName");
			String rolName = (String) Utiles.getSessionAttribute(req, "userRoleName");
			
			Utiles.log.infoLog("Procedemos a comprobar la accion del usuario ");
			UtilesRestConexion urc = new UtilesRestConexion(Utiles.readConfig("ADActionCheck")+userName+"/"+rolName);
			jsoRestResponse = (JSONObject) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);
			
		} catch (Exception e){
			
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
