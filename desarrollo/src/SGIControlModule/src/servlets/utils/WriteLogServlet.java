package servlets.utils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WriteLogMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class WriteLogServlet
 */
@WebServlet(name = "WriteLog", urlPatterns = { "/WriteLog" })
public class WriteLogServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {		
		Respuesta ret = new Respuesta();
		try
		{
			infoLog("-- Procedemos a realizar la escritura del mensaje en el log de SGI");
			
			WriteLogMgr writeLogMgr = new WriteLogMgr();
			writeLogMgr.writeLog(req);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al escribir en el log SGI");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al escribir en el log SGI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
