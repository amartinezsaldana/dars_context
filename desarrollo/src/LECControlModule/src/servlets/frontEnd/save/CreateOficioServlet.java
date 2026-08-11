package servlets.frontEnd.save;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.core.OficiosMgr;
import es.dars.utiles.UtilesMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.OficioConstants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CreateOficioServlet
 */
@WebServlet(name = "CreateOficio", urlPatterns = { "/CreateOficio" })
public class CreateOficioServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {

		Respuesta ret = new Respuesta();
		try {
			long lc002Id = 0;
			infoLog("Procedemos a realizar el guardado de un nuevo oficio en BBDD");

			String documentDate = Utiles.getParameter(httpReq, "document_date");
			int cspId = Utiles.getParameterInt(httpReq, "csp_id", 0);
			int diligenciaId = Utiles.getParameterInt(httpReq, "diligencia_id", 0);
			int courtId = Utiles.getParameterInt(httpReq, "court_id", 0);
			String procedureNumber = Utiles.getParameter(httpReq, "procedure_number");
			int procedureTypeId = Utiles.getParameterInt(httpReq, "procedure_type", 0);
			int ad_hNode_id = Utiles.getParameterInt(httpReq, "ad_hNode_id", 0);
			int lea_id = Utiles.getParameterInt(httpReq, "lea_id", 0);
    		int requestType = Utiles.getParameterInt(httpReq, "request_type", 0);

			OficiosMgr oficioMgr = new OficiosMgr();
			lc002Id = oficioMgr.createOficio(diligenciaId, UtilesMgr.getTimeStampFromDateString(documentDate, UtilesMgr.DATE_FORMAT_DDMMYYYY), cspId, courtId, procedureNumber, procedureTypeId, ad_hNode_id, lea_id, requestType, OficioConstants.OFICIO_STATE_PENDIENTE);
			
			Parametro paramLc002Id = new Parametro("lc002OficioId", String.valueOf(lc002Id));
			ret.addParametro(paramLc002Id);
			
			ret.setSuccess(true);
			infoLog("Guardado de un nuevo oficio en BBDD realizado con éxito");
		} catch (Exception e) {
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al guardar un nuevo oficio en BBDD -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(httpRes, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
