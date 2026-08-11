package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.HistoricalFlowStateMgr;
import managers.SentRequestsMgr;
import managers.UserSessionMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateRequestRdhiStateServlet
 */
public class UpdateRequestRdhiStateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a actualizar el RDHI state de una petición RDHI");
						
			//Recogemos de la peticion el Id de la Peticion generada y a partir de el recuperamos de BBDD todos los parametros necesarios
			String requestNumber = Utiles.getParameter(req, "request_number");
			int rdhiState = Utiles.getParameterInt(req, "rdhi_state",0);
			String editingUserName = UserSessionMgr.getUserName(req);
			
			//Llamamos al Manager de SentRequests y al metodo que actualiza el FlowState
			SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
			int sentRequestId = sentRequestsMgr.getSentRequestIdPKByRequestNumber(requestNumber);
			sentRequestsMgr.updateRdhiState(sentRequestId, rdhiState, editingUserName);
			
			ret.setSuccess(true);
			
			//Actualizaremos el historico siempre que no sea porque un administrador ha visualizado la peticion, no interesa que este caso de uso se recoja.
			if(rdhiState != Constants.SEEN_BY_ADMIN && rdhiState != Constants.SENT_TO_ADMIN && rdhiState != Constants.EDITING && rdhiState != Constants.REJECTED) {
				new HistoricalFlowStateMgr().updateHistoricalStatusByHiState(sentRequestId, rdhiState, UserSessionMgr.getUserName(req), "", AuditConstants.HIA_MODULE);
			}			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al actualizar el estado de la petición -- "+ e.getMessage(),e);
		}
		catch(Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al actualizar el estado de la petición -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

   
}
