package servlets;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.RequestLoader2A01Mgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class RequestLoader2A01Servlet
 */
@WebServlet(name = "RequestLoader2A01", urlPatterns = { "/RequestLoader2A01" })
public class RequestLoader2A01Servlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		try{
			System.out.println("Inicio de la ejecucion del requestLoader");
			RequestLoader2A01Mgr loaderMgr = new RequestLoader2A01Mgr();
			int peticionesCreadas = loaderMgr.generateRequestFromFile();
			
			ret.setSuccess(true);
			Parametro paramNum = new Parametro("peticionesCreadas", String.valueOf(peticionesCreadas));
			ret.addParametro(paramNum);
			
			System.out.println("Fin de la ejecucion del requestLoader sin errores");
		}catch(RdhiManagerException e){
			ret.setSuccess(false);
			logError.errorLog(RequestLoader2A01Servlet.class, "Error al ejecutar el RequestLoader" +e.getMessage(), e);
			System.out.println("Fin de la ejecucion del requestLoader con errores");
		}catch(Exception e){
			ret.setSuccess(false);
			logError.errorLog(RequestLoader2A01Servlet.class, "Error al ejecutar el RequestLoader" +e.getMessage(), e);
			System.out.println("Fin de la ejecucion del requestLoader con errores");
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
     

}
