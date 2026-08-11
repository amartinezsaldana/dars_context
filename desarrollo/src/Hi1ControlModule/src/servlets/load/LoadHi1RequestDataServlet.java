package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.hi1.Hi1RequestDataMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadHi1RequestDataServlet
 */
public class LoadHi1RequestDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
			try{
				
				infoLog("-- Procedemos a realizar la carga de los datos para ver las peticiones de HI1");
				
				Hi1RequestDataMgr hi1RequestDataMgr = new Hi1RequestDataMgr();
				String responseMgr = hi1RequestDataMgr.loadHi1RequestData(req);
				
				returnUTF(res, responseMgr);
				
			}
			catch (RdhiManagerException e)
			{
				errorLog("Error en clase "+getServletName()+" al cargar Hi1RequestDataServlet de la BBDD de HI1 -- "+ e.getMessage(),e);
			}
		
	}

}
