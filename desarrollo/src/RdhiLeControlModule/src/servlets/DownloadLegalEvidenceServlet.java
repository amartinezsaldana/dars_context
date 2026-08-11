package servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.le.DwmsLegalEvicencesMgr;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class DownloadLegalEvidenceServlet
 */
@WebServlet(name = "DownloadLegalEvidence", urlPatterns = { "/DownloadLegalEvidence" })
public class DownloadLegalEvidenceServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try{
			infoLog("Iniciamos la descarga de la evidencia legal");	
			DwmsLegalEvicencesMgr leMgr = new DwmsLegalEvicencesMgr();
			leMgr.downloadLeOnZip(req, res);
					
		}catch (RdhiManagerException e){
			errorLog("Error al descargar la evidencia legal -- "+ e.getMessage(), e);
			throw new ServletException(e.getMessage());
		}catch (Exception e){
			errorLog("Error al descargar la evidencia legal -- "+ e.getMessage(), e);
			throw new ServletException(e.getMessage());
		}
	}
}
