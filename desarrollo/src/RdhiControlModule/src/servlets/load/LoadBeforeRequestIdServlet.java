package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.DataHeadersMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadBeforeRequestIdServlet
 */
public class LoadBeforeRequestIdServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Before Requests ID de la BBDD de RDHI");
			
			DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
			String responseMgr = dataHeadersMgr.loadBeforeRequestId(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Before Requests ID de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}
       
 

}
