package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.RollbackMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RollBackGenAPIServlet
 */
public class RollBackGenAPIServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		Respuesta ret = new Respuesta();
		int hi1PkId = 0;
		try
		{
			Utiles.log.infoLog("Borrando peticiones hijas que se han generado de forma erronea y restaurando el estado del padre");

			String[] source = Utiles.getParameterValues(req, "hi1List");
			RollbackMgr rollbackMgr = new RollbackMgr();
			//Borramos la lista de peticiones y sus mandamientos, solo si no han sido ya procesadas		
			rollbackMgr.rollbackChilds(source);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones hijas para la peticion: " +hi1PkId+ " -- "+ e.getMessage(),e);
		}
		catch(Exception e) {
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones hijas para la peticion: " +hi1PkId+ " -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
