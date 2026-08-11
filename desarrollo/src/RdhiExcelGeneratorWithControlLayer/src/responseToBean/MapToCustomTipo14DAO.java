package responseToBean;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import excelGenerators.ExcelGeneratorUtilitiesMgr;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataHeader;
import generatedClasses.TelephonyPartyInformation;
import hibernateRspWithControlDaos.Tipo14TraficoAbonadosDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;

/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo14TraficoAbonadosDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo14DAO {
	private List<Tipo14TraficoAbonadosDAO> lisDaos;
	private ResponseRecord resRecord;
	private TelephonyPartyInformation origen , destino;

	private Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO;
	public List<Tipo14TraficoAbonadosDAO> mapDAOFromResponse(RetainedDataHeader xmlHeader,List<ResponseRecord> responseRecordList) {
		lisDaos = new ArrayList<Tipo14TraficoAbonadosDAO>();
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
					Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO = new Tipo14TraficoAbonadosDAO();
					try {
						fillCommonInformation(customTipo14TraficoAbonadosDAO);
						lisDaos.add(customTipo14TraficoAbonadosDAO);
					}catch(Exception e) {
						
					}
					continue;
				}
				if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() > 0){
					// Localizamos el indice del origen
					int iOrigin = ExcelGeneratorUtilitiesMgr.defineIndiceOrigen(responseRecord);
					// Añadimos el origen el primero
					TelephonyPartyInformation telephonyPartyInformation;
					if(iOrigin>=0){
						telephonyPartyInformation = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(iOrigin);
						fillTelephonyPartyInformation(telephonyPartyInformation,null);
						
						// Eliminamos el origen de la lista para recorrerla sin tenerlo en cuenta
						responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().remove(iOrigin);
					}
					// Bucle para recorrer todos los telefonos de destino
					for(int i = 0;i<responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size();i++){
						telephonyPartyInformation = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(i);
						fillTelephonyPartyInformation(null,telephonyPartyInformation);
					}
				}else{
					Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO = new Tipo14TraficoAbonadosDAO();
					fillCommonInformation(customTipo14TraficoAbonadosDAO);
					lisDaos.add(customTipo14TraficoAbonadosDAO);
				}
			}
		}
	}
	/**
	 * Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
	 * Identificaremos cual de los dos es el Origen y quien el Destino y a partir de ese punto construiremos elementos CustomTipo13TraficoBtsDAO.
	 * @param responseRecordList
	 */
	private void generateListDaoApproach2 (List<ResponseRecord> responseRecordList) {
		if(responseRecordList != null) {
			//Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
			for(ResponseRecord responseRecord : responseRecordList) {
				List<TelephonyPartyInformation> listaConOrigenYDestino;
				origen = null;destino = null;
				resRecord = responseRecord;
				try {
					//Comprobamos que tengamos telefonos, si no , rellenaremos la información "común".
					responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation();
				}catch(Exception ex) {
					customTipo14TraficoAbonadosDAO = new Tipo14TraficoAbonadosDAO();
					try {
						fillCommonInformation(customTipo14TraficoAbonadosDAO);
						lisDaos.add(customTipo14TraficoAbonadosDAO);
					}catch(Exception e) {
						
					}
					continue;
				}
				if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 0){
					customTipo14TraficoAbonadosDAO = new Tipo14TraficoAbonadosDAO();
					fillCommonInformation(customTipo14TraficoAbonadosDAO);
					lisDaos.add(customTipo14TraficoAbonadosDAO);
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
					
					if(telephonyPartyInformation1.getPartyRole()!= null) {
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
	 * Metodo que nos permite rellenar la información de origen y destino
	 * @param origen
	 * @param destino
	 */
	private void fillTelephonyPartyInformation(TelephonyPartyInformation origen, TelephonyPartyInformation destino ) {

		Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO = new Tipo14TraficoAbonadosDAO();
		fillCommonInformation(customTipo14TraficoAbonadosDAO);
		if(origen != null){
			fillOriginInformation(customTipo14TraficoAbonadosDAO, origen);
		}
		if(destino != null){
			fillDestinationInformation(customTipo14TraficoAbonadosDAO, destino);
		}
		lisDaos.add(customTipo14TraficoAbonadosDAO);

	}
	
	/**
	 * Metodo que nos permite rellenar las N localizaciones que hay
	 * @param customTipo14TraficoAbonadosDAO
	 * @param origen
	 * @param destino
	 * @param size
	 */
	private void fillLocationInformation(TelephonyPartyInformation origen, TelephonyPartyInformation destino , int size) {
		for(int i = 0 ; i < size ; i++) {
			Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO = new Tipo14TraficoAbonadosDAO();
			fillCommonInformation(customTipo14TraficoAbonadosDAO);
			if(origen != null){
				fillOriginInformation(customTipo14TraficoAbonadosDAO, origen);
			}
			if(destino != null){
				fillDestinationInformation(customTipo14TraficoAbonadosDAO, destino);
			}
			lisDaos.add(customTipo14TraficoAbonadosDAO);
		}
	}
	/**
	 * Metodo que rellena la informacion de Origen.
	 * @param customTipo14TraficoAbonadosDAO
	 * @param telePartyInformation
	 * @return
	 */
	private Tipo14TraficoAbonadosDAO fillOriginInformation(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO, TelephonyPartyInformation telePartyInformation) {
		customTipo14TraficoAbonadosDAO.setSENTIDO_ORIGEN(telePartyInformation.getPartyRole() == null ? null : telePartyInformation.getPartyRole().value());
		customTipo14TraficoAbonadosDAO.setNUMERO_ORIGEN(telePartyInformation.getPartyNumber() == null ? null : telePartyInformation.getPartyNumber());
		customTipo14TraficoAbonadosDAO.setIMEI_ORIGEN(telePartyInformation.getIMEI() == null ? null : telePartyInformation.getIMEI());
		customTipo14TraficoAbonadosDAO.setIMSI_ORIGEN(telePartyInformation.getIMSI() == null ? null : telePartyInformation.getIMSI());
		if(telePartyInformation.getNationalTelephonyPartyInformation() != null && telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification() != null && telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo() != null) {
			customTipo14TraficoAbonadosDAO.setNOMBRE_CLIENTE_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getFirstname() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getFirstname());
			customTipo14TraficoAbonadosDAO.setAPELLIDO_CLIENTE_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getSurname() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getSurname());
			customTipo14TraficoAbonadosDAO.setDIRECCION_CLIENTE_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress().getStreetName() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress().getStreetName());
			customTipo14TraficoAbonadosDAO.setTIPO_DOCUMENTO_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationType() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationType());
			customTipo14TraficoAbonadosDAO.setDOCUMENTO_ORIGEN(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber());
		}
		return customTipo14TraficoAbonadosDAO;
	}
	/**
	 * Parte que todos los custom deben tener.
	 * @param customTipo14TraficoAbonadosDAO
	 */
	private void fillCommonInformation(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO) {
		//Parte comun
		//FIXME FCG pendiente pruebas version 2.2.0
		//customTipo14TraficoAbonadosDAO.setRECORD_NUMBER(resRecord.getRecordNumber()== null ? "" : resRecord.getRecordNumber().toString());
		customTipo14TraficoAbonadosDAO.setRECORD_NUMBER(resRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(resRecord.getRecordNumber()) ) ));
		if(resRecord.getAdditionalInformation() != null) {
			customTipo14TraficoAbonadosDAO.setADDITIONAL_CONTACT_INFO(resRecord.getAdditionalInformation().getContactInformation() == null ? "" : resRecord.getAdditionalInformation().getContactInformation());
			customTipo14TraficoAbonadosDAO.setADDITIONAL_OTHER_INFO(resRecord.getAdditionalInformation().getOtherInformation() == null ? "" : resRecord.getAdditionalInformation().getOtherInformation());
		}
		if(resRecord.getRecordPayload().getTelephonyRecord()!= null &&resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage() != null ) {
			if(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime() != null) {
				customTipo14TraficoAbonadosDAO.setFECHA_INICIO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime());
				customTipo14TraficoAbonadosDAO.setFECHA_FIN(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getEndTime());
				customTipo14TraficoAbonadosDAO.setDURACION(String.valueOf(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getDurationTime()));
				
			}
			customTipo14TraficoAbonadosDAO.setTIPO_COMUNICACION_EVENTO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationType() == null ? null : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationType().value());
			customTipo14TraficoAbonadosDAO.setTIPO_SERVICIO_EVENTO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getBearerService() == null ? null : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getBearerService().value());
		}
	}
	/**
	 * Metodo que rellena la informacion de Destino. 
	 * @param customTipo14TraficoAbonadosDAO
	 * @param telePartyInformation
	 * @return
	 */
	private Tipo14TraficoAbonadosDAO fillDestinationInformation(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO, TelephonyPartyInformation telePartyInformation) {
		customTipo14TraficoAbonadosDAO.setSENTIDO_DESTINO(telePartyInformation.getPartyRole() == null ? null : telePartyInformation.getPartyRole().value());
		customTipo14TraficoAbonadosDAO.setNUMERO_DESTINO(telePartyInformation.getPartyNumber() == null ? null : telePartyInformation.getPartyNumber());
		customTipo14TraficoAbonadosDAO.setIMEI_DESTINO(telePartyInformation.getIMEI() == null ? null : telePartyInformation.getIMEI());
		customTipo14TraficoAbonadosDAO.setIMSI_DESTINO(telePartyInformation.getIMSI() == null ? null : telePartyInformation.getIMSI());
		if(telePartyInformation.getNationalTelephonyPartyInformation() != null 
				&& telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification() != null 
				&&  telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo() != null) {
			customTipo14TraficoAbonadosDAO.setNOMBRE_CLIENTE_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getFirstname() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getFirstname());
			customTipo14TraficoAbonadosDAO.setAPELLIDO_CLIENTE_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getSurname() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getName().getSurname());
			
			customTipo14TraficoAbonadosDAO.setDIRECCION_CLIENTE_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress() == null ||  telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress()== null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress().getStreetName() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getContactAddress().getAddress().getStreetName());
			customTipo14TraficoAbonadosDAO.setTIPO_DOCUMENTO_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationType() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationType());
			customTipo14TraficoAbonadosDAO.setDOCUMENTO_DESTINO(telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo() == null || telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber() == null ? null : telePartyInformation.getNationalTelephonyPartyInformation().getUserIdentification().getIndividualInfo().getAuthenticationInfo().getAuthenticationNumber());
		}
		return customTipo14TraficoAbonadosDAO;
	}
}
