package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.UpdateHi1RequestMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateHi1RequestServlet
 */
public class UpdateHi1RequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();

		try
		{
			infoLog("---- Procedemos a actualizar la petición HI1");
			
			UpdateHi1RequestMgr updateHi1RequestsMgr = new UpdateHi1RequestMgr();
			int hi1ReqPkId = updateHi1RequestsMgr.mapRequestDataToUpdate(req);
			
			Parametro paramRequestNumber = new Parametro("hi1ReqPkId", hi1ReqPkId);
			ret.addParametro(paramRequestNumber);
			
			ret.setSuccess(true);
			infoLog("---- Datos actualizados de la peticion "+ hi1ReqPkId);
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al actualizar la petición -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
