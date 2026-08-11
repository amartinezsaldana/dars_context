

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class ActualizarTablaCourtServlet
 */
public class ActualizarTablaCourtServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de Warrants de la BBDD de RDHI");
			
			ActualizarTablaJuzgadoMgr actCourtMgr = new ActualizarTablaJuzgadoMgr();
			String responseMgr = actCourtMgr.getdatosJuzgado(req);

			returnUTF(res, responseMgr);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Warrants de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}



}
