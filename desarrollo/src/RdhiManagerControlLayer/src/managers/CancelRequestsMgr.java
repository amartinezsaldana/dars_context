package managers;

import hibernateDaos.CancelRequestsDAO;
import hibernateDaos.SentRequestsDAO;

import java.io.FileNotFoundException;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import customDaos.CustomCancelRequestsDAO;
import customDaos.CustomDataHeadersDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CancelRequestsMgr extends AbstractMgr {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();

	/**
	 * Método para insertar en base de datos una nueva petición de cancelación
	 * 
	 * @param requestNumber
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 * @throws FileNotFoundException 
	 */
	public int saveNewCancelRequest(String requestNumber) throws RdhiManagerException
	{
		int cancelRequestId = 0;
		int dataHeaderId = 0;
		
		try
		{
			//Obtener dataHeaderId con requestNumber
			log.infoLog("saveNewCancelRequest -- Obteniendo DATA_HEADER_ID de la peticion que queremos cancelar");
			DataHeadersMgr dhMgr = new DataHeadersMgr();
			CustomDataHeadersDAO customDataHeadersDAO = dhMgr.getDataHeaderByReqNum(requestNumber); //DataHeaderID de la peticion que queremos cancelar
			
			//Obtener sentRequestId con dataHeaderId
			log.infoLog("saveNewCancelRequest -- Obteniendo SENT_REQUEST_ID");
			SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
			SentRequestsDAO sentRequestsDAO = sentRequestsMgr.getFromDataHeaderId(customDataHeadersDAO.getDATA_HEADER_ID());
			int sentRequestId = sentRequestsDAO.getSENT_REQUEST_PK_ID();
			
			//Obtener flow state
			log.infoLog("saveNewCancelRequest -- Comprobando el estado de la petición");
			int flowState = sentRequestsMgr.getFlowState(sentRequestId);
			
			//Comprobamos que la solicitud esté activa (o con respuesta incompleta recibida)
			if (flowState == Constants.ACTIVE_STATE || flowState == Constants.INCOMPLETE_RESPONSE_STATE)
			{
				//Insertar en data_headers el dataHeader propio de la peticion de cancelacion
				dataHeaderId = dhMgr.insertDataHeader(customDataHeadersDAO.getCSP_ID(), 0, 0, requestNumber);
				
				//Insertar en cancel_requests el request propio de la peticion de cancelacion
				cancelRequestId = insertCancelRequest("0.1",dataHeaderId,sentRequestId);

			}
			else
			{
				log.infoErrorLog("No es posible realizar cancelaciones de peticiones no activas");
				throw new RdhiManagerException("La petici&oacute;n no est&aacute; activa. No es posible realizar cancelaciones de peticiones no activas");
			}
		}
		catch (RdhiManagerException e)
		{
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		}
    	catch(Exception e)
    	{
    		logError.errorLog(this.getClass(), e.getMessage(), e);
    		throw new RdhiManagerException(e.getMessage());
    	}
				
		return cancelRequestId;
	}
	
	/**
	 * Metodo que inserta en la tabla CANCEL_REQUESTS una nueva peticion de cancelacion
	 * @param rdHeaderId
	 * @param dataHeaderId
	 * @param sentRequestId
	 * @return
	 * @throws RdhiManagerException 
	 */
	public int insertCancelRequest(String rdHeaderId, int dataHeaderId, int sentRequestId) throws RdhiManagerException
	{
		int cancelRequestId = 0;
		
		log.infoLog("Insertamos en la tabla CANCEL_REQUESTS una nueva peticiónn de cancelación");
		
		try 
		{
			CancelRequestsDAO cancelRequestsDAO = new CancelRequestsDAO();
			cancelRequestsDAO.setCANCEL_REQUEST_ID(0);
			cancelRequestsDAO.setDATA_HEADER_ID(dataHeaderId);
			cancelRequestsDAO.setRD_HEADER_ID(rdHeaderId);
			cancelRequestsDAO.setSENT_REQUEST_ID(sentRequestId);
			
			infoLog(cancelRequestsDAO.getInsert());
			cancelRequestId = cancelRequestsDAO.insert(null, 0);
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return cancelRequestId;
				
	}
	
	public int obtainSentRequestIdToCancel(int cancelRequestId) throws RdhiManagerException
	{
		int sentRequestId = 0;
			
		try 
		{
			CancelRequestsDAO cancelRequestsDAO = new CancelRequestsDAO();
			cancelRequestsDAO.setCANCEL_REQUEST_ID(cancelRequestId);
			cancelRequestsDAO.select(null,0);
			
			sentRequestId = cancelRequestsDAO.getSENT_REQUEST_ID();
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return sentRequestId;
				
	}
	
	/**
	 * Metodo que elimina una peticion de Cancel de la base de datos
	 * 
	 * @param requestNumber
	 * @param timeStamp Para identificar la peticion de cancelacion que queremos eliminar. Pueden existir varias para un mismo requestNumber
	 * @throws RdhiManagerException 
	 */
	public void deleteCancelRequestFromDB(String requestNumber, String timeStamp) throws RdhiManagerException
	{
		//Eliminamos de Data_Headers y de Cancel_Requests
		try {
			//Obtenemos dataHeader para la peticion
			DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
			CustomDataHeadersDAO customDataHeadersDao = dataHeadersMgr.getDataHeaderForOtherRequestsByReqNum(requestNumber, timeStamp);
				
			//Obtener la peticion de cancelacion
			CustomCancelRequestsDAO customCancelRequestsDao = new CustomCancelRequestsDAO(customDataHeadersDao.getDATA_HEADER_ID());

			//Eliminamos de la base de datos
			customCancelRequestsDao.delete(null, 0);
			customDataHeadersDao.delete(null, 0);
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
