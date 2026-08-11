package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.RequestDataMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadRequestDataServlet
 */
public class LoadRequestDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de datos en el formulario de visualizacion.");
			
			RequestDataMgr requestDataMgr = new RequestDataMgr();					// Aqui instanciaremos el Manager que manejara los datos
			String responseMgr = requestDataMgr.loadRequestData(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName() + "al cargar datos en el formulario" + e.getMessage(), e);	
		}
		
	}

}
