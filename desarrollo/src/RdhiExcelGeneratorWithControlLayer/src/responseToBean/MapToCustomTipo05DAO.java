package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.ResponseRecord;
import generatedClasses.TelephonyPartyInformation;
import hibernateRspWithControlDaos.Tipo05MsisdnDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo05MsisdnDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo05DAO {
	public List<Tipo05MsisdnDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo05MsisdnDAO> lisDaos = new ArrayList<Tipo05MsisdnDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				List<TelephonyPartyInformation> listServices = new ArrayList<TelephonyPartyInformation>();
				Tipo05MsisdnDAO cuTipo05ContratoDAO = new Tipo05MsisdnDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//cuTipo05ContratoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? "" : responseRecord.getRecordNumber().toString());
				cuTipo05ContratoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					cuTipo05ContratoDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					cuTipo05ContratoDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				try {
					if(responseRecord.getRecordPayload() != null && responseRecord.getRecordPayload().getTelephonyRecord() != null && responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage() != null && responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation() != null && responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation() != null) {
						listServices = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation();
					}
					//Try introducido por si no se puede acceder a la lista de SubscribedTelephonyServices.
					if(listServices.size() == 0) {
						cuTipo05ContratoDAO.setFECHA_EVENTO(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime()== null || responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime() == null ? null : responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime());
						lisDaos.add(cuTipo05ContratoDAO);
					}
					for(TelephonyPartyInformation telephonyPartyInformation : listServices) {
						cuTipo05ContratoDAO = new Tipo05MsisdnDAO();
						//FIXME FCG pendiente pruebas version 2.2.0
						//cuTipo05ContratoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? "" : responseRecord.getRecordNumber().toString());
						cuTipo05ContratoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
						cuTipo05ContratoDAO.setMSISDN(telephonyPartyInformation.getPartyNumber() == null ? null : telephonyPartyInformation.getPartyNumber());
						if(responseRecord.getAdditionalInformation() != null) {
							cuTipo05ContratoDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
							cuTipo05ContratoDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
			    		}
						try {
							cuTipo05ContratoDAO.setFECHA_EVENTO(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime()== null || responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime() == null ? null : responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime());
						}catch(Exception e) {
							
						}
						lisDaos.add(cuTipo05ContratoDAO);
					}
				}catch(Exception e) {
					//Si no existen SubscribedTelephonyServices, muy posiblemente una mala construccion del XML.
					lisDaos.add(cuTipo05ContratoDAO);
				}
			}
		}
		return lisDaos;
	}
}