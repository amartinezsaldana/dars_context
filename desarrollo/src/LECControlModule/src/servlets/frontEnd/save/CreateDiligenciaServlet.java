package servlets.frontEnd.save;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.core.DiligenciasMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CreateDiligenciaServlet
 */
@WebServlet(name = "CreateDiligencia", urlPatterns = { "/CreateDiligencia" })
public class CreateDiligenciaServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {

		Respuesta ret = new Respuesta();
		try {
			long lc001Id = 0;
			infoLog("Procedemos a realizar el guardado de una nueva diligencia previa en BBDD");

			int courtId = Utiles.getParameterInt(httpReq, "court_id", 0);
			int procedureTypeId = Utiles.getParameterInt(httpReq, "procedure_type_id", 0);
			String procedureNumber = Utiles.getParameter(httpReq, "procedure_number");
			int ADHNodeId = Utiles.getParameterInt(httpReq, "ad_hnode_id", 0);
			int diligenciaTypeId = Utiles.getParameterInt(httpReq, "diligencia_type_id", 0);

			DiligenciasMgr lecDiligMgr = new DiligenciasMgr();
			lc001Id = lecDiligMgr.createDiligencia(courtId, procedureTypeId, procedureNumber, ADHNodeId,
					diligenciaTypeId);

			Parametro paramLc001Id = new Parametro("lc001DiligId", String.valueOf(lc001Id));
			ret.addParametro(paramLc001Id);

			ret.setSuccess(true);
			infoLog("Guardado de una nueva diligencia previa en BBDD realizado con éxito");
		} catch (Exception e) {
			ret.setSuccess(false);
			errorLog("Error en clase " + getServletName() + " al guardar una nueva diligencia en BBDD: "
					+ e.getMessage(), e);
		} finally {
			returnUTF(httpRes, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
