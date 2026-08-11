package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PreAlta.PreAltaMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdatePrealtaStateServlet
 */
public class UpdatePrealtaStateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
    	
		try
		{
			infoLog("-- Procedemos a actualizar el estado de la solicitud de Pre-Alta BBDD de RDHI");
			
			int prealtaPkId = Utiles.getParameterInt(req, "prealtaPkId");
			int prealtaState = Utiles.getParameterInt(req, "prealtaState");
			
			PreAltaMgr prealtaMgr = new PreAltaMgr();
			prealtaMgr.updatePrealtaState(prealtaPkId, prealtaState);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al enviar nueva petición RDHI");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una nueva petición RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
