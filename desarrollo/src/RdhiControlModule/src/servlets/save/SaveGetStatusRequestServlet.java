package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.GetStatusRequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class SaveGetStatusRequestServlet
 */
public class SaveGetStatusRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar el guardado de una peticion de getStatus en base de datos");
			
			String requestNumber = Utiles.getParameter(req, "request_number");  //Obtenemos el listado de RequestNumbers de los que queremos consultar el estado

			//Llamamos al Manager que gestiona las nuevas peticiones
			GetStatusRequestsMgr getStatusRequestsMgr = new GetStatusRequestsMgr();
			int getStatusRequestId = getStatusRequestsMgr.saveNewGetStatusRequest(requestNumber);  //Obtenemos el dataHeaderId correspondiente al XML a generar
			
			Parametro paramGetStatusRequestId= new Parametro("getStatusRequestId", getStatusRequestId);
			ret.addParametro(paramGetStatusRequestId);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar una peticion de getStatus -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
