package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.IndividualInfo;
import generatedClasses.ResponseRecord;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo16TitularInternetDAO;

import java.util.ArrayList;
import java.util.List;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo16TitularInternetDAO.
 * @author DARS
 *
 */
public class MapToTipo16DAOWithControl {
	public List<Tipo16TitularInternetDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo16TitularInternetDAO> lisDaos = new ArrayList<Tipo16TitularInternetDAO>();
		TimeSpan interval;
		IndividualInfo individualInfo;
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
	
				Tipo16TitularInternetDAO customTipo16TitularInternetDAO = new Tipo16TitularInternetDAO();
				customTipo16TitularInternetDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo16TitularInternetDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo16TitularInternetDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				try {
					individualInfo = responseRecord.getRecordPayload().getNetworkAccess().getNaSubscriber().getSubscriber().getIndividualInfo();
				}catch(Exception e) {
					individualInfo = null;
				}
				try {
					customTipo16TitularInternetDAO.setAPELLIDO_CLIENTE(individualInfo.getName().getSurname() == null ? null : individualInfo.getName().getSurname());
					customTipo16TitularInternetDAO.setNOMBRE_CLIENTE(individualInfo.getName().getFirstname() == null ? null : individualInfo.getName().getFirstname());
				}catch(Exception e) {
					//Por si no incluye Name.
				}
				try{
					customTipo16TitularInternetDAO.setDIRECCION_CLIENTE(individualInfo.getContactAddress().getAddress().getStreetName() == null ? null : individualInfo.getContactAddress().getAddress().getStreetName());
				}catch(Exception e) {
					//Por si no incluye ContactAddress.
				}
				try{
					//Intentamos añadir información de AuthenticationInfo
					customTipo16TitularInternetDAO.setTIPO_DOCUMENTO(individualInfo.getAuthenticationInfo().getAuthenticationType() == null ? null : individualInfo.getAuthenticationInfo().getAuthenticationType());
					customTipo16TitularInternetDAO.setDOCUMENTO(individualInfo.getAuthenticationInfo().getAuthenticationNumber() == null ? null : individualInfo.getAuthenticationInfo().getAuthenticationNumber());
				}catch(Exception e) {
					//Por si no incluye AuthenticationInfo.
				}
				try {
					//Intentamos añadir información de TimeSpan.
					interval =  responseRecord.getRecordPayload().getNetworkAccess().getNaServiceUsage().getInterval();
					customTipo16TitularInternetDAO.setFECHA_INICIO(interval.getStartTime() == null ? null : interval.getStartTime());
					customTipo16TitularInternetDAO.setFECHA_FIN(interval.getEndTime() == null ? null : interval.getEndTime());
					customTipo16TitularInternetDAO.setDURACION(interval.getDurationTime() == null ? null : interval.getDurationTime().toString());
					
				}catch(Exception e) {
					interval = null;
				}finally {
					lisDaos.add(customTipo16TitularInternetDAO);
				}
			}
		}	
		return lisDaos;
	}
}