package servlets.load;

import java.io.ByteArrayOutputStream;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.PreAlta.PreAltaMgr;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadDataForWordDocServlet
 */
public class LoadDataForWordDocServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	private final String ERROR_MSG = "<!DOCTYPE html><html>" + "<head>" + "<meta charset=\"UTF-8\">" + "</head>"
			+ "<body>" + "<p>Se ha producido un error generando el informe.</p>"
			+ "<p>Si el problema persiste contacte con el administrador</p>" + "</body>"
			+ "</html>";

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		ServletOutputStream outputStream = null;
		try {

			infoLog("-- Recibimos los datos para un documento word y preparamos para generarlo.");

			PreAltaMgr preAltaMgr = new PreAltaMgr();
			ByteArrayOutputStream document = preAltaMgr.buildWordDocument(req);

			byte[] documentBytes = document.toByteArray();
			
			res.setContentLength(documentBytes.length);
			
			infoLog("Devolviendo Archivo del Mandamiento");

			//Devolvemos el contenido del PDF por pantalla.
			outputStream = res.getOutputStream();
			res.addHeader("Content-Disposition","attachment; filename=\"" + Utiles.getParameter(req, "prealta_name") + ".doc\"");

			outputStream.write(documentBytes, 0, documentBytes.length);
			outputStream.flush();

		} catch (RdhiManagerException e) {
			errorLog("Error en clase " + getServletName() + " al recibir datos para preparar el word --- "
					+ e.getMessage(), e);
			returnUTF(res, ERROR_MSG);
		} finally {
			if(outputStream != null) {
				outputStream.close();	
			}
		}

	}

}
