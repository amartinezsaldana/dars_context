package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiProcedureTypesMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadSgiProcedureTypesServlet
 */
@WebServlet(name = "LoadSgiProcedureTypes", urlPatterns = { "/LoadSgiProcedureTypes" })
public class LoadSgiProcedureTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la la carga de procedure types de la BBDD de SGI");

			SgiProcedureTypesMgr procTypesMgr = new SgiProcedureTypesMgr();
			String responseMgr = procTypesMgr.loadSgiProcTypes(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar procedure types de la BBDD de SGI -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar procedure types de la BBDD de SGI -- "+ e.getMessage(),e);
		}
	}

}
