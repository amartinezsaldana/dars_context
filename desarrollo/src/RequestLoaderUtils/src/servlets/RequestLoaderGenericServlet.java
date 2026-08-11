package servlets;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.PreAltaRequestLoaderMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RequestLoaderGenericServlet
 */
@WebServlet(name = "RequestLoaderGeneric", urlPatterns = { "/RequestLoaderGeneric" })
public class RequestLoaderGenericServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		try{
			System.out.println("Inicio de la ejecucion del requestLoader");
			PreAltaRequestLoaderMgr loaderMgr = new PreAltaRequestLoaderMgr();
			int peticionesCreadas = loaderMgr.generateRequestFromFile();
			
			ret.setSuccess(true);
			Parametro paramNum = new Parametro("peticionesCreadas", String.valueOf(peticionesCreadas));
			ret.addParametro(paramNum);
			
			System.out.println("Fin de la ejecucion del requestLoader sin errores");
		}catch(RdhiManagerException e){
			ret.setSuccess(false);
			logError.errorLog(RequestLoaderGenericServlet.class, "Error al ejecutar el RequestLoader" +e.getMessage(), e);
			System.out.println("Fin de la ejecucion del requestLoader con errores");
		}catch(Exception e){
			ret.setSuccess(false);
			logError.errorLog(RequestLoaderGenericServlet.class, "Error al ejecutar el RequestLoader" +e.getMessage(), e);
			System.out.println("Fin de la ejecucion del requestLoader con errores");
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
