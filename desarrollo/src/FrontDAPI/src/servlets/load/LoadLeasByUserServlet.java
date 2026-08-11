package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.LeasMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadLeasByUser
 */
public class LoadLeasByUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
    
	
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de LEAs de la BBDD de RDHI en función del usuario.");

			LeasMgr leasMgr = new LeasMgr();
			String responseMgr = leasMgr.loadLeasByUser(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar LEAs de la BBDD de RDHI en función del usuario -- "+ e.getMessage(),e);
		}
		
	}

}
