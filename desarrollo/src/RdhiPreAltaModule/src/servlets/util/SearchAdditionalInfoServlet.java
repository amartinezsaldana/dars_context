package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PreAlta.PreAltaMgr;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SearchAdditionalInfoServlet
 */
public class SearchAdditionalInfoServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try {
			
			infoLog("--- Comprobamos si las peticiones tienen Informacion Adicional añadida... ");
			
			String [] list = Utiles.getParameterValues(req, "array");
			
			PreAltaMgr prealtasMgr = new PreAltaMgr();
			boolean addInfo = prealtasMgr.searchAdditionalInfo(list);
			
			if (addInfo == true){
				ret.setSuccess(true);
			} else {
				ret.setSuccess(false);
			}
			
		} 
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al guardar la Informacion Adicional -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
