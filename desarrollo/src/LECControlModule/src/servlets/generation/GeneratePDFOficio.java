package servlets.generation;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.core.OficiosAttachmentMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GeneratePDFOficioServlet
 */
@WebServlet(name = "GeneratePDFOficio", urlPatterns = { "/GeneratePDFOficio" })
public class GeneratePDFOficio extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		OficiosAttachmentMgr oficiosAttMgr = new OficiosAttachmentMgr();
		Respuesta ret = new Respuesta();
		
		try{
			long oficioId = Long.parseLong(Utiles.getParameter(req, "oficio_id"));
			
			oficiosAttMgr.generatePDFOficio(oficioId);

			ret.setSuccess(true);
		}catch(Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al generar el fichero PDF del Oficio -- "+ e.getMessage(),e);
		}catch(Throwable thrw) {
			ret.setSuccess(false);
		}
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}
}
