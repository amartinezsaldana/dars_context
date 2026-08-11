package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.warrantModule.WarrantsModuleMgr;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadWarrantDataServlet
 */
public class LoadWarrantDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try {
			
			infoLog("-- Procedemos a cargar los datos del Mandamiento Judicial");
			
			WarrantsModuleMgr warrantsModuleMgr = new WarrantsModuleMgr();
			String responseMgr = warrantsModuleMgr.loadWarrantData(req);
			
			returnUTF(res, responseMgr);
			
		}
		catch (Exception e){
			errorLog("Error en clase "+getServletName()+" al cargar los datos del Mandamiento Judicial --- "+ e.getMessage(),e);
		}
		
		
	}

    

}
