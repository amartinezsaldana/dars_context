package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.IncDataMgr;

import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadSgiGridServlet
 */
@WebServlet(name = "LoadSgiGrid", urlPatterns = { "/LoadSgiGrid" })
public class LoadSgiGridServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		String response = null;
		try{
			infoLog("--> Cargamos los datos del grid de incidencias");
			IncDataMgr dataMgr = new IncDataMgr();
			response = dataMgr.loadGridIncData(req);
			
		}catch(RdhiManagerException e){
			errorLog("Error en clase "+getServletName()+" al cargar los datos del grid de incidencias --- "+ e.getMessage(),e);
		}catch(Exception e){
			errorLog("Error en clase "+getServletName()+" al cargar los datos del grid de incidencias --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, response);
		}
	}
}
