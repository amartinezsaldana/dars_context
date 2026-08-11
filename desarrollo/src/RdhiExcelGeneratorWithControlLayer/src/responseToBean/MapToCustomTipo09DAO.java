package responseToBean;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import excelGenerators.ExcelGeneratorUtilitiesMgr;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataHeader;
import generatedClasses.TelephonyPartyInformation;
import hibernateRspWithControlDaos.Tipo09TraficoDAO;
import utilities.constants.ExcelConstants;
/**
 * Clase que mapea una lista de ResponseRecord a una lisTipo09TraficoDAOicoDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo09DAO {
	private List<Tipo09TraficoDAO> lisDaos;
	private ResponseRecord resRecord;

	public List<Tipo09TraficoDAO> mapDAOFromResponse(RetainedDataHeader xmlHeader,List<ResponseRecord> responseRecordList) {
		lisDaos = new ArrayList<Tipo09TraficoDAO>();
		if(xmlHeader.getCSPID() != null) {
			//Según el CSP_ID haremos un tratamiento diferente a los datos que recibamos del Unmarshall, esto es debido a que según el tipo de Approach,
			//podremos tener dos teléfonos o más ( también puede darse el caso de no tener ninguno o tener sólo uno).
			//En un caso normal en el APPROACH 1 recibiremos todos los elementos de una misma comunicacion ( llamada), en un mismo Record y en diferentes TelephonyPartyInformation.
			//En un caso normal en el APPROACH 2 recibiremos  todos los elementos de una misma comunicacion (llamada)  en varios Records y  cada Record 
			//contendrá dos TelephonyPartyInformation (Origen y Destino).
			if(ExcelConstants.CSP_VOD.equals(xmlHeader.getCSPID())) {
				//Implementación para el caso de Vodafone, nos pueden llegar múltiples TelephonyPartyInformation en un mismo Record.
				generateListDaoApproach1(responseRecordList);
			}else {
				//Implementación para los demás casos que no sean Vodafone ( es decir con sólo dos elementos por Record, un Origen y un Destino).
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
					Tipo09TraficoDAO customTipo09TraficoDAO = new Tipo09TraficoDAO();
					try {
						fillCommonInformation(customTipo09TraficoDAO);
						lisDaos.add(customTipo09TraficoDAO);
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
					Tipo09TraficoDAO customTipo09TraficoDAO = new Tipo09TraficoDAO();
					fillCommonInformation(customTipo09TraficoDAO);
					lisDaos.add(customTipo09TraficoDAO);
				}
			}
		}
	}
	/**
	 * Todos los casos que no son el de Vodafone. Tendrán una pareja de TelephonyPartyInformation dentro de un ResponseRecord.
	 * Identificaremos cual de los dos es el Origen y quien el Destino y a partir de ese punto construiremos elementos Tipo09TraficoDAO.
	 * @param responseRecordList
	 */
	private void generateListDaoApproach2 (List<ResponseRecord> responseRecordList) {
		if(responseRecordList != null) {
			for(ResponseRecord responseRecord : responseRecordList) {
				Tipo09TraficoDAO customTipo09TraficoDAO = new Tipo09TraficoDAO();
				
				List<TelephonyPartyInformation> listaConOrigenYDestino;
				resRecord = responseRecord;
				//Comprobamos que tengamos telefonos, si no , rellenaremos la información "común".
				try {
					responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation();
				}catch(Exception ex) {
					customTipo09TraficoDAO = new Tipo09TraficoDAO();
					try {
						fillCommonInformation(customTipo09TraficoDAO);
						lisDaos.add(customTipo09TraficoDAO);
					}catch(Exception e) {
						
					}
					continue;
				}
				
				//Se supone que los casos **normales** ( todos menos Vodafone) tendrán exclusivamente dos TelephonyPartyInformation. Pero por si nos vienen sólo uno habrá que tratarlos.
				fillCommonInformation(customTipo09TraficoDAO);				
				if (responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 2){
					//Ordenación de los diferentes teléfonos, el primero será el origen.
					listaConOrigenYDestino = ExcelGeneratorUtilitiesMgr.defineOrigenAndDestino(responseRecord);
					//Una vez que sabemos que el que viene en la posición 0 es el Origen y el de la posición 1 es el Destino, rellenaremos la información.
					fillOriginInformation(customTipo09TraficoDAO, listaConOrigenYDestino.get(0));
					fillDestinationInformation(customTipo09TraficoDAO, listaConOrigenYDestino.get(1));
				}
				//Caso en el que haya un sólo TelephonyPartyInformation
				if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size() == 1) {
					TelephonyPartyInformation telephonyPartyInformation1 = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(0);
					//Definimos si es origen o destino.
					if(telephonyPartyInformation1.getPartyRole() != null) {
							//Al ser un único elemento y ser Destino, lo pintaremos en esas columnas.
						if(Arrays.asList(ExcelConstants.PARTYROLE_DESTINATION).contains(telephonyPartyInformation1.getPartyRole().value())) {
							fillDestinationInformation(customTipo09TraficoDAO, telephonyPartyInformation1);
						}else{
							//Como es un único elemento y no es destination... será Origen ( hecho así para colocar primero el Roaming).
							fillOriginInformation(customTipo09TraficoDAO, telephonyPartyInformation1);
						}
					}else {
						//Cuando nos venga un TelephonyPartyInformation vacio lo insertaremos en el Origen.
						fillOriginInformation(customTipo09TraficoDAO,telephonyPartyInformation1);
					}
				}
				lisDaos.add(customTipo09TraficoDAO);
				}
		}
	}
	/**
	 * Metodo que nos permite rellenar la información de origen y destino
	 * @param origen
	 * @param destino
	 */
	private void fillTelephonyPartyInformation(TelephonyPartyInformation origen, TelephonyPartyInformation destino ) {

		Tipo09TraficoDAO customTipo09TraficoDAO = new Tipo09TraficoDAO();
		fillCommonInformation(customTipo09TraficoDAO);
		if(origen != null){
			fillOriginInformation(customTipo09TraficoDAO, origen);
		}
		if(destino != null){
			fillDestinationInformation(customTipo09TraficoDAO, destino);
		}
		lisDaos.add(customTipo09TraficoDAO);

	}
	/**
	 * Metodo que rellena la informacion de Origen.
	 * @param customTipo09TraficoDAO
	 * @param telePartyInformation
	 * @return
	 */
	private Tipo09TraficoDAO fillOriginInformation(Tipo09TraficoDAO customTipo09TraficoDAO, TelephonyPartyInformation telePartyInformation) {
		customTipo09TraficoDAO.setSENTIDO_ORIGEN(telePartyInformation.getPartyRole() == null ? "" : telePartyInformation.getPartyRole().value());
		customTipo09TraficoDAO.setNUMERO_ORIGEN(telePartyInformation.getPartyNumber() == null ? null : telePartyInformation.getPartyNumber());
		customTipo09TraficoDAO.setIMEI_ORIGEN(telePartyInformation.getIMEI() == null ? null : telePartyInformation.getIMEI());
		customTipo09TraficoDAO.setIMSI_ORIGEN(telePartyInformation.getIMSI() == null ? null : telePartyInformation.getIMSI());
		return customTipo09TraficoDAO;
	}
	/**
	 * Parte que todos los custom deben tener.
	 * @param customTipo09TraficoDAO
	 */
	private void fillCommonInformation(Tipo09TraficoDAO customTipo09TraficoDAO) {
		//Parte comun
		//FIXME FCG pendiente pruebas version 2.2.0
		//customTipo09TraficoDAO.setRECORD_NUMBER(resRecord.getRecordNumber() == null ? "" : resRecord.getRecordNumber().toString());
		customTipo09TraficoDAO.setRECORD_NUMBER(resRecord.getRecordNumber() == null ? 0 : Integer.valueOf( (String.valueOf(resRecord.getRecordNumber()) ) ));
		if(resRecord.getAdditionalInformation() != null) {
			customTipo09TraficoDAO.setADDITIONAL_CONTACT_INFO(resRecord.getAdditionalInformation().getContactInformation() == null ? "" : resRecord.getAdditionalInformation().getContactInformation());
			customTipo09TraficoDAO.setADDITIONAL_OTHER_INFO(resRecord.getAdditionalInformation().getOtherInformation() == null ? "" : resRecord.getAdditionalInformation().getOtherInformation());
		}
		if((resRecord.getRecordPayload() != null ) &&(resRecord.getRecordPayload().getTelephonyRecord() != null ) && (resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage() != null )) {
				if(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime() != null) {
					customTipo09TraficoDAO.setFECHA_INICIO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getStartTime());
					customTipo09TraficoDAO.setFECHA_FIN(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getEndTime());
					customTipo09TraficoDAO.setDURACION(String.valueOf(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationTime().getDurationTime()));
				}
				customTipo09TraficoDAO.setTIPO_COMUNICACION_EVENTO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationType() == null ? null : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getCommunicationType().value());
				customTipo09TraficoDAO.setTIPO_SERVICIO_EVENTO(resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getBearerService() == null ? null : resRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getBearerService().value());
			}
		}
	/**
	 * Metodo que rellena la informacion de Destino.
	 * @param customTipo09TraficoDAO
	 * @param telePartyInformation
	 * @return
	 */
	private Tipo09TraficoDAO fillDestinationInformation(Tipo09TraficoDAO customTipo09TraficoDAO, TelephonyPartyInformation telePartyInformation) {
		customTipo09TraficoDAO.setSENTIDO_DESTINO(telePartyInformation.getPartyRole() == null ? "" : telePartyInformation.getPartyRole().value());
		customTipo09TraficoDAO.setNUMERO_DESTINO(telePartyInformation.getPartyNumber() == null ? null : telePartyInformation.getPartyNumber());
		customTipo09TraficoDAO.setIMEI_DESTINO(telePartyInformation.getIMEI() == null ? null : telePartyInformation.getIMEI());
		customTipo09TraficoDAO.setIMSI_DESTINO(telePartyInformation.getIMSI() == null ? null : telePartyInformation.getIMSI());
		return customTipo09TraficoDAO;
	}
}
