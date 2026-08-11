package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.le.DwmsLegalEvicencesMgr;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class UpdateLEServlet
 */
@SuppressWarnings("serial")
public class UpdateLEServlet extends AbstractServlet {

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la actualizacion de la LE a pendiente");
			
			DwmsLegalEvicencesMgr dleMgr = new DwmsLegalEvicencesMgr();
			String responseMgr = dleMgr.updateDleStatus(req);
			returnUTF(res, responseMgr);
			
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" managers.PreAlta de la BBDD de RDHI --- "+ e.getMessage(),e);
			returnUTF(res, null);
		}
		
	}


}
