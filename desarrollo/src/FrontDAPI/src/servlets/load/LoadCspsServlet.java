package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.CspsMgr;
import managers.hi1.Hi1CspsMgr;
import exceptions.RdhiManagerException;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadCspsServlet
 */
public class LoadCspsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de CSPs de la BBDD de RDHI");
			
			String responseMgr = "";
			CspsMgr cspsMgr = new CspsMgr();
			responseMgr = cspsMgr.loadCsps(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar CSPs de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}
}
