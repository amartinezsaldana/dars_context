package servlets.audit;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;

import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadCDReqDataToAuditServlet
 */
public class LoadCDReqDataToAuditServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{			
			int sentRequestPk = Utiles.getParameterInt(req, "sentReq_pk_id", 0);
			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
			String requestNumber = sentReqMgr.getRequestNumberBySentRequestIdPk(sentRequestPk);
			
			Parametro reqNumber = new Parametro("request_number", requestNumber);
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
