package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiIncStatusMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadIncStatesServlet
 */
@WebServlet(name = "LoadIncStates", urlPatterns = { "/LoadIncStates" })
public class LoadIncStatesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga del combo de los estados de incidencia de la BBDD de SGI");
			
			SgiIncStatusMgr incStatusMgr = new SgiIncStatusMgr();
			String responseMgr = incStatusMgr.loadIncStates(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar el combo de estados de incidencias de BBDD -- "+ e.getMessage(),e);
		}
	}
}
