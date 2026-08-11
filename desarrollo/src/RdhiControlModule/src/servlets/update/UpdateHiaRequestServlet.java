package servlets.update;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import hibernateBeans.SentRequestsBean;
import hibernateRspWithControlBeans.WarrantsBean;
import managers.HistoricalFlowStateMgr;
import managers.SentRequestsMgr;
import managers.UserSessionMgr;
import managers.WarrantsMgr;
import managers.warrantModule.WarrantsModuleMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UpdateHiaRequestServlet
 */
public class UpdateHiaRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
		
		try
		{						
			infoLog("-- Procedemos a actualizar el RDHI state de una petición RDHI");
			
			//Recogemos de la peticion el Id de la Peticion generada y a partir de el recuperamos de BBDD todos los parametros necesarios
			int sentRequestPkId = Utiles.getParameterInt(req, "sentRequestId");
			int rdhiState = Utiles.getParameterInt(req, "rdhi_state",0);
			String editingUserName = UserSessionMgr.getUserName(req);
			
			//Llamamos al Manager de SentRequests y al metodo que actualiza el FlowState
			sentRequestsMgr.updateRdhiState(sentRequestPkId, rdhiState, editingUserName);
			
			ret.setSuccess(true);
			
			//Actualizaremos el historico siempre que no sea porque un administrador ha visualizado la peticion, no interesa que este caso de uso se recoja.
			if(rdhiState != Constants.SEEN_BY_ADMIN && rdhiState != Constants.SENT_TO_ADMIN && rdhiState != Constants.EDITING && rdhiState != Constants.REJECTED) {
				new HistoricalFlowStateMgr().updateHistoricalStatusByHiState(sentRequestPkId, rdhiState, UserSessionMgr.getUserName(req), "", AuditConstants.HIA_MODULE);
			}	
		}
		catch(Exception er){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al modificar el estado de una peticion -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
