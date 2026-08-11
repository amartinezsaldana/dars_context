package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestsMgr;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadHiStateServlet
 */
public class LoadHiStateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		int response;
		try
		{
			Hi1RequestsMgr hi1RequestsMgr = new Hi1RequestsMgr();
			
			int hi1RequestId = Utiles.getParameterInt(req, "hi1RequestPkId");
			
			response = hi1RequestsMgr.getHiState(hi1RequestId);

			returnUTF(res, response);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar HiState de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
	}

}
