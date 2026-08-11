package servlets.utils;

import hibernateDaos.WarrantsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
		String editUserName = "";
		
		try
		{
			infoLog("-- Actualizamos el editing_User_Id del mandamiento según corresponda.");
			String logedUserName = Utiles.getParameter(req, "userName");
			
			WarrantsDAO warrantDao = new WarrantsDAO();
			int warrantId = Utiles.getParameterInt(req, "warrant_pk_id", 0);
			
			warrantDao.setWARRANT_PK_ID(warrantId);
			warrantDao.select(null,0);
			editUserName = warrantDao.getEDITING_USER_NAME();	
		
			//Al abrir la ventana el usuario sera necesario setear y actualizar el editing_user_id
			if(editUserName.isEmpty()){
				warrantDao.setEDITING_USER_NAME(logedUserName);
				warrantDao.update(null,0);
			} 
			//Si el EDITING_USER_NAME NO esta vacio es porque estamos en el caso de cerrar la ventana, por lo que lo seteamos a vacio
			else if (!editUserName.isEmpty()){
				warrantDao.setEDITING_USER_NAME("");
				warrantDao.update(null, 0);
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
