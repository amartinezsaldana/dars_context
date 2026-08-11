package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.RollbackMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RollbackAddReqHi1APIServlet
 */
public class RollbackAddReqHi1APIServlet  extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();

		try
		{

			Utiles.log.infoLog("Borrando peticiones que se han generado de forma erronea");

			String[] source = Utiles.getParameterValues(req, "hi1List");

			RollbackMgr rollbackMgr = new RollbackMgr();

			//Borramos la lista de peticiones
			rollbackMgr.deleteHi1RequestList(source);			

			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones creadas desde el modulo de mandamientos-- "+ e.getMessage(),e);
		}
		catch(Exception e) {
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones creadas desde el modulo de mandamientos-- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
