package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import hibernateRspWithControlDaos.Tipo06EstadoLineaDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de CustomTipo06EstadoLineaDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo06DAO {
	public List<Tipo06EstadoLineaDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo06EstadoLineaDAO> lisDaos = new ArrayList<Tipo06EstadoLineaDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo06EstadoLineaDAO Tipo06EstadoLineaDAO = new Tipo06EstadoLineaDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//Tipo06EstadoLineaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				Tipo06EstadoLineaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					Tipo06EstadoLineaDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					Tipo06EstadoLineaDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				List<SubscribedTelephonyServices> subscribedTelephonySerList = new ArrayList<SubscribedTelephonyServices>();
				//Try introducido por si no se puede acceder a la lista de SubscribedTelephonyServices.
				try {
					subscribedTelephonySerList = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices();
					if(subscribedTelephonySerList.size() == 0) {
						lisDaos.add(Tipo06EstadoLineaDAO);
						continue;
					}
					for(SubscribedTelephonyServices suServices : subscribedTelephonySerList) {
						Tipo06EstadoLineaDAO = new Tipo06EstadoLineaDAO();
						//FIXME FCG pendiente pruebas version 2.2.0
						//Tipo06EstadoLineaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
						Tipo06EstadoLineaDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
						if(responseRecord.getAdditionalInformation() != null) {
							Tipo06EstadoLineaDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
							Tipo06EstadoLineaDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
			    		}
						Tipo06EstadoLineaDAO.setFECHA_ALTA(suServices.getTimeSpan() == null || suServices.getTimeSpan().getStartTime() == null ? null : suServices.getTimeSpan().getStartTime());
						Tipo06EstadoLineaDAO.setFECHA_BAJA(suServices.getTimeSpan() == null || suServices.getTimeSpan().getEndTime() == null ? null : suServices.getTimeSpan().getEndTime());
						lisDaos.add(Tipo06EstadoLineaDAO);
					}
				}catch(Exception e) {
					//Por si no existe una lista de SubscribedTelephonyServices dentro del ResponseRecord.
					lisDaos.add(Tipo06EstadoLineaDAO);
				}
			}
			}
		return lisDaos;
	}
}