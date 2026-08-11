package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.lock.HiStatesBckMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class UpdateHiStatesFromRollbackServlet
 */
public class UpdateHiStatesFromRollbackServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		try
		{
			infoLog("-- Procedemos al rollback del estado de la petición ");
			
			int pkId = Utiles.getParameterInt(req, "pk_Id",0);
			int moduleId = Utiles.getParameterInt(req, "module_Id",0);
			HiStatesBckMgr hiStatesTmpMgr = new HiStatesBckMgr();
			hiStatesTmpMgr.rollbackStateUnico(pkId, moduleId);
			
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
