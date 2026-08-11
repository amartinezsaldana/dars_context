package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;
import managers.PreAlta.PreAltaRequestMgr;

/**
 * Servlet implementation class LoadPreAltaRequestServlet
 */
public class LoadPreAltaRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
    
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a cargar las Prealtas Request");
			
			PreAltaRequestMgr preAltaRequestMgr = new PreAltaRequestMgr();
			String responseMgr = preAltaRequestMgr.loadPreAltaRequest(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar las PrealtasRequest --- "+ e.getMessage(),e);
		}
		
	}

}