package responseToBean;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import excelGenerators.ExcelGeneratorUtilitiesMgr;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataHeader;
import generatedClasses.TelephonyPartyInformation;
import hibernateRspWithControlDaos.Tipo12TrafDatosYLocDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo12TrafDatosYLocDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo12DAO {
	private List<Tipo12TrafDatosYLocDAO> lisDaos;
	private ResponseRecord resRecord;
	private Tipo12TrafDatosYLocDAO customTipo12TraficoDatosYLocDAO2;
	private TelephonyPartyInformation origen, destino;
	public List<Tipo12TrafDatosYLocDAO> mapDAOFromResponse(RetainedDataHeader xmlHeader,List<ResponseRecord> responseRecordList) {
		lisDaos = new ArrayList<Tipo12TrafDatosYLocDAO>();
		if(xmlHeader.getCSPID() != null) {
			//Según el CSP_ID haremos un tratamiento diferente a los datos que recibamos del Unmarshall, esto es debido a que según el tipo de Approach,
			//podremos tener dos teléfonos o más ( también puede darse el caso de no tener ninguno o tener sólo uno).
			//En un caso normal en el APPROACH 1 recibiremos todos los elementos de una misma comunicacion ( llamada), en un mismo Record y en diferentes TelephonyPartyInformation.
			//En un caso normal en el APPROACH 2 recibiremos  todos los elementos de una misma comunicacion (llamada)  en varios Records y  cada Record 
			//contendrá dos TelephonyPartyInformation (Origen y Destino).
			if(ExcelConstants.CSP_VOD.equals(xmlHeader.getCSPID())) {
				generateListDaoApproach1(responseRecordList);
			}else {
				generateListDaoApproach2(responseRecordList);
			}
		}
		return lisDaos;
	}
	/**
	 * Implementación de la solución para el caso VOD.
	 * En este approach nos pueden llegar más de dos elementos dentro de un record.
	 */
	private void generateListDaoApproach1(List<ResponseRecord> responseRecordList) {
		// Si hay record list
		if(responseRecordList != null) {
			// para cada response record
			for(ResponseRecord responseRecord : responseRecordList) {
				resRecord = responseRecord;
				//Comprobamos que tengamos telefonos, si no , rellenaremos la información "común".
				try {
					responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation();
				}catch(Exception ex) {
					customTipo12TraficoDatosYLocDAO2 = new Tipo12TrafDatosYLocDAO();
					try {
						fillCommonInformation(customTipo12TraficoDatosYLocDAO2);
						lisDaos.add(customTipo12TraficoDatosYLocDAO2);
					}catch(Exception e) {
						
					}
					continue;
				}
				
				if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() > 0){
					// Localizamos el indice del origen
					int iOrigin = ExcelGeneratorUtilitiesMgr.defineIndiceOrigen(responseRecord);
					// Añadimos el origen el primero
					int size;
					TelephonyPartyInformation telephonyPartyInformation;
					if(iOrigin>=0){
						telephonyPartyInformation = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(iOrigin);
						if(telephonyPartyInformation.getLocations() == null || telephonyPartyInformation.getLocations().getTelephonyLocation().size() == 0) {
							size = 1;
						}else {
							size = telephonyPartyInformation.getLocations().getTelephonyLocation().size();
						}
						fillLocationInformation(telephonyPartyInformation,null,size);
						
						// Eliminamos el origen de la lista para recorrerla sin tenerlo en cuenta
						responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().remove(iOrigin);
					}
					// Bucle para recorrer todos los telefonos de destino
					for(int i = 0;i<responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size();i++){
						telephonyPartyInformation = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(i);
						if(telephonyPartyInformation.getLocations() == null || telephonyPartyInformation.getLocations().getTelephonyLocation().size() == 0) {
							size = 1;
						}else {
							size = telephonyPartyInformation.getLocations().getTelephonyLocation().size();
						}
						fillLocationInformation(null,telephonyPartyInformation,size);
					}
				}else{
					customTipo12TraficoDatosYLocDAO2 = new Tipo12TrafDatosYLocDAO();
					fillCommonInformation(customTipo12TraficoDatosYLocDAO2);
					lisDaos.add(customTipo12TraficoDatosYLocDAO2);
				}
					
			}
		}
	}					
	/**
	 * Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
	 * Identificaremos cual de los dos es el Origen y quien el Destino y a partir de ese punto construiremos elementos Tipo12TrafDatosYLocDAO.
	 * @param responseRecordList
	 */
	private void generateListDaoApproach2 (List<ResponseRecord> responseRecordList) {
		//Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				List<TelephonyPartyInformation> listaConOrigenYDestino;
				origen = null;destino = null;
				resRecord = responseRecord;
				
				//Comprobamos que tengamos telefonos, si no , rellenaremos la información "común".
				try {
					responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation();
				}catch(Exception ex) {
					customTipo12TraficoDatosYLocDAO2 = new Tipo12TrafDatosYLocDAO();
					try {
						fillCommonInformation(customTipo12TraficoDatosYLocDAO2);
						lisDaos.add(customTipo12TraficoDatosYLocDAO2);
					}catch(Exception e) {
						
					}
					continue;
				}
				if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 0){
					customTipo12TraficoDatosYLocDAO2 = new Tipo12TrafDatosYLocDAO();
					fillCommonInformation(customTipo12TraficoDatosYLocDAO2);
					lisDaos.add(customTipo12TraficoDatosYLocDAO2);
					continue;
				}
				//Se supone que los casos **normales** ( todos menos Vodafone) tendrán exclusivamente dos TelephonyPartyInformation. Pero por si nos vienen sólo uno habrá que tratarlos.
				if (responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 2){
					listaConOrigenYDestino = ExcelGeneratorUtilitiesMgr.defineOrigenAndDestino(responseRecord);
					int size = Utiles.compareIntegers(listaConOrigenYDestino.get(0).getLocations() == null || listaConOrigenYDestino.get(0).getLocations().getTelephonyLocation() == null ? 0 : listaConOrigenYDestino.get(0).getLocations().getTelephonyLocation().size(), listaConOrigenYDestino.get(1).getLocations() == null || listaConOrigenYDestino.get(1).getLocations().getTelephonyLocation() == null ? 0 : listaConOrigenYDestino.get(1).getLocations().getTelephonyLocation().size());
					//Si el numero mayor de localizaciones es 0 tendremos que modificarlo a 1.
					size = (size == 0 ) ? 1 : size;
					fillLocationInformation(listaConOrigenYDestino.get(0),listaConOrigenYDestino.get(1),size);
				}
				//Caso en el que haya un sólo TelephonyPartyInformation
				if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 1) {
					TelephonyPartyInformation telephonyPartyInformation1 = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(0);
					
					if(telephonyPartyInformation1.getPartyRole() != null) {
						if(Arrays.asList(ExcelConstants.PARTYROLE_DESTINATION).contains(telephonyPartyInformation1.getPartyRole().value())) {
							destino = telephonyPartyInformation1;
						}else{
							origen = telephonyPartyInformation1;
						}
						//Habrá que darle un tamaño de 1 o mayor al número de Localizaciones.
						int size;
						if(telephonyPartyInformation1.getLocations() == null || telephonyPartyInformation1.getLocations().getTelephonyLocation().size() == 0) {
							size = 1;
						}else {
							size = telephonyPartyInformation1.getLocations().getTelephonyLocation().size();
						}
						fillLocationInformation(origen,destino,size);
					}else {
						//Cuando nos venga un TelephonyPartyInformation vacio lo insertaremos en el Origen.
						fillLocationInformation(telephonyPartyInformation1,null,1);
					}
				}
			}
		}
	}
	/**
	 * Metodo que nos permite rellenar las N localizaciones que hay, desde este método se rellenará toda la información.
	 * @param customTipo12TraficoDatosYLocDAO
	 * @param origen
	 * @param destino
	 * @param size
	 */
	private void fillLocationInformation(TelephonyPartyInformation origen, TelephonyPartyInformation destino , int size) {
		for(int i = 0 ; i < size ; i++) {
			customTipo12TraficoDatosYLocDAO2 = new Tipo12TrafDatosYLocDAO();
			fillCommonInformation(customTipo12TraficoDatosYLocDAO2);
			//Rellenamos los datos de Localizacion del Origen si existe un Origen.
			if(origen != null) {
				fillOriginInformation(customTipo12TraficoDatosYLocDAO2, origen);
				//Rellenaremos la información de la localización si no es NULL.
				
				if(origen.getLocations() != null && origen.getLocations().getTelephonyLocation().size() != 0 && origen.getLocations().getTelephonyLocation().size() > i && origen.getLocations().getTelephonyLocation().get(i) != null && origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() != null && origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation() != null) {
					customTipo12TraficoDatosYLocDAO2.setCGI_ORIGEN( origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGlobalCellID() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGlobalCellID());
					if(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation() != null &&  origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation() != null && origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates() != null) {
						customTipo12TraficoDatosYLocDAO2.setLATITUD_CELDA_ORIGEN( origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLatitude() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLatitude());
						customTipo12TraficoDatosYLocDAO2.setLONGITUD_CELDA_ORIGEN( origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLongitude() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLongitude());
					}
					if(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() != null) {
						customTipo12TraficoDatosYLocDAO2.setDIRECCION_CELDA_ORIGEN(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getStreetName() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getStreetName());
						customTipo12TraficoDatosYLocDAO2.setPROVINCIA_CELDA_ORIGEN(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getProvince() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getProvince());
						customTipo12TraficoDatosYLocDAO2.setLOCALIDAD_CELDA_ORIGEN(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getCity() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getCity());
					}
				}
			}
			//Rellenamos los datos de Localizacion del Destino si existe un Destino.
			if(destino != null) {
				fillDestinationInformation(customTipo12TraficoDatosYLocDAO2, destino);
				if(destino.getLocations() != null && destino.getLocations().getTelephonyLocation().size() != 0 && destino.getLocations().getTelephonyLocation().size() > i && destino.getLocations().getTelephonyLocation().get(i) != null && destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() != null && destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation() != null) {
					customTipo12TraficoDatosYLocDAO2.setCGI_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGlobalCellID() == null ? null : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGlobalCellID());
					if(destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation() != null &&  destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation() != null && destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates() != null) {
						customTipo12TraficoDatosYLocDAO2.setLATITUD_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLatitude() == null ? "" : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLatitude());
						customTipo12TraficoDatosYLocDAO2.setLONGITUD_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLongitude() == null ? ""	 : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLongitude());
					}
					if(destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() != null) {
						customTipo12TraficoDatosYLocDAO2.setDIRECCION_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getStreetName() == null ? "" : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getStreetName());
						customTipo12TraficoDatosYLocDAO2.setPROVINCIA_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getProvince() == null ? "" : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getProvince());
						customTipo12TraficoDatosYLocDAO2.setLOCALIDAD_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getCity() == null ? "" : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getCity());
					}
				}
			}
			lisDaos.add(customTipo12TraficoDatosYLocDAO2);
		}
	}
	/**
	 * Metodo que rellena la informacion de Origen.
	 * @param customTipo12TraficoDatosYLocDAO
	 * @param telePartyInformation
	 * @return
	 */
	private void fillOriginInformation(Tipo12TrafDatosYLocDAO customTipo12TraficoDatosYLocDAO, TelephonyPartyInformation telePartyInformation) {
		customTipo12TraficoDatosYLocDAO.setSENTIDO_ORIGEN(telePartyInformation.getPartyRole() == null ? "" : telePartyInformation.getPartyRole().value());
		customTipo12TraficoDatosYLocDAO.setLINEA_ORIGEN(telePartyInformation.getPartyNumber() == null ? "" : telePartyInformation.getPartyNumber());
		customTipo12TraficoDatosYLocDAO.setIMEI_ORIGEN(telePartyInformation.getIMEI() == null ? "" : telePartyInformation.getIMEI());
		customTipo12TraficoDatosYLocDAO.setIMSI_ORIGEN(telePartyInformation.getIMSI() == null ? "" : telePartyInformation.getIMSI());
	}
	/**
	 * Parte que todos los custom deben tener.
	 * @param customTipo12TraficoDatosYLocDAO
	 */
	private void fillCommonInformation(Tipo12TrafDatosYLocDAO customTipo12TraficoDatosYLocDAO) {
		//Parte comun
		//FIXME FCG pendiente pruebas version 2.2.0
		//customTipo12TraficoDatosYLocDAO2.setRECORD_NUMBER(resRecord.getRecordNumber()== null ? null : resRecord.getRecordNumber().toString());
		customTipo12TraficoDatosYLocDAO2.setRECORD_NUMBER(resRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(resRecord.getRecordNumber()) ) ));
		if(resRecord.getAdditionalInformation() != null) {
			customTipo12TraficoDatosYLocDAO.setADDITIONAL_CONTACT_INFO(resRecord.getAdditionalInformation().getContactInformation() == null ? "" : resRecord.getAdditionalInformation().getContactInformation());
			customTipo12TraficoDatosYLocDAO.setADDITIONAL_OTHER_INFO(resRecord.getAdditionalInformation().getOtherInformation() == null ? "" : resRecord.getAdditionalInformation().getOtherInformation());
		}
		if(resRecord.getRecordPayload() != null && resRecord.getRecordPayload().getTelephonyRecord() != null && resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage() != null ) {
			if(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime() != null) {
				customTipo12TraficoDatosYLocDAO.setFECHA_INICIO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime() == null ? "" : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime());
				customTipo12TraficoDatosYLocDAO.setFECHA_FIN(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getEndTime() == null ? "" : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getEndTime());
				customTipo12TraficoDatosYLocDAO.setDURACION(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getDurationTime() == null ? "" : String.valueOf(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getDurationTime()));
			}
		}
	}
	/**
	 * Metodo que rellena la informacion de Destino.
	 * @param customTipo12TraficoDatosYLocDAO
	 * @param telePartyInformation
	 * @return
	 */
	private void fillDestinationInformation(Tipo12TrafDatosYLocDAO customTipo12TraficoDatosYLocDAO, TelephonyPartyInformation telePartyInformation) {
		customTipo12TraficoDatosYLocDAO.setSENTIDO_DESTINO(telePartyInformation.getPartyRole() == null ? "" : telePartyInformation.getPartyRole().value());
		customTipo12TraficoDatosYLocDAO.setLINEA_DESTINO(telePartyInformation.getPartyNumber() == null ? "" : telePartyInformation.getPartyNumber());
		customTipo12TraficoDatosYLocDAO.setIMEI_DESTINO(telePartyInformation.getIMEI() == null ? "" : telePartyInformation.getIMEI());
		customTipo12TraficoDatosYLocDAO.setIMSI_DESTINO(telePartyInformation.getIMSI() == null ? "" : telePartyInformation.getIMSI());
	}
}