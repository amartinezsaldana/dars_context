package managers;

import javax.servlet.http.HttpServletRequest;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;

/**
 * Manager encargado de escribir en el log el mensaje recibido
 *
 */
public class WriteLogMgr extends AbstractMgr{
	
	/**
	 * Funcion encargada de escribir en el log correspondiente el mensaje recibido en req
	 * 
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void writeLog(HttpServletRequest req) throws RdhiManagerException {
		String mensaje_a_escribir  = Utiles.getParameter(req, "mensaje", null);
		//Valor por defecto para prevenir un NullPointerException
		String error_info = Utiles.getParameter(req, "error_info", "undefined");
		String audit = Utiles.getParameter(req, "audit", null);
		
		try
		{			
			if(error_info.equals("error") && (audit==null || audit.equals("false")))
				errorLog(mensaje_a_escribir,new RdhiManagerException(mensaje_a_escribir));
			
			else if(error_info.equals("error") && audit!=null && audit.equals("true"))
				auditErrorLog(mensaje_a_escribir);
			
			else if(!error_info.equals("error") && (audit==null || audit.equals("false")))
				infoLog(mensaje_a_escribir);	
			
			else
				auditInfoLog(mensaje_a_escribir);
		}
		catch (Exception e)
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
