package servlets.load;


import javax.servlet.Servlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1PrioritiesMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPrioritiesServlet
 */
public class LoadPrioritiesServlet extends AbstractServlet implements Servlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de Priorities de la BBDD de HI1");
			
			Hi1PrioritiesMgr hi1PrioritiesMgr = new Hi1PrioritiesMgr();
			String responseMgr = hi1PrioritiesMgr.loadPriorities(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Priorities de la BBDD de HI1 -- "+ e.getMessage(),e);
		}
		
	}

  

}
