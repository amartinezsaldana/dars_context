package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.warrantModule.WarrantsModuleMgr;

import exceptions.RdhiManagerException;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadGridWarrantsServlet
 */
public class LoadGridWarrantsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		String responseMgr = null;
		
		try {
			
			infoLog("-- Procedemos a realizar la carga de Mandamientos Judiciales");
			
			WarrantsModuleMgr warrantsMgr = new WarrantsModuleMgr();
			responseMgr = warrantsMgr.loadWarrants(req);
			
			returnUTF(res, responseMgr);
			
		} catch (RdhiManagerException e) {
			
			errorLog("Error en clase "+getServletName()+" al cargar los Mandamientos Judiciales --- "+ e.getMessage(),e);
			
		}
		
	}

 
}
