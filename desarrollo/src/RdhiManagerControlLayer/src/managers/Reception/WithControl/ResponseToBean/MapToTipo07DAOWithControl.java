package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.BillingRecords;
import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo07FactYPagoDAO;

import java.util.ArrayList;
import java.util.List;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo07FactYPagoDAO.
 * @author DARS
 *
 */
public class MapToTipo07DAOWithControl {
	public List<Tipo07FactYPagoDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo07FactYPagoDAO> lisDaos = new ArrayList<Tipo07FactYPagoDAO>();
		SubscribedTelephonyServices telephony = null;
		BillingRecords billing;
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo07FactYPagoDAO customTipo07FactYPagoDAO = new Tipo07FactYPagoDAO();
				customTipo07FactYPagoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo07FactYPagoDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo07FactYPagoDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				try {
					if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size() == 0) {
						lisDaos.add(customTipo07FactYPagoDAO);
						continue;
					}
				}catch(Exception e) {
						lisDaos.add(customTipo07FactYPagoDAO);
						continue;
				}
				try {
					for(int i = 0 ; i < responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size(); i++) {
							customTipo07FactYPagoDAO = new Tipo07FactYPagoDAO();
							if(responseRecord.getAdditionalInformation() != null) {
								customTipo07FactYPagoDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
								customTipo07FactYPagoDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				    		}
							customTipo07FactYPagoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
						try {
							telephony = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().get(i);
							customTipo07FactYPagoDAO.setLINEA(telephony.getServiceID() == null ? "" : telephony.getServiceID());
							TimeSpan timeSpan = telephony.getTimeSpan();
							customTipo07FactYPagoDAO.setFECHA_ALTA(timeSpan == null || telephony.getTimeSpan().getStartTime() == null ? "" : telephony.getTimeSpan().getStartTime());
							customTipo07FactYPagoDAO.setFECHA_BAJA(timeSpan == null || telephony.getTimeSpan().getEndTime()   == null ? "" : telephony.getTimeSpan().getEndTime());
						}catch(Exception e) {
							telephony = null;
						}	
						try {
							billing = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyBillingDetails().getBillingRecords().getBillingRecords().get(i);
							customTipo07FactYPagoDAO.setTIPO_CONTRATO(billing.getMethod() == null ? null : billing.getMethod());
							if(billing != null && billing.getNationalTelephonyBillingRecords() != null && billing.getNationalTelephonyBillingRecords().getPaymentMethod() != null) {
								customTipo07FactYPagoDAO.setMEDIO_PAGO_PREPAGO(billing.getNationalTelephonyBillingRecords().getPaymentMethod().getCardPayment() == null || billing.getNationalTelephonyBillingRecords().getPaymentMethod().getCardPayment().getCardNumber() == null ? "" : billing.getNationalTelephonyBillingRecords().getPaymentMethod().getCardPayment().getCardNumber());
								customTipo07FactYPagoDAO.setMEDIO_PAGO_CONTRATO(billing.getNationalTelephonyBillingRecords().getPaymentMethod().getDirectDebitBank() == null || billing.getNationalTelephonyBillingRecords().getPaymentMethod().getDirectDebitBank().getAccountNumber() == null ? "" : billing.getNationalTelephonyBillingRecords().getPaymentMethod().getDirectDebitBank().getAccountNumber());
						}}catch(Exception e) {
							billing = null;
						}finally {
							lisDaos.add(customTipo07FactYPagoDAO);
						}
					}
				}catch(Exception ex) {
					lisDaos.add(customTipo07FactYPagoDAO);
				}
			}
			}
		return lisDaos;
	}
}