package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.DataHeadersMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class ValidarBeforeRequestIdServlet
 */
public class ValidarBeforeRequestIdServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;


	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a la validación del Before Requests ID de la BBDD de RDHI");
			
			DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
			int existreRegistro = dataHeadersMgr.ValidateBeforeRequestId(req);			
			
			if ( existreRegistro == 1 ){ 
				ret.addParametro(new Parametro("msg", "La petición existe en la BBDD"));
				ret.setSuccess(true);
			}
			else{
				ret.addParametro(new Parametro("msg", "La petición no se encuentra, es posible que no exista o el id sea incorrecto."));
				ret.setSuccess(false);	
			}
			
			}catch (Exception e) {
				ret.setSuccess(false);
				Parametro param = new Parametro("msg", "Error al validar el id de la petición");
				ret.addParametro(param);
				errorLog("Error en clase "+getServletName()+" al validar el id de la petición -- "+ e.getMessage(),e);

			}
			finally{
				returnUTF(res, ObjectSerializer.BeanToJSON(ret));
			}
	}

}
