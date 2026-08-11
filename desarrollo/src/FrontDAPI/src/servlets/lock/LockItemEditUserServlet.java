package servlets.lock;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.lock.LockItemControlMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LockItemEditUserServlet
 */
public class LockItemEditUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		String editUserName = "";
		boolean editable = true;
		try
		{
			infoLog("-- Comprobamos que existe editing_user en el item.");
			LockItemControlMgr lockMgr = new LockItemControlMgr();
			//comprobamos is el item ya está siendo editado por otro usuario.
			editUserName = lockMgr.LockItemEditUser(req);
			ret.setSuccess(true);
			
			if(editUserName!=null && !editUserName.isEmpty()){
				editable = false;
			}
			Parametro param = new Parametro("editUserName", editUserName);
			ret.addParametro(param);
			Parametro paramEdit = new Parametro("editable", String.valueOf(editable));
			ret.addParametro(paramEdit);
			
		}
		catch(RdhiManagerException mgrEx){
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), "Error al asignar el editing_user", mgrEx);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(),"Error al asignar el editing_user", e);			
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
