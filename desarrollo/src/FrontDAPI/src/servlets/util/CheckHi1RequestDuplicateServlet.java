package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.Hi1RequestDuplicateMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckHi1RequestDuplicateServlet
 */
public class CheckHi1RequestDuplicateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
			Respuesta ret = new Respuesta();
			try{
				infoLog(" -- Comprobamos si hay peticiones duplicadas en la tabla de BBDD para HI1.");
				Hi1RequestDuplicateMgr hi1DuplMgr = new Hi1RequestDuplicateMgr();
				boolean isDuplicated = hi1DuplMgr.CheckIfHi1RequestDataExist(req);
				
				Parametro param = new Parametro ("isDuplicated", Boolean.toString(isDuplicated));
				ret.addParametro(param);
				
				ret.setSuccess(true);
			
			}catch(RdhiManagerException rdhiE){
				ret.setSuccess(false);
				errorLog("Error en clase "+getServletName()+" al cargar las peticiones duplicadas de la BBDD de DWMS para la tabla de HI1 -- "+ rdhiE.getMessage(),rdhiE);
			}catch(Exception e){
				ret.setSuccess(false);
				errorLog("Error en clase "+getServletName()+" al cargar las peticiones duplicadas de la BBDD de DWMS para la tabla de HI1 -- "+ e.getMessage(),e);
			}	
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}	

}
