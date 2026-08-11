package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.MsgSubscriber;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo18EmailDAO;

import java.util.ArrayList;
import java.util.List;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo18EmailDAO.
 * @author DARS
 *
 */
public class MapToTipo18DAOWithControl {
	public List<Tipo18EmailDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo18EmailDAO> listaDAOs = new ArrayList<Tipo18EmailDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo18EmailDAO customTipo18EmailDAO = new Tipo18EmailDAO();
				customTipo18EmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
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