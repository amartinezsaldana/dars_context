package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1AuditMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SaveAuditHi1Servlet
 */
public class SaveAuditHi1Servlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			auditInfoLog("-- Procedemos a realizar el guardado de un nuevo registro de auditoría en BBDD de HI1");
			
			Hi1AuditMgr auditMgr = new Hi1AuditMgr();
			int auditRegisterId = auditMgr.insertAuditRegister(req);
			
			Parametro paramAuditRegisterId = new Parametro("auditRegisterId", auditRegisterId);
			ret.addParametro(paramAuditRegisterId);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar auditoría´de HI1");
			ret.addParametro(param);
			auditErrorLog("Error en clase "+getServletName()+" al guardar un nuevo registro de auditoría en la BBDD de HI1 -- "+ e.getMessage());
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

    

}
