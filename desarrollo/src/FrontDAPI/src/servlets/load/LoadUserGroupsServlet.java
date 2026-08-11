package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.UserGroupsMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadUserGroupsServlet
 */
@WebServlet("/LoadUserGroups")
public class LoadUserGroupsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		try {
			UserGroupsMgr userGroupsMgr = new UserGroupsMgr();
			String responseMgr = userGroupsMgr.loadAllUserGroups(req);
			returnUTF(res, responseMgr);
		} catch (Exception e) {
			errorLog("Error en clase "+getServletName()+" al cargar la lista de Grupos de un Usuario de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
	}
}