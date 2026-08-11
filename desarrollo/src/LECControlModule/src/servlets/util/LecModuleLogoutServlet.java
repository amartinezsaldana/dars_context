package servlets.util;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LecModuleLogoutServlet
 */
@WebServlet("/LecModuleLogout")
public class LecModuleLogoutServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {		
		try{		
			infoLog("-- Logout LecModule");
			//Terminamos la sesion
			req.getSession().invalidate();
			JSONObject jsoRestResponse = new JSONObject();
			jsoRestResponse.put("success", true);
			
			returnUTF(res, jsoRestResponse.toString());
		}catch(Exception e){
			errorLog("Error en clase "+getServletName()+" al hacer logout -- "+ e.getMessage(),e);
		}catch(Throwable thrw) {
			errorLog("Error en clase "+getServletName()+" Excepcion no controlada -- "+ thrw.getMessage(), new Exception(thrw));
		}
	}

}
