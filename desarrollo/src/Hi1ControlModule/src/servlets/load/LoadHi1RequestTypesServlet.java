package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestTypesMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadHi1RequestTypesServlet
 */
public class LoadHi1RequestTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de los tipos de peticion de la BBDD de HI1");
			
			Hi1RequestTypesMgr hi1RequestTypesMgr = new Hi1RequestTypesMgr();
			String responseMgr = hi1RequestTypesMgr.loadRequestTypes(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar los tipos de peticion de la BBDD de HI1 -- "+ e.getMessage(),e);
		}
		
		
	}

    

}
