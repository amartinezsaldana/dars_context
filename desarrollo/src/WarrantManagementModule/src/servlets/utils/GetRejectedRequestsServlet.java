package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.warrantModule.WarrantsStateMgr;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetRejectedRequestsServlet
 * Servlet que hace el recuento de las peticiones rechazadas de un Mandamiento Judicial
 */
public class GetRejectedRequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			
			WarrantsStateMgr warrStateMgr = new WarrantsStateMgr();
			int rejected = warrStateMgr.getHiARechazadasFromWarrants(warrantPkId);
			
			Parametro param1 = new Parametro("rejected", rejected);
			ret.addParametro(param1);
			
			ret.setSuccess(true);
			
			
		}catch (Exception e)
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
