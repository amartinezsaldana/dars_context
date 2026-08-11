package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class DpLogoutServlet
 */
public class DpLogoutServlet  extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		//Terminamos la sesion
		req.getSession().invalidate();
		JSONObject jsoRestResponse = new JSONObject();
		jsoRestResponse.put("success", true);
		
		returnUTF(res, jsoRestResponse.toString());
	}
}
