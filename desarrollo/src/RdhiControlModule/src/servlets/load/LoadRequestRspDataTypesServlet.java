package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.RequestResponseDataTypesMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadRequestRspDataTypesServlet
 */
public class LoadRequestRspDataTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		try
		{
			infoLog("-- Procedemos a realizar la carga de RequestRspDataTypes de la BBDD de RDHI");
			
			RequestResponseDataTypesMgr requestResponseDataTypesMgr = new RequestResponseDataTypesMgr();
			String responseMgr = requestResponseDataTypesMgr.loadRequestRspDataTypes(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar RequestRspDataTypes de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}

}
