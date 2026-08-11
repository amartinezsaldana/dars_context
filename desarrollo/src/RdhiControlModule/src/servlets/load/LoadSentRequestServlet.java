package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.MultiRequestMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadSentRequestServlet
 */
public class LoadSentRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a recuperar los datos de la petición padre de la BBDD");
			
			MultiRequestMgr multiReqMgr = new MultiRequestMgr();
			String responseMgr = multiReqMgr.loadSentRequestsAndDataHeader(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar los datos de la petición padre de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}



}
