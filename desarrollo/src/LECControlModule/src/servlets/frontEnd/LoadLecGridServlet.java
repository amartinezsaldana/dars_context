package servlets.frontEnd;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.lecrim.managers.LecGridMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadLecGridServlet
 */
@WebServlet(name = "LoadLecGrid", urlPatterns = { "/LoadLecGrid" })
public class LoadLecGridServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		String response = null;
		LecGridMgr lecGridMgr = new LecGridMgr();

		try {
			infoLog("Cargamos los datos del grid de LECRIM");
			response = lecGridMgr.loadGridLecRequests(req);
			infoLog("Grid cargado");
		} catch (Exception e) {
			errorLog("Error en clase " + getServletName() + " al cargar el grid de LECRIM: " + e.getMessage(), e);
		} finally {
			returnUTF(res, response);
		}
	}
}
