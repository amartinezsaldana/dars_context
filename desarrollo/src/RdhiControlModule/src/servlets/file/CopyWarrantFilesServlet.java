package servlets.file;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class CopyWarrantFilesServlet
 */
public class CopyWarrantFilesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog(">>>> Procedemos a copiar las peticiones del mandamiento");
						
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			if(warrantsMgr.copyWarrantsXmlRequests(req))
				ret.setSuccess(true);
			else
				ret.setSuccess(false);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al copiar las peticiones del mandamiento. Por favor, p&oacute;ngase en contacto con el equipo de soporte.");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al copiar las peticiones del mandamiento >>> "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}