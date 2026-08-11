package servlets.lockUserInc;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.lock.SgiLockControlMgr;

import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LockIncEditingUserServlet
 */
@WebServlet(name = "LockIncEditingUser", urlPatterns = { "/LockIncEditingUser" })
public class LockIncEditingUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		String editUserName = "";
		boolean editable = true;
		try
		{
			infoLog("-- Comprobamos si hay algun usuario editando la incidencia.");
			SgiLockControlMgr lockMgr = new SgiLockControlMgr();
			//comprobamos is el item ya está siendo editado por otro usuario.
			editUserName = lockMgr.LockIncEditUser(req);
			ret.setSuccess(true);
			
			if(editUserName!=null && !editUserName.isEmpty()){
				editable = false;
			}
			Parametro param = new Parametro("edit_user_name", editUserName);
			ret.addParametro(param);
			Parametro paramEdit = new Parametro("editable", String.valueOf(editable));
			ret.addParametro(paramEdit);
			
		}
		catch(RdhiManagerException mgrEx){
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), "Error al comprobar el editing user de la incidencia", mgrEx);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(),"Error al comprobar el editing user de la incidencia", e);			
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
