package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1InterceptionModeTypesMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadInterceptionModeServlet
 */
public class LoadInterceptionModeServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de INTERCEPTION_MODEs de la BBDD de HI1");
			
			Hi1InterceptionModeTypesMgr hi1InterceptionModeTypes = new Hi1InterceptionModeTypesMgr();
			String responseMgr = hi1InterceptionModeTypes.loadInterceptionModeTypes(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar los modos de Interceptacion de la BBDD de HI1 -- "+ e.getMessage(),e);
		}

		
	}
   

}
