package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.LeasMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class CheckLEAModuleIdServlet
 */
public class CheckLEAModuleIdServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		
		try {
//			0003115: Se puede añadir una petición a un LEA que no le corresponde
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId");
			
			LeasMgr leasMgr = new LeasMgr();
			String modulesId = leasMgr.getModuleIdFromWarrantPkId(warrantPkId);
			
			Parametro param = new Parametro("leaModuleId", modulesId);
			ret.addParametro(param);
			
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
