package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.le.DwmsLegalEvicencesMgr;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadDLEGridServlet
 */
@SuppressWarnings("serial")
public class LoadDLEGridServlet extends AbstractServlet {

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de Peticiones DLE de la BBDD de RDHI");
			
			DwmsLegalEvicencesMgr dleMgr = new DwmsLegalEvicencesMgr();
			String responseMgr = dleMgr.loadLERequests(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones DLE de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
