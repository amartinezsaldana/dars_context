package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.MsgSubscriber;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo22TitularEmailDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo22TitularEmailDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo22DAO {
	public List<Tipo22TitularEmailDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo22TitularEmailDAO> lisDaos = new ArrayList<Tipo22TitularEmailDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo22TitularEmailDAO customTipo22TitularEmailDAO = new Tipo22TitularEmailDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//customTipo22TitularEmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				customTipo22TitularEmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo22TitularEmailDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo22TitularEmailDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				MsgSubscriber msgSubscriber = new MsgSubscriber();
				try {
					msgSubscriber = responseRecord.getRecordPayload().getMessageRecord().getMsgSubscriber();
					if(msgSubscriber.getValidity() != null) {
						customTipo22TitularEmailDAO.setFECHA_ALTA(msgSubscriber.getValidity().getStartTime() == null ? null : msgSubscriber.getValidity().getStartTime());
						customTipo22TitularEmailDAO.setFECHA_BAJA(msgSubscriber.getValidity().getEndTime() == null ? null : msgSubscriber.getValidity().getEndTime());
					}
					try {
						customTipo22TitularEmailDAO.setAPELLIDO_CLIENTE(msgSubscriber.getSubscriber().getIndividualInfo().getName().getSurname() == null ? null : msgSubscriber.getSubscriber().getIndividualInfo().getName().getSurname());
						customTipo22TitularEmailDAO.setNOMBRE_CLIENTE(msgSubscriber.getSubscriber().getIndividualInfo().getName().getFirstname() == null ? null : msgSubscriber.getSubscriber().getIndividualInfo().getName().getFirstname());
					} catch (Exception e) {
						//Por si no incluye Subscriber, IndividualInfo o Name.
					}
					try {
						customTipo22TitularEmailDAO.setDIRECCION_CLIENTE(msgSubscriber.getSubscriber().getIndividualInfo().getContactAddress().getAddress().getStreetName() == null ? null : msgSubscriber.getSubscriber().getIndividualInfo().getContactAddress().getAddress().getStreetName());
					} catch (Exception e) {
						// Por si no incluye Subscriber, IndividualInfo o ContactAddress.
					}
					try {
						customTipo22TitularEmailDAO.setTIPO_DOCUMENTO(msgSubscriber.getSubscriber().getIndividualInfo().getAuthenticationInfo().getAuthenticationType() == null ? null : msgSubscriber.getSubscriber().getIndividualInfo().getAuthenticationInfo().getAuthenticationType());
						customTipo22TitularEmailDAO.setDOCUMENTO(msgSubscriber.getSubscriber().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber() == null ? null : msgSubscriber.getSubscriber().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber());
					}catch(Exception e) {
						//Por si no  incluye Subscriber, IndividualInfo, AuthenticationInfo.
					}
				}catch(Exception e) {
					//Por si el XML insertado no posee informacion dentro de su MsgTransmission
					msgSubscriber = null;
				}finally {
					lisDaos.add(customTipo22TitularEmailDAO);
				}
			}
		}
		return lisDaos;
	}
}