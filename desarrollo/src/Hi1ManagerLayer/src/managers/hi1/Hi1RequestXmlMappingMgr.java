package managers.hi1;

import java.math.BigInteger;

import javax.xml.datatype.XMLGregorianCalendar;

import exceptions.RdhiManagerException;
import utilities.manager.AbstractMgr;
import generatedAPIClasses.CourtData;
import generatedAPIClasses.IntegrationDataMessage;
import generatedAPIClasses.RequestLIMessage;
import generatedAPIClasses.RequestLIParameters;
import generatedAPIClasses.WarrantData;

public class Hi1RequestXmlMappingMgr extends AbstractMgr {

	/**
	 * Método que mapea IntegrationDataMessage con los parametros recibidos y lo devuelve
	 * 
	 * @param hi1RequestId
	 * @param leaAlias
	 * @param cspAlias
	 * @param codGrupo
	 * @param requestCase
	 * @param msgSource
	 * @param msgCreationDate
	 * @param systemUsers
	 * @param warrantData
	 * @param courtData
	 * @param requestLIMsg
	 * @return
	 */
	public IntegrationDataMessage mappingIntegrationDataMessage(String hi1RequestId, String leaAlias, String cspAlias, String codGrupo, String requestCase, BigInteger  msgSource, XMLGregorianCalendar msgCreationDate, String systemUsers, WarrantData warrantData, CourtData courtData, RequestLIMessage requestLIMsg){
		
		IntegrationDataMessage integrationDataMsg = new IntegrationDataMessage();
		
		
		integrationDataMsg.setRequestID(hi1RequestId);
		integrationDataMsg.setLeaID(leaAlias);
		integrationDataMsg.setCspID(cspAlias);
		integrationDataMsg.setRequestGroup(codGrupo);
		integrationDataMsg.setRequestCase(requestCase);
		integrationDataMsg.setMessageSource(msgSource);
		integrationDataMsg.setMessageCreationDate(msgCreationDate);
		
		integrationDataMsg.setSystemUsers(systemUsers);
		integrationDataMsg.setWarrantData(warrantData);
		integrationDataMsg.setCourtData(courtData);
		integrationDataMsg.setRequestLIMessage(requestLIMsg);
		
		
		
		return integrationDataMsg;
		
	}
	/**
	 * Metodo que mapea warrantData con los parametros recibidos y lo devuelve
	 * 
	 * @param warrantDocCreationDate
	 * @param warrantIdXML
	 * @param AttachmentWarrantFileName
	 * @param attachmentWarrantPath
	 * @param fileContent
	 * @return
	 * @throws RdhiManagerException
	 */
	public WarrantData mappingWarrantData(XMLGregorianCalendar warrantDocCreationDate, String warrantIdXML, String AttachmentWarrantFileName, String attachmentWarrantPath, byte[] fileContent) throws RdhiManagerException{
		WarrantData warrantData = new WarrantData();
		
		try{
			
			warrantData.setWarrantCreationDate(warrantDocCreationDate);
			warrantData.setWarrantID(warrantIdXML);
			
			warrantData.setWarrantAttachment(fileContent);
			warrantData.setWarrantAttachmentFileName(AttachmentWarrantFileName);
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return warrantData;
	}
	/**
	 * Metodo que mapea CourtData con los parametros recibidos y lo devuelve
	 * 
	 * @param provinceCode
	 * @param townCodeXml
	 * @param courtTypeName
	 * @param CourtNumber
	 * @param procedureTypeDesc
	 * @param procedureNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public CourtData mappingCourtData( String provinceCode, String townCodeXml,String courtTypeName, String CourtNumber, String procedureTypeDesc, String procedureNumber ) throws RdhiManagerException{
		CourtData courtData = new CourtData();
		
		try{
			courtData.setCourtProvince(provinceCode);
			courtData.setCourtTown(townCodeXml);
			courtData.setCourtType(courtTypeName);
			courtData.setCourtNumber(CourtNumber);
			courtData.setProcedureType(procedureTypeDesc);
			courtData.setProcedureNumber(procedureNumber);
		}catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return courtData;
	}
	/**
	 * Metodo que mapea RequestLIMessage con los parametros recibidos y lo devuelve
	 * 
	 * @param hi1FileTypeBigInt
	 * @param bigPriority
	 * @param hi1CreationDate
	 * @param hi1StartDate
	 * @param hi1EndDate
	 * @param interceptionModeId
	 * @param inputFieldId
	 * @param networkId
	 * @param deliveryAudioTypeId
	 * @param liid
	 * @param cspMessage
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestLIMessage mappingRequestLIMessage(BigInteger hi1FileTypeBigInt, BigInteger bigPriority, XMLGregorianCalendar hi1CreationDate,
			XMLGregorianCalendar hi1StartDate, XMLGregorianCalendar hi1EndDate, int interceptionModeId, int inputFieldId, int networkId,
			int deliveryAudioTypeId, String liid, String cspMessage) throws RdhiManagerException{
		
		RequestLIMessage requestLiMsg = new RequestLIMessage();
		
		try{
			
			requestLiMsg.setRequestMode(hi1FileTypeBigInt);
			requestLiMsg.setIsUrgent(bigPriority);
			requestLiMsg.setCreationDate(hi1CreationDate);
			requestLiMsg.setStartTime(hi1StartDate);
			requestLiMsg.setEndTime(hi1EndDate);
			
			RequestLIParameters reqLiParameters = new RequestLIParameters();
			BigInteger bigIntModeId = BigInteger.valueOf(interceptionModeId);
			reqLiParameters.setInterceptionMode(bigIntModeId);
			TargetKeyMgr targetKeyMgr = new TargetKeyMgr();
			reqLiParameters.setTargetKey(targetKeyMgr.getTargetKey(inputFieldId, networkId, deliveryAudioTypeId, liid));
			reqLiParameters.setCSPMessage(cspMessage);
			
			requestLiMsg.setLIParameters(reqLiParameters);
			
		}catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName() + " en clase " + getManagerName() + ": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
		return requestLiMsg;
	}
}
