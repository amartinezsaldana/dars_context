package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.IncMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadIncDataServlet
 */
@WebServlet(name = "LoadIncData", urlPatterns = { "/LoadIncData" })
public class LoadIncDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{				
			IncMgr incMgr = new IncMgr();
			//Recuperamos un json con los datos a cargar en el formulario de creación de incidencia.
			String jsonBean = incMgr.loadIncDataFromDB(req);
			
			Parametro jsonString = new Parametro("json_bean", jsonBean);
			ret.addParametro(jsonString);
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cargar los datos de la incidencia --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
