package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ProvincesMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadProvincesServlet
 */
public class LoadProvincesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Provinces de la BBDD de RDHI");
			
			ProvincesMgr provincesMgr = new ProvincesMgr();
			String responseMgr = provincesMgr.loadProvinces(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Provinces de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}

}
