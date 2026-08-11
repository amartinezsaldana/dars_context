package servlets.util;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckWarrantsentRequestStatesServlet
 * Servlet en elque comprobaremos si para el mandamiento pasado por parámetro, 
 * hay peticiones que hayan sido enviadas o no y así habilitar o deshabilitar
 * los campos del formulario requeridos.
 * 
 */
public class CheckWarrantSentRequestStatesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
	
		Respuesta ret = new Respuesta();
		SentRequestsMgr sentReqMgr = new SentRequestsMgr();
		int hayRegistros = 0;
		ArrayList<Object> SentRequestList = new ArrayList<Object>();
		
		try
		{
			infoLog("-- Procedemos a realizar la búsqueda de peticiones por Warrant_ID");
			
			SentRequestList = sentReqMgr.getSentRequestsByWarrantId(req);
			
			if(null!=SentRequestList && !SentRequestList.isEmpty()){
				hayRegistros = 1;
			}
			
			ret.setSuccess(true);
			//Si hay registros es 0, significa que no se ha encontrado ningún registro en la BBDD si es 1 si existe al menos 1 registro.
			Parametro validationParam = new Parametro ("hayRegistros" ,hayRegistros);
			ret.addParametro(validationParam);
			
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" Error al obtener buscar peticiones por WARRANT_ID -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}
		
}


