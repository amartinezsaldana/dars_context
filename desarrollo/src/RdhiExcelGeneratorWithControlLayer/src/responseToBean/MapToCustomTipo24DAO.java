package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo24FechaActServicioDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo24FechaActServicioDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo24DAO {
	public List<Tipo24FechaActServicioDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo24FechaActServicioDAO> lisDaos = new ArrayList<Tipo24FechaActServicioDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo24FechaActServicioDAO customTipo24FechaActServicioDAO = new Tipo24FechaActServicioDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//customTipo24FechaActServicioDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				customTipo24FechaActServicioDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo24FechaActServicioDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo24FechaActServicioDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				TimeSpan timeSpan = new TimeSpan();
				try {
					if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size()==0){
						lisDaos.add(customTipo24FechaActServicioDAO);
					}else{
						//Informacion de los multiples telephony.
						for(SubscribedTelephonyServices subscribedTelephony : responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices()) {
							timeSpan = subscribedTelephony.getTimeSpan();
							
							Tipo24FechaActServicioDAO customTipo24FechaActServicioDAOAux = new Tipo24FechaActServicioDAO();
							customTipo24FechaActServicioDAOAux.setRECORD_NUMBER(customTipo24FechaActServicioDAO.getRECORD_NUMBER());
							customTipo24FechaActServicioDAOAux.setADDITIONAL_CONTACT_INFO(customTipo24FechaActServicioDAO.getADDITIONAL_CONTACT_INFO());
							customTipo24FechaActServicioDAOAux.setADDITIONAL_OTHER_INFO(customTipo24FechaActServicioDAO.getADDITIONAL_OTHER_INFO());
							customTipo24FechaActServicioDAOAux.setFECHA_ACTIVACION(timeSpan.getStartTime() == null ? null : timeSpan.getStartTime());
							lisDaos.add(customTipo24FechaActServicioDAOAux);
						}
					}
				}catch(Exception e) {
					//Por si el XML insertado no posee informacion dentro de su TimeSpan.
					timeSpan = null;
					lisDaos.add(customTipo24FechaActServicioDAO);
				}
			}
		}
		return lisDaos;
	}
}