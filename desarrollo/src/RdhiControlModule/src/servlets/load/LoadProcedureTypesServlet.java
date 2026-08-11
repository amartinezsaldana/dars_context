package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ProcedureTypesMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadProcedureTypesServlet
 */
public class LoadProcedureTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Procedure Types de la BBDD de RDHI");
			
			ProcedureTypesMgr procedureTypesMgr = new ProcedureTypesMgr();
			String responseMgr = procedureTypesMgr.loadProcedureTypes(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Procedure Types de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}

}
