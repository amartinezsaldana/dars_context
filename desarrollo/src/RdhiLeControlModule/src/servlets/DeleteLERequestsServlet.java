package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.le.DwmsLegalEvicencesMgr;

import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class DeleteLERequestsServlet
 */
@SuppressWarnings("serial")
public class DeleteLERequestsServlet extends AbstractServlet {

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		
		try{
			infoLog("-- Procedemos a realizar el borrado de las Pre-Altas (rollback)");
			
			DwmsLegalEvicencesMgr dleMgr = new DwmsLegalEvicencesMgr();
			dleMgr.deleteDLE(req);
			
			ret.setSuccess(true);
			
		}catch(Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al borrar las Pre-Altas de la BBDD --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
