package excelGenerators;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import exceptions.RdhiManagerException;
import hibernateRspWithControlDaos.Tipo14TraficoAbonadosDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;

public class ExcelGeneratorType14_APPROACH1 {
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	private int ruferCounter = 2;
	int currentCol = 0;
	int numOrigenes=0;
	int numDestinos=0;
	HSSFRow filaNueva ;
	int max_count_Origenes = 0, max_count_Destinos = 0;
	private LinkedHashMap<String,String> TYPE_14_HEADERS_APR1_C1,TYPE_14_HEADERS_APR1_O,TYPE_14_HEADERS_APR1_D,TYPE_14_HEADERS_APR1_C2;
   	private LinkedHashMap<String , String> nombresSentido;

	LinkedHashMap<Integer,Integer> mapOrigenesEnResponseRecord = new LinkedHashMap<Integer,Integer>();
	LinkedHashMap<Integer,Integer> mapDestinosEnResponseRecord = new LinkedHashMap<Integer,Integer>();
	
	
	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS.
	 * Solo tendrá 1 origen como mucho y vendrá en la primera posición
	 * Approach 1
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws Exception 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo14TraficoAbonadosDAO> listadoDAOs,HSSFWorkbook workbook,HSSFSheet sheet) throws Exception{
		this.spreadSheet = sheet;
		this.wb = workbook;
		nombresSentido = ExcelGeneratorUtilitiesMgr.mapeoColumnasOrigenDestino();

		// **********************************************************************************
		// Creacion de mapas para ser utilizados como referencia de los nombres de los campos
		// **********************************************************************************
				
		buildHeaderConstants();
				
		// *****************************************************************
		// Primero contamos las multiplicidades que vamos a tener
		// *****************************************************************
		
		countMultiplicity(listadoDAOs);
		
		// *****************************************************************
		// Cuando ya tenemos el numero de columnas que tendrémos, escribimos las cabeceras
		// *****************************************************************
		
		writeHeaders();
		
		// *****************************************************************
		// Con las cabeceras escritas y conociendo cuantas columnas tendrémos
		// que saltarnos en cada caso, escribimos los valores de la tabla.
		// *****************************************************************
		
		writeTable(listadoDAOs);
		
		return wb;
	}
	
	/**
	 * Función para contar las multiplicidades
	 */
	private void countMultiplicity(List<Tipo14TraficoAbonadosDAO> listadoDAOs){
		// Como en el bucle comprobaremos con el elemento anterior, la primera iteracion se insertará siempre sin comparación.
		// Se saca fuera del bucle para que no se comprueba siempre si i==0
		if(listadoDAOs.size() > 0){
			// Si tiene origen
			if(listadoDAOs.get(0).getRECORD_NUMBER() != 0 && isOrigen(listadoDAOs.get(0))){
				putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					
			// Si no, si tiene destino
			}else if (listadoDAOs.get(0).getRECORD_NUMBER() != 0 && isDestino(listadoDAOs.get(0))){
				putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
			}
			else if(listadoDAOs.get(0).getRECORD_NUMBER() != 0){
				// Si no tiene ni origen ni destino lo iniciamos todo a 0
				putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
			}
		}

		// Una vez tenemos el primero, recorremos la lista completa para contar 
		// los valores necesarios, e ir comparandolos con el anterior
		for(int i = 1 ; i < listadoDAOs.size(); i++) {
			if(listadoDAOs.get(i).getRECORD_NUMBER() !=0){
				int iRecordNumber = listadoDAOs.get(i).getRECORD_NUMBER();

				// Todavía no hemos cambiado de Response record
				if(listadoDAOs.get(i).getRECORD_NUMBER() == (listadoDAOs.get(i-1).getRECORD_NUMBER())){
					//es origen
					if(isOrigen(listadoDAOs.get(i))){
							// Añadimos un origen al map
							putOrigenesEnResponseRecord(iRecordNumber, mapOrigenesEnResponseRecord.get(iRecordNumber)+1);
					}
					//es destino
					if(isDestino(listadoDAOs.get(i))){
							// Añadimos un destino al map
							putDestinosEnResponseRecord(iRecordNumber, mapDestinosEnResponseRecord.get(iRecordNumber)+1);
					}
					
				// Hemos cambiado de Response Record
				}else{
					// Inicializamos los origenes para este record number
					putOrigenesEnResponseRecord(iRecordNumber, 0);
					
					// Inicializamos los destinos para este record number
					putDestinosEnResponseRecord(iRecordNumber, 0);
					
					//es origen
					if(isOrigen(listadoDAOs.get(i))){
						// Añadimos un destino al map
						putOrigenesEnResponseRecord(iRecordNumber, mapOrigenesEnResponseRecord.get(iRecordNumber)+1);
					}
					//es destino
					if(isDestino(listadoDAOs.get(i))){
						// Añadimos un destino al map
						putDestinosEnResponseRecord(iRecordNumber, mapDestinosEnResponseRecord.get(iRecordNumber)+1);
					}
				}
			}
		}
	}
	
	/**
	 * Función para escribir las cabeceras
	 * Es necesario haber inicializado las variables de clase mediante countMultiplicity
	 */
	private void writeHeaders(){
		ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
		// Creamos columnas con los valores a devolver en cada record
		HSSFRow row0 = spreadSheet.createRow(2);
		
		
		// Escribimos la cabecera común
		for(String headerValue :(TYPE_14_HEADERS_APR1_C1.keySet())){
			ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_14_HEADERS_APR1_C1.get(headerValue),spreadSheet);
		}
		
		// Obtenemos el número máximo de origenes y destinos que podemos encotnrarnos
	   	if(mapOrigenesEnResponseRecord.values().size() > 0) {
	   		max_count_Origenes = Collections.max(mapOrigenesEnResponseRecord.values());
	   	}
	   	if(mapDestinosEnResponseRecord.values().size() > 0) {
	   		max_count_Destinos = Collections.max(mapDestinosEnResponseRecord.values());
	   	}
	   	
	   	// Si no tenemos orígenes dejamos los huecos
	   	if(max_count_Origenes==0){
	   		for(String headerValue :(TYPE_14_HEADERS_APR1_O.keySet())){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_14_HEADERS_APR1_O.get(headerValue),spreadSheet);
			}
	   	}else{
	   		// Para cada origen
			for(int i = 0; i < max_count_Origenes; i++){
				// Escribimos la cabecera común para cada Origen
			   	for(String headerValue :(TYPE_14_HEADERS_APR1_O.keySet())){
					ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_14_HEADERS_APR1_O.get(headerValue)+" "+(i+1),spreadSheet);
				}
			}
	   	}
	   	// Si no tenemos destinos dejamos los huecos
	   	if(max_count_Destinos==0){
	   		for(String headerValue :(TYPE_14_HEADERS_APR1_D.keySet())){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_14_HEADERS_APR1_D.get(headerValue),spreadSheet);
			}
	   	}else{
			for(int i = 0; i < max_count_Destinos; i++){
				// Escribimos la cabecera común para cada Destino
			   	for(String headerValue :(TYPE_14_HEADERS_APR1_D.keySet())){
					ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_14_HEADERS_APR1_D.get(headerValue)+" "+(i+1),spreadSheet);
				}
			}
	   	}
	   	// Escribimos las cabeceras correspondientes a la información común final
	   	for(String headerValue :(TYPE_14_HEADERS_APR1_C2.keySet())){
			ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_14_HEADERS_APR1_C2.get(headerValue),spreadSheet);
		}
		
	}
	
	/**
	 * Función para escribir la tabla
	 * Es necesario haber inicializado las variables de clase mediante countMultiplicity
	 */
	private void writeTable(List<Tipo14TraficoAbonadosDAO> listadoDAOs){
		if(listadoDAOs.size()>0){
			
			int i=0;
			
			// Escribimos la información inicial común al primer record
			writeCommonInitialInformationResponseRecord(listadoDAOs.get(i));

			// Recorreremos los daos desde 0 hsata n-1 porque haremos comparaciones de i con i+1
			// para poder saber en que momento cambiamos de registro
			for(i = 0 ; i < listadoDAOs.size()-1; i++) {
				if(listadoDAOs.get(i).getRECORD_NUMBER() != 0){
					// No vamos a cambiar de ResponseRecord
					if(listadoDAOs.get(i).getRECORD_NUMBER() == (listadoDAOs.get(i+1).getRECORD_NUMBER())){
						// Actual origen
						if(isOrigen(listadoDAOs.get(i))){
							writeCommonInformationOrigen(listadoDAOs.get(i));
						}
						//Actual destino
						if(isDestino(listadoDAOs.get(i))){
							writeCommonInformationDestino(listadoDAOs.get(i));
						}
					// Vamos a cambiar de Response Record
					}else{
						// Actual Origen 
						if(isOrigen(listadoDAOs.get(i))){
							writeCommonInformationOrigen(listadoDAOs.get(i));
						}
						// Actual destino
						if(isDestino(listadoDAOs.get(i))){
							writeCommonInformationDestino(listadoDAOs.get(i));
						}
						// Escribo la información comun final
						writeCommonEndInformationResponseRecord(listadoDAOs.get(i));
						// Escribo  la información común inical del siguiete registro
						writeCommonInitialInformationResponseRecord(listadoDAOs.get(i+1));
					}
				}
			}
			// Como el bulce va de 0 a n-1 tendrémos que escribir los datos del registro n
			// Actual Origen 
			if(isOrigen(listadoDAOs.get(i))){
				writeCommonInformationOrigen(listadoDAOs.get(i));
			}
			// Actual destino
			if(isDestino(listadoDAOs.get(i))){
				writeCommonInformationDestino(listadoDAOs.get(i));
			}
			// Escribo la información comun final
			writeCommonEndInformationResponseRecord(listadoDAOs.get(i));
	   	}
	}
	
	/**
	 * Función para añadir datos al mapOrigenesEnResponseRecord.
	 * Insertará el valor en caso de que no tenga esa clave o, si ya 
	 * la tiene, solo lo insertará en caso de ser mayor al almacenado previamente
	 * @param key
	 * @param value
	 */
	private void putOrigenesEnResponseRecord(int key, int value){
		if(mapOrigenesEnResponseRecord.containsKey(key)){
			if(mapOrigenesEnResponseRecord.get(key)<value) mapOrigenesEnResponseRecord.put(key, value);
		}else{
			mapOrigenesEnResponseRecord.put(key, value);
		}
	}
	
	/**
	 * Función para añadir datos al mapDestinosEnResponseRecord.
	 * Insertará el valor en caso de que no tenga esa clave o, si ya 
	 * la tiene, solo lo insertará en caso de ser mayor al almacenado previamente
	 * @param key
	 * @param value
	 */
	private void putDestinosEnResponseRecord(int key, int value){
		if(mapDestinosEnResponseRecord.containsKey(key)){
			if(mapDestinosEnResponseRecord.get(key)<value) mapDestinosEnResponseRecord.put(key, value);
		}else{
			mapDestinosEnResponseRecord.put(key, value);
		}
	}

	/**
	 * Funcion para saber si un DAO es de tipo origen para el aproach 1
	 * @param customTipo14TraficoAbonadosDAO
	 * @return
	 */
	private boolean isOrigen(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO){
		
		if(!"".equals(customTipo14TraficoAbonadosDAO.getSENTIDO_ORIGEN())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getNUMERO_ORIGEN())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getIMSI_ORIGEN())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getIMEI_ORIGEN())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getNOMBRE_CLIENTE_ORIGEN())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getAPELLIDO_CLIENTE_ORIGEN())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getDIRECCION_CLIENTE_ORIGEN())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getTIPO_DOCUMENTO_ORIGEN())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getDOCUMENTO_ORIGEN())){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO es de tipo destino para el aproach 1
	 * @param customTipo14TraficoAbonadosDAO
	 * @return
	 */
	private boolean isDestino(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO){
		
		if(!"".equals(customTipo14TraficoAbonadosDAO.getSENTIDO_DESTINO())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getNUMERO_DESTINO())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getIMSI_DESTINO())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getIMEI_DESTINO())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getNOMBRE_CLIENTE_DESTINO())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getAPELLIDO_CLIENTE_DESTINO())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getDIRECCION_CLIENTE_DESTINO())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getTIPO_DOCUMENTO_DESTINO())
				|| !"".equals(customTipo14TraficoAbonadosDAO.getDOCUMENTO_DESTINO())){
			return true;
		}
		return false;
	}

	/**
	 * Función que escrirá los datos comunes de un Origen en la fila que 
	 * corresponda moviendo el currentCol saltando las location origen que se deban dejar en blanco
	 * a través de mapLocationsEnOrigen y la filaNueva que tengamos en ese momento.
	 * @param customTipo14TraficoAbonadosDAO contiene los datos a escribir
	 */
	private void writeCommonInformationOrigen(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO){
		
		numOrigenes++;
		//Escribo la información común de Origen
		if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.SENTIDO_ORIGEN))			filaNueva.createCell(currentCol++).setCellValue(nombresSentido.get(customTipo14TraficoAbonadosDAO.getSENTIDO_ORIGEN()));
		if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.NUMERO_ORIGEN))			filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getNUMERO_ORIGEN());
		if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.IMSI_ORIGEN))				filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getIMSI_ORIGEN());
    	if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.IMEI_ORIGEN))				filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getIMEI_ORIGEN());
    	if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.NOMBRE_CLIENTE_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getNOMBRE_CLIENTE_ORIGEN());
    	if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.APELLIDO_CLIENTE_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getAPELLIDO_CLIENTE_ORIGEN());
    	if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.DIRECCION_CLIENTE_ORIGEN)) filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getDIRECCION_CLIENTE_ORIGEN());
    	if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.TIPO_DOCUMENTO_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getTIPO_DOCUMENTO_ORIGEN());
    	if(TYPE_14_HEADERS_APR1_O.containsKey(ExcelConstants.DOCUMENTO_ORIGEN))			filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getDOCUMENTO_ORIGEN());

	}
	
	/**
	 * Función que escrirá los datos comunes de un Destino en la fila que 
	 * corresponda moviendo el currentCol saltando las location origen que se deban dejar en blanco
	 * a través de mapLocationsEnOrigen, o las location destino que se deban dejar en blanco
	 * a través de mapLocationsEnDestino, si ya se ha escrito algún destino,  y la filaNueva que tengamos en ese momento.
	 * @param customTipo14TraficoAbonadosDAO contiene los datos a escribir
	 */
	private void writeCommonInformationDestino(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO){
		
		if(numDestinos == 0){
			
			// Nos saltamos los bloques correspondientes a cada origen restante
			for(int i = numOrigenes; i< max_count_Origenes;i++ ){
				currentCol+=TYPE_14_HEADERS_APR1_O.size();
			}
			// Si no hay ningún origen saltamos 1
			if(max_count_Origenes == 0){
				currentCol+=TYPE_14_HEADERS_APR1_O.size();
			}
		}
		numDestinos++;
		//Escribo la información común de destino
		if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.SENTIDO_DESTINO))filaNueva.createCell(currentCol++).setCellValue(nombresSentido.get(customTipo14TraficoAbonadosDAO.getSENTIDO_DESTINO()));
		if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.NUMERO_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getNUMERO_DESTINO());
		if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.IMSI_IMSI_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getIMSI_DESTINO());
    	if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.IMEI_IMEI_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getIMEI_DESTINO());
    	if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.NOMBRE_CLIENTE_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getNOMBRE_CLIENTE_DESTINO());
    	if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.APELLIDO_CLIENTE_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getAPELLIDO_CLIENTE_DESTINO());
    	if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.DIRECCION_CLIENTE_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getDIRECCION_CLIENTE_DESTINO());
    	if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.TIPO_DOCUMENTO_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getTIPO_DOCUMENTO_DESTINO());
    	if(TYPE_14_HEADERS_APR1_D.containsKey(ExcelConstants.DOCUMENTO_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getDOCUMENTO_DESTINO());    	
    	
	}
	
	/**
	 * Función que creará una nueva fila y la escribirña en filaNueva, reseteando 
	 * los contadores de currentCol y numOrigenes y  numDestinos.
	 * Además esribirá la información común del responseRecord
	 * @param customTipo14TraficoAbonadosDAO contiene los datos a escribir
	 */
	private void writeCommonInitialInformationResponseRecord(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO){
		// Creo una nueva fila
		filaNueva = spreadSheet.createRow(++ruferCounter);
		
		// Reseteo el numero de columna 
		currentCol = 0;
		//Escribo la informacion común al record
		if(TYPE_14_HEADERS_APR1_C1.containsKey(ExcelConstants.RECORD_NUMBER))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getRECORD_NUMBER());
		if(TYPE_14_HEADERS_APR1_C1.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getADDITIONAL_CONTACT_INFO());
		if(TYPE_14_HEADERS_APR1_C1.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getADDITIONAL_OTHER_INFO());
		
		// Reseteo el número de orígenes y destinos
		numOrigenes=0;
		numDestinos=0;
	}
	
	/**
	 * Que escribira la información común del record que va al final del registro
	 * @param customTipo14TraficoAbonadosDAO contiene los datos a escribir
	 */
	private void writeCommonEndInformationResponseRecord(Tipo14TraficoAbonadosDAO customTipo14TraficoAbonadosDAO){
		// Si aun no se ha escrito ningun origne nos tenemos que saltar los campos correspondientes a los origenes
		if(numDestinos == 0){
			// Nos saltamos los bloques correspondientes a cada origen restante
			for(int i = numOrigenes; i< max_count_Origenes;i++ ){
				currentCol+=TYPE_14_HEADERS_APR1_O.size();
			}
			// Si no hay ningún origen saltamos 1
			if(max_count_Origenes == 0){
				currentCol+=TYPE_14_HEADERS_APR1_O.size();
			}
		}
		
		// Nos saltamos los bloques correspondientes a cada destino restante
		for(int i = numDestinos; i< max_count_Destinos;i++ ){
			currentCol+=TYPE_14_HEADERS_APR1_D.size();
		}
		// Si no hay ningún destino saltamos 1
		if(max_count_Destinos == 0){
			currentCol+=TYPE_14_HEADERS_APR1_D.size();
		}
		
			
		// Escribimos la información final común al record
		if(TYPE_14_HEADERS_APR1_C2.containsKey(ExcelConstants.FECHA_HORA_INICIO))filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo14TraficoAbonadosDAO.getFECHA_INICIO()));
		if(TYPE_14_HEADERS_APR1_C2.containsKey(ExcelConstants.FECHA_HORA_FIN))filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo14TraficoAbonadosDAO.getFECHA_FIN()));
		if(TYPE_14_HEADERS_APR1_C2.containsKey(ExcelConstants.DURACION))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getDURACION());
		if(TYPE_14_HEADERS_APR1_C2.containsKey(ExcelConstants.TIPO_EVENTO_1))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getTIPO_COMUNICACION_EVENTO());
		if(TYPE_14_HEADERS_APR1_C2.containsKey(ExcelConstants.TIPO_EVENTO_2))filaNueva.createCell(currentCol++).setCellValue(customTipo14TraficoAbonadosDAO.getTIPO_SERVICIO_EVENTO());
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
			List<LinkedHashMap<String, String>> cabecera = new ExcelGeneratorHeaderMgr().construirCabecerasTipo14();
			
			this.TYPE_14_HEADERS_APR1_C1 = cabecera.get(0);
			this.TYPE_14_HEADERS_APR1_O  = cabecera.get(1);
			this.TYPE_14_HEADERS_APR1_D  = cabecera.get(2);
			this.TYPE_14_HEADERS_APR1_C2 = cabecera.get(3);
		}catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 14 definidas por el usuario.");
		}
	}
}
