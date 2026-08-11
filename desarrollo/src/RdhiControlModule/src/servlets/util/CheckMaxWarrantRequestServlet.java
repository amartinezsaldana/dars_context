package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class CheckMaxWarrantRequestServlet
 */
public class CheckMaxWarrantRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		boolean retSuccessCheck = false;
		try
		{
			infoLog("-- Procedemos a la validación del numero máximo de peticiones del mandamiento.");
			int warrantId = Utiles.getParameterInt(req, "warrant_pk_id");
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			retSuccessCheck = warrantsMgr.checkWarrantNumRequest(warrantId);
			
			ret.setSuccess(retSuccessCheck);
			
			}catch (RdhiManagerException e) {
				errorLog("Error en clase "+getServletName()+" al validar el numero de peticiones del mandamiento. -- "+ e.getMessage(),e);
				ret.setSuccess(false);
			}catch (Exception e) {
				errorLog("Error en clase "+getServletName()+" al validar el numero de peticiones del mandamiento. -- "+ e.getMessage(),e);
				ret.setSuccess(false);
			}
			finally{
				returnUTF(res, ObjectSerializer.BeanToJSON(ret));
			}
	}

 
}
