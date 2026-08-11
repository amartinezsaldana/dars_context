package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiLeasMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadSgiLeasServlet
 */
@WebServlet(name = "LoadSgiLeas", urlPatterns = { "/LoadSgiLeas" })
public class LoadSgiLeasServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la la carga de Leas de la BBDD de SGI");

			SgiLeasMgr sgiLeaMgr = new SgiLeasMgr();
			String responseMgr = sgiLeaMgr.loadSgiLeas(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar leas de la BBDD de SGI -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar leas de la BBDD de SGI -- "+ e.getMessage(),e);
		}
	}
}
