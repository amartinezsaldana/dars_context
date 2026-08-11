package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.MsgSubscriber;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo18EmailDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo18EmailDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo18DAO {
	public List<Tipo18EmailDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo18EmailDAO> listaDAOs = new ArrayList<Tipo18EmailDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo18EmailDAO customTipo18EmailDAO = new Tipo18EmailDAO();
				////FIXME FCG pendiente pruebas version 2.2.0
				//customTipo18EmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());/
				customTipo18EmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo18EmailDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo18EmailDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				MsgSubscriber msgSubscriber;
				try {
					//Intentamos acceder al MsgSubscriber y asignar toda esa información a un CustomTipo18DAO.
					msgSubscriber = responseRecord.getRecordPayload().getMessageRecord().getMsgSubscriber();
					if(msgSubscriber!=null) {
						try {
							customTipo18EmailDAO.setFECHA_ALTA(msgSubscriber.getValidity() == null || msgSubscriber.getValidity().getStartTime() == null ? null : msgSubscriber.getValidity().getStartTime());
							customTipo18EmailDAO.setFECHA_BAJA(msgSubscriber.getValidity() == null || msgSubscriber.getValidity().getEndTime() == null ? null : msgSubscriber.getValidity().getEndTime());
						}catch(Exception e) {
							//Si no incluye Validity.
						}try {
							customTipo18EmailDAO.setEMAIL   (msgSubscriber.getSubscriber() == null || msgSubscriber.getSubscriber().getIndividualInfo().getContactAddress().getEmailAddress() == null ? null : msgSubscriber.getSubscriber().getIndividualInfo().getContactAddress().getEmailAddress());
						}catch(Exception e) {
							//Por si no tiene EmailAddress.
						}
					}
				}catch(Exception ex) {
					//Por si no existe el MsgSubscriber.
					msgSubscriber = null;
				}finally {
					listaDAOs.add(customTipo18EmailDAO);
				}
			}
		}
		return listaDAOs;
	}
}