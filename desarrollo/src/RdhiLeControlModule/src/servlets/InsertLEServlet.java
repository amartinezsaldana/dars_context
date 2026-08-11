package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.le.DwmsLegalEvicencesMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class InsertLEServlet
 */
public class InsertLEServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la insercion managers.dwms_Legal_evidence a la BBDD de RDHI");
			
			DwmsLegalEvicencesMgr dleMgr = new DwmsLegalEvicencesMgr();
			String responseMgr = dleMgr.getDlePkId(req);
			returnUTF(res, responseMgr);
			
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" managers.LE de la BBDD de RDHI --- "+ e.getMessage(),e);
			returnUTF(res, null);
		}
		
	}
       
   

}
