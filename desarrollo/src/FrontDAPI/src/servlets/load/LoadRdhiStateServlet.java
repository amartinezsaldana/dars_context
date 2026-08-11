package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;

import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadRdhiStateServlet
 */
@WebServlet("/LoadRdhiState")
public class LoadRdhiStateServlet extends AbstractServlet {

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		int response;
		try
		{
			SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
			
			int sentRequestId = Utiles.getParameterInt(req, "sentRequestId");
			
			response = sentRequestsMgr.getRdhiState(sentRequestId);

			returnUTF(res, response);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar RdhiState de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
	}
}