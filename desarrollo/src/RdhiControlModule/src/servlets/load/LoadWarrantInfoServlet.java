package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadWarrantInfoServlet
 */
public class LoadWarrantInfoServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de la información del mandamiento");
			
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			String responseMgr = warrantsMgr.loadWarrantByPkId(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al realizar la carga de la información del mandamiento -- "+ e.getMessage(),e);
		}
		
	}

	
}
