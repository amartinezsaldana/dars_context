package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.BillingRecords;
import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import hibernateRspWithControlDaos.Tipo08FacturaDAO;

import java.util.ArrayList;
import java.util.List;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo08FacturaDAO.
 * @author DARS
 *
 */
public class MapToTipo08DAOWithControl {
	public List<Tipo08FacturaDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo08FacturaDAO> lisDaos = new ArrayList<Tipo08FacturaDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo08FacturaDAO customTipo08FacturaDAO = new Tipo08FacturaDAO();
				customTipo08FacturaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo08FacturaDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo08FacturaDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				try {
					//Si no tiene ni el elemento lanzará una excepción.
					if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size() == 0) {
						lisDaos.add(customTipo08FacturaDAO);
					}
				}catch(Exception e) {
					lisDaos.add(customTipo08FacturaDAO);
					continue;
				}
				for(int i = 0 ; i < responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size(); i++) {
					Tipo08FacturaDAO customTipo08FacturaDAOData = new Tipo08FacturaDAO() ;
					customTipo08FacturaDAOData.setADDITIONAL_CONTACT_INFO(customTipo08FacturaDAO.getADDITIONAL_CONTACT_INFO());
					customTipo08FacturaDAOData.setADDITIONAL_OTHER_INFO(customTipo08FacturaDAO.getADDITIONAL_OTHER_INFO());
					customTipo08FacturaDAOData.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
					try {
						SubscribedTelephonyServices telephony = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().get(i);
						
						customTipo08FacturaDAOData.setLINEA(telephony.getServiceID() == null ? "" : telephony.getServiceID());
						customTipo08FacturaDAOData.setFECHA_ALTA(telephony.getTimeSpan() == null || telephony.getTimeSpan().getStartTime() == null ? "" : telephony.getTimeSpan().getStartTime());
						customTipo08FacturaDAOData.setFECHA_BAJA(telephony.getTimeSpan() == null || telephony.getTimeSpan().getEndTime()   == null ? "" : telephony.getTimeSpan().getEndTime());
					}catch(Exception e) {
						//Por si nos falta un telephony.
					}
					try {
						BillingRecords billing = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyBillingDetails().getBillingRecords().getBillingRecords().get(i);
						customTipo08FacturaDAOData.setTIPO_CONTRATO(billing.getMethod() == null ? "" : billing.getMethod());
					}catch(Exception ex) {
						//Puede que no nos lleguen un BillingRecords para el Telephony.
						customTipo08FacturaDAOData.setTIPO_CONTRATO("");
					}finally {
						lisDaos.add(customTipo08FacturaDAOData);
					}
				}
			}
		}
		return lisDaos;
	}
}