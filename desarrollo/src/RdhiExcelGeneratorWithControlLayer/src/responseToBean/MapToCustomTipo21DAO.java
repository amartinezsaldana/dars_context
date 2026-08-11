package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.MsgTransmission;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo21TraficoOutEmailDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo21TraficoOutEmailDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo21DAO {
	public List<Tipo21TraficoOutEmailDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo21TraficoOutEmailDAO> lisDaos = new ArrayList<Tipo21TraficoOutEmailDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo21TraficoOutEmailDAO customTipo21TraficoOutEmailDAO = new Tipo21TraficoOutEmailDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//customTipo21TraficoOutEmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				customTipo21TraficoOutEmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo21TraficoOutEmailDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo21TraficoOutEmailDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				MsgTransmission msgTransmission = new MsgTransmission();
				try {
					msgTransmission = responseRecord.getRecordPayload().getMessageRecord().getMsgServiceUsage().getMsgTransmission();
					customTipo21TraficoOutEmailDAO.setFECHA_ENVIO(msgTransmission.getDateTime() == null ? null : msgTransmission.getDateTime());
					//Informacion de cada uno de los Address.
					if(msgTransmission.getRecipients() != null && msgTransmission.getRecipients().getMsgAddress() != null &&  msgTransmission.getRecipients().getMsgAddress().size() >0){
						for(String direccionCorreoDestino : msgTransmission.getRecipients().getMsgAddress()) {
							
							Tipo21TraficoOutEmailDAO customTipo21TraficoOutEmailDAOAux = new Tipo21TraficoOutEmailDAO();
							customTipo21TraficoOutEmailDAOAux.setRECORD_NUMBER(customTipo21TraficoOutEmailDAO.getRECORD_NUMBER());
							customTipo21TraficoOutEmailDAOAux.setADDITIONAL_CONTACT_INFO(customTipo21TraficoOutEmailDAO.getADDITIONAL_CONTACT_INFO());
							customTipo21TraficoOutEmailDAOAux.setADDITIONAL_OTHER_INFO(customTipo21TraficoOutEmailDAO.getADDITIONAL_OTHER_INFO());
							customTipo21TraficoOutEmailDAOAux.setFECHA_ENVIO(customTipo21TraficoOutEmailDAO.getFECHA_ENVIO());
							customTipo21TraficoOutEmailDAOAux.setEMAIL_DESTINO(direccionCorreoDestino);
							
							lisDaos.add(customTipo21TraficoOutEmailDAOAux);
						}
					}else{
						msgTransmission = null;
						lisDaos.add(customTipo21TraficoOutEmailDAO);
					}
				}catch(NullPointerException e) {
					//Por si el XML insertado no posee informacion dentro de su MsgTransmission
					msgTransmission = null;
					lisDaos.add(customTipo21TraficoOutEmailDAO);
				}
			}
		}
		return lisDaos;
	}
}