package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ServiceBlocksMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadServiceBlocksServlet
 */
public class LoadServiceBlocksServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		try
		{
			infoLog("-- Procedemos a realizar la carga de Service Blocks de la BBDD de RDHI");
			
			ServiceBlocksMgr serviceBlocksMgr = new ServiceBlocksMgr();
			String responseMgr = serviceBlocksMgr.loadServiceBlocks(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Service Blocks de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
	}
}
