package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.AuditMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class SaveAuditServlet
 */
public class SaveAuditServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
			Respuesta ret = new Respuesta();
		
		try
		{
			auditInfoLog("-- Procedemos a realizar el guardado de un nuevo registro de auditoría en base de datos");
			
			AuditMgr auditMgr = new AuditMgr();
			int auditRegisterId = auditMgr.insertAuditRegister(req);
			
			Parametro paramAuditRegisterId = new Parametro("auditRegisterId", auditRegisterId);
			ret.addParametro(paramAuditRegisterId);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar auditoría");
			ret.addParametro(param);
			auditErrorLog("Error en clase "+getServletName()+" al guardar un nuevo registro de auditoría en la BBDD de RDHI -- "+ e.getMessage());
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
}
