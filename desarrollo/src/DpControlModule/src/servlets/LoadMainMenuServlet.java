package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.UtilesJSONParser;
import utilities.services.AbstractServlet;

/**
 * Servlet que servira para la carga inicial del menu
 */
public class LoadMainMenuServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		if(req.getSession() == null)
			res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		try{
			log.infoLog(">>>>> Procedemos comenzar la carga del nodo");

			UtilesJSONParser ujp = new UtilesJSONParser();
			returnUTF(res, ujp.getMenuElements());

		}catch (Exception e) {
			logError.errorLog(LoadMainMenuServlet.class, "Error al cargar los elementos del menu >>> "+e.getMessage(), e);
			res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		}
	}
}
