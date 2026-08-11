package servlets.lockUserInc;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.lock.SgiLockControlMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class ReleaseLockIncEditUserServlet
 */
@WebServlet(name = "ReleaseLockIncEditUser", urlPatterns = { "/ReleaseLockIncEditUser" })
public class ReleaseLockIncEditUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		try
		{
			infoLog("-- Comprobamos se cumple la condicion para eliminar el editing_user de la incidencia.");
			SgiLockControlMgr lockMgr = new SgiLockControlMgr();
			//comprobamos is el item ya está siendo editado por otro usuario.
			lockMgr.ReleaseIncLockEditUser(req);
			ret.setSuccess(true);
		}
		catch(RdhiManagerException mgrEx){
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), "Error al liberar el editing user de la incidencia", mgrEx);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(),"Error al liberar el editing user de la incidencia", e);			
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
   
}
