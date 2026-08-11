package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.UpdateRequestMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateRequestHIAServlet
 */
public class UpdateRequestHIAServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		String requestNumber = "";
		try
		{
			infoLog("-- Procedemos a actualizar la petición RDHI");
			
			UpdateRequestMgr updateRequestsMgr = new UpdateRequestMgr();
			requestNumber = updateRequestsMgr.mapRequestDataToUpdate(req);
			
			Parametro paramRequestNumber = new Parametro("requestNumber", requestNumber);
			ret.addParametro(paramRequestNumber);
			
			ret.setSuccess(true);
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al actualizar la petición -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

   

}

