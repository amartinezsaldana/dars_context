package servlets.file;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantAttachmentsMgr;
import exceptions.RdhiManagerException;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class DownloadWarrantAttachmentServlet
 */
public class DownloadWarrantAttachmentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		// TODO Auto-generated method stub
		
		try {
			
			WarrantAttachmentsMgr warrantsAttachmentMgr = new WarrantAttachmentsMgr();
			warrantsAttachmentMgr.downloadWarrantAttachmentFile(req, res);
			
			infoLog("Archivo de Mandamiento descargado correctamente");
			
		}
		catch (RdhiManagerException mgrE){
			Utiles.logError.errorLog(DownloadWarrantAttachmentServlet.class,"Error en clase "+ getServletName()
					+ " al recuperar el archivo de mandamiento de la peticion-- "+ mgrE.getMessage(), mgrE);
			throw new ServletException( mgrE.getMessage());
		}
		catch (Exception e) {
			
			Utiles.logError.errorLog(DownloadWarrantAttachmentServlet.class,"Error en clase "+ getServletName()
					+ " al recuperar el archivo de mandamiento de la peticion-- "+ e.getMessage(), e);
			throw new ServletException( e.getMessage());
		}
		
	}

}
