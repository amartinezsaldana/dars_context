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
 * Servlet implementation class CheckLiidExistsServlet
 */
public class CheckLiidExistsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			String liid = Utiles.getParameter(req, "manual_liid");
			
			infoLog("Comprobamos si existe el Liid");
			Hi1RequestsMgr hi1Mgr = new Hi1RequestsMgr();
			
			boolean liidExists = hi1Mgr.checkLiidExists(liid);

			Parametro param = new Parametro ("liidExists", liidExists);
			ret.addParametro(param);
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" Error al intentar averiguar si ya existe el Liid proporcionado"+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
