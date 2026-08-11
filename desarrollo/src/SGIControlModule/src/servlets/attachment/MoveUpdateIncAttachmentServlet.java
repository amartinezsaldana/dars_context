package servlets.attachment;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.SgiAttachmentMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class MoveUpdateIncAttachmentServlet
 */
@WebServlet(name = "MoveUpdateIncAttachment", urlPatterns = { "/MoveUpdateIncAttachment" })
public class MoveUpdateIncAttachmentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		int attachId = 0;
		try{

			SgiAttachmentMgr attachMgr = new SgiAttachmentMgr();

			attachId = Utiles.getParameterInt(req, "attach_pk_id");
			attachMgr.processIncAttach(req);
			ret.setSuccess(true);

		}catch (RdhiManagerException e){
			ret.setSuccess(false);
			errorLog("Error al actualizar el fichero adjunto con id: "+attachId+"-- "+ e.getMessage(), e);
		}catch (Exception e){
			ret.setSuccess(false);
			errorLog("Error al actualizar el fichero adjunto con id: "+attachId+"-- "+ e.getMessage(), e);
		}
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
