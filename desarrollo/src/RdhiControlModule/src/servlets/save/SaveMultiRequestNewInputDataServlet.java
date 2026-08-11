package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.MultiRequestMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SaveMultiRequestNewInputDataServlet
 */
public class SaveMultiRequestNewInputDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		
	Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar el guardado de peticiones en base de datos");
			
			//Llamamos al Manager que gestiona las nuevas peticiones
			MultiRequestMgr multiReqMgr = new MultiRequestMgr();
			int sentRequestPkId = multiReqMgr.saveMultiRequestWithNewInputData(req);
			
			Parametro paramSentRequestId = new Parametro("sentRequestPkId", sentRequestPkId);
			ret.addParametro(paramSentRequestId);
			
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar peticiones con dato aportado en BD");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar peticiones con dato aportado en la BD de RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
		
	}

   


}
