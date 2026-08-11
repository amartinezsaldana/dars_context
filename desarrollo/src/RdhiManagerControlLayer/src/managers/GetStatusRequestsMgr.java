package managers;

import generatedClasses.RetainedDataHeader;
import hibernateDaos.GetStatusRequestsDAO;
import hibernateDaos.SentRequestsDAO;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomDataHeadersDAO;
import customDaos.CustomGetStatusRequestsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;

public class GetStatusRequestsMgr extends AbstractMgr {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();

	/**
	 * 
	 * @param string
	 * @return
	 */
	public int saveNewGetStatusRequest(String requestNumber) throws FileNotFoundException, IOException, URISyntaxException, RdhiManagerException, RdhiManagerException, Exception
	{
		int dataHeaderId = 0;
		int getStatusRequestId = 0;
	
		try
		{
			//Obtenemos la informacion de Operador del requestNumber
			log.infoLog("saveNewGetStatusRequest -- Obteniendo DATA_HEADER_ID de la peticion que queremos lanzar un getStatus");
			DataHeadersMgr dhMgr = new DataHeadersMgr();
			CustomDataHeadersDAO customDataHeadersDAO = dhMgr.getDataHeaderByReqNum(requestNumber); //DataHeaderID de la peticion que queremos cancelar
						
			//Obtener sentRequestId con dataHeaderId
			log.infoLog("saveNewGetStatusRequest -- Obteniendo SENT_REQUEST_ID");
			SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
			SentRequestsDAO sentRequestsDAO = sentRequestsMgr.getFromDataHeaderId(customDataHeadersDAO.getDATA_HEADER_ID());
			int sentRequestId = sentRequestsDAO.getSENT_REQUEST_PK_ID();
			
			//Obtener flow state
			log.infoLog("saveNewGetStatusRequest -- Comprobando el estado de la petición");
			int flowState = sentRequestsMgr.getFlowState(sentRequestId);
			
			//Comprobamos que la solicitud esté activa (o con respuesta incompleta recibida)
			if (flowState == Constants.ACTIVE_STATE || flowState == Constants.INCOMPLETE_RESPONSE_STATE)
			{
				//Insertar en data_headers el dataHeader propio de la peticion de getStatus
				dataHeaderId = dhMgr.insertDataHeader(customDataHeadersDAO.getCSP_ID(), 0, 0, requestNumber);
				
				//Insertar en get_status_requests el request propio de la peticion de cancelacion
				getStatusRequestId = insertGetStatusRequest("0.1", dataHeaderId, sentRequestId, 0);

			}
			else
			{
				log.infoErrorLog("No es posible realizar solicitudes de estado de peticiones que no tengan un estado Activo o Respuesta Incompleta Recibida");
				throw new RdhiManagerException("No es posible realizar solicitudes de estado de peticiones que no tengan un estado Activo o Respuesta Incompleta Recibida");
			}
			
		}
		catch(FileNotFoundException e)
    	{
    		logError.errorLog(this.getClass(), e.getMessage(), e);
    		throw(e);
    	}
    	catch(IOException e)
    	{
    		logError.errorLog(this.getClass(), e.getMessage(), e);
    		throw(e);
    	}
    	catch(URISyntaxException e)
    	{
    		logError.errorLog(this.getClass(), e.getMessage(), e);
    		throw(e);
    	}
		catch (RdhiManagerException e)
		{
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		}
    	catch(Exception e)
    	{
    		logError.errorLog(this.getClass(), e.getMessage(), e);
    		throw(e);
    	}
				
		return getStatusRequestId;
	}
	
