package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.PreAlta.CheckOnCspChangeMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class CheckOnCspChangeServlet
 */
public class CheckOnCspChangeServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de CSPs de la BBDD de RDHI");
			
			CheckOnCspChangeMgr checkMgr = new CheckOnCspChangeMgr();
			String valor = checkMgr.check(req);

			returnUTF(res, valor);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar CSPs de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}