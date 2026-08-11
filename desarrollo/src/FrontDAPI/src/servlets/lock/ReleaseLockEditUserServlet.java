package servlets.lock;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.lock.LockItemControlMgr;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class ReleaseLockEditUserServlet
 */
public class ReleaseLockEditUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Eliminamos el editing user del item correspondiente.");
			
			LockItemControlMgr lockMgr = new LockItemControlMgr();
			lockMgr.ReleseLockEditUser(req);
			ret.setSuccess(true);
						
		}
		catch(RdhiManagerException mgrEx){
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), "Error al limpiar el editing_user ", mgrEx);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), "Error al limpiar el editing_user ", e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
