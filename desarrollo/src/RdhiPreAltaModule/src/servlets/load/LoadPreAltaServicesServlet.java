package servlets.load;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.PreAlta.ServicesMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPreAltaServicesServlet
 */
public class LoadPreAltaServicesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de Services de la BBDD de RDHI");
			
			ServicesMgr servicesMgr = new ServicesMgr();
			String responseMgr = servicesMgr.loadServices(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Services de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
