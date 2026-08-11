package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.Location;
import generatedClasses.ResponseRecord;
import generatedClasses.TelephonyLocation;
import generatedClasses.TelephonyPartyInformation;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo15LocalizacionDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo15LocalizacionDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo15DAO {
	public List<Tipo15LocalizacionDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo15LocalizacionDAO> lisDaos = new ArrayList<Tipo15LocalizacionDAO>();
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				if(responseRecordList != null) {
					Tipo15LocalizacionDAO commoncustomTipo15LocalizacionDAO = new Tipo15LocalizacionDAO();
					//FIXME FCG pendiente pruebas version 2.2.0
					//commoncustomTipo15LocalizacionDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? "" : responseRecord.getRecordNumber().toString());
					commoncustomTipo15LocalizacionDAO.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
					if(responseRecord.getAdditionalInformation() != null) {
						commoncustomTipo15LocalizacionDAO.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
						commoncustomTipo15LocalizacionDAO.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
					}
					try {
						TimeSpan communication = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime();
						commoncustomTipo15LocalizacionDAO.setFECHA_INICIO(communication.getStartTime() == null ? null : communication.getStartTime());
						commoncustomTipo15LocalizacionDAO.setFECHA_FIN(communication.getEndTime() == null ? null : communication.getEndTime());
						commoncustomTipo15LocalizacionDAO.setDURACION(communication.getDurationTime().toString() == null ? null : communication.getDurationTime().toString());
					} catch (Exception e) {
						// Captura por si no tenemos una fecha de inicio / fin para el CGI.
					}
					try {
						if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 0){
							lisDaos.add(commoncustomTipo15LocalizacionDAO);
							continue;
						}
						for(TelephonyPartyInformation telephony :  responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation()) {
							if(telephony.getLocations().getTelephonyLocation().size() > 0 ){
								for(TelephonyLocation localization : telephony.getLocations().getTelephonyLocation()) {
									Tipo15LocalizacionDAO customTipo15LocalizacionDAO = new Tipo15LocalizacionDAO();
									customTipo15LocalizacionDAO.setRECORD_NUMBER(commoncustomTipo15LocalizacionDAO.getRECORD_NUMBER());
									customTipo15LocalizacionDAO.setADDITIONAL_CONTACT_INFO(commoncustomTipo15LocalizacionDAO.getADDITIONAL_CONTACT_INFO());
									customTipo15LocalizacionDAO.setADDITIONAL_OTHER_INFO(commoncustomTipo15LocalizacionDAO.getADDITIONAL_OTHER_INFO());
			
									Location location = localization.getNationalTelephonyLocation().getNationalLocation();
									customTipo15LocalizacionDAO.setCGI(location.getGlobalCellID() == null ? null : location.getGlobalCellID());
									if(location.getGsmLocation() != null && location.getGsmLocation().getGeoCoordinates() != null) {
										customTipo15LocalizacionDAO.setLATITUD_CELDA(location.getGsmLocation().getGeoCoordinates().getLatitude() == null ? null : location.getGsmLocation().getGeoCoordinates().getLatitude());
										customTipo15LocalizacionDAO.setLONGITUD_CELDA(location.getGsmLocation().getGeoCoordinates().getLongitude() == null ? null : location.getGsmLocation().getGeoCoordinates().getLongitude());
									}
									if(location.getPostalLocation() != null){
										customTipo15LocalizacionDAO.setDIRECCION_CELDA(location.getPostalLocation().getStreetName() == null ? null : location.getPostalLocation().getStreetName());
										customTipo15LocalizacionDAO.setPROVINCIA_CELDA(location.getPostalLocation().getProvince() == null ? null : location.getPostalLocation().getProvince());
										customTipo15LocalizacionDAO.setLOCALIDAD_CELDA(location.getPostalLocation().getCity() == null ? null : location.getPostalLocation().getCity());
									}
									customTipo15LocalizacionDAO.setFECHA_INICIO(commoncustomTipo15LocalizacionDAO.getFECHA_INICIO());
									customTipo15LocalizacionDAO.setFECHA_FIN(commoncustomTipo15LocalizacionDAO.getFECHA_FIN());
									customTipo15LocalizacionDAO.setDURACION(commoncustomTipo15LocalizacionDAO.getDURACION());
									lisDaos.add(customTipo15LocalizacionDAO);
								}
							}else{
								//Si no tenemos telefonos añadiremos un información comun.
								Tipo15LocalizacionDAO customTipo15LocalizacionDAO = new Tipo15LocalizacionDAO();
								customTipo15LocalizacionDAO.setRECORD_NUMBER(commoncustomTipo15LocalizacionDAO.getRECORD_NUMBER());
								customTipo15LocalizacionDAO.setADDITIONAL_CONTACT_INFO(commoncustomTipo15LocalizacionDAO.getADDITIONAL_CONTACT_INFO());
								customTipo15LocalizacionDAO.setADDITIONAL_OTHER_INFO(commoncustomTipo15LocalizacionDAO.getADDITIONAL_OTHER_INFO());
								customTipo15LocalizacionDAO.setFECHA_INICIO(commoncustomTipo15LocalizacionDAO.getFECHA_INICIO());
								customTipo15LocalizacionDAO.setFECHA_FIN(commoncustomTipo15LocalizacionDAO.getFECHA_FIN());
								customTipo15LocalizacionDAO.setDURACION(commoncustomTipo15LocalizacionDAO.getDURACION());
								
								lisDaos.add(customTipo15LocalizacionDAO);
							}
						}
					}catch(Exception e) {
						//Si llegara a haber una exception porque no existe  el elemento se añadiría la misma información común por lo que no se pierde nada.
						lisDaos.add(commoncustomTipo15LocalizacionDAO);
					}
				}
			}
		}
		return lisDaos;
	}
}