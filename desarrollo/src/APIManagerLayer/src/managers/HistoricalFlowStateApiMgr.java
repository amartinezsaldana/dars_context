package managers;

import hibernateRspWithControlDaos.ResponseApiProcessStateDAO;

import java.io.IOException;

import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;

public class HistoricalFlowStateApiMgr extends AbstractMgr {
	/**
	 * Actualizamos el fichero de histórico ante un cambio de estado con la
	 * descripcion del hi state para el Modulo de HI1
	 * 
	 * @param id       Identificados de la peticion que ha actualizado su valor.
	 * @param state    Flow state, del que extraeremos de BBDD su descripcion
	 * @param fileName Nombre del fichero que hemos generado (gstmsg , cclmsg)
	 * @param moduleId Indica qué proyecto es HIA: AuditConstants.HIA_MODULE HI1: AuditConstants.HI1_MODULE
	 * @throws Exception
	 */
	public void updateHistoricalStatusForApi(int id, int state, String userName, String fileName, int moduleId) throws Exception {
		
		try {
			if (id == 0){
				infoErrorLog("No se puede actualizar el histórico de la aplciación porque no se ha podido obtener el id de la petición");
			}
			else if (moduleId == Constants.ILC_MODULE){
				debugLog("Actualizando histórico por su HI_STATE: " + state);
	
				// Accedemos a BBDD para obtener la descripcion del hi state indicado
				ResponseApiProcessStateDAO responseApiProcessStateDAO = new ResponseApiProcessStateDAO();
				responseApiProcessStateDAO.setRSP_API_PROCESS_STATE_ID(state);
				responseApiProcessStateDAO.select(null, 0);
				
				HistoricalFlowStateMgr historicalFlowStateMgr = new HistoricalFlowStateMgr();
				historicalFlowStateMgr.updateHistoricalStatus(id, fileName, responseApiProcessStateDAO.getRSP_API_PROCESS_STATE_DESC(), userName, moduleId);
			}
			else{
				//TODO Actualizar historico para CD
			}
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
}
