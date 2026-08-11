package servlets.update;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.IncMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateIncDataServlet
 */
@WebServlet(name = "UpdateIncData", urlPatterns = { "/UpdateIncData" })
public class UpdateIncDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();

		try
		{
			infoLog("-- Actualizamos los datos de la incidencia editada en BBDD");

			//Llamamos al Manager que gestiona las incidencias.
			IncMgr incMgr = new IncMgr();
			incMgr.updateIncidence(req);

			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al editar una incidencia -- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
