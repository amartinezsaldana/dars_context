package servlets.util;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.hi1.Hi1RequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetRejectionServlet
 */

@WebServlet(name = "GetRejection", urlPatterns = { "/GetRejection" })
public class GetRejectionServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		Hi1RequestsMgr hi1RequestMgr = new Hi1RequestsMgr();
		
		try
		{
			int hi1RequestPkId = Utiles.getParameterInt(req, "hi1_pk_id", 0);		
			boolean rejection = hi1RequestMgr.getRejectionFromHi1PkId(hi1RequestPkId);
			
			Parametro param = new Parametro("hi1_rejection", rejection);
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