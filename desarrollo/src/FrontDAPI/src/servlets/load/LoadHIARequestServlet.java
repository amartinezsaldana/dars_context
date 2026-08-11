package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;
import managers.PreAlta.HIARequestsMgr;

/**
 * Servlet implementation class LoadCspsServlet
 */
public class LoadHIARequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Peticiones HIA de la BBDD de RDHI");
			
			HIARequestsMgr hiaRequestsMgr = new HIARequestsMgr();
			String responseMgr = hiaRequestsMgr.loadHIARequests(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones HIA de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