	public int insertGetStatusRequest(String rdHeaderId, int dataHeaderId, int sentRequestId, int requestStatusId) throws RdhiManagerException
	{
		int getStatusRequestId = 0;
		
		log.infoLog("Insertamos en la tabla GET_STATUS_REQUESTS una nueva peticiónn de solicitud de estado");
		
		try 
		{
			GetStatusRequestsDAO getStatusRequestsDAO = new GetStatusRequestsDAO();
			getStatusRequestsDAO.setGET_STATUS_REQUEST_ID(0);
			getStatusRequestsDAO.setDATA_HEADER_ID(dataHeaderId);
			getStatusRequestsDAO.setRD_HEADER_ID(rdHeaderId);
			getStatusRequestsDAO.setSENT_REQUEST_ID(sentRequestId);
			getStatusRequestsDAO.setREQUEST_STATUS_ID(0); //Al insertar la peticion el estado es el 0 (Esperando respuesta)
			
			infoLog(getStatusRequestsDAO.getInsert());
			getStatusRequestId = getStatusRequestsDAO.insert(null, 0);
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return getStatusRequestId;
				
	}
	
	/**
	 * Metodo para actualizar el estado solicitado mediante un getStatusMsg
	 * 
	 * @param retainedDataHeader
	 * @param newStatus
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException 
	 */
	public void updateStatus(RetainedDataHeader retainedDataHeader, int newStatus, String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		//Actualizamos el estado solicitado
		try {
			
			String requestNumber = retainedDataHeader.getRequestID().getRequestNumber();
			
			//Obtenemos dataHeader para la peticion
			DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
			CustomDataHeadersDAO customDataHeadersDao = dataHeadersMgr.getDataHeaderForOtherRequestsByReqNum(requestNumber);
				
			//Comprobamos si se ha solicitado el estado previamente.
			if(customDataHeadersDao.getDATA_HEADER_ID() == 0 ){
				UtilitiesMgr.generateRdhiXmlTechnicalErrorException(GetStatusRequestsMgr.class, retainedDataHeader, ErrorMessageConstants.RDHI_ERROR_CODE_07, "No se solicitó el estado de esta petición.", fileName);
			}
			
			//Obtener la peticion de GetStatus
			CustomGetStatusRequestsDAO customGetStatusRequestsDao = new CustomGetStatusRequestsDAO(customDataHeadersDao.getDATA_HEADER_ID());
			
			//Establecemos el estado
			customGetStatusRequestsDao.setREQUEST_STATUS_ID(newStatus);

			//Actualizamos al estado recibido
			customGetStatusRequestsDao.update(null, 0);
		} catch (RdhiXmlTechnicalErrorException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiManagerException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
//	/**
//	 * Metodo utilizado cuando las peticiones GetStatus podian contener mas de un REQUEST_NUMBER
//	 * @param dataHeaderId
//	 * @return
//	 * @throws RdhiManagerException
//	 */
//	public String[] getRequestNumbersFromDataHeaderId(int dataHeaderId) throws RdhiManagerException
//	{
//		
//		log.infoLog("Obtenemos todos los requestNumbers correspondientes a un DataHeaderId de una petición de GetStatus");
//		Vector<String> requestNumbersVector = new Vector<String>();		
//		Vector<GetStatusRequestsBean> getStatusRequestsBeans = new Vector<GetStatusRequestsBean>();
//		Vector filtrosGetStatus = new Vector();
//		Vector filtrosSentRequests = new Vector();
//		ArrayList<String> requestNumberList = new ArrayList<String>();
//		String [] requestNumbers;
//		SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
//		DataHeadersDAO dataHeadersDAO = new DataHeadersDAO();
//		
//		try
//		{
//			//Obtenemos todos los registros de la tabla GET_STATUS_REQUESTS correspondientes a esta peticion
//			filtrosGetStatus.add(new FiltroRDHI("DATA_HEADER_ID",dataHeaderId));
//			
//			GetStatusRequestsDAO getStatusRequestsDAO = new GetStatusRequestsDAO();
//			getStatusRequestsBeans = getStatusRequestsDAO.getBeans(0, 0, -1, filtrosGetStatus, null, "asc");
//			
//			//De cada registro sobre el que se quiere solicitar el estado obtenemos su REQUEST_NUMBER
//			for (int i=0; i < getStatusRequestsBeans.size(); i++)
//			{
//				sentRequestsDAO.setSENT_REQUEST_ID(getStatusRequestsBeans.get(i).getSENT_REQUEST_ID());
//				sentRequestsDAO.select(null, 0);
//				dataHeadersDAO.setDATA_HEADER_ID(sentRequestsDAO.getDATA_HEADER_ID());
//				dataHeadersDAO.select(null,0);
//				requestNumberList.add(dataHeadersDAO.getREQUEST_NUMBER());	
//			}
//			
//			requestNumbers = requestNumberList.toArray(new String[requestNumberList.size()]);
//			
//			return requestNumbers;
//		}
//		catch(RdhiDAOException e)
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiBeanException e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
//			throw new RdhiManagerException(e.getMessage());
//		}
//			
//	}

}
