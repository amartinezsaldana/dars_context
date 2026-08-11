package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.BillingRecords;
import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import hibernateRspWithControlDaos.Tipo08FacturaDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo08FacturaDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo08DAO {
	public List<Tipo08FacturaDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo08FacturaDAO> lisDaos = new ArrayList<Tipo08FacturaDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo08FacturaDAO Tipo08FacturaDAO = new Tipo08FacturaDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//Tipo08FacturaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				Tipo08FacturaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					Tipo08FacturaDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					Tipo08FacturaDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				try {
					//Si no tiene ni el elemento lanzará una excepción.
					if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size() == 0) {
						lisDaos.add(Tipo08FacturaDAO);
					}
				}catch(Exception e) {
					lisDaos.add(Tipo08FacturaDAO);
					continue;
				}
				for(int i = 0 ; i < responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size(); i++) {
					Tipo08FacturaDAO Tipo08FacturaDAOData = new Tipo08FacturaDAO() ;
					Tipo08FacturaDAOData.setADDITIONAL_CONTACT_INFO(Tipo08FacturaDAO.getADDITIONAL_CONTACT_INFO());
					Tipo08FacturaDAOData.setADDITIONAL_OTHER_INFO(Tipo08FacturaDAO.getADDITIONAL_OTHER_INFO());
					//FIXME FCG pendiente pruebas version 2.2.0
					//Tipo08FacturaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
					Tipo08FacturaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
					try {
						SubscribedTelephonyServices telephony = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().get(i);
						
						Tipo08FacturaDAOData.setLINEA(telephony.getServiceID() == null ? "" : telephony.getServiceID());
						Tipo08FacturaDAOData.setFECHA_ALTA(telephony.getTimeSpan() == null || telephony.getTimeSpan().getStartTime() == null ? "" : telephony.getTimeSpan().getStartTime());
						Tipo08FacturaDAOData.setFECHA_BAJA(telephony.getTimeSpan() == null || telephony.getTimeSpan().getEndTime()   == null ? "" : telephony.getTimeSpan().getEndTime());
					}catch(Exception e) {
						//Por si nos falta un telephony.
					}
					try {
						BillingRecords billing = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyBillingDetails().getBillingRecords().getBillingRecords().get(i);
						Tipo08FacturaDAOData.setTIPO_CONTRATO(billing.getMethod() == null ? "" : billing.getMethod());
					}catch(Exception ex) {
						//Puede que no nos lleguen un BillingRecords para el Telephony.
						Tipo08FacturaDAOData.setTIPO_CONTRATO("");
					}finally {
						lisDaos.add(Tipo08FacturaDAOData);
					}
				}
			}
		}
		return lisDaos;
	}
}