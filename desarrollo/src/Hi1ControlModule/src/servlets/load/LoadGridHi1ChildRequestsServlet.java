package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1GridMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadGridHi1ChildRequestsServlet
 */
public class LoadGridHi1ChildRequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de HI1 Requests de la BBDD de HI1 para el Grid");
			
			Hi1GridMgr hi1GridMgr = new Hi1GridMgr();
			String responseMgr = hi1GridMgr.loadGridChildHi1Requests(req);
			
			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar HI1 Requests de la BBDD de HI1 para el Grid -- "+ e.getMessage(),e);
		}
		
	}
}
