package servlets.frontEnd;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import adBeans.ADUsersBean;
import es.dars.core.OficiosAttachmentMgr;
import es.dars.core.OficiosMgr;
import managers.ADMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadPDFContentServlet
 */
@WebServlet(name = "LoadPDFContent", urlPatterns = { "/LoadPDFContent" })
public class LoadPDFContentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {		
			OficiosAttachmentMgr oficiosAttachmentMgr = new OficiosAttachmentMgr();
			byte[] pdfContent = null;
			
			try
			{
				String rutaPdf = Utiles.getParameter(httpReq, "ruta_PDF");

				infoLog("Obtenemos el contenido del fichero PDF del Oficio ubicado en " + rutaPdf);
				pdfContent = oficiosAttachmentMgr.getOficioAttachmentData(rutaPdf);
				infoLog("Se ha recuperado con éxito el contenido del fichero PDF");
			}
			catch (Exception e)
			{
				errorLog("Error en clase "+getServletName()+" al obtener el contenido del PDF del Oficio -- "+ e.getMessage(),e);
			}finally {
				returnPDF(httpRes, pdfContent);
			}
		
	}
}
