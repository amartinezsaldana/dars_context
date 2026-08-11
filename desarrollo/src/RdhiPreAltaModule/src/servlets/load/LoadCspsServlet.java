package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;
import managers.PreAlta.CspsMgr;

/**
 * Servlet implementation class LoadCspsServlet
 */
public class LoadCspsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	/**
	 * Módulo de PREALTA
	 */
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de CSPs de la BBDD de RDHI");
			
			CspsMgr cspsMgr = new CspsMgr();
			String responseMgr = cspsMgr.loadCsps(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar CSPs de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
