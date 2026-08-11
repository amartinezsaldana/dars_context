package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.LeasMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadLeasServlet
 */
public class LoadLeasServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de LEAs de la BBDD de RDHI");
			
			LeasMgr leasMgr = new LeasMgr();
			String responseMgr = leasMgr.loadLeas(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar LEAs de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}

   

}
