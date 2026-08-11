package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.RequestDuplicateMgr;

import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadDuplicateRequestServlet
 */
public class LoadDuplicateRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try{
			infoLog(" -- Procedemos a cargar el grid de peticiones duplicadas.");
			RequestDuplicateMgr reqDuplicateMgr = new RequestDuplicateMgr();
			String responseStr = reqDuplicateMgr.LoadGridDuplicateRequests(req);
			
			returnUTF(res, responseStr);
			
		}catch(RdhiManagerException rdhiE){
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones duplicadas de la BBDD de RDHI -- "+ rdhiE.getMessage(),rdhiE);
		}catch(Exception e){
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones duplicadas de la BBDD de RDHI -- "+ e.getMessage(),e);
		}		
	}
}
