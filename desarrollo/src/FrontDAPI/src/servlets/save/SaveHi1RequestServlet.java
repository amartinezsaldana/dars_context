package servlets.save;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1NewRequestMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SaveHi1RequestServlet
 */
public class SaveHi1RequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar el guardado de una nueva peticion en base de datos");
						
			//Llamamos al Manager que gestiona las nuevas peticiones
			Hi1NewRequestMgr hi1newRequestMgr = new Hi1NewRequestMgr();
			int sentRequestId = hi1newRequestMgr.saveNewRequest(req);
			
			Parametro paramSentRequestId = new Parametro("hi1RequestId", sentRequestId);
			ret.addParametro(paramSentRequestId);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar una nueva petición en BBDD");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar una nueva petición en la BBDD de HI1 -- "+ e.getMessage(),e);
		}
		catch (Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al guardar una nueva petición en la BBDD de HI1 -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

    

}
