package servlets.delete;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestsMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class DeleteHi1RequestSevletByHi1RequestId
 */
public class DeleteHi1RequestServletByHi1RequestId extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		
		try
		{		
			int hi1RequestPkId = Utiles.getParameterInt(req, "hi1_request_id");  //Obtenemos el SENT_REQUEST_PK_ID de la peticion que queremos eliminar
			infoLog("-- Procedemos a eliminar la peticion con HI1_REQUEST_PK_ID "+hi1RequestPkId);

			//Llamamos al Manager que gestiona las peticiones y obtenemos el request_number.
			Hi1RequestsMgr hi1RequestsMgr = new Hi1RequestsMgr();
			
			//Borramos la peticion con IS_DELETED = 0 y actualizamos los estados del Mandamiento
			hi1RequestsMgr.deleteHi1RequestFromDB(hi1RequestPkId);
			
			ret.setSuccess(true);

		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al eliminar una peticion -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	
		
	}


}
