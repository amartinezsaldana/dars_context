package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadRequestDataNewServlet
 */
public class LoadWarrantDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de datos en el formulario de visualizacion.");
			
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			
			String responseMgr = warrantsMgr.getWarrantFromPK_ID(req);
			
			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName() + "al cargar datos en el formulario" + e.getMessage(), e);	
		}
		
	}
}
