package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.AdministrationTreeMgr;
import managers.UserSessionMgr;
import net.sf.json.JSONArray;
import utilities.services.AbstractServlet;
import adBeans.ADUsersBean;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadRequestsWithPermissionsServlet
 */
public class LoadRequestsWithPermissionsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		/**
		 * 
		 * No se cargaran los grupos a los que pertenece el usuario seleccionado. Mas adelante, habra que tener en cuenta los permisos especiales sobre las peticiones
		 * 
		 */

		try
		{
			AdministrationTreeMgr treeMgr = new AdministrationTreeMgr();
			JSONArray jArrayRes = null;
			
			infoLog("-- Procedemos a recuperar el usuario conectado");
			ADUsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
			
			jArrayRes = treeMgr.loadRequestTreeByLevelWithPermissions(req, connectedUserBean);
			returnUTF(res, jArrayRes.toString());
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar el árbol de solicitudes de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
	}

}
