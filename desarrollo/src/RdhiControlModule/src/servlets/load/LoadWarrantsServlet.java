package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgrForAD;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadWarrantsServlet
 */
public class LoadWarrantsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Warrants de la BBDD de RDHI");
			
			WarrantsMgrForAD warrantsMgrForAD = new WarrantsMgrForAD();
			String responseMgr = warrantsMgrForAD.loadWarrants(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Warrants de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}

}
