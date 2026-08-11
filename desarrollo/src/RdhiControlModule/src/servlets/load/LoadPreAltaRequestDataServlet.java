package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.RequestDataMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadPreAltaRequestDataServlet
 */
public class LoadPreAltaRequestDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de datos en el formulario desde la Pre-Alta.");
			
			RequestDataMgr requestDataMgr = new RequestDataMgr();					// Aqui instanciaremos el Manager que manejara los datos
			String responseMgr = requestDataMgr.loadRequestDataFromPreAlta(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName() + "al cargar datos en el formulario" + e.getMessage(), e);	
		}
		
	}

}
