package servlets.sgi;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.IncDataMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadDwmsDataForIncServlet
 * Servlet para cargar los datos necesarios para rellenar el formulario de creación de incidencia a partir de 
 * un elemento del DWMS.
 */
public class LoadDwmsDataFromItemServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{				
			IncDataMgr incDatMgr = new IncDataMgr();
			//Recuperamos un json con los datos a cargar en el formulario de creación de incidencia.
			String jsonBean = incDatMgr.loadOriginDataFromIncType(req);
			
			Parametro jsonString = new Parametro("json_bean", jsonBean);
			ret.addParametro(jsonString);
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cargar los datos de la petición para rellenar los datos de la incidencia. --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
