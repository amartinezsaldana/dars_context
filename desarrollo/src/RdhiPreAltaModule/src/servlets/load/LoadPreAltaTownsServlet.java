package servlets.load;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.PreAlta.TownsMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPreAltaTownsServlet
 */
public class LoadPreAltaTownsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de Datos aportados de la BBDD de RDHI");
			
			TownsMgr TownsTypesMgr = new TownsMgr();
			String responseMgr = TownsTypesMgr.loadTowns(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Ciudades de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
