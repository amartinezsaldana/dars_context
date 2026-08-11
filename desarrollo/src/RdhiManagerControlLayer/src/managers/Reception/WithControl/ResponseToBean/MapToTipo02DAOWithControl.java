package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.IndividualInfo;
import generatedClasses.ResponseRecord;
import generatedClasses.TelephonyPartyInformation;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo02TitularYMsisdnDAO;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo02TitularYMsisdnDAO.
 * @author DARS
 *
 */
public class MapToTipo02DAOWithControl {
	public List<Tipo02TitularYMsisdnDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo02TitularYMsisdnDAO> lisDaos = new ArrayList<Tipo02TitularYMsisdnDAO>();
		IndividualInfo individualInfo = null;
		TimeSpan timeSpan;
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo02TitularYMsisdnDAO tipo02TitularYMsisdnDAO = new Tipo02TitularYMsisdnDAO();
				tipo02TitularYMsisdnDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
				if(responseRecord.getAdditionalInformation() != null) {
					tipo02TitularYMsisdnDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					tipo02TitularYMsisdnDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				if(responseRecord.getRecordPayload() == null || responseRecord.getRecordPayload().getTelephonyRecord() == null || responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage() == null ||(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation() == null && responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime() == null )) {
					lisDaos.add(tipo02TitularYMsisdnDAO);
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
							tipo02TitularYMsisdnDAO.setFECHA_INICIO(timeSpan.getStartTime() == null ? "" : timeSpan.getStartTime());
							tipo02TitularYMsisdnDAO.setFECHA_FIN(timeSpan.getEndTime() == null ? "" : timeSpan.getEndTime());
						}
						lisDaos.add(tipo02TitularYMsisdnDAO);
						continue;
				}
				for(TelephonyPartyInformation telephony : responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation()) {
		    		//Tenemos que crear un nuevo objeto para cada nuevo teléfono, si no lo hacemos se superpondrán los datos de los datos repetidos al último valor.
					tipo02TitularYMsisdnDAO = new Tipo02TitularYMsisdnDAO();
					tipo02TitularYMsisdnDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
					if(responseRecord.getAdditionalInformation() != null) {
						tipo02TitularYMsisdnDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
						tipo02TitularYMsisdnDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
		    		}
					tipo02TitularYMsisdnDAO.setLINEA(telephony.getPartyNumber() == null ? "" : telephony.getPartyNumber());
					try {
						tipo02TitularYMsisdnDAO.setFECHA_INICIO(timeSpan.getStartTime() == null ? "" : timeSpan.getStartTime());
						tipo02TitularYMsisdnDAO.setFECHA_FIN(timeSpan.getEndTime() == null ? "" : timeSpan.getEndTime());
					}catch(Exception ex) {
						//Por si no trae fechas el fichero.
					}
					try {
						individualInfo = telephony.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo();
					}catch(Exception ex) {
						individualInfo = null;
					}
					try {
						tipo02TitularYMsisdnDAO.setAPELLIDO_CLIENTE(individualInfo.getName().getSurname() == null ? "" : individualInfo.getName().getSurname());
						tipo02TitularYMsisdnDAO.setNOMBRE_CLIENTE(individualInfo.getName().getFirstname() == null ? "" : individualInfo.getName().getFirstname());
					}catch(Exception ex) {
						//Por si no incluye un Name.
					}
					try {
						tipo02TitularYMsisdnDAO.setDOMICILIO(individualInfo.getContactAddress().getAddress().getStreetName() == null ? "" : individualInfo.getContactAddress().getAddress().getStreetName());
					}catch(Exception ex) {
						//Por si no trae un Address.
					}
					try {
						tipo02TitularYMsisdnDAO.setTIPO_DOCUMENTO(individualInfo.getAuthenticationInfo().getAuthenticationType() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationType());
						tipo02TitularYMsisdnDAO.setDOCUMENTO(individualInfo.getAuthenticationInfo().getAuthenticationNumber() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationNumber());
					}catch(Exception exception) {
						//Por si no trae el fichero IndividualInfo.
					}finally {
						lisDaos.add(tipo02TitularYMsisdnDAO);
					}
				}
			}
		}
		return lisDaos;
	}
}