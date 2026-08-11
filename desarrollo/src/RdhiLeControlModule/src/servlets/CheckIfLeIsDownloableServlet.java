package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.le.DwmsLegalEvicencesMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckIfLeIsDownloableServlet
 */
public class CheckIfLeIsDownloableServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		int lePkId = 0;
		try
		{
			log.debugLog("Inicio CheckIfLeIsDownloableServlet");
			lePkId =  Utiles.getParameterInt(req, "LE_PK_ID", 0);
			DwmsLegalEvicencesMgr leMgr = new DwmsLegalEvicencesMgr();
			boolean isDownloable = leMgr.checkIfDownloable(lePkId);
			
			Parametro param = new Parametro ("isDownloable", isDownloable);
			ret.addParametro(param);
			ret.setSuccess(true);
			
		}
		catch (Exception e) 
		{
			ret.setSuccess(false);
			logError.errorLog(CheckLiveSessionServlet.class, "Error al comprobar si se puede descargar la evidencia legal >>> " + lePkId + e.getMessage(), e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
