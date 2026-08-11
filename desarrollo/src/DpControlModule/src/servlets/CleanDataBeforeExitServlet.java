package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.Utiles;
import utilities.UtilesRestConexion;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class CleanDataBeforeExitServlet
 */
public class CleanDataBeforeExitServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		JSONObject jsoRestResponse = new JSONObject();
		try{
			log.infoLog(">>>>> Procedemos a limpiar los datos del usuario en el logOut");
			String connectedUser = req.getParameter("user_name");
			
			if(null!=connectedUser && !connectedUser.isEmpty()){
				log.infoLog("Procedemos a limpiar los datos del usuario: "+ connectedUser);
				UtilesRestConexion urc = new UtilesRestConexion(Utiles.readConfig("CleanDataOnExit")+connectedUser);
				jsoRestResponse = (JSONObject) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);
			}
			
		}catch (Exception e) 
		{
			jsoRestResponse = new JSONObject();
			jsoRestResponse.put("success", false);
			jsoRestResponse.put("resMsg", "Error al realizar la limpieza de datos en el logOut");
			logError.errorLog(DpLoginServlet.class, "Error al realizar la limpieza de datos en el logOut >>> "+e.getMessage(), e);
		}
		finally
		{
			returnUTF(res, jsoRestResponse.toString());
		}
		
	}

 

}
