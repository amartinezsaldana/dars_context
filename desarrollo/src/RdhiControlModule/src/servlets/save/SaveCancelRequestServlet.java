package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.CancelRequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class SaveCancelRequestServlet
 */
public class SaveCancelRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
      
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar el guardado de una peticion de cancelacion en base de datos");
			
			String requestNumber = Utiles.getParameter(req, "request_number");
			
			//Llamamos al Manager que gestiona las nuevas peticiones
			CancelRequestsMgr cancelRequestsMgr = new CancelRequestsMgr();
			int cancelRequestId = cancelRequestsMgr.saveNewCancelRequest(requestNumber);
			
			Parametro paramCancelRequestId = new Parametro("cancelRequestId", cancelRequestId);
			ret.addParametro(paramCancelRequestId);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar una peticion de cancelacion -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
