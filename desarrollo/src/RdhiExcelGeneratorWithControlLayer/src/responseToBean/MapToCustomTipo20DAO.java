package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.MsgTransmission;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo20TraficoInEmailDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo20TraficoInEmailDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo20DAO {
	public List<Tipo20TraficoInEmailDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo20TraficoInEmailDAO> lisDaos = new ArrayList<Tipo20TraficoInEmailDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo20TraficoInEmailDAO customTipo20TraficoInEmailDAO = new Tipo20TraficoInEmailDAO();
				//FIXME FCG pendiente pruebas version 2.2.0
				//customTipo20TraficoInEmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
				customTipo20TraficoInEmailDAO.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
				if(responseRecord.getAdditionalInformation() != null) {
					customTipo20TraficoInEmailDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					customTipo20TraficoInEmailDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
				}
				MsgTransmission msgTransmission = new MsgTransmission();
				//Intentamos acceder al MsgTransmission y asignar esta información al CustomTipo
				try {
					msgTransmission = responseRecord.getRecordPayload().getMessageRecord().getMsgServiceUsage().getMsgTransmission();
					customTipo20TraficoInEmailDAO.setFECHA_ENVIO(msgTransmission.getDateTime() == null ? null : msgTransmission.getDateTime());
					customTipo20TraficoInEmailDAO.setEMAIL_ORIGEN(msgTransmission.getSenderAddress() == null ? null : msgTransmission.getSenderAddress());
				}catch(Exception e) {
					//Por si el XML insertado no posee informacion dentro de su MsgTransmission
					msgTransmission = null;
				}finally {
					lisDaos.add(customTipo20TraficoInEmailDAO);
				}
			}
		}
		return lisDaos;
	}
}
