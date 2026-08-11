package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;
import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class UpdateWarrantServlet
 */
public class UpdateWarrantServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a actualizar el mandamiento");
						
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			int warrantId = warrantsMgr.updateWarrant(req);
			
			int diligPrevId = Utiles.getParameterInt(req, "DILIGENCIA_PREVIA");
			
			//Actualizamos la diligencia previa de todas las peticiones asociadas al mandamiento.
			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
			sentReqMgr.updateRequestsDiligPrev(diligPrevId, warrantId);
			warrantsMgr.updateHi1DiligPrev(diligPrevId, warrantId);
			
			//Parametro creado para recoger el mandamiento seleccionado.
			Parametro param = new Parametro("idNewWarrant", warrantId);
			ret.addParametro(param);			
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al actualizar un mandamiento");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al actualizar un mandamiento -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al actualizar un mandamiento");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al actualizar un mandamiento -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
