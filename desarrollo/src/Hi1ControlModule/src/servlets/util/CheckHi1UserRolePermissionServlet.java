package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.UsersHiMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class CheckHi1UserRolePermissionServlet
 */
public class CheckHi1UserRolePermissionServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		int roleActionPermId;
		try
		{
			
			infoLog("-- Validamos las acciones del usuario al cargar el grid.");
			UsersHiMgr userMgr = new UsersHiMgr();
			roleActionPermId = userMgr.checkUserRolePermission(req);
			//Añadir la llamada al método del user Mgr que validará los permisos.
			
			//Si el id es distinto de 0 es que el rol tiene permisoss para realizar la accion
			if(roleActionPermId!= 0){
				ret.setSuccess(true);
			}else{
				//Si el valor existe devolvemos true
				ret.setSuccess(false);
			}
			
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
		
		
	}

    

}
