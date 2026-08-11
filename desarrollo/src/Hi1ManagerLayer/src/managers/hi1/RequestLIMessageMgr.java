package managers.hi1;

import java.math.BigInteger;
import javax.xml.datatype.XMLGregorianCalendar;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedAPIClasses.RequestLIMessage;
import generatedAPIClasses.RequestLIParameters;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class RequestLIMessageMgr extends AbstractMgr {
	
	public RequestLIMessage getRequestLIMessage(int hi1FileTypeId, int priorityId, String creationDate,
			String startDate, String endDate, int interceptionModeId, int inputFieldId, int networkId,
			int deliveryAudioTypeId, String liid, String cspMessage) throws RdhiDAOException, RdhiManagerException {
		
		RequestLIMessage requestLIMsg = new RequestLIMessage();
		
		try {
			
			BigInteger bigInt = BigInteger.valueOf(hi1FileTypeId);
			requestLIMsg.setRequestMode(bigInt);
			
			BigInteger bigPriority = BigInteger.valueOf(priorityId);
			requestLIMsg.setIsUrgent(bigPriority);
			
			XMLGregorianCalendar hi1CreationDate = Utiles.getXMLGregorianCalendarFormat(creationDate);
			requestLIMsg.setCreationDate(hi1CreationDate);
			XMLGregorianCalendar hi1StartDate = Utiles.getXMLGregorianCalendarZuluFormat(startDate);
			requestLIMsg.setStartTime(hi1StartDate);
			XMLGregorianCalendar hi1EndDate = Utiles.getXMLGregorianCalendarZuluFormat(endDate);
			requestLIMsg.setEndTime(hi1EndDate);
			
			RequestLIParameters reqLiParameters = new RequestLIParameters();
			BigInteger bigIntModeId = BigInteger.valueOf(interceptionModeId);
			reqLiParameters.setInterceptionMode(bigIntModeId);
			
			TargetKeyMgr targetKeyMgr = new TargetKeyMgr();
			reqLiParameters.setTargetKey(targetKeyMgr.getTargetKey(inputFieldId, networkId, deliveryAudioTypeId, liid));
			
			reqLiParameters.setCSPMessage(cspMessage);
			
			
			requestLIMsg.setLIParameters(reqLiParameters);
			
			
			
		} 
		catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return requestLIMsg;
	}

}
