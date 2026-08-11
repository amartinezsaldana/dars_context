package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PrioritiesMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadPrioritiesServlet
 */
public class LoadPrioritiesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de Priorities de la BBDD de RDHI");
			
			PrioritiesMgr prioritiesMgr = new PrioritiesMgr();
			String responseMgr = prioritiesMgr.loadPriorities(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Priorities de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}
       
  

}
