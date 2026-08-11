package servlets.load;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.PreAlta.ProvincesMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPreAltaProvincesServlet
 */
public class LoadPreAltaProvincesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de Datos aportados de la BBDD de RDHI");
			
			ProvincesMgr ProvincesTypesMgr = new ProvincesMgr();
			String responseMgr = ProvincesTypesMgr.loadProvinces(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Provincias de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
