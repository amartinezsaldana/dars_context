package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1NetworksMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadNetworksServlet
 */
public class LoadNetworksServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de NETWORKS de la BBDD de HI1");
			
			Hi1NetworksMgr hi1NetworksMgr = new Hi1NetworksMgr();
			String responseMgr = hi1NetworksMgr.loadNetworks(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar los tipos de red de la BBDD de HI1 -- "+ e.getMessage(),e);
		}
		
	}

   

}
