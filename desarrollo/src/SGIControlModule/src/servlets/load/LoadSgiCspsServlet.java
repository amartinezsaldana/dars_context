package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiCspsMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadSgiCspsServlet
 */
@WebServlet(name = "LoadSgiCsps", urlPatterns = { "/LoadSgiCsps" })
public class LoadSgiCspsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la la carga de csps de la BBDD de SGI");

			SgiCspsMgr cspsMgr = new SgiCspsMgr();
			String responseMgr = cspsMgr.loadSgiCsps(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Csps de la BBDD de SGI -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Csps de la BBDD de SGI -- "+ e.getMessage(),e);
		}
	}


}
