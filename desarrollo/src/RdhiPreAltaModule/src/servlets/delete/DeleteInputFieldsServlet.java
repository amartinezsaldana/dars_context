package servlets.delete;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PreAlta.PreAltaMgr;

import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class deleteInputFieldsServlet
 */
public class DeleteInputFieldsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try{
			infoLog("-- Procedemos a realizar el borrado de los datos aportados de las peticiones de Pre-Alta (rollback)");
			
			PreAltaMgr preAltaMgr = new PreAltaMgr();
			preAltaMgr.deletePreAltaInputData(req);
			
			ret.setSuccess(true);
			
		}catch(Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al borrar inputFields de la BBDD --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}


}
