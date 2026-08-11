package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.HistoricalFlowStateMgr;
import managers.SentRequestsMgr;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadHistoricalFlowStateServlet
 */
public class LoadHistoricalFlowStateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)	throws Exception {
		Respuesta ret = new Respuesta();
		try {
			HistoricalFlowStateMgr hFlowStateMgr = new HistoricalFlowStateMgr();
			SentRequestsMgr sentRequestMgr = new SentRequestsMgr();
			
			String request_number = Utiles.getParameter(req,"request_number");
			
			int sent_request_pk_id = sentRequestMgr.getSentRequestIdPKByRequestNumber(request_number);
			
			String response = hFlowStateMgr.readHistoricalFlowState(sent_request_pk_id,AuditConstants.HIA_MODULE);
			
			Parametro paramCancelRequestId = new Parametro("historicalJson", response);
			ret.addParametro(paramCancelRequestId);
			
			ret.setSuccess(true);
			
		}catch(Exception e) {
			errorLog("Error en clase "+getServletName()+" al validar el numero de peticiones del mandamiento. -- "+ e.getMessage(),e);
			ret.setSuccess(false);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}