package servlets.attachment;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SgiAttachmentMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class SgiDownloadAttachmentServlet
 */
@WebServlet(name = "SgiDownloadAttachment", urlPatterns = { "/SgiDownloadAttachment" })
public class SgiDownloadAttachmentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try{

			SgiAttachmentMgr attachMgr = new SgiAttachmentMgr();
			attachMgr.downloadAdditionalAttachmentFile(req, res);
			
			infoLog("Archivo de la incidencia descargado correctamente");			
		}catch (RdhiManagerException e){
			errorLog("Error al descargar el fichero adjunto de la incidencia -- "+ e.getMessage(), e);
			throw new ServletException(e.getMessage());
		}catch (Exception e){
			errorLog("Error al descargar el fichero adjunto de la incidencia -- "+ e.getMessage(), e);
			throw new ServletException(e.getMessage());
		}
	}
}
