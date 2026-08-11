package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.MsgTransmission;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo19TraficoEmailDAO;

import java.util.ArrayList;
import java.util.List;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo19TraficoEmailDAO.
 * @author DARS
 *
 */
public class MapToTipo19DAOWithControl {
	public List<Tipo19TraficoEmailDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo19TraficoEmailDAO> lisDaos = new ArrayList<Tipo19TraficoEmailDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo19TraficoEmailDAO customTipo19TraficoEmailDAO = new Tipo19TraficoEmailDAO();
				customTipo19TraficoEmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo19TraficoEmailDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo19TraficoEmailDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				MsgTransmission msgTransmission = new MsgTransmission();
				try {
					msgTransmission = responseRecord.getRecordPayload().getMessageRecord().getMsgServiceUsage().getMsgTransmission();
					customTipo19TraficoEmailDAO.setFECHA_ENVIO(msgTransmission.getDateTime() == null ? null : msgTransmission.getDateTime());
					customTipo19TraficoEmailDAO.setEMAIL_ORIGEN(msgTransmission.getSenderAddress() == null ? null : msgTransmission.getSenderAddress());
					
					if(msgTransmission.getRecipients().getMsgAddress().size() == 0){
						lisDaos.add(customTipo19TraficoEmailDAO);
					}else{
						for(String direccionCorreoDestino : msgTransmission.getRecipients().getMsgAddress()) {
							//Agregamos un CustomTipo10 para cada MsgAddress.
							Tipo19TraficoEmailDAO customTipo19TraficoEmailDAOAux = new Tipo19TraficoEmailDAO();
							customTipo19TraficoEmailDAOAux.setADDITIONAL_CONTACT_INFO(customTipo19TraficoEmailDAO.getADDITIONAL_CONTACT_INFO());
							customTipo19TraficoEmailDAOAux.setADDITIONAL_OTHER_INFO(customTipo19TraficoEmailDAO.getADDITIONAL_OTHER_INFO());
							customTipo19TraficoEmailDAOAux.setRECORD_NUMBER(customTipo19TraficoEmailDAO.getRECORD_NUMBER());
							customTipo19TraficoEmailDAOAux.setFECHA_ENVIO(customTipo19TraficoEmailDAO.getFECHA_ENVIO());
							customTipo19TraficoEmailDAOAux.setEMAIL_ORIGEN(customTipo19TraficoEmailDAO.getEMAIL_ORIGEN());
							
							customTipo19TraficoEmailDAOAux.setEMAIL_DESTINO(direccionCorreoDestino);
							lisDaos.add(customTipo19TraficoEmailDAOAux);
						}
					}
				}catch(Exception e) {
					//Por si el XML insertado no posee informacion dentro de su MsgTransmission
					msgTransmission = null;
					lisDaos.add(customTipo19TraficoEmailDAO);
				}
			}
		}
		return lisDaos;
	}
}