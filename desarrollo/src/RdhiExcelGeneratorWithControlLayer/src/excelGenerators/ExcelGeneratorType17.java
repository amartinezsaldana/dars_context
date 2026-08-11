package excelGenerators;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo17InfoIpYPuertosDAO;
import responseToBean.MapToCustomTipo17DAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 17.
 * @author DARS
 *
 */
public class ExcelGeneratorType17 extends AbstractMgr{
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	//Contador para el numero de recordNumber.
	private int ruferCounter = 2;
	int numNAAssignedAddress = 0;
	int currentCol = 0;
	int numIPAddress = 0;
	HSSFRow filaNueva ;
	private LinkedHashMap<String,String> TYPE_17_HEADERS,TYPE_17_MULTIPLICITY_B,TYPE_17_MULTIPLICITY_A;

	LinkedHashMap<Integer,Integer> mapNAAssignedAddressEnResponseRecord = new LinkedHashMap<Integer,Integer>();
	LinkedHashMap<Integer,Integer> mapIPAddressEnNAAssignedAddress = new LinkedHashMap<Integer,Integer>();

	public HSSFWorkbook generateExcelFromListDaos(List<Tipo17InfoIpYPuertosDAO> listadoDAOs) throws RdhiDAOException, RdhiManagerException {
		ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
		
		// Creamos columnas con los valores a devolver en cada record
		HSSFRow row0 = spreadSheet.createRow(2);
		
		// **********************************************************************************
		// Creacion de mapas para ser utilizados como referencia de los nombres de los campos
		// **********************************************************************************
				
		buildHeaderConstants();
		// *****************************************************************
		// Primero contamos las multiplicidades que vamos a tener
		// *****************************************************************

		//Contador para saber en que NAAssignedAddress nos encontramos
		int NAAssignedAddressCounter= 0;
		

		// Como en el bucle comprobaremos con el elemento anterior, la primera iteracion se insertará siempre sin comparación.
		// Se saca fuera del bucle para que no se comprueba siempre si i==0
		if(listadoDAOs.size() > 0){
			// Si tiene algún campo de los que se repiten
			//if(listadoDAOs.get(0).getRECORD_NUMBER() != null && (listadoDAOs.get(0).getIPV4() != "" || listadoDAOs.get(0).getIPV6() != "" || listadoDAOs.get(0).getIPV6_CON_RANGO() != "" || listadoDAOs.get(0).getRANGO_IPV6() != "" || listadoDAOs.get(0).getPUERTO_ASIGNADO() != "" || listadoDAOs.get(0).getFECHA_INICIO_ASIGN_PUERTO() != "" || listadoDAOs.get(0).getFECHA_FIN_ASIGN_PUERTO() != "" )) {
			if(listadoDAOs.get(0).getRECORD_NUMBER() != 0 && (listadoDAOs.get(0).getIPV4() != "" || listadoDAOs.get(0).getIPV6() != "" || listadoDAOs.get(0).getIPV6_CON_RANGO() != "" || listadoDAOs.get(0).getRANGO_IPV6() != "" || listadoDAOs.get(0).getPUERTO_ASIGNADO() != "" || listadoDAOs.get(0).getFECHA_INICIO_ASIGN_PUERTO() != "" || listadoDAOs.get(0).getFECHA_FIN_ASIGN_PUERTO() != "" )) {
				// Si tienen IPAddress , deberán tener tambien NAAssignedAddress
				if(listadoDAOs.get(0).getIPV4() != "" || listadoDAOs.get(0).getIPV6() != ""){
					//putNAAssignedAddressEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 1);
					putNAAssignedAddressEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					numIPAddress=1;
					putIPAddressEnNAAssignedAddress(NAAssignedAddressCounter, numIPAddress);

				// Si no tienen IPAddress
				}else{
					//putNAAssignedAddressEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 1);
					putNAAssignedAddressEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					putIPAddressEnNAAssignedAddress(NAAssignedAddressCounter, numIPAddress);

				}
			// Si no tienen ninguno de los campos del NAAssignedAddress 
			//}else if(listadoDAOs.get(0).getRECORD_NUMBER() != null){
			}else if(listadoDAOs.get(0).getRECORD_NUMBER() != 0){
				//putNAAssignedAddressEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 0);
				putNAAssignedAddressEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putIPAddressEnNAAssignedAddress(NAAssignedAddressCounter, numIPAddress);
			}
		}

		// Una vez tenemos el primero, recorremos la lista completa para contar 
		// los valores necesarios, e ir comparandolos con el anterior
		for(int i = 1 ; i < listadoDAOs.size(); i++) {
			//if(listadoDAOs.get(i).getRECORD_NUMBER() != null){
			if(listadoDAOs.get(i).getRECORD_NUMBER() != 0){
				//int iRecordNumber = Integer.parseInt(listadoDAOs.get(i).getRECORD_NUMBER());
				int iRecordNumber = listadoDAOs.get(i).getRECORD_NUMBER();

				// Todavía no hemos cambiado de Response record
				if(listadoDAOs.get(i).getRECORD_NUMBER() == listadoDAOs.get(i-1).getRECORD_NUMBER()){
					// Todavía no hemos cambiado de NAAssignedAddress
					if((listadoDAOs.get(i).getIPV6_CON_RANGO()).equals(listadoDAOs.get(i-1).getIPV6_CON_RANGO()) && (listadoDAOs.get(i).getRANGO_IPV6()).equals(listadoDAOs.get(i-1).getRANGO_IPV6()) && (listadoDAOs.get(i).getPUERTO_ASIGNADO()).equals(listadoDAOs.get(i-1).getPUERTO_ASIGNADO()) && (listadoDAOs.get(i).getFECHA_INICIO_ASIGN_PUERTO()).equals(listadoDAOs.get(i-1).getFECHA_INICIO_ASIGN_PUERTO()) && (listadoDAOs.get(i).getFECHA_FIN_ASIGN_PUERTO()).equals(listadoDAOs.get(i-1).getFECHA_FIN_ASIGN_PUERTO())){
						// Si tenemos información de alguna IPAddress aumentamos el número 
						// de IPAddress correspondientes alNAAssignedAddress actual
						if(!(listadoDAOs.get(i).getIPV4()).equals("") || !(listadoDAOs.get(i).getIPV6()).equals("")){
							putIPAddressEnNAAssignedAddress(NAAssignedAddressCounter, ++numIPAddress);
						}
					// Hemos cambiado de NAAssignedAddress
					}else{
						NAAssignedAddressCounter++;
						numIPAddress=0;

						putIPAddressEnNAAssignedAddress(NAAssignedAddressCounter, numIPAddress);
						putNAAssignedAddressEnResponseRecord(iRecordNumber, mapNAAssignedAddressEnResponseRecord.get(iRecordNumber) + 1);

						// Si tienen IPAddress
						if(!(listadoDAOs.get(i).getIPV4()).equals("") || !(listadoDAOs.get(i).getIPV6()).equals("")){
							putIPAddressEnNAAssignedAddress(NAAssignedAddressCounter,++numIPAddress);
						}

					}
				// Hemos cambiado de Response Record
				}else{
					NAAssignedAddressCounter = 0;
					numIPAddress = 0;

					putIPAddressEnNAAssignedAddress(NAAssignedAddressCounter, numIPAddress);
					putNAAssignedAddressEnResponseRecord(iRecordNumber, 0);

					// Si tienen IPAddress , deberán tener tambien NAAssignedAddress
					if(!(listadoDAOs.get(i).getIPV4()).equals("") || !(listadoDAOs.get(i).getIPV6()).equals("")){
						putNAAssignedAddressEnResponseRecord(iRecordNumber, mapNAAssignedAddressEnResponseRecord.get(iRecordNumber) + 1);
						putIPAddressEnNAAssignedAddress(NAAssignedAddressCounter, ++numIPAddress);

					// Si no tienen IPAddress contamos un  NAAssignedAddress
					}else{
						putNAAssignedAddressEnResponseRecord(iRecordNumber, mapNAAssignedAddressEnResponseRecord.get(iRecordNumber) + 1);

					}
				}
			}
		}                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             
                                                                    
		// *****************************************************************
		// Cuando ya tenemos el numero de columnas que tendrémos, escribimos las cabeceras
		// *****************************************************************

		// Escribimos la cabecera común
		for(String headerValue : TYPE_17_HEADERS.keySet()){
			ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_17_HEADERS.get(headerValue),spreadSheet);
		}

		
		int max_count_NAAssignedAddress = 0 ;
	   	if(mapNAAssignedAddressEnResponseRecord.values().size() > 0) {
	   		max_count_NAAssignedAddress = Collections.max(mapNAAssignedAddressEnResponseRecord.values());
	   	}
	   	if(max_count_NAAssignedAddress==0){
	   		
	   		for(String headerValue : TYPE_17_MULTIPLICITY_B.keySet()){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_17_MULTIPLICITY_B.get(headerValue),spreadSheet);
			}
	   		
