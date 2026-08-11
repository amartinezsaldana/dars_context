package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.warrantModule.WarrantsModuleMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadGridRequestsHi1Servlet
 */
public class LoadGridRequestsHi1Servlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		String responseMgr = null;
		
		try {
			
			infoLog("-- Procedemos a realizar la carga de peticiones HIA para el módulo de Mandamientos Judiciales");
			
			WarrantsModuleMgr warrantsMgr = new WarrantsModuleMgr();
			responseMgr = warrantsMgr.loadHi1RequestForWarrantModule(req);
			
			returnUTF(res, responseMgr);
			
		}
		catch (Exception e){
			errorLog("Error en clase "+getServletName()+" al cargar los Mandamientos Judiciales --- "+ e.getMessage(),e);
		}
		
	}

    

}
