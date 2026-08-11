package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.Hi1RequestDuplicateMgr;

import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadHi1DuplicateRequestServlet
 */
public class LoadHi1DuplicateRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try{
			infoLog(" -- Procedemos a cargar el grid de peticiones duplicadas para la petición de HI1.");
			Hi1RequestDuplicateMgr hi1ReqDuplicateMgr = new Hi1RequestDuplicateMgr();
			String responseStr = hi1ReqDuplicateMgr.LoadHi1GridDuplicateRequests(req);
			
			returnUTF(res, responseStr);
			
		}catch(RdhiManagerException rdhiE){
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones duplicadas para hi1 de la BBDD de DWMS -- "+ rdhiE.getMessage(),rdhiE);
		}catch(Exception e){
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones duplicadas para hi1 de la BBDD de DWMS -- "+ e.getMessage(),e);
		}		
	}
}
