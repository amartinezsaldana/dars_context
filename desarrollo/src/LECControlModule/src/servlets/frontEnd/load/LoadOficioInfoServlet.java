package servlets.frontEnd.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.core.OficiosMgr;
import es.dars.utiles.UtilesMgr;
import hibernateLecBeans.custom.CustomOficiosFormBean;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadOficioInfoServlet
 */
@WebServlet(name = "LoadOficioInfo", urlPatterns = { "/LoadOficioInfo" })
public class LoadOficioInfoServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {
		OficiosMgr oficiosMgr = new OficiosMgr();
		CustomOficiosFormBean oficioInfoBean = new CustomOficiosFormBean();
		String responseMgr = "";
		
		try
		{	
			long oficioId = Utiles.getParameterInt(httpReq, "oficio_id", 0);
						
			Utiles.log.infoLog("-- Comienza la carga de datos del formulario para el Oficio: " + oficioId);
			oficioInfoBean = oficiosMgr.getOficioFormInfo(oficioId);
			Utiles.log.infoLog("-- Información cargada con éxito para el Oficio: " + oficioId);
			
			responseMgr = UtilesMgr.beanToJSONLoad(oficioInfoBean);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar la información del Oficio -- "+ e.getMessage(),e);
		}finally {
			returnUTF(httpRes, responseMgr);
		}
	}

}
