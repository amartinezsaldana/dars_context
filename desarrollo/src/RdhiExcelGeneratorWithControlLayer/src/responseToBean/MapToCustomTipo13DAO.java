package responseToBean;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import excelGenerators.ExcelGeneratorUtilitiesMgr;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataHeader;
import generatedClasses.TelephonyPartyInformation;
import hibernateRspWithControlDaos.Tipo13TraficoBtsDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo13TraficoBtsDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo13DAO {
	private List<Tipo13TraficoBtsDAO> lisDaos;
	private ResponseRecord resRecord;
	private Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO;
	private TelephonyPartyInformation origen , destino;

	public List<Tipo13TraficoBtsDAO> mapDAOFromResponse(RetainedDataHeader xmlHeader,List<ResponseRecord> responseRecordList) {
		lisDaos = new ArrayList<Tipo13TraficoBtsDAO>();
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
					Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO = new Tipo13TraficoBtsDAO();
					try {
						fillCommonInformation(customTipo13TraficoBtsDAO);
						lisDaos.add(customTipo13TraficoBtsDAO);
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
					Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO = new Tipo13TraficoBtsDAO();
					fillCommonInformation(customTipo13TraficoBtsDAO);
					lisDaos.add(customTipo13TraficoBtsDAO);
				}
			}
		}
	}
	/**
	 * Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
	 * Identificaremos cual de los dos es el Origen y quien el Destino y a partir de ese punto construiremos elementos Tipo13TraficoBtsDAO.
	 * @param responseRecordList
	 */
	private void generateListDaoApproach2 (List<ResponseRecord> responseRecordList) {
		if(responseRecordList != null) {
			//Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
			for(ResponseRecord responseRecord : responseRecordList) {
				List<TelephonyPartyInformation> listaConOrigenYDestino;
				origen = null;destino = null;
				resRecord = responseRecord;
				//Comprobamos que tengamos telefonos, si no , rellenaremos la información "común".
				try {
					responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation();
				}catch(Exception ex) {
					customTipo13TraficoBtsDAO = new Tipo13TraficoBtsDAO();
					try {
						fillCommonInformation(customTipo13TraficoBtsDAO);
						lisDaos.add(customTipo13TraficoBtsDAO);
					}catch(Exception e) {
						
					}
					continue;
				}
				if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 0){
					Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO = new Tipo13TraficoBtsDAO();
					fillCommonInformation(customTipo13TraficoBtsDAO);
					lisDaos.add(customTipo13TraficoBtsDAO);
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
	 * Metodo que nos permite rellenar las N localizaciones que hay
	 * @param customTipo13TraficoBtsDAO
	 * @param origen
	 * @param destino
	 * @param size
	 */
	private void fillLocationInformation(TelephonyPartyInformation origen, TelephonyPartyInformation destino , int size) {
		for(int i = 0 ; i < size ; i++) {
			Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO2 = new Tipo13TraficoBtsDAO();
			fillCommonInformation(customTipo13TraficoBtsDAO2);
			if(origen != null){
				fillOriginInformation(customTipo13TraficoBtsDAO2, origen);
				if(origen.getLocations() != null && origen.getLocations().getTelephonyLocation() != null && origen.getLocations().getTelephonyLocation().size() > i && origen.getLocations().getTelephonyLocation().get(i) != null && origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() != null && origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation() != null) {
					customTipo13TraficoBtsDAO2.setCGI_ORIGEN( origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGlobalCellID() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGlobalCellID());
					if(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation() != null && origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates() != null){
						customTipo13TraficoBtsDAO2.setLATITUD_CELDA_ORIGEN(  origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLatitude() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLatitude());
						customTipo13TraficoBtsDAO2.setLONGITUD_CELDA_ORIGEN( origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLongitude() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLongitude());
					}
					if(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() != null) {
						customTipo13TraficoBtsDAO2.setDIRECCION_CELDA_ORIGEN(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getStreetName() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getStreetName());
						customTipo13TraficoBtsDAO2.setPROVINCIA_CELDA_ORIGEN(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getProvince() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getProvince());
						customTipo13TraficoBtsDAO2.setLOCALIDAD_CELDA_ORIGEN(origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getCity() == null ? null : origen.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getCity());
					}
				}
			}
			if(destino != null){
				fillDestinationInformation(customTipo13TraficoBtsDAO2, destino);
				if(destino.getLocations() != null && destino.getLocations().getTelephonyLocation() != null && destino.getLocations().getTelephonyLocation().size() > i && destino.getLocations().getTelephonyLocation().get(i) != null && destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() != null && destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation() != null) {
					customTipo13TraficoBtsDAO2.setCGI_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGlobalCellID() == null ? null : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGlobalCellID());
					if(destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation() != null 
							&& destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates() != null){
						customTipo13TraficoBtsDAO2.setLATITUD_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLatitude() == null ? null : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLatitude());
						customTipo13TraficoBtsDAO2.setLONGITUD_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLongitude() == null ? null : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getGsmLocation().getGeoCoordinates().getLongitude());
					}
					if(destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() != null) {
						customTipo13TraficoBtsDAO2.setDIRECCION_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getStreetName() == null ? null : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getStreetName());
						customTipo13TraficoBtsDAO2.setPROVINCIA_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getProvince() == null ? null : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getProvince());
						customTipo13TraficoBtsDAO2.setLOCALIDAD_CELDA_DESTINO(destino.getLocations().getTelephonyLocation().get(i) == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation() == null || destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getCity() == null ? null : destino.getLocations().getTelephonyLocation().get(i).getNationalTelephonyLocation().getNationalLocation().getPostalLocation().getCity());
					}
				}
			}
			lisDaos.add(customTipo13TraficoBtsDAO2);
		}
	}
	/**
	 * Metodo que rellena la informacion de Origen.
	 * @param customTipo13TraficoBtsDAO
	 * @param telePartyInformation
	 * @return
	 */
	private Tipo13TraficoBtsDAO fillOriginInformation(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO, TelephonyPartyInformation telePartyInformation) {
		customTipo13TraficoBtsDAO.setSENTIDO_ORIGEN(telePartyInformation.getPartyRole() == null ? null : telePartyInformation.getPartyRole().value());
		customTipo13TraficoBtsDAO.setNUMERO_ORIGEN(telePartyInformation.getPartyNumber() == null ? null : telePartyInformation.getPartyNumber());
		customTipo13TraficoBtsDAO.setIMEI_ORIGEN(telePartyInformation.getIMEI() == null ? null : telePartyInformation.getIMEI());
		customTipo13TraficoBtsDAO.setIMSI_ORIGEN(telePartyInformation.getIMSI() == null ? null : telePartyInformation.getIMSI());
		if(telePartyInformation.getNationalTelephonyPartyInformation() != null && telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification() != null && telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo() != null) {
			customTipo13TraficoBtsDAO.setNOMBRE_CLIENTE_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getFirstname() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getFirstname());
			customTipo13TraficoBtsDAO.setAPELLIDO_CLIENTE_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getSurname() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getSurname());
			if(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress() != null && telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress() != null){
				customTipo13TraficoBtsDAO.setDIRECCION_CLIENTE_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress().getStreetName() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress().getStreetName());
				customTipo13TraficoBtsDAO.setTIPO_DOCUMENTO_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationType() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationType());
			}
			customTipo13TraficoBtsDAO.setDOCUMENTO_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber());
		}
		return customTipo13TraficoBtsDAO;
	}
	/**
	 * Parte que todos los custom deben tener.
	 * @param customTipo13TraficoBtsDAO
	 */
	private void fillCommonInformation(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO) {
		//FIXME FCG pendiente pruebas version 2.2.0
		//customTipo13TraficoBtsDAO.setRECORD_NUMBER(resRecord.getRecordNumber()== null ? "" : resRecord.getRecordNumber().toString());
		customTipo13TraficoBtsDAO.setRECORD_NUMBER(resRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(resRecord.getRecordNumber()) ) ));
		if(resRecord.getAdditionalInformation() != null) {
			customTipo13TraficoBtsDAO.setADDITIONAL_CONTACT_INFO(resRecord.getAdditionalInformation().getContactInformation() == null ? "" : resRecord.getAdditionalInformation().getContactInformation());
			customTipo13TraficoBtsDAO.setADDITIONAL_OTHER_INFO(resRecord.getAdditionalInformation().getOtherInformation() == null ? "" : resRecord.getAdditionalInformation().getOtherInformation());
		}
		//Parte comun
		if(resRecord.getRecordPayload().getTelephonyRecord() != null && resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage() != null ) {
			if(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime() != null) {
				customTipo13TraficoBtsDAO.setFECHA_INICIO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime());
				customTipo13TraficoBtsDAO.setFECHA_FIN(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getEndTime());
				customTipo13TraficoBtsDAO.setDURACION(String.valueOf(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getDurationTime()));
				
			}
			customTipo13TraficoBtsDAO.setTIPO_COMUNICACION_EVENTO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationType() == null ? null : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationType().value());
			customTipo13TraficoBtsDAO.setTIPO_SERVICIO_EVENTO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getBearerService() == null ? null : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getBearerService().value());
		}
	}
	/**
	 * Metodo que rellena la informacion de Destino.
	 * @param customTipo13TraficoBtsDAO
	 * @param telePartyInformation
	 * @return
	 */
	private Tipo13TraficoBtsDAO fillDestinationInformation(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO, TelephonyPartyInformation telePartyInformation) {
		customTipo13TraficoBtsDAO.setSENTIDO_DESTINO(telePartyInformation.getPartyRole() == null ? null : telePartyInformation.getPartyRole().value());
		customTipo13TraficoBtsDAO.setNUMERO_DESTINO(telePartyInformation.getPartyNumber() == null ? null : telePartyInformation.getPartyNumber());
		customTipo13TraficoBtsDAO.setIMEI_DESTINO(telePartyInformation.getIMEI() == null ? null : telePartyInformation.getIMEI());
		customTipo13TraficoBtsDAO.setIMSI_DESTINO(telePartyInformation.getIMSI() == null ? null : telePartyInformation.getIMSI());
		if(telePartyInformation.getNationalTelephonyPartyInformation() != null &&  telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification() != null &&  telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo() != null) {
			customTipo13TraficoBtsDAO.setNOMBRE_CLIENTE_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getFirstname() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getFirstname());
			customTipo13TraficoBtsDAO.setAPELLIDO_CLIENTE_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getSurname() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getSurname());
			customTipo13TraficoBtsDAO.setDIRECCION_CLIENTE_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress().getStreetName() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress().getStreetName());
			customTipo13TraficoBtsDAO.setTIPO_DOCUMENTO_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationType() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationType());
			customTipo13TraficoBtsDAO.setDOCUMENTO_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber());
		}
		return customTipo13TraficoBtsDAO;
	}
}
