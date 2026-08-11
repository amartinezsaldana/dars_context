package servlets.save;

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
 * Servlet implementation class SaveWarrantOriginalTmpServlet
 */
public class SaveWarrantOriginalTmpServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();

		try
		{
			int warrantPkId = Utiles.getParameterInt(req, "warrant_Pk_Id",0);
			
			Hi1GaitaMgr hi1Mgr = new Hi1GaitaMgr();
			boolean creado = hi1Mgr.copyBackupWarrantRefused(warrantPkId);
			
			Parametro creadoOriginalWarrantTmp = new Parametro("creado", creado);
			 ret.addParametro(creadoOriginalWarrantTmp);
			ret.setSuccess(true);
			infoLog("---- Datos actualizados de la peticion "+ warrantPkId);
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al copiar la petición a HI1_REQUESTS_ORIGINAL_BCK -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
