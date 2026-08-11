package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.AdministrationTreeMgr;
import net.sf.json.JSONArray;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadAssignedRequestsServlet
 */
public class LoadAssignedRequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			//Nombre del usuario seleccionado
//			String selectedUserName = Utiles.getParameter(req, "selectedUserName","");
			AdministrationTreeMgr treeMgr = new AdministrationTreeMgr();
			JSONArray jArrayRes = null;
			
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			ADUsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserName);

			jArrayRes = treeMgr.loadAssignedRequestTreeByLevel(req);
			returnUTF(res, jArrayRes.toString());
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar el árbol de solicitudes de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
	}
}
