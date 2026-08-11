package servlets.save;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.AdditionalAttachmentsMgr;

import utilities.Utiles;
import utilities.services.AbstractServlet;

import java.io.*;

/**
 * Servlet que se encarga de la preparacion de los ficheros adjuntos recibidos y
 * los envía al navegador para ser almacenados como un excel, es utilizado en el
 * Grid.
 * 
 * @author DARS
 * 
 */
@SuppressWarnings("serial")
public class DownloadAddittionalInformationServlet extends AbstractServlet {

	public static final String FILE_SEPARATOR = System
			.getProperty("file.separator");

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		
		try {
			AdditionalAttachmentsMgr attachmentMgr = new AdditionalAttachmentsMgr();
			attachmentMgr.downloadAddittionalAttachmentsFromResponses(request, response);
			
		}
		catch (RdhiManagerException mgrE){
			Utiles.logError.errorLog(DownloadAddittionalInformationServlet.class,"Error en clase "+ getServletName()
					+ " al recuperar ficheros adjuntos de la peticion-- "+ mgrE.getMessage(), mgrE);
			throw new ServletException( mgrE.getMessage());
		}
		catch (Exception e) {
			
			Utiles.logError.errorLog(DownloadAddittionalInformationServlet.class,"Error en clase "+ getServletName()
					+ " al recuperar ficheros adjuntos de la peticion-- "+ e.getMessage(), e);
			throw new ServletException( e.getMessage());
		}
	
	}

	

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
	}
}