package servlets.delete;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class DeleteWarrantServlet
 */
public class DeleteWarrantServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {

		Respuesta ret = new Respuesta();
		
		try
		{						
			int warrantId = Utiles.getParameterInt(req, "warrant_Id");  //Obtenemos el RequestNumber de la peticion que queremos eliminar
			infoLog("-- Procedemos al borrado logico del mandamiento "+warrantId);

			//Comprobamos que la peticion no esté siendo referenciada como Peticion
			WarrantsMgr warrantMgr = new WarrantsMgr();
			warrantMgr.deleteWarrant(warrantId);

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
