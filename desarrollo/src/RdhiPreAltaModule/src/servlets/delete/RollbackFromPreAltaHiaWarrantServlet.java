package servlets.delete;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RollbackFromPreAltaHiaWarrantServlet
 */
public class RollbackFromPreAltaHiaWarrantServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
		
			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
			sentReqMgr.rollbackFromPrealtaAndWarrantId(req);
			
			ret.setSuccess(true);
			
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al borrar una peticion HIA");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al borrar una peticion HIA -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
