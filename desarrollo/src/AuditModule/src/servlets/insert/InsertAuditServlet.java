package servlets.insert;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.AuditManager;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class InsertAuditServlet
 */
public class InsertAuditServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		try
		{
			infoLog("-- Procedemos a realizar el insert del registro de auditoria.");
			
			AuditManager auditMgr = new AuditManager();
			auditMgr.insertAuditData(req);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al insertar la auditoria -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al insertar la auditoria -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}   

}
