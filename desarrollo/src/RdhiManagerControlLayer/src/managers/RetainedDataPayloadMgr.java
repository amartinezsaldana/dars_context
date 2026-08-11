package managers;

import exceptions.RdhiManagerException;
import generatedClasses.CancelMessage;
import generatedClasses.GetStatusMessage;
import generatedClasses.NationalRequestParameters;
import generatedClasses.RequestMessage;
import generatedClasses.RetainedDataPayload;
import managers.RequestMessage.RequestMessageFromDatabaseMgr;
import utilities.manager.AbstractMgr;

public class RetainedDataPayloadMgr extends AbstractMgr {
	
	public RetainedDataPayload generateRetainedDataPayloadFromDataBase(String catalogueRequestID, String startDate, String endDate, int inputFieldId, String requestPriority, 
			String deliveryPointHIB, NationalRequestParameters nationalRequestParameters) throws RdhiManagerException {
	
		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();
		RequestMessage requestMessage = new RequestMessage();
		
		
		try 
		{	
			RequestMessageFromDatabaseMgr requestMessageFromDatabaseMgr = new RequestMessageFromDatabaseMgr();
			requestMessage = requestMessageFromDatabaseMgr.generateRequestMessageFromDataBase(catalogueRequestID, startDate, endDate, inputFieldId, requestPriority, deliveryPointHIB, nationalRequestParameters);
			
			retainedDataPayload.setRequestMessage(requestMessage);
		
		}
		catch (RdhiManagerException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 

		return retainedDataPayload;

	}

	public RetainedDataPayload generateRetainedDataPayloadCancel() throws RdhiManagerException {
		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();
		CancelMessage cancelMessage = new CancelMessage();
		
		try 
		{	
			retainedDataPayload.setCancelMessage(cancelMessage);
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 

		return retainedDataPayload;
	
	}

	public RetainedDataPayload generateRetainedDataPayloadGetStatus(String reqNum) throws RdhiManagerException {
		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();
		GetStatusMessage getStatusMessage = new GetStatusMessage();

		try 
		{			
			getStatusMessage.setRequestNumber(reqNum);
			retainedDataPayload.setGetStatusMessage(getStatusMessage);
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 

		return retainedDataPayload;
	}
	
}
