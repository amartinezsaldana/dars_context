package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import customBeans.CustomHi1RequestAbstractBean;
import customDaos.CustomHi1RequestAbstractDAO;
import exceptions.RdhiManagerException;
import managers.hi1.Hi1RequestDataMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadILCReqDataServlet
 */
public class LoadILCReqDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;


	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		try
		{
			infoLog("-- Procedemos a realizar la carga de los datos para ver las peticiones de HI1");
			
			int hi1PkId = Utiles.getParameterInt(req, "hi1_Req_PkId");
			
			Hi1RequestDataMgr hi1RequestDataMgr = new Hi1RequestDataMgr();
			CustomHi1RequestAbstractBean hi1RecordDao = hi1RequestDataMgr.loadHi1RequestData(hi1PkId);

			//Serializamos el DAO/Bean en un objeto json
			String responseData = ObjectSerializer.BeanToJSON(hi1RecordDao);
			Parametro param = new Parametro("Hi1Request", responseData);
			ret.addParametro(param);
			ret.setSuccess(true);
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
