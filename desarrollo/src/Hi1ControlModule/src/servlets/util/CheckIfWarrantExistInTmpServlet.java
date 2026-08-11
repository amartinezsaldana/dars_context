package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import GAITA_managers.Hi1GaitaMgr;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class CheckIfWarrantExistInTmpServlet
 */
public class CheckIfWarrantExistInTmpServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();

		try
		{
			int warrantPkId = Utiles.getParameterInt(req, "warrant_Pk_Id",0);
			
			Hi1GaitaMgr hi1Mgr = new Hi1GaitaMgr();
			boolean existe = hi1Mgr.CheckIfWarrantExistInTmp(warrantPkId);
			
			Parametro existeOriginalWarrantTmp = new Parametro("existe", existe);
			 ret.addParametro(existeOriginalWarrantTmp);
			ret.setSuccess(true);
			infoLog("---- Datos comprobados de "+ warrantPkId);
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al comprobar HI1_REQUESTS_ORIGINAL_BCK -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
