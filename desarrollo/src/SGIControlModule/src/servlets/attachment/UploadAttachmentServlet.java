package servlets.attachment;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiAttachmentMgr;

import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UploadAttachmentServlet
 */
@WebServlet(name = "UploadAttachment", urlPatterns = { "/UploadAttachment" })
public class UploadAttachmentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		try{
			SgiAttachmentMgr attachMgr = new SgiAttachmentMgr();
			ret = attachMgr.uploadFile(req, ret);
			
		}catch (Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al subir el adjunto de la incidencia -- "+ e.getMessage(), e);
		}
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
