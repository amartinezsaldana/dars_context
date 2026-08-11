package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.le.HIARequestsMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadHIAFilteredRequestServlet
 */
public class LoadHIAFilteredRequestServlet extends AbstractServlet {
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
