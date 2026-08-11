package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class DecreaseNumContainedRequestsServlet
 */
public class DecreaseNumContainedRequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a incrementar el numero de peticiones de un Mandamiento Judicial.");
			
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			warrantsMgr.decreaseNumContainedRequests(req);
			
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al rechazar la petición -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

    

}
