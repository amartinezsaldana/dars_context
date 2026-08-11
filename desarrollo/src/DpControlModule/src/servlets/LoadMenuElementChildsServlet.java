package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.Utiles;
import utilities.UtilesJSONParser;
import utilities.services.AbstractServlet;

/**
 * Servlet que obtendra el menu interno de cada elemento
 */
public class LoadMenuElementChildsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		String url = Utiles.getParameter(req, "dataUrl");
		boolean userRol = Boolean.parseBoolean(Utiles.getParameter(req, "userRol"));
		try{
			log.infoLog(">>>>> Procedemos comenzar la carga del nodo");

			UtilesJSONParser ujp = new UtilesJSONParser();
			if(userRol){
				url+=("/".equals(url.substring(url.length()-1, url.length())))?"":"/";
				//Anadimos el nombre del rol necesario para los metodos del REST 
				url+=Utiles.getSessionAttribute(req, "rol_nombre");
			}
			returnUTF(res, ujp.getMenuChildrens(url));

		}catch (Exception e) {
			logError.errorLog(LoadMenuElementChildsServlet.class, "Error al cargar el menu para la url "+ url +" >>> "+e.getMessage(), e);
			res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		}
		
		
		
	}

}
