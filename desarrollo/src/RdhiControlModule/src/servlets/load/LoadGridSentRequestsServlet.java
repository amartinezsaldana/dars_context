package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.GridMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadGridSentRequestsServlet
 */
public class LoadGridSentRequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Sent Requests de la BBDD de RDHI para el Grid");
			
			GridMgr gridMgr = new GridMgr();
			String responseMgr = gridMgr.loadGridSentRequests(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Sent Requests de la BBDD de RDHI para el Grid -- "+ e.getMessage(),e);
		}
		
	}
}
