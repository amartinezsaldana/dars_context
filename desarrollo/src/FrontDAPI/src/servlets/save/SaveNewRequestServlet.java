package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.NewRequestMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class SaveNewRequestServlet
 */
public class SaveNewRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
			Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar el guardado de una nueva peticion en base de datos");
						
			//Llamamos al Manager que gestiona las nuevas peticiones
			//TODO se recibe el usuario como parametro no se coje de sesion
			NewRequestMgr newRequestMgr = new NewRequestMgr();
			int sentRequestId = newRequestMgr.saveNewRequest(req);
			
			Parametro paramSentRequestId = new Parametro("sentRequestId", sentRequestId);
			ret.addParametro(paramSentRequestId);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar una nueva petición en BD");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar una nueva petición en la BD de RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
}