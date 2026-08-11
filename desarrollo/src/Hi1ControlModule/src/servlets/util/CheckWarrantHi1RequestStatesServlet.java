package servlets.util;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestsMgr;

import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckWarrantHi1RequestStatesServlet
 */
public class CheckWarrantHi1RequestStatesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
			Respuesta ret = new Respuesta();
			Hi1RequestsMgr hi1RequestsMgr = new Hi1RequestsMgr();
			int hayRegistros = 0;
			ArrayList<Object> hi1SentRequestList = new ArrayList<Object>();
			ArrayList<Object> hiaSentRequestList = new ArrayList<Object>();
			
			try
			{
				infoLog("-- Procedemos a realizar la búsqueda de peticiones por Warrant_ID");
				
				hi1SentRequestList = hi1RequestsMgr.getHi1SentRequestsByWarrantId(req);
				hiaSentRequestList = hi1RequestsMgr.getHiASentRequestsByWarrantId(req);
				
				if(null!=hi1SentRequestList && !hi1SentRequestList.isEmpty()){
					hayRegistros = 1;
				} else if (null!=hiaSentRequestList && !hiaSentRequestList.isEmpty()){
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
