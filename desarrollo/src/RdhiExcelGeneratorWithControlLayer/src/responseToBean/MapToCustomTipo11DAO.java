package responseToBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import excelGenerators.ExcelGeneratorUtilitiesMgr;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataHeader;
import generatedClasses.TelephonyPartyInformation;
import hibernateRspWithControlDaos.Tipo11TraficoDatosDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;

/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo11TraficoDatosDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo11DAO {

		private List<Tipo11TraficoDatosDAO> lisDaos;
		private ResponseRecord resRecord;

		public List<Tipo11TraficoDatosDAO> mapDAOFromResponse(RetainedDataHeader xmlHeader,List<ResponseRecord> responseRecordList) {
			lisDaos = new ArrayList<Tipo11TraficoDatosDAO>();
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
						Tipo11TraficoDatosDAO customTipo11TraficoDatosDAO = new Tipo11TraficoDatosDAO();
						try {
							fillCommonInformation(customTipo11TraficoDatosDAO);
							lisDaos.add(customTipo11TraficoDatosDAO);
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
						Tipo11TraficoDatosDAO customTipo11TraficoDatosDAO = new Tipo11TraficoDatosDAO();
						fillCommonInformation(customTipo11TraficoDatosDAO);
						lisDaos.add(customTipo11TraficoDatosDAO);
					}
				}
			}
		}
		/**
		 * Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
		 * Identificaremos cual de los dos es el Origen y quien el Destino y a partir de ese punto construiremos elementos Tipo11TraficoDatosDAO.
		 * @param responseRecordList
		 */
		private void generateListDaoApproach2 (List<ResponseRecord> responseRecordList) {
			//Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
			if(responseRecordList != null) {
				for(ResponseRecord responseRecord : responseRecordList) {
					Tipo11TraficoDatosDAO customTipo11TraficoDatosDAO = new Tipo11TraficoDatosDAO();
					List<TelephonyPartyInformation> listaConOrigenYDestino;
					resRecord = responseRecord;
					//Comprobamos que tengamos telefonos, si no , rellenaremos la información "común".
					try {
						responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation();
					}catch(Exception ex) {
						customTipo11TraficoDatosDAO = new Tipo11TraficoDatosDAO();
						try {
							fillCommonInformation(customTipo11TraficoDatosDAO);
							lisDaos.add(customTipo11TraficoDatosDAO);
						}catch(Exception e) {
							
						}
						continue;
					}
					
					//Se supone que los casos **normales** ( todos menos Vodafone) tendrán exclusivamente dos TelephonyPartyInformation. Pero por si nos vienen sólo uno habrá que tratarlos.
					fillCommonInformation(customTipo11TraficoDatosDAO);
					if (responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 2){
						listaConOrigenYDestino = ExcelGeneratorUtilitiesMgr.defineOrigenAndDestino(responseRecord);
						int size = Utiles.compareIntegers(listaConOrigenYDestino.get(0).getLocations() == null || listaConOrigenYDestino.get(0).getLocations().getTelephonyLocation() == null ? 0 : listaConOrigenYDestino.get(0).getLocations().getTelephonyLocation().size(), listaConOrigenYDestino.get(1).getLocations() == null || listaConOrigenYDestino.get(1).getLocations().getTelephonyLocation() == null ? 0 : listaConOrigenYDestino.get(1).getLocations().getTelephonyLocation().size());
						//Si el numero mayor de localizaciones es 0 tendremos que modificarlo a 1.
						size = (size == 0 ) ? 1 : size;
						fillOriginInformation(customTipo11TraficoDatosDAO, listaConOrigenYDestino.get(0));
						fillDestinationInformation(customTipo11TraficoDatosDAO, listaConOrigenYDestino.get(1));
					}
					//Caso en el que haya un sólo TelephonyPartyInformation
					if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 1) {
						TelephonyPartyInformation telephonyPartyInformation1 = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(0);
						
						if(telephonyPartyInformation1.getPartyRole() != null) {
							if(Arrays.asList(ExcelConstants.PARTYROLE_DESTINATION).contains(telephonyPartyInformation1.getPartyRole().value())) {
								fillDestinationInformation(customTipo11TraficoDatosDAO, telephonyPartyInformation1);
							}else{
								fillOriginInformation(customTipo11TraficoDatosDAO, telephonyPartyInformation1);
							}
						}else {
							//Cuando nos venga un TelephonyPartyInformation vacio lo insertaremos en el Origen.
							fillOriginInformation(customTipo11TraficoDatosDAO,telephonyPartyInformation1);
						}
					}
				lisDaos.add(customTipo11TraficoDatosDAO);
				}
			}
		}
		/**
		 * Metodo que nos permite rellenar la información de origen y destino
		 * @param origen
		 * @param destino
		 */
		private void fillTelephonyPartyInformation(TelephonyPartyInformation origen, TelephonyPartyInformation destino ) {

			Tipo11TraficoDatosDAO customTipo11TraficoDatosDAO = new Tipo11TraficoDatosDAO();
			fillCommonInformation(customTipo11TraficoDatosDAO);
			if(origen != null){
				fillOriginInformation(customTipo11TraficoDatosDAO, origen);
			}
			if(destino != null){
				fillDestinationInformation(customTipo11TraficoDatosDAO, destino);
			}
			lisDaos.add(customTipo11TraficoDatosDAO);

		}
		/**
		 * Metodo que rellena la informacion de Origen.
		 * @param customTipo11TraficoDatosDAO
		 * @param telePartyInformation
		 * @return
		 */
		private Tipo11TraficoDatosDAO fillOriginInformation(Tipo11TraficoDatosDAO customTipo11TraficoDatosDAO, TelephonyPartyInformation telePartyInformation) {
			customTipo11TraficoDatosDAO.setSENTIDO_ORIGEN(telePartyInformation.getPartyRole() == null ? null : telePartyInformation.getPartyRole().value());
			customTipo11TraficoDatosDAO.setLINEA_ORIGEN(telePartyInformation.getPartyNumber() == null ? null : telePartyInformation.getPartyNumber());
			customTipo11TraficoDatosDAO.setIMEI_ORIGEN(telePartyInformation.getIMEI() == null ? null : telePartyInformation.getIMEI());
			customTipo11TraficoDatosDAO.setIMSI_ORIGEN(telePartyInformation.getIMSI() == null ? null : telePartyInformation.getIMSI());
			return customTipo11TraficoDatosDAO;
		}
		/**
		 * Parte que todos los custom deben tener.
		 * @param customTipo11TraficoDatosDAO
		 */
		private void fillCommonInformation(Tipo11TraficoDatosDAO customTipo11TraficoDatosDAO) {
			//Anadimos la infomacion 
			if(resRecord.getAdditionalInformation() != null) {
				customTipo11TraficoDatosDAO.setADDITIONAL_CONTACT_INFO(resRecord.getAdditionalInformation().getContactInformation() == null ? "" : resRecord.getAdditionalInformation().getContactInformation());
				customTipo11TraficoDatosDAO.setADDITIONAL_OTHER_INFO(resRecord.getAdditionalInformation().getOtherInformation() == null ? "" : resRecord.getAdditionalInformation().getOtherInformation());
    		}
			//FIXME FCG pendiente pruebas version 2.2.0
			//customTipo11TraficoDatosDAO.setRECORD_NUMBER(resRecord.getRecordNumber() == null ? "" : resRecord.getRecordNumber().toString());
			customTipo11TraficoDatosDAO.setRECORD_NUMBER(resRecord.getRecordNumber() == null ?  0 : Integer.valueOf( (String.valueOf(resRecord.getRecordNumber()) ) ));
			//Parte comun
			if(resRecord.getRecordPayload() != null 
					&& resRecord.getRecordPayload().getTelephonyRecord() != null
					&& resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage() != null) {
				if(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime() != null) {
					customTipo11TraficoDatosDAO.setFECHA_INICIO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime() == null ? "" : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime());
					customTipo11TraficoDatosDAO.setFECHA_FIN(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getEndTime() == null ? "" : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getEndTime());
					customTipo11TraficoDatosDAO.setDURACION(String.valueOf(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getDurationTime() == null ? "" : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getDurationTime()));
				}
			}
		}
		/**
		 * Metodo que rellena la informacion de Destino.
		 * @param customTipo11TraficoDatosDAO
		 * @param telePartyInformation
		 * @return
		 */
		private Tipo11TraficoDatosDAO fillDestinationInformation(Tipo11TraficoDatosDAO customTipo11TraficoDatosDAO, TelephonyPartyInformation telePartyInformation) {
			customTipo11TraficoDatosDAO.setSENTIDO_DESTINO(telePartyInformation.getPartyRole() == null ? null : telePartyInformation.getPartyRole().value());
			customTipo11TraficoDatosDAO.setLINEA_DESTINO(telePartyInformation.getPartyNumber() == null ? null : telePartyInformation.getPartyNumber());
			customTipo11TraficoDatosDAO.setIMEI_DESTINO(telePartyInformation.getIMEI() == null ? null : telePartyInformation.getIMEI());
			customTipo11TraficoDatosDAO.setIMSI_DESTINO(telePartyInformation.getIMSI() == null ? null : telePartyInformation.getIMSI());
			return customTipo11TraficoDatosDAO;
		}
	}