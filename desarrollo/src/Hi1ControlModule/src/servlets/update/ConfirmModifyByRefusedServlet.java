package servlets.update;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;
import GAITA_managers.Hi1GaitaMgr;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class ConfirmModifyByRefusedServlet
 */
public class ConfirmModifyByRefusedServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();

		try
		{
			
			Hi1GaitaMgr gaitaMgr = new Hi1GaitaMgr();
			gaitaMgr.confirmModifyByRefused(req);
			
			ret.setSuccess(true);
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al modificar el warrant -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
