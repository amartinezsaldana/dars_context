package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiIncTypesMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadIncTypesServlet
 */
@WebServlet(name = "LoadIncTypes", urlPatterns = { "/LoadIncTypes" })
public class LoadIncTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la la carga de los tipos de incidencia de la BBDD de SGI");
			
			SgiIncTypesMgr incTypeMgr = new SgiIncTypesMgr();
			String responseMgr = incTypeMgr.loadIncTypes(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar los tipos de incidencia de la BBDD de SGI -- "+ e.getMessage(),e);
		}catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar  los tipos de incidencia de la BBDD de SGI -- "+ e.getMessage(),e);
		}
	}
}
