package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateWarrantContainedNumberServlet
 */
public class UpdateWarrantContainedNumberServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a actualizar el numero de peticiones máximo del mandamiento");			

			WarrantsMgr warrantsMgr = new WarrantsMgr();
			warrantsMgr.updateWarrantContainedRequestNum(req);				
	
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al actualizar el mandamiento");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al actualizar el mandamiento en la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
 
	}
}
