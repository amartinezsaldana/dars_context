package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;
import GAITA_managers.Hi1GaitaMgr;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class UpdateHi1RefusedRequestServlet
 */
public class UpdateHi1RefusedRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();

		try
		{
			int hi1PkId = Utiles.getParameterInt(req, "hi1_request_pk_id",0);
			
			Hi1GaitaMgr hi1Mgr = new Hi1GaitaMgr();
			hi1Mgr.updateHi1RequestRefused(req);
			
			ret.setSuccess(true);
			infoLog("---- Datos actualizados de la peticion "+ hi1PkId);
			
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
