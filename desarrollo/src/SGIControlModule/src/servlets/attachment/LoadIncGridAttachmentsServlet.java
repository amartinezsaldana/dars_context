package servlets.attachment;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiAttachmentMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadIncGridAttachmentsServlet
 */
@WebServlet(name = "LoadIncGridAttachments", urlPatterns = { "/LoadIncGridAttachments" })
public class LoadIncGridAttachmentsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		String response = null;
		try{
			infoLog("--> Cargamos los datos del grid de adjuntos de la incidencia");
			SgiAttachmentMgr attachMgr = new SgiAttachmentMgr();
			response = attachMgr.loadGridAttachments(req);

		}catch(RdhiManagerException e){
			errorLog("Error en clase "+getServletName()+" al cargar los datos del grid de adjuntos de la incidencia --- "+ e.getMessage(),e);
		}catch(Exception e){
			errorLog("Error en clase "+getServletName()+" al cargar los datos del grid de adjuntos de la incidencia --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, response);
		}
	}


}
