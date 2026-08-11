package servlets.utils;

import java.util.ArrayList;
import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.lock.LockItemControlMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetMultipleWarrantsEditingUserServlet
 */
public class GetMultipleWarrantsEditingUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		LockItemControlMgr lockMgr = new LockItemControlMgr();
		ArrayList<String> lockedWarrantsArray = new ArrayList<String>();
		String warrantPkIdList = null;
		String lockedWarrantsList = null;
		
		try
		{
			
			warrantPkIdList = Utiles.getParameter(req, "warrant_pk_id_list");
			String currentUser = req.getParameter("user_name");			
	
			lockedWarrantsArray = lockMgr.LockWarrants(warrantPkIdList, currentUser);	
			lockedWarrantsList = Arrays.toString(lockedWarrantsArray.toArray()).replace("[", "").replace("]", "");
			
			//Parametro creado para recoger el mandamiento seleccionado.
			Parametro param = new Parametro("locked_warrants_list", lockedWarrantsList);
			ret.addParametro(param);			
			
			ret.setSuccess(true);
		}
		catch (Exception er)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al recuperar los Mandamientos bloqueados -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
	}

}
