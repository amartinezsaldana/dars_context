package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import hibernateRspWithControlDaos.Tipo06EstadoLineaDAO;

import java.util.ArrayList;
import java.util.List;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo06EstadoLineaDAO.
 * @author DARS
 *
 */
public class MapToTipo06DAOWithControl {
	public List<Tipo06EstadoLineaDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo06EstadoLineaDAO> lisDaos = new ArrayList<Tipo06EstadoLineaDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo06EstadoLineaDAO customTipo06EstadoLineaDAO = new Tipo06EstadoLineaDAO();
				customTipo06EstadoLineaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo06EstadoLineaDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo06EstadoLineaDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				List<SubscribedTelephonyServices> subscribedTelephonySerList = new ArrayList<SubscribedTelephonyServices>();
				//Try introducido por si no se puede acceder a la lista de SubscribedTelephonyServices.
				try {
					subscribedTelephonySerList = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices();
					if(subscribedTelephonySerList.size() == 0) {
						lisDaos.add(customTipo06EstadoLineaDAO);
						continue;
					}
					for(SubscribedTelephonyServices suServices : subscribedTelephonySerList) {
						customTipo06EstadoLineaDAO = new Tipo06EstadoLineaDAO();
						customTipo06EstadoLineaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
						if(responseRecord.getAdditionalInformation() != null) {
							customTipo06EstadoLineaDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
							customTipo06EstadoLineaDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
			    		}
						customTipo06EstadoLineaDAO.setFECHA_ALTA(suServices.getTimeSpan() == null || suServices.getTimeSpan().getStartTime() == null ? null : suServices.getTimeSpan().getStartTime());
						customTipo06EstadoLineaDAO.setFECHA_BAJA(suServices.getTimeSpan() == null || suServices.getTimeSpan().getEndTime() == null ? null : suServices.getTimeSpan().getEndTime());
						lisDaos.add(customTipo06EstadoLineaDAO);
					}
				}catch(Exception e) {
					//Por si no existe una lista de SubscribedTelephonyServices dentro del ResponseRecord.
					lisDaos.add(customTipo06EstadoLineaDAO);
				}
			}
			}
		return lisDaos;
	}
}