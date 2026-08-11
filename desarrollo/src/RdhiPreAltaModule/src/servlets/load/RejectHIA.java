package servlets.load;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.PreAlta.PreAltaMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class RejectHIA
 */
public class RejectHIA extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		try
		{
			infoLog("-- Procedemos rechazar la prealta poniendo el campo HIA a 2");
			
			PreAltaMgr preAltaMgr = new PreAltaMgr();
			int resultado = preAltaMgr.rejectPreAltaRequest(req);
			returnUTF(res, resultado);
			
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Services de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
