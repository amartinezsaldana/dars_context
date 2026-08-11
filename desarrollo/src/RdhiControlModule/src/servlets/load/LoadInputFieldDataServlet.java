package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.InputFieldsMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadInputFieldDataServlet
 */
public class LoadInputFieldDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de los datos del dato aportado");

			
			InputFieldsMgr inputMgr = new InputFieldsMgr();
			String responseMgr = inputMgr.obtainInputFieldDataToResponse(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName() + "al cargar los datos del dato aportado del formulario" + e.getMessage(), e);	
		}
		
	}

  

}
