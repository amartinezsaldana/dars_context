package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.WarrantsMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadHi1GridCopyServlet
 */
public class LoadHi1GridCopyServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
    
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Peticiones hi1 de la BBDD ");
			
			WarrantsMgr warrantMgr = new WarrantsMgr();
			String responseMgr = warrantMgr.LoadHi1GridCopyRequest(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones HI1 de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
