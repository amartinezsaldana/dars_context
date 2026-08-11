package servlets.utils;

import javax.servlet.Servlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;

import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateWarrantServlet
 */
public class UpdateWarrantServlet extends AbstractServlet implements Servlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Actualizamos los datos del Mandamiento Judicial para el Módulo de Mandamientos Judiciales.");
		
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			int warrantPkId = warrantsMgr.updateWarrant(req);
		
			//Parametro creado para recoger el mandamiento seleccionado.
			Parametro param = new Parametro("warrantPkId", warrantPkId);
			ret.addParametro(param);			
			
			ret.setSuccess(true);
						
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
	}
}
