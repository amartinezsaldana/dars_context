package servlets.save;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.Reception.WithControl.GeneratedExcelsWithControlMgr;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class DownloadExcelFilesServlet
 */
public class DownloadExcelFilesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		
		try {
			GeneratedExcelsWithControlMgr generatedExcelMgr = new GeneratedExcelsWithControlMgr();
			generatedExcelMgr.downloadExcelFilesFromResponses(request, response);
			
		}
		catch (RdhiManagerException mgrE){
			Utiles.logError.errorLog(DownloadExcelFilesServlet.class,"Error en clase "+ getServletName()
					+ " al recuperar ficheros adjuntos de la peticion-- "+ mgrE.getMessage(), mgrE);
			throw new ServletException( mgrE.getMessage());
		}
		catch (Exception e) {
			
			Utiles.logError.errorLog(DownloadExcelFilesServlet.class,"Error en clase "+ getServletName()
					+ " al recuperar ficheros excel de la peticion-- "+ e.getMessage(), e);
			throw new ServletException( e.getMessage());
		}
	
	}

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

	}

}
