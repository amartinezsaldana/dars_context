package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.UserSessionMgr;
import managers.hi1.Hi1RequestsMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateRequestHi1StateServlet
 */
public class UpdateRequestHi1StateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
	
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a actualizar el HI_STATE_ID de una petición HI1");
						
			//Recogemos de la peticion el Id de la Peticion generada y a partir de el recuperamos de BBDD todos los parametros necesarios
			int hi1RequestId = Utiles.getParameterInt(req, "hi1RequestId");
			int hi1State = Utiles.getParameterInt(req, "hi1_state",0);
			//String editingUserName = UserSessionMgr.getUserName(req);
			
			Hi1RequestsMgr hi1RequestsMgr = new Hi1RequestsMgr();
			//hi1RequestsMgr.updateHi1State(hi1RequestId, hi1State, editingUserName);
			hi1RequestsMgr.updateHi1State(hi1RequestId, hi1State);			
			
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al actualizar el estado de la petición -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	
	}

    

}
