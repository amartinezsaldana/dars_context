package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1CessationMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckIfCeseExistServlet
 */
public class CheckIfCeseExistServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			
			infoLog("---- Vamos a proceder a averiguar si existe algun CESE creado de la petición... ");
			
			int ceseExist = 0;
			Hi1CessationMgr hi1CessationMgr = new Hi1CessationMgr();
			
			String liid = Utiles.getParameter(req, "liid");
			/*Este servlet lo vamos a usar para hacer 2 comprobaciones:
			 * CASO 1 --> Comprobar si existe para poder crear ceses y prorrogas
			 * CASO 2 --> Comprobar al confirmar la prorroga que no se haya confirmado un CESE antes
			 * Vamos a pasarle un parametro para diferenciar en que caso de los dos estamos, 
			 * para asi poder usar el mismo servlet para todo.*/
			int x = Utiles.getParameterInt(req, "caso");
			switch(x) {
				case 1:
					ceseExist = hi1CessationMgr.isCeseExist(liid);
					break;
				case 2:
					ceseExist = hi1CessationMgr.isCeseConfirmedExist(liid);
					break;
			}

			Parametro param = new Parametro ("ceseExist", ceseExist);
			ret.addParametro(param);
			
			ret.setSuccess(true);

		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" Error al intentar averiguar si existe CESE creado de la peticion "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

    

}
