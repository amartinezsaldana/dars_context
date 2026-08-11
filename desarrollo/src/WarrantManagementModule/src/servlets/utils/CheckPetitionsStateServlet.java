package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;


import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckPetitionsStateServlet
 */
public class CheckPetitionsStateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			
			int warrantPkId = Utiles.getParameterInt(req, "warrantPkId", 0);
			
			//Un administrador puede editar mandamientos con peticiones que hayan sido vistas por un administrador.
			boolean canConfirmPetitionCD = Utiles.getParameterBoolean(req, "canConfirmPetitionCD");
			boolean canConfirmPetitionILC = Utiles.getParameterBoolean(req, "canConfirmPetitionILC"); 
			
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			int num = warrantsMgr.checkPetitionsState(warrantPkId,canConfirmPetitionCD,canConfirmPetitionILC);
			
			Parametro param = new Parametro("numPetitions", num);
			ret.addParametro(param);
			
			ret.setSuccess(true);
			
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			//throw new RdhiManagerException(e.getMessage());
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}


}
