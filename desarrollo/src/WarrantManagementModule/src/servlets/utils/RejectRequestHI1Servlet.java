package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RejectRequestHI1Servlet
 */
public class RejectRequestHI1Servlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
	
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos rechazar la petición, actualizando su estado y añadiendo el motivo de rechazo.");
			
			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
			hi1ReqMgr.rejectHi1Request(req);
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al rechazar la petición -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

    

}
