package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.IndividualInfo;
import generatedClasses.ResponseRecord;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo16TitularInternetDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo16TitularInternetDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo16DAO {
	public List<Tipo16TitularInternetDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo16TitularInternetDAO> lisDaos = new ArrayList<Tipo16TitularInternetDAO>();
		TimeSpan interval;
		IndividualInfo individualInfo;
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
	
				Tipo16TitularInternetDAO customTipo16TitularInternetDAO = new Tipo16TitularInternetDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//customTipo16TitularInternetDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				customTipo16TitularInternetDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo16TitularInternetDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo16TitularInternetDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				try {
					individualInfo = responseRecord.getRecordPayload().getNetworkAccess().getNaSubscriber().getSubscriber().getIndividualInfo();
					customTipo16TitularInternetDAO.setTIPO_DOCUMENTO(individualInfo.getAuthenticationInfo() == null || individualInfo.getAuthenticationInfo().getAuthenticationType() == null ? null : individualInfo.getAuthenticationInfo().getAuthenticationType());
					customTipo16TitularInternetDAO.setDOCUMENTO(individualInfo.getAuthenticationInfo() == null || individualInfo.getAuthenticationInfo().getAuthenticationNumber() == null ? null : individualInfo.getAuthenticationInfo().getAuthenticationNumber());
					customTipo16TitularInternetDAO.setAPELLIDO_CLIENTE(individualInfo.getName() == null || individualInfo.getName().getSurname() == null ? null : individualInfo.getName().getSurname());
					customTipo16TitularInternetDAO.setNOMBRE_CLIENTE(individualInfo.getName() == null || individualInfo.getName().getFirstname() == null ? null : individualInfo.getName().getFirstname());
					customTipo16TitularInternetDAO.setDIRECCION_CLIENTE(individualInfo.getContactAddress() == null || individualInfo.getContactAddress().getAddress() == null || individualInfo.getContactAddress().getAddress().getStreetName() == null ? null : individualInfo.getContactAddress().getAddress().getStreetName());
				}catch(Exception e) {
					individualInfo = null;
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