package servlets.util;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class ValidarMaxNumWarrantsServlet
 */
public class ValidarMaxNumWarrantsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		int requestIncrement=0;
		int warrantId = 0; 
		int newNumContainedReq=0;
		Map<String, Object> resultadoValidacion = new HashMap<String, Object>();
		
		try
		{
			infoLog("-- Procedemos a la validación del numero máximo de peticiones del mandamiento.");
			
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			
			resultadoValidacion = warrantsMgr.getNumRequestsToIncrement(req);
			warrantId = (Integer) resultadoValidacion.get("warrantId");
			requestIncrement = (Integer) resultadoValidacion.get("requestIncrement");
			newNumContainedReq = (Integer) resultadoValidacion.get("newNumContainedReq");
			
			ret.setSuccess(true);
			
			}catch (Exception e) {
				errorLog("Error en clase "+getServletName()+" al validar el numero de peticiones del mandamiento. -- "+ e.getMessage(),e);
				ret.setSuccess(false);
			}
			finally{
				Parametro requestInc = new Parametro("requestIncrementNumber", requestIncrement);
				ret.addParametro(requestInc);
				if(warrantId!=0){
					Parametro warrantIdParam = new Parametro("warrantId", warrantId);
					ret.addParametro(warrantIdParam);
				}
				Parametro newNumContaninedReq = new Parametro("newNumContainedReq", newNumContainedReq);
				ret.addParametro(newNumContaninedReq);
				returnUTF(res, ObjectSerializer.BeanToJSON(ret));
			}
	}


}
