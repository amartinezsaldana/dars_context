package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.CatalogueRequestsMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadCatalogueRequestsServlet
 */
public class LoadCatalogueRequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		try
		{
			infoLog("-- Procedemos a realizar la carga de Catalogue Requests de la BBDD de RDHI");
			
			CatalogueRequestsMgr catalogueRequestsMgr = new CatalogueRequestsMgr();
			String responseMgr = catalogueRequestsMgr.loadCatalogueRequests(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Catalogue Requests de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
	}

}
