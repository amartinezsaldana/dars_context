package servlets.load;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import managers.hi1.Hi1RequestDataMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadHi1RequestDataNewServlet
 */
public class LoadHi1RequestCopyDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		try
		{
			infoLog("-- Procedemos a realizar la carga de datos para su copia.");
			
			Hi1RequestDataMgr hi1RequestDataMgr = new Hi1RequestDataMgr();
			String responseMgr = hi1RequestDataMgr.loadHi1RequestDataNew(req);

			if(responseMgr!=null){
				Parametro param = new Parametro("Hi1Request", responseMgr);
				ret.addParametro(param);
				ret.setSuccess(true);
			}else{
				ret.setSuccess(false);
			}
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al extraer los datos de la peticion hi1");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al extraer los datos de la peticion hi1 en la BD de RDHI -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al extraer los datos de la peticion hi1");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al extraer los datos de la peticion hi1 en la BD de RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
}
