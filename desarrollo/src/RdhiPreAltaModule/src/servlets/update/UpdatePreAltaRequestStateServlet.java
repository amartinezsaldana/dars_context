package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PreAlta.PreAltaRequestMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class UpdatePreAltaRequestStateServlet
 */
public class UpdatePreAltaRequestStateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
    
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
    	Respuesta ret = new Respuesta();
    	
		try
		{
			infoLog("-- Procedemos a actualizar el estado de la solicitud de Pre-Alta BBDD de RDHI");
			
			int preAltaRequestId = Utiles.getParameterInt(req, "preAltaReqId",0);
			int stateId = Utiles.getParameterInt(req, "stateId",0);
			
			PreAltaRequestMgr preAltaRequestMgr = new PreAltaRequestMgr();
			preAltaRequestMgr.updatePreAltaRequestState(preAltaRequestId, stateId);
			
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
