package servlets.update;

import hibernateDaos.WarrantsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.UserSessionMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateWarrantEditingUserServlet
 */
public class UpdateWarrantEditingUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		String editUserId =null;
		
		try
		{
			infoLog("-- Actualizamos el editing_User_Id del mandamiento según corresponda.");
			String logedUserId = UserSessionMgr.getUserName(req);
			
			WarrantsDAO warrantDao = new WarrantsDAO();
			int warrantId = Utiles.getParameterInt(req, "warrant_pk_id", 0);
			String warrantFormMode = Utiles.getParameter(req, "warrant_form_mode");
			
			warrantDao.setWARRANT_PK_ID(warrantId);
			warrantDao.select(null,0);
			editUserId = warrantDao.getEDITING_USER_NAME(); 
			
			//Al cerrar la ventana el usuario logeada sera el mismo que el editando.
			if(null != editUserId && editUserId.equals(logedUserId) && !warrantFormMode.equals("edit")){
				warrantDao.setEDITING_USER_NAME("");
				warrantDao.update(null,0);
			}
			//Al abrir la ventana el usuario sera necesario setear y actualizar el editing_user_id
			else if(null != editUserId && !editUserId.isEmpty() && warrantFormMode.equals("edit")){
				warrantDao.setEDITING_USER_NAME(logedUserId);
				warrantDao.update(null,0);
			}
			
			
			ret.setSuccess(true);
						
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
