package servlets.actions;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.IncMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CloseIncServlet
 */
@WebServlet(name = "CloseInc", urlPatterns = { "/CloseInc" })
public class CloseIncServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a cerrar la incidencia");

			//Llamamos al Manager que gestiona las incidencias.
			IncMgr incMgr = new IncMgr();
			incMgr.closeInc(req);

			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cerar la incidencia -- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
}
