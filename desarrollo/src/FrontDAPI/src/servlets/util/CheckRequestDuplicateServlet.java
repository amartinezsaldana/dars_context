package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.RequestDuplicateMgr;

import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckRequestDuplicateServlet
 */
public class CheckRequestDuplicateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		try{
			infoLog(" -- Comprobamos si hay peticiones duplicadas en BBDD.");
			RequestDuplicateMgr reqDuplicateMgr = new RequestDuplicateMgr();
			boolean isDuplicated = reqDuplicateMgr.CheckIfRequestDataExist(req);

			Parametro param = new Parametro ("isDuplicated", Boolean.toString(isDuplicated));
			ret.addParametro(param);

			ret.setSuccess(true);

		}catch(RdhiManagerException rdhiE){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones duplicadas de la BBDD de RDHI -- "+ rdhiE.getMessage(),rdhiE);
		}catch(Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones duplicadas de la BBDD de RDHI -- "+ e.getMessage(),e);
		}	
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}	
}
