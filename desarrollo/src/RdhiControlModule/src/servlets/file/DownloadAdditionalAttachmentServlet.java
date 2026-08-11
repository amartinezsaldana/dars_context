package servlets.file;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.AdditionalAttachmentsMgr;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class DownloadAdditionalAttachmentServlet
 */
public class DownloadAdditionalAttachmentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
		
		public void doPost(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
			doGet(request, response);
		}
	
		public void doGet(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
				
			try {
				
				AdditionalAttachmentsMgr additionalAttachmentMgr = new AdditionalAttachmentsMgr();
				additionalAttachmentMgr.downloadAdditionalAttachmentFile(request, response);
				
				infoLog("Archivo Adjunto descargado correctamente!");
				
			}
			catch (RdhiManagerException mgrE){
				Utiles.logError.errorLog(DownloadAdditionalAttachmentServlet.class,"Error en clase "+ getServletName()
						+ " al recuperar el fichero adjunto de la peticion-- "+ mgrE.getMessage(), mgrE);
				throw new ServletException( mgrE.getMessage());
			}
			catch (Exception e) {
				
				Utiles.logError.errorLog(DownloadAdditionalAttachmentServlet.class,"Error en clase "+ getServletName()
						+ " al recuperar el fichero adjunto de la peticion-- "+ e.getMessage(), e);
				throw new ServletException( e.getMessage());
			}
			
		}

		@Override
		protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
				throws Exception {

		}

}
