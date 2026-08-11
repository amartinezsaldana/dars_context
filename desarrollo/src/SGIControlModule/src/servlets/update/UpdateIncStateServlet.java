package servlets.update;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.IncMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateIncStateServlet
 */
@WebServlet(name = "UpdateIncState", urlPatterns = { "/UpdateIncState" })
public class UpdateIncStateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();

		try
		{
			infoLog("-- Actualizamos el estado de la incidencia en BBDD");

			//Llamamos al Manager que gestiona las incidencias.
			IncMgr incMgr = new IncMgr();
			int incPkId = Utiles.getParameterInt(req, "inc_pk_id"); 
			int incStatus =  Utiles.getParameterInt(req, "new_state_id");
			incMgr.updateIncState(incPkId, incStatus);

			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al actualizar el estado de una incidencia -- "+ e.getMessage(),e);
		}
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
}