	   		for(String headerValue : TYPE_17_MULTIPLICITY_A.keySet()){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_17_MULTIPLICITY_A.get(headerValue),spreadSheet);
			}
	   	}else{
			for(int i = 0; i < max_count_NAAssignedAddress; i++){
				mapIPAddressEnNAAssignedAddress.put(i,mapIPAddressEnNAAssignedAddress.get(i) == 0 ? 1 : mapIPAddressEnNAAssignedAddress.get(i));
				if(mapIPAddressEnNAAssignedAddress.get(i)<=1){
					
			   		// Escribimos la cabecera para cada ip/s que vengan dentro de un NAAssignedAddress
			   		for(String headerValue : TYPE_17_MULTIPLICITY_B.keySet()){
						ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_17_MULTIPLICITY_B.get(headerValue)+" "+(i+1),spreadSheet);
					}
				   	
				}else if (mapIPAddressEnNAAssignedAddress.get(i)>1){
					for(int j = 0;j < mapIPAddressEnNAAssignedAddress.get(i); j++){
				   		// Escribimos la cabecera para cada ip/s que vengan dentro de un NAAssignedAddress
				   		for(String headerValue : TYPE_17_MULTIPLICITY_B.keySet()){
							ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_17_MULTIPLICITY_B.get(headerValue)+" "+(i+1)+"."+(j+1),spreadSheet);
						}
				   	}
				}
			   	// Escribimos la cabecera común para cada NAAssignedAddress
			   	for(String headerValue : TYPE_17_MULTIPLICITY_A.keySet()){
					ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_17_MULTIPLICITY_A.get(headerValue)+" "+(i+1),spreadSheet);
				}
			}
	   	}


		// *****************************************************************
		// Con las cabeceras escritas y conociendo cuantas columnas tendrémos
		// que saltarnos en cada caso, escribimos los valores de la tabla.
		// *****************************************************************

	   	if(listadoDAOs.size()>0){
			numIPAddress = 0;
			int i=0;
			
			// Escribimos la información común al primer record
			writeCommonInformationResponseRecord(listadoDAOs.get(i));
			
			// Recorreremos los daos desde 0 hsata n-1 porque haremos comparaciones de i con i+1
			// para poder saber en que momento cambiamos de registro
			for(i = 0 ; i < listadoDAOs.size()-1; i++) {
				//if(listadoDAOs.get(i).getRECORD_NUMBER() != null){
				if(listadoDAOs.get(i).getRECORD_NUMBER() != 0){
					// No vamos a cambiar de ResponseRecord
					//if((listadoDAOs.get(i).getRECORD_NUMBER()).equals(listadoDAOs.get(i+1).getRECORD_NUMBER())){
					if((listadoDAOs.get(i).getRECORD_NUMBER()) == (listadoDAOs.get(i+1).getRECORD_NUMBER())){
						// No vamos a cambiar de NAAssignedAddress
						if((listadoDAOs.get(i).getIPV6_CON_RANGO()).equals(listadoDAOs.get(i+1).getIPV6_CON_RANGO()) && (listadoDAOs.get(i).getRANGO_IPV6()).equals(listadoDAOs.get(i+1).getRANGO_IPV6()) && (listadoDAOs.get(i).getPUERTO_ASIGNADO()).equals(listadoDAOs.get(i+1).getPUERTO_ASIGNADO()) && (listadoDAOs.get(i).getFECHA_INICIO_ASIGN_PUERTO()).equals(listadoDAOs.get(i+1).getFECHA_INICIO_ASIGN_PUERTO()) && (listadoDAOs.get(i).getFECHA_FIN_ASIGN_PUERTO()).equals(listadoDAOs.get(i+1).getFECHA_FIN_ASIGN_PUERTO())){
							// Escribo la informacion de IPAddress actual
							writeIPAddress(listadoDAOs.get(i));
						// voy a cambiar de NAAssignedAddress
						}else{
							// Escribo la informacion de IPAddress actual
							writeIPAddress(listadoDAOs.get(i));
							// Escribo la información de NAAssignedAddress
							writeCommonInformationNAAssignedAddress(listadoDAOs.get(i));
							
						}
					// Vamos a cambiar de Response Record
					}else{
						// Escribo la informacion de IPAddress actual
						writeIPAddress(listadoDAOs.get(i));
						// Escribo la información de NAAssignedAddress actual
						writeCommonInformationNAAssignedAddress(listadoDAOs.get(i));
						// Escribo la informacion de ResponseRecord del siguente responseRecord
						writeCommonInformationResponseRecord(listadoDAOs.get(i+1));
						
					}
				}
			}
			
			// Como el bulce va de 0 a n-1 tendrémos que escribir los datos del registro n
			// Escribo la informacion de IPAddress actual
			writeIPAddress(listadoDAOs.get(i));
			// Escribo la información de NAAssignedAddress actual
			writeCommonInformationNAAssignedAddress(listadoDAOs.get(i));
			
	   	}
		return wb;
	}

	/**
	 * Función para añadir datos al mapNAAssignedAddressEnResponseRecord.
	 * Insertará el valor en caso de que no tenga esa clave o, si ya 
	 * la tiene, solo lo insertará en caso de ser mayor al almacenado previamente
	 * @param key
	 * @param value
	 */
	private void putNAAssignedAddressEnResponseRecord(int key, int value){
		if(mapNAAssignedAddressEnResponseRecord.containsKey(key)){
			if(mapNAAssignedAddressEnResponseRecord.get(key)<value) mapNAAssignedAddressEnResponseRecord.put(key, value);
		}else{
			mapNAAssignedAddressEnResponseRecord.put(key, value);
		}
	}

	/**
	 * Función para añadir datos al mapIPAddressEnNAAssignedAddress.
	 * Insertará el valor en caso de que no tenga esa clave o, si ya 
	 * la tiene, solo lo insertará en caso de ser mayor al almacenado previamente
	 * @param key
	 * @param value
	 */
	private void putIPAddressEnNAAssignedAddress(int key, int value){
		if(mapIPAddressEnNAAssignedAddress.containsKey(key)){
			if(mapIPAddressEnNAAssignedAddress.get(key)<value) mapIPAddressEnNAAssignedAddress.put(key, value);
		}else{
			mapIPAddressEnNAAssignedAddress.put(key, value);
		}
	}
	
	/**
	 * Función que escrirá los datos de IPAddress en la fila que 
	 * corresponda segun en currentCol y la filaNueva que tengamos en ese momento
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeIPAddress(Tipo17InfoIpYPuertosDAO customTipo17InfoIpYPuertosDAO){
		// Solo escribo IP si hay
		if(!"".equals(customTipo17InfoIpYPuertosDAO.getIPV4()) || !"".equals(customTipo17InfoIpYPuertosDAO.getIPV6())){
			// Escribo la ip Address
			if(TYPE_17_MULTIPLICITY_B.containsKey(ExcelConstants.IPV4))				filaNueva.createCell(currentCol++).setCellValue(Utiles.mapHexBinaryIpToIpV4(customTipo17InfoIpYPuertosDAO.getIPV4()));
			if(TYPE_17_MULTIPLICITY_B.containsKey(ExcelConstants.IPV6))				filaNueva.createCell(currentCol++).setCellValue(Utiles.mapHexBinaryIpToIpV6(customTipo17InfoIpYPuertosDAO.getIPV6()));
			// aumento el contador de las ip addres escritas
        	numIPAddress++;
		}
	}
	
	
	/**
	 * Función que escrirá los datos comunes de un NAAssignedAddress en la fila que 
	 * corresponda moviendo el currentCol saltando las IPAddress que se deban dejar en blanco
	 * a través de mapIPAddressEnNAAssignedAddress y la filaNueva que tengamos en ese momento.
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeCommonInformationNAAssignedAddress(Tipo17InfoIpYPuertosDAO customTipo17InfoIpYPuertosDAO){
		// Dejo los huecos de los IPAddress que falten
		currentCol+=((mapIPAddressEnNAAssignedAddress.get(numNAAssignedAddress++)-numIPAddress)*TYPE_17_MULTIPLICITY_B.size());
		//Escribo la información común de NAAssignedAddress
		if(TYPE_17_MULTIPLICITY_A.containsKey(ExcelConstants.IPV6_CON_RANGO))		filaNueva.createCell(currentCol++).setCellValue(Utiles.mapHexBinaryIpToIpV6(customTipo17InfoIpYPuertosDAO.getIPV6_CON_RANGO()));
		if(TYPE_17_MULTIPLICITY_A.containsKey(ExcelConstants.RANGO_IPV6))			filaNueva.createCell(currentCol++).setCellValue(customTipo17InfoIpYPuertosDAO.getRANGO_IPV6());
		if(TYPE_17_MULTIPLICITY_A.containsKey(ExcelConstants.PUERTO_ASIGNADO))		filaNueva.createCell(currentCol++).setCellValue(customTipo17InfoIpYPuertosDAO.getPUERTO_ASIGNADO());
		if(TYPE_17_MULTIPLICITY_A.containsKey(ExcelConstants.FECHA_HORA_INICIO_ASIGNACION_PUERTO))	filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo17InfoIpYPuertosDAO.getFECHA_INICIO_ASIGN_PUERTO()));
		if(TYPE_17_MULTIPLICITY_A.containsKey(ExcelConstants.FECHA_HORA_FIN_ASIGNACION_PUERTO))		filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo17InfoIpYPuertosDAO.getFECHA_FIN_ASIGN_PUERTO()));
    	
    	// Reseteo el numero de IPAddress
    	numIPAddress = 0;
	}
	
	/**
	 * Función que creará una nueva fila y la escribirña en filaNueva, reseteando 
	 * los contadores de currentCol y numNAAssignedAddress .
	 * Además esribirá la información común del responseRecord
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeCommonInformationResponseRecord(Tipo17InfoIpYPuertosDAO customTipo17InfoIpYPuertosDAO){
		// Creo una nueva fila
		filaNueva = spreadSheet.createRow(++ruferCounter);
		
		// Reseteo el numero de columna 
		currentCol = 0;
		//Escribo la informacion común al record
		if(TYPE_17_HEADERS.containsKey(ExcelConstants.RECORD_NUMBER))				filaNueva.createCell(currentCol++).setCellValue(customTipo17InfoIpYPuertosDAO.getRECORD_NUMBER());
		if(TYPE_17_HEADERS.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))		filaNueva.createCell(currentCol++).setCellValue(customTipo17InfoIpYPuertosDAO.getADDITIONAL_CONTACT_INFO());
		if(TYPE_17_HEADERS.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))		filaNueva.createCell(currentCol++).setCellValue(customTipo17InfoIpYPuertosDAO.getADDITIONAL_OTHER_INFO());
		if(TYPE_17_HEADERS.containsKey(ExcelConstants.FECHA_HORA_INICIO_ASIGNACION_IP))		filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo17InfoIpYPuertosDAO.getFECHA_INICIO_ASIGN_IP()));
		if(TYPE_17_HEADERS.containsKey(ExcelConstants.FECHA_HORA_FIN_ASIGNACION_IP))		filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo17InfoIpYPuertosDAO.getFECHA_FIN_ASIGN_IP()));
		if(TYPE_17_HEADERS.containsKey(ExcelConstants.DURACION_ASIGNACION_IP))				filaNueva.createCell(currentCol++).setCellValue(customTipo17InfoIpYPuertosDAO.getDURACION_ASIGN_IP());
		if(TYPE_17_HEADERS.containsKey(ExcelConstants.NUMERO_LINEA_GPRS))					filaNueva.createCell(currentCol++).setCellValue(customTipo17InfoIpYPuertosDAO.getNUMERO_LINEA_GPRS());
		if(TYPE_17_HEADERS.containsKey(ExcelConstants.NUMERO_LINEA_ADSL))					filaNueva.createCell(currentCol++).setCellValue(customTipo17InfoIpYPuertosDAO.getNUMERO_LINEA_ADSL());
		
		// Reseteo el número de NAAssignedAddress escritos
		numNAAssignedAddress=0;
	}
	
	/**
	 * Metodo que se encarga de la generación de los Excel. 
	 * En un primer momento llamará a un MapToCustom que transformará la List<Record> en List<DAO>
	 * Finalmente se escribirá la información de la List<DAO> en un HSSFWorkbook.
	 * @throws RdhiManagerException 
	 */
	public HSSFWorkbook fillExcelInformation(HSSFSheet spreadSheet,	List<ResponseRecord> responseRecord, HSSFWorkbook wb, AdditionalInformation globalInformation) throws RdhiDAOException, RdhiManagerException {

		//Mapeo de Record a DAO.
		List<Tipo17InfoIpYPuertosDAO> listadoDAOs = new MapToCustomTipo17DAO().mapDAOFromResponse(responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs);
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, globalInformation, ruferCounter);
		return wb;
	}
	/**
	 * Metodo que construye varios Maps. Estos maps sustituyen a las mismas ExcelConstants que estaban definidas de forma estatica(definitiva o final).
	 * Los Maps estan formados por los mismos elementos que los que contenian las constantes.
	 * K: La clave sera  el numero referido a su posicion en el ExcelConfiguration.properties de forma indirecta. 0 = Num.Registro . Si se modifica el orden fallara.
	 * V: El valor sera el nombre modificado dentro del ExcelConfiguration.properties: ej. Num. Registro,Modificado,TRUE -> Modificado
	 * Solo contendran los elementos definidos como visibles ( que en el ExcelConfiguration tengan el tercer valor a TRUE).
	 * Se les inserta como clave a cada elemento el numero referido a su posicion
	 * @throws RdhiManagerException 
	 */
	private void buildHeaderConstants() throws RdhiManagerException {
		try {
			List<LinkedHashMap<String, String>> cabecera = new ExcelGeneratorHeaderMgr().construirCabecerasTipo17();
			
			this.TYPE_17_HEADERS = cabecera.get(0);
			this.TYPE_17_MULTIPLICITY_B  = cabecera.get(1);
			this.TYPE_17_MULTIPLICITY_A  = cabecera.get(2);
		}catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 17 definidas por el usuario.");
		}
	}
}
