package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.IndividualInfo;
import generatedClasses.ResponseRecord;
import generatedClasses.TelephonyPartyInformation;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo02TitularYMsisdnDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo02TitularYMsisdnDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo02DAO {
	public List<Tipo02TitularYMsisdnDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo02TitularYMsisdnDAO> lisDaos = new ArrayList<Tipo02TitularYMsisdnDAO>();
		IndividualInfo individualInfo = null;
		TimeSpan timeSpan;
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo02TitularYMsisdnDAO Tipo02TitularYMsisdnDAO = new Tipo02TitularYMsisdnDAO();
				
				Tipo02TitularYMsisdnDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					Tipo02TitularYMsisdnDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					Tipo02TitularYMsisdnDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				if(responseRecord.getRecordPayload() == null || responseRecord.getRecordPayload().getTelephonyRecord() == null || responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage() == null ||(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation() == null && responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime() == null )) {
					lisDaos.add(Tipo02TitularYMsisdnDAO);
					continue;
				}
				try {
					timeSpan = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime() == null ? new TimeSpan() : responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime();
				}catch(Exception e) {
					timeSpan = null;
				}
				//Si no tenemos telephony pero si Time Span finaliza aquí.
				if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation() == null || responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation() == null || responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 0) {
						if(timeSpan != null ) {
							Tipo02TitularYMsisdnDAO.setFECHA_INICIO(timeSpan.getStartTime() == null ? "" : timeSpan.getStartTime());
							Tipo02TitularYMsisdnDAO.setFECHA_FIN(timeSpan.getEndTime() == null ? "" : timeSpan.getEndTime());
						}
						lisDaos.add(Tipo02TitularYMsisdnDAO);
						continue;
				}
				for(TelephonyPartyInformation telephony : responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation()) {
		    		//Tenemos que crear un nuevo objeto para cada nuevo teléfono, si no lo hacemos se superpondrán los datos de los datos repetidos al último valor.
					Tipo02TitularYMsisdnDAO = new Tipo02TitularYMsisdnDAO();
					
					Tipo02TitularYMsisdnDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
					if(responseRecord.getAdditionalInformation() != null) {
						Tipo02TitularYMsisdnDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
						Tipo02TitularYMsisdnDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
		    		}
					Tipo02TitularYMsisdnDAO.setLINEA(telephony.getPartyNumber() == null ? "" : telephony.getPartyNumber());
					try {
						Tipo02TitularYMsisdnDAO.setFECHA_INICIO(timeSpan.getStartTime() == null ? "" : timeSpan.getStartTime());
						Tipo02TitularYMsisdnDAO.setFECHA_FIN(timeSpan.getEndTime() == null ? "" : timeSpan.getEndTime());
					}catch(Exception ex) {
						//Por si no trae fechas el fichero.
					}
					try {
						individualInfo = telephony.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo();
						Tipo02TitularYMsisdnDAO.setTIPO_DOCUMENTO(individualInfo.getAuthenticationInfo() == null || individualInfo.getAuthenticationInfo().getAuthenticationType() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationType());
						Tipo02TitularYMsisdnDAO.setDOCUMENTO(individualInfo.getAuthenticationInfo() == null || individualInfo.getAuthenticationInfo().getAuthenticationNumber() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationNumber());
						Tipo02TitularYMsisdnDAO.setDOMICILIO(individualInfo.getContactAddress() == null || individualInfo.getContactAddress().getAddress() == null ||individualInfo.getContactAddress().getAddress().getStreetName() == null ? "" : individualInfo.getContactAddress().getAddress().getStreetName());
						Tipo02TitularYMsisdnDAO.setAPELLIDO_CLIENTE(individualInfo.getName() == null || individualInfo.getName().getSurname() == null ? "" : individualInfo.getName().getSurname());
						Tipo02TitularYMsisdnDAO.setNOMBRE_CLIENTE(individualInfo.getName() == null ||individualInfo.getName().getFirstname() == null ? "" : individualInfo.getName().getFirstname());
					}catch(Exception ex) {
						//No tenemos un individualinfo.
					}finally {
						lisDaos.add(Tipo02TitularYMsisdnDAO);
					}
				}
			}
		}
		return lisDaos;
	}
}