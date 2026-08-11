package servlets.util;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckIfWarrantContainsAltasServler
 */
public class CheckIfWarrantContainsAltasServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			int warrantPkId = Utiles.getParameterInt(req, "warrant_pk_id");
			
			infoLog("---- Vamos a proceder a comprobar si el mandamiento contiene Altas ");
			Hi1RequestsMgr hi1Mgr = new Hi1RequestsMgr();
			
			boolean ContainsAlta = hi1Mgr.checkIfContainsAltas(warrantPkId);

			Parametro param = new Parametro ("containsAlta", ContainsAlta);
			ret.addParametro(param);
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" Error al intentar averiguar si el mandamiento contiene Altas "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
