package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiCourtsMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadSgiCourtsServlet
 */
@WebServlet(name = "LoadSgiCourts", urlPatterns = { "/LoadSgiCourts" })
public class LoadSgiCourtsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la la carga de Courts de la BBDD de SGI");

			SgiCourtsMgr courtsMgr = new SgiCourtsMgr();
			String responseMgr = courtsMgr.loadSgiCourts(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Courts de la BBDD de SGI -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Courts de la BBDD de SGI -- "+ e.getMessage(),e);
		}
	}
}
