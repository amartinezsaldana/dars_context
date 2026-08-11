package servlets.frontEnd.save;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.lecrim.managers.LecRequestMgr;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CreateLecRequestServlet
 */
@WebServlet(name = "CreateLecRequest", urlPatterns = { "/CreateLecRequest" })
public class CreateLecRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {
		Respuesta ret = new Respuesta();
		try {
			long lc003Id = 0;
			infoLog("Procedemos a realizar el guardado de una nueva petición de LECRIM en BBDD");

			JSONArray auxJsonArray = new JSONArray();
			auxJsonArray.add(Utiles.getParameter(httpReq, "reqData"));
			JSONObject reqData = auxJsonArray.getJSONObject(0);

			LecRequestMgr lecMgr = new LecRequestMgr();
			lc003Id = lecMgr.mapCreationReqData(reqData);

			Parametro paramLc003Id = new Parametro("lc003ReqId", String.valueOf(lc003Id));
			ret.addParametro(paramLc003Id);

			ret.setSuccess(true);
			infoLog("Guardado de una nueva petición de LECRIM en BBDD realizado con éxito");
		} catch (Exception e) {
			ret.setSuccess(false);
			errorLog("Error en clase " + getServletName() + " al guardar una nueva petición de LECRIM en BBDD: "
					+ e.getMessage(), e);
		} finally {
			returnUTF(httpRes, ObjectSerializer.BeanToJSON(ret));
		}

	}

}
