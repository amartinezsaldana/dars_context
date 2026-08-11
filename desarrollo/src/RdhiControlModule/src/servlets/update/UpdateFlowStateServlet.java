package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class UpdateFlowStateServlet
 */
public class UpdateFlowStateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a actualizar el Flow State de una petición RDHI");
						
			//Recogemos de la peticion el Id de la Peticion generada y a partir de el recuperamos de BBDD todos los parametros necesarios
			int sentRequestId = Utiles.getParameterInt(req, "sent_request_id",0);
			int newFlowStateId = Utiles.getParameterInt(req, "new_flow_state_id",0);
			
			//Llamamos al Manager de SentRequests y al metodo que actualiza el FlowState
			SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
			sentRequestsMgr.updateFlowState(sentRequestId, newFlowStateId);
			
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
