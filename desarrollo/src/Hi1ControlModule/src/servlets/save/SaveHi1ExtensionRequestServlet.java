package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1ExtensionMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SaveHi1ExtensionRequestServlet
 */
public class SaveHi1ExtensionRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			
			infoLog("--- Procedemos a guardar la peticion de EXTENSIoN en BBDD de HI1...");
			
			 Hi1ExtensionMgr hi1ExtensionMgr = new Hi1ExtensionMgr();
			 int hi1ExtensionRequestId = hi1ExtensionMgr.saveExtensionRequest(req);
					
			 Parametro paramHi1ExtensionId = new Parametro("hi1ExtensionId", hi1ExtensionRequestId);
			 ret.addParametro(paramHi1ExtensionId);
				
			ret.setSuccess(true);
		
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar una nueva peticion de PRORROGA en BBDD");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar una nueva peticion de PRORROGA en la BBDD de HI1 -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
	}

   

}
