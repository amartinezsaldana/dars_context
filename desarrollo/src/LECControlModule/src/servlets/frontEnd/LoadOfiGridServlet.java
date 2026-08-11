package servlets.frontEnd;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.core.OficiosGridMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadOfiGridServlet
 */
@WebServlet(name = "LoadOfiGrid", urlPatterns = { "/LoadOfiGrid" })
public class LoadOfiGridServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
	  
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {	
			String response = null;	
			OficiosGridMgr oficiosGridMgr = new OficiosGridMgr();
			
			try{		
				infoLog("--> Cargamos los datos del grid de Oficios");
				response = oficiosGridMgr.loadGridOficios(req);
				infoLog("--> Datos cargados");
			}
			catch (Exception e){
				errorLog("Error en clase "+getServletName()+" -- "+ e.getMessage(),e);
			}
			finally {
				returnUTF(res, response);
			}
	}
}
