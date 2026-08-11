package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.lock.HiStatesBckMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class RecoverBckStateServlet
 */
public class RecoverBckStateServlet extends AbstractServlet{
	
private static final long serialVersionUID = 1L;

@Override
protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
		throws Exception {
	
	Respuesta ret = new Respuesta();

	try
	{
		int pkId = Utiles.getParameterInt(req, "pk_Id",0);
		int moduleId = Utiles.getParameterInt(req, "module_Id",0);
		
		HiStatesBckMgr hiStatesBckMgr = new HiStatesBckMgr();
		int hiStateId = hiStatesBckMgr.recoverHiStateBck(pkId, moduleId);
		
		Parametro pHiStateId = new Parametro("hiStateId", hiStateId);
		 ret.addParametro(pHiStateId);
		ret.setSuccess(true);
		
	}
	catch (RdhiManagerException e)
	{
		ret.setSuccess(false);
		errorLog("Error en clase "+getServletName()+" al comprobar HI1_STATES_BCK -- "+ e.getMessage(),e);
	}
	finally
	{
		returnUTF(res, ObjectSerializer.BeanToJSON(ret));
	}
}

}
