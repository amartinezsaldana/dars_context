package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1InterceptionCriteriaMgr;

import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadInterceptionCriteriaForTIServlet
 */
public class LoadInterceptionCriteriaServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de INTERCEPTION_CRITERIA de la BBDD de HI1");
			
			Hi1InterceptionCriteriaMgr interceptionCriteriaMgr = new Hi1InterceptionCriteriaMgr();
			String responseMgr = interceptionCriteriaMgr.loadInterceptionCriteria(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar RequestTypes de la BBDD de HI1 -- "+ e.getMessage(),e);
		}
	}

    

}
