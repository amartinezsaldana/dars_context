package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetWarrantReqServlet
 */
public class GetWarrantReqServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		try
		{						
			int warrantId = Utiles.getParameterInt(req, "warrant_Id");  //Obtenemos el RequestNumber de la peticion que queremos eliminar
			infoLog("-- Procedemos a comprobar las peticiones del mandamiento "+warrantId);

			//Comprobamos que la peticion no esté siendo referenciada como Peticion
			WarrantsMgr warrantMgr = new WarrantsMgr();
			int numRequests = warrantMgr.getWarrantRequests(warrantId);
			
			Parametro param = new Parametro("numRequest", numRequests);
			ret.addParametro(param);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al eliminar una peticion -- "+ e.getMessage(),e);
		}
		catch(Exception er){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al eliminar una peticion -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
