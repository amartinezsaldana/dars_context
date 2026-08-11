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
 * Servlet implementation class CheckPDFContentFileServlet
 */
@WebServlet(name = "CheckPDFContentFile", urlPatterns = { "/CheckPDFContentFile" })
public class CheckPDFContentFileServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {		
		OficiosAttachmentMgr oficiosAttachmentMgr = new OficiosAttachmentMgr();
			Respuesta ret = new Respuesta();
			
			try
			{
				long oficioId = Utiles.getParameterInt(httpReq, "oficio_id", 0);

				infoLog("Obtenemos la ruta del fichero PDF para el Oficio " + oficioId);
				String rutaPDF = oficiosAttachmentMgr.checkIfOficioFileExist(oficioId);
		
				Parametro param = new Parametro("rutaPDF", rutaPDF);
				ret.addParametro(param);
				
				ret.setSuccess(true);
			}
			catch (Exception e)
			{
				ret.setSuccess(false);
				errorLog("Error en clase "+getServletName()+" al comprobar el contenido del PDF del Oficio -- "+ e.getMessage(),e);
			}finally {
				returnUTF(httpRes, ObjectSerializer.BeanToJSON(ret));
			}
		
	}
}
