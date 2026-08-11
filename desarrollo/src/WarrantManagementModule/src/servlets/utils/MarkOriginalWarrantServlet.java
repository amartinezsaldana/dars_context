package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class MarkOriginalWarrantServlet
 */
public class MarkOriginalWarrantServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		String response = null;
		try
		{
			infoLog("-- Procedemos a marcar que se ha recibido el original del mandamiento de la petición seleccionada.");
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			
			response = warrantsMgr.markRequestOriginalWarrant(warrantPkId);
			
			Parametro param = new Parametro("fechaRecepcionMandamiento", response);
			ret.addParametro(param);
			
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);			
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
	}

    

}
