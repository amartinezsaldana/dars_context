package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PreAlta.PreAltaRequestMgr;

import exceptions.RdhiManagerException;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SaveAdditionalInfoServlet
 */
public class SaveAdditionalInfoServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			
			infoLog("-- Procedemos a guardar los datos de INFORMACION ADICIONAL en la BBDD de PREALTA_REQUESTS");
			
			int prealtaRequestId = Utiles.getParameterInt(req, "prealtaRequestId");
			String commentsToCsp = Utiles.getParameter(req, "commentsToCsp");
			String commentsToAdmin = Utiles.getParameter(req, "commentsToAdmin");
			int additionalAttachmentId = Utiles.getParameterInt(req, "additionalAttachmentId",0);
			
			PreAltaRequestMgr prealtaReqMgr = new PreAltaRequestMgr();
			prealtaReqMgr.insertAdditionalInfo(prealtaRequestId, commentsToCsp, commentsToAdmin, additionalAttachmentId);
			
			Parametro param = new Parametro("msgInfo", "Informacion Adicional guardada correctamente");
			ret.addParametro(param);
			
			ret.setSuccess(true);
			
		} catch (RdhiManagerException e){
			
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al enviar nueva petición RDHI");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una nueva petición RDHI -- "+ e.getMessage(),e);
			
		} finally {
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
	}

   

}
