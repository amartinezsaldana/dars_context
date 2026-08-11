package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PreAlta.PreAltaMgr;
import managers.PreAlta.PreAltaRequestMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RejectPreAltaRequestServlet
 */
public class RejectPreAltaRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			
			PreAltaRequestMgr prealtaReq = new PreAltaRequestMgr();
			int prealtaRequestId = Utiles.getParameterInt(req, "preAltaRequestId");
			infoLog("---- Rechazando peticion prealtaRequestId "+prealtaRequestId);
			prealtaReq.rejectPreAltaRequest(req, prealtaRequestId);
			
			int prealtaId = Utiles.getParameterInt(req, "prealtaId");
			PreAltaMgr prealtaMgr = new PreAltaMgr();
			prealtaMgr.checkPrealtaId(prealtaId);
			
			infoLog("Peticion rechazada correctamente !! ");
			
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al rechazar la petición -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}