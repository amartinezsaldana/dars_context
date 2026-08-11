package servlets.update;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import managers.warrantModule.WarrantsModuleMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateWarrantRequestTypeServlet
 */
public class UpdateWarrantRequestTypeServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Actualizamos la columna de WARRANT_REQUEST_TYPE_ID del Mandamiento Judicial ");
		
			WarrantsModuleMgr warrantsModuleMgr = new WarrantsModuleMgr();
			warrantsModuleMgr.updateWarrantRequestTypeId(req);		
			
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
