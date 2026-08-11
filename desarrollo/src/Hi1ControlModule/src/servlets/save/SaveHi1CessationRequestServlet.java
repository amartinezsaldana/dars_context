package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.hi1.Hi1CessationMgr;

import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SaveHi1CessationRequestServlet
 */
public class SaveHi1CessationRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			
			infoLog("--- Procedemos a guardar la peticion de Cese en BBDD de HI1...");
			
			 Hi1CessationMgr hi1CessationMgr = new Hi1CessationMgr();
			 int hi1CessationRequestId = hi1CessationMgr.saveCessationRequest(req);
			
			 Parametro paramHi1CessationId = new Parametro("hi1CessationId", hi1CessationRequestId);
			 ret.addParametro(paramHi1CessationId);
				
			 ret.setSuccess(true);
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar una nueva petición en BBDD");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar una nueva petición en la BBDD de HI1 -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	
	}

    

}
