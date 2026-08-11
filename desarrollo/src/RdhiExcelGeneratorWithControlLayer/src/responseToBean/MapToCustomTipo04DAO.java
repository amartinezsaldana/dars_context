package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import hibernateRspWithControlDaos.Tipo04PukDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo04PukDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo04DAO {
	public List<Tipo04PukDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo04PukDAO> lisDaos = new ArrayList<Tipo04PukDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				List<SubscribedTelephonyServices> listServices = new ArrayList<SubscribedTelephonyServices>();
				Tipo04PukDAO cuTipo04ContratoDAO = null;
				try {
					cuTipo04ContratoDAO = new Tipo04PukDAO();
					//cuTipo04ContratoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? "" : responseRecord.getRecordNumber().toString());
					//FIXME FCG pendiente pruebas version 2.2.0
					cuTipo04ContratoDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 00 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
					if(responseRecord.getAdditionalInformation() != null) {
						cuTipo04ContratoDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
						cuTipo04ContratoDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
		    		}
					//Try introducido por si no se puede acceder a la lista de SubscribedTelephonyServices.
					listServices = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices();
					//Caso en el que no tengamos un SubscribedTelephonyServices.
					if(listServices.size() == 0) {
						lisDaos.add(cuTipo04ContratoDAO);
					}
					for(SubscribedTelephonyServices suTelephonyServices : listServices) {
						Tipo04PukDAO cuTipo04ContratoDAOAux = new Tipo04PukDAO();
						cuTipo04ContratoDAOAux.setRECORD_NUMBER(cuTipo04ContratoDAO.getRECORD_NUMBER());
						cuTipo04ContratoDAOAux.setADDITIONAL_CONTACT_INFO(cuTipo04ContratoDAO.getADDITIONAL_CONTACT_INFO());
						cuTipo04ContratoDAOAux.setADDITIONAL_OTHER_INFO(cuTipo04ContratoDAO.getADDITIONAL_OTHER_INFO());
						cuTipo04ContratoDAOAux.setICC(suTelephonyServices.getRegisteredICCID() == null ? null : suTelephonyServices.getRegisteredICCID());
						cuTipo04ContratoDAOAux.setPUK1(suTelephonyServices.getPUKCode() == null  ? null : suTelephonyServices.getPUKCode());
						cuTipo04ContratoDAOAux.setPUK2(suTelephonyServices.getPUK2Code() == null ? null : suTelephonyServices.getPUK2Code());
						lisDaos.add(cuTipo04ContratoDAOAux);
					}
				}catch(Exception e) {
					//Si no existen SubscribedTelephonyServices, muy posiblemente una mala construccion del XML.
					lisDaos.add(cuTipo04ContratoDAO);
				}
			}
		}
		return lisDaos;
	}
}