package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.CourtsMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadCourtsServlet
 */
public class LoadCourtsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Courts de la BBDD de RDHI");
			
			CourtsMgr courtsMgr = new CourtsMgr();
			String responseMgr = courtsMgr.loadCourts(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Courts de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}

}
