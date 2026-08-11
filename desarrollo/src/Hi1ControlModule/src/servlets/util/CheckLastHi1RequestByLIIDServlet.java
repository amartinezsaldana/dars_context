package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckLastHi1RequestByLIIDServlet
 */
public class CheckLastHi1RequestByLIIDServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			int hi1PkId = Utiles.getParameterInt(req, "hi1_pk_id");
			
			infoLog("---- Vamos a proceder a comprobar si es la última petición de Alta o Prorroga");
			Hi1RequestsMgr hi1Mgr = new Hi1RequestsMgr();
			
			boolean isLastFlag = hi1Mgr.isLastHi1Request(hi1PkId);

			Parametro param = new Parametro ("isLastFlag", isLastFlag);
			ret.addParametro(param);
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" Error al intentar averiguar si la petición es la última "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
