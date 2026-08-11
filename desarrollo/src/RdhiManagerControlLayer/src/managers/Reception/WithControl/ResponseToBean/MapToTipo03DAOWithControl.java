package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import hibernateRspWithControlDaos.Tipo03ContratoDAO;

import java.util.ArrayList;
import java.util.List;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo03ContratoDAO.
 * @author DARS
 *
 */
public class MapToTipo03DAOWithControl {
	public List<Tipo03ContratoDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		
		List<Tipo03ContratoDAO> lisDaos = new ArrayList<Tipo03ContratoDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				List<SubscribedTelephonyServices> listServices = new ArrayList<SubscribedTelephonyServices>();
				//Try introducido por si no se puede acceder a la lista de SubscribedTelephonyServices.
				Tipo03ContratoDAO cuTipo03ContratoDAO = new Tipo03ContratoDAO();
				if(responseRecord.getAdditionalInformation() != null) {
					cuTipo03ContratoDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
					cuTipo03ContratoDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
				cuTipo03ContratoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
				try {
					listServices = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices();
					if(listServices.size() == 0) {
						lisDaos.add(cuTipo03ContratoDAO);
					}
					for(SubscribedTelephonyServices suTelephonyServices : listServices) {
						Tipo03ContratoDAO cuTipo03ContratoDAOAux = new Tipo03ContratoDAO();
						cuTipo03ContratoDAOAux.setADDITIONAL_CONTACT_INFO(cuTipo03ContratoDAO.getADDITIONAL_CONTACT_INFO());
						cuTipo03ContratoDAOAux.setADDITIONAL_OTHER_INFO(cuTipo03ContratoDAO.getADDITIONAL_OTHER_INFO());
						cuTipo03ContratoDAOAux.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
						cuTipo03ContratoDAOAux.setLINEA(suTelephonyServices.getServiceID() == null ? "" : suTelephonyServices.getServiceID());
						cuTipo03ContratoDAOAux.setFECHA_ALTA(suTelephonyServices.getTimeSpan() == null || suTelephonyServices.getTimeSpan().getStartTime() == null ? "" : suTelephonyServices.getTimeSpan().getStartTime());
						cuTipo03ContratoDAOAux.setFECHA_BAJA(suTelephonyServices.getTimeSpan() == null || suTelephonyServices.getTimeSpan().getEndTime() == null ? "" : suTelephonyServices.getTimeSpan().getEndTime());
						lisDaos.add(cuTipo03ContratoDAOAux);
					}
				}catch(Exception e) {
					//Si no existen SubscribedTelephonyServices, muy posiblemente una mala construccion del XML.
					lisDaos.add(cuTipo03ContratoDAO);
				}
			}
		}
		return lisDaos;
	}
}