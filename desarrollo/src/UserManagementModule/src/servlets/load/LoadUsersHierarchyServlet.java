package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import adBeans.ADUsersBean;

import managers.AdministrationTreeMgr;
import managers.UserSessionMgr;
import net.sf.json.JSONArray;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadUsersHierarchyServlet
 */
public class LoadUsersHierarchyServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;      

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			AdministrationTreeMgr treeMgr = new AdministrationTreeMgr();
			JSONArray jArrayRes = null;
			
			infoLog("-- Procedemos a recuperar el usuario conectado");
			ADUsersBean connectedUser = UserSessionMgr.getUserBean(req);
			
			jArrayRes = treeMgr.loadUsersHierarchyTreeByLevel(req, connectedUser);
			returnUTF(res, jArrayRes.toString());
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Usuarios de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}
}
