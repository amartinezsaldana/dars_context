package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.BillingRecords;
import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo07FactYPagoDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo07FactYPagoDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo07DAO {
	public List<Tipo07FactYPagoDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo07FactYPagoDAO> lisDaos = new ArrayList<Tipo07FactYPagoDAO>();
		SubscribedTelephonyServices telephony = null;
		BillingRecords billing;
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo07FactYPagoDAO Tipo07FactYPagoDAO = new Tipo07FactYPagoDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//Tipo07FactYPagoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				Tipo07FactYPagoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					Tipo07FactYPagoDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					Tipo07FactYPagoDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				try {
					if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size() == 0) {
						lisDaos.add(Tipo07FactYPagoDAO);
						continue;
					}
				}catch(Exception e) {
						lisDaos.add(Tipo07FactYPagoDAO);
						continue;
				}
				try {
					for(int i = 0 ; i < responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size(); i++) {
							Tipo07FactYPagoDAO = new Tipo07FactYPagoDAO();
							if(responseRecord.getAdditionalInformation() != null) {
								Tipo07FactYPagoDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
								Tipo07FactYPagoDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				    		}
							//FIXME FCG pendiente pruebas version 2.2.0
							//Tipo07FactYPagoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
							Tipo07FactYPagoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
						try {
							telephony = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().get(i);
							Tipo07FactYPagoDAO.setLINEA(telephony.getServiceID() == null ? "" : telephony.getServiceID());
							TimeSpan timeSpan = telephony.getTimeSpan();
							Tipo07FactYPagoDAO.setFECHA_ALTA(timeSpan == null || telephony.getTimeSpan().getStartTime() == null ? "" : telephony.getTimeSpan().getStartTime());
							Tipo07FactYPagoDAO.setFECHA_BAJA(timeSpan == null || telephony.getTimeSpan().getEndTime()   == null ? "" : telephony.getTimeSpan().getEndTime());
						}catch(Exception e) {
							telephony = null;
						}	
						try {
							billing = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyBillingDetails().getBillingRecords().getBillingRecords().get(i);
							Tipo07FactYPagoDAO.setTIPO_CONTRATO(billing == null || billing.getMethod() == null ? "" : billing.getMethod());
							if(billing != null && billing.getNationalTelephonyBillingRecords() != null && billing.getNationalTelephonyBillingRecords().getPaymentMethod() != null) {
								Tipo07FactYPagoDAO.setMEDIO_PAGO_PREPAGO(billing.getNationalTelephonyBillingRecords().getPaymentMethod().getCardPayment() == null || billing.getNationalTelephonyBillingRecords().getPaymentMethod().getCardPayment().getCardNumber() == null ? "" : billing.getNationalTelephonyBillingRecords().getPaymentMethod().getCardPayment().getCardNumber());
								Tipo07FactYPagoDAO.setMEDIO_PAGO_CONTRATO(billing.getNationalTelephonyBillingRecords().getPaymentMethod().getDirectDebitBank() == null || billing.getNationalTelephonyBillingRecords().getPaymentMethod().getDirectDebitBank().getAccountNumber() == null ? "" : billing.getNationalTelephonyBillingRecords().getPaymentMethod().getDirectDebitBank().getAccountNumber());
						}}catch(Exception e) {
							billing = null;
						}finally {
							lisDaos.add(Tipo07FactYPagoDAO);
						}
					}
				}catch(Exception ex) {
					lisDaos.add(Tipo07FactYPagoDAO);
				}
			}
			}
		return lisDaos;
	}
}