package servlets.insert;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.IncMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SaveNewIncServlet
 */
@WebServlet(name = "SaveNewInc", urlPatterns = { "/SaveNewInc" })
public class SaveNewIncServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();

		try
		{
			infoLog("-- Procedemos a realizar el guardado de una nueva peticion en base de datos");

			//Llamamos al Manager que gestiona las incidencias.
			IncMgr incMgr = new IncMgr();
			int incId = incMgr.createInc(req);
			Parametro paramIncId = new Parametro("incId", incId);
			ret.addParametro(paramIncId);

			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error crear la incidencia en BBDD");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al crear una nueva incidencia -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}
}
