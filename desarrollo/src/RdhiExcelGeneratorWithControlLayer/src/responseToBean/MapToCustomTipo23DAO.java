package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.ResponseRecord;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo23EstadoServicioDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo23EstadoServicioDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo23DAO {
	public List<Tipo23EstadoServicioDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo23EstadoServicioDAO> lisDaos = new ArrayList<Tipo23EstadoServicioDAO>();
		TimeSpan timeSpan;
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo23EstadoServicioDAO customTipo23EstadoServicioDAO = new Tipo23EstadoServicioDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//customTipo23EstadoServicioDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				customTipo23EstadoServicioDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo23EstadoServicioDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo23EstadoServicioDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				try {
					timeSpan = responseRecord.getRecordPayload().getMessageRecord().getMsgSubscriber().getValidity();
					customTipo23EstadoServicioDAO.setFECHA_ALTA(timeSpan.getStartTime() == null ? null : timeSpan.getStartTime());
					customTipo23EstadoServicioDAO.setFECHA_BAJA(timeSpan.getEndTime() == null ? null : timeSpan.getEndTime());
				}catch(Exception e) {
					//Por si el XML insertado no posee informacion dentro de su TimeSpan.
					timeSpan = null;
				}finally {
					lisDaos.add(customTipo23EstadoServicioDAO);
				}
			}
		}
		return lisDaos;
	}
}