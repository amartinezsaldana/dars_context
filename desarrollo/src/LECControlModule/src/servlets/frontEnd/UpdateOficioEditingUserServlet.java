package servlets.frontEnd;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import adBeans.ADUsersBean;
import es.dars.core.OficiosMgr;
import hibernateDaos.WarrantsDAO;
import managers.ADMgr;
import managers.UserSessionMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateOficioEditingUserServlet
 */
@WebServlet(name = "UpdateOficioEditingUser", urlPatterns = { "/UpdateOficioEditingUser" })
public class UpdateOficioEditingUserServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {		
			OficiosMgr oficiosMgr = new OficiosMgr();
			Respuesta ret = new Respuesta();
			
			try
			{
				long oficioId = Utiles.getParameterInt(httpReq, "oficio_id", 0);
				String editingUserName = Utiles.getParameter(httpReq, "userName");
				
				infoLog("-- Actualizamos el EDITING_USER del Oficio: " + oficioId);		
				oficiosMgr.updateOficioEditingUserName(oficioId, editingUserName);
				
				ret.setSuccess(true);
			}
			catch (Exception e)
			{
				errorLog("Error en clase "+getServletName()+" al actualizar el usuario que se encuentra editando el Oficio -- "+ e.getMessage(),e);
			}finally {
				returnUTF(httpRes, ObjectSerializer.BeanToJSON(ret));
			}
		
	}
}
