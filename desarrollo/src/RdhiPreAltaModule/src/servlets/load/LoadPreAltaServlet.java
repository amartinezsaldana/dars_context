package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;
import managers.PreAlta.PreAltaMgr;


/**
 * Servlet implementation class LoadPreAltaServlet
 */

public class LoadPreAltaServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de CSPs de la BBDD de RDHI");
			
			PreAltaMgr preAltaMgr = new PreAltaMgr();
			String responseMgr = preAltaMgr.loadPreAlta(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar CSPs de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
