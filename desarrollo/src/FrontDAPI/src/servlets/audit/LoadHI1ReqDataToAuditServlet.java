package servlets.audit;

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
 * Servlet implementation class LoadHI1ReqDataToAuditServlet
 */
public class LoadHI1ReqDataToAuditServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			//infoLog("-- Recuperamos los datos de la petición necesarios para la auditoria");
			//TODO revisar la auditoria de HI1 ya que la funcionalidad del modulo cambiará a futuro
			int hi1PkId = Utiles.getParameterInt(req, "hi1_pk_id", 0);
			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
			
			String hi1ReqNumber = hi1ReqMgr.getLiidByHi1RequestIdPk(hi1PkId);
			
			Parametro reqNumber = new Parametro("hi1_request_number", hi1ReqNumber);
			ret.addParametro(reqNumber);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cargar los datos de la petición para auditarla --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

  
}
