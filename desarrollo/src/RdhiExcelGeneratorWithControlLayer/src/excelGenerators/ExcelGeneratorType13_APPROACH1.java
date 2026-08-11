package excelGenerators;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import customDaos.WithControl.CustomProvincesDAO;
import customDaos.WithControl.CustomTownsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import hibernateRspWithControlDaos.Tipo13TraficoBtsDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;

public class ExcelGeneratorType13_APPROACH1 {
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	private int ruferCounter = 2;
	int numDestinos = 0;
	int numLocationsDest = 0;
	int numOrigenes = 0;
	int numLocationsOrigen = 0;
	int currentCol = 0;
	HSSFRow filaNueva ;
	int max_count_Origenes = 0, max_count_Destinos = 0;
	private LinkedHashMap<String,String> TYPE_13_HEADERS_APR2_C1,TYPE_13_HEADERS_APR2_A,TYPE_13_HEADERS_APR2_B, TYPE_13_HEADERS_APR2_C2,TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION;
	LinkedHashMap<Integer,Integer> mapOrigenesEnResponseRecord = new LinkedHashMap<Integer,Integer>();
	LinkedHashMap<Integer,Integer> mapDestinosEnResponseRecord = new LinkedHashMap<Integer,Integer>();
	LinkedHashMap<Integer,Integer> mapLocationsEnOrigen = new LinkedHashMap<Integer,Integer>();
	LinkedHashMap<Integer,Integer> mapLocationsEnDestino = new LinkedHashMap<Integer,Integer>();
   	private LinkedHashMap<String , String> nombresSentido;
  	private CustomProvincesDAO custProvincesDAO;
	private CustomTownsDAO custTownsDAO;
	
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
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo13TraficoBtsDAO> listadoDAOs,HSSFWorkbook workbook,HSSFSheet sheet) throws Exception{
		this.spreadSheet = sheet;
		this.wb = workbook;		
		custProvincesDAO = new CustomProvincesDAO();
		custTownsDAO = new CustomTownsDAO();
		nombresSentido = ExcelGeneratorUtilitiesMgr.mapeoColumnasOrigenDestino();

		// **********************************************************************************
		// Creacion de mapas para ser utilizados como referencia de los nombres de los campos
		// **********************************************************************************
		
		buildHeaderConstants();
		
		// *****************************************************************
		// Contamos las multiplicidades que vamos a tener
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
	private void countMultiplicity(List<Tipo13TraficoBtsDAO> listadoDAOs){


		//Contadores para saber en que origen y destino nos encontramos
		int origenCounter= 0;
		int destinoCounter= 0;

		// Como en el bucle comprobaremos con el elemento anterior, la primera iteracion se insertará siempre sin comparación.
		// Se saca fuera del bucle para que no se comprueba siempre si i==0
		if(listadoDAOs.size() > 0){
			// Si tiene origen
			if(listadoDAOs.get(0).getRECORD_NUMBER() != 0 && isOrigen(listadoDAOs.get(0))){
				putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putLocationsEnDestino(destinoCounter, numDestinos);
				// Si tienen Localizaciones en origen , deberán tener tambien los campos comunes a origen
				if(hasLocationsOrigen(listadoDAOs.get(0))){
					putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					numOrigenes=1;
					putLocationsEnOrigen(origenCounter, numOrigenes);
				// Si no tienen localizaciones
				}else{
					putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					putLocationsEnOrigen(origenCounter, numOrigenes);
				}
			// Si no, si tiene destino
			}else if (listadoDAOs.get(0).getRECORD_NUMBER() != 0 && isDestino(listadoDAOs.get(0))){
				putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putLocationsEnOrigen(origenCounter, numOrigenes);
				// Si tienen Localizaciones en destino , deberán tener tambien los campos comunes a destino
				if(hasLocationsDestino(listadoDAOs.get(0))){
					putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					numDestinos=1;
					putLocationsEnDestino(destinoCounter, numDestinos);
				// Si no tienen localizaciones
				}else{
					putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					putLocationsEnDestino(destinoCounter, numDestinos);
				}
			
			}
			else if(listadoDAOs.get(0).getRECORD_NUMBER() != 0){
				// Si no tiene ni origen ni destino lo iniciamos todo a 0
				putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putLocationsEnOrigen(origenCounter, numOrigenes);
				putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putLocationsEnDestino(destinoCounter, numDestinos);
			}
		}

		// Una vez tenemos el primero, recorremos la lista completa para contar 
		// los valores necesarios, e ir comparandolos con el anterior
		for(int i = 1 ; i < listadoDAOs.size(); i++) {
			if(listadoDAOs.get(i).getRECORD_NUMBER() != 0){
				int iRecordNumber = listadoDAOs.get(i).getRECORD_NUMBER();

				// Todavía no hemos cambiado de Response record
				if(listadoDAOs.get(i).getRECORD_NUMBER() == (listadoDAOs.get(i-1).getRECORD_NUMBER())){
					//es origen
					if(isOrigen(listadoDAOs.get(i))){
						//Todavía no hemos cambiado de orígen
						if(areEqualsOrigen(listadoDAOs.get(i), listadoDAOs.get(i-1))){
							//Si tenemos información de algún campo de la localización de origen
							if(hasLocationsOrigen(listadoDAOs.get(i))){
								putLocationsEnOrigen(origenCounter, ++numLocationsOrigen);
							}
						// Hemos cambiado de orígen
						}else{
							// Aumentamos el contador que indica en que origen nos encontramos
							origenCounter++;
							// Reseteamos los locations
							numLocationsOrigen = 0;

							// Añadimos un origen al map
							putOrigenesEnResponseRecord(iRecordNumber, mapOrigenesEnResponseRecord.get(iRecordNumber)+1);
							
							//Si tenemos información de algún campo de la localización de origen aumentamos en 1 el contador
							if(hasLocationsOrigen(listadoDAOs.get(i))){
								numLocationsOrigen++;
							}
							// inicializamos las location de origen
							putLocationsEnOrigen(origenCounter, numLocationsOrigen);
						}
					}
					//es destino
					if(isDestino(listadoDAOs.get(i))){
						//Todavía no hemos cambiado de destino
						if(areEqualsDestino(listadoDAOs.get(i), listadoDAOs.get(i-1))){
							//Si tenemos información de algún campo de la localización de destino
							if(hasLocationsDestino(listadoDAOs.get(i))){
								putLocationsEnDestino(destinoCounter, ++numLocationsDest);
							}
						// Hemos cambiado de destino
						}else{
							// Si el anterior es origen quiere decir que estamso en el primer destino
							if(!isOrigen(listadoDAOs.get(i-1))){
								destinoCounter++;
							}
							// Reseteamos los locations
							numLocationsDest = 0;
							
							// Añadimos un destino al map
							putDestinosEnResponseRecord(iRecordNumber, mapDestinosEnResponseRecord.get(iRecordNumber)+1);
							
							//Si tenemos información de algún campo de la localización de destino aumentamos en 1 el contador
							if(hasLocationsDestino(listadoDAOs.get(i))){
								numLocationsDest++;
							}
							// inicializamos las location de destino
							putLocationsEnDestino(destinoCounter, numLocationsDest);
						}
					}
					
				// Hemos cambiado de Response Record
				}else{

					// Reiniciamos los contadores de origen y destino
					origenCounter = 0;
					destinoCounter = 0;
					numLocationsOrigen = 0;
					numLocationsDest = 0;

					// Inicializamos los origenes para este record number
					putOrigenesEnResponseRecord(iRecordNumber, 0);
					
					// Inicializamos los destinos para este record number
					putDestinosEnResponseRecord(iRecordNumber, 0);
					
					//es origen
					if(isOrigen(listadoDAOs.get(i))){
						//Si tenemos información de algún campo de la localización de origen debe tener origen
						if(hasLocationsOrigen(listadoDAOs.get(i))){
							numLocationsOrigen++;
						}
						// Añadimos un destino al map
						putOrigenesEnResponseRecord(iRecordNumber, mapOrigenesEnResponseRecord.get(iRecordNumber)+1);
					}
					//es destino
					if(isDestino(listadoDAOs.get(i))){
						//Si tenemos información de algún campo de la localización de origen debe tener destino
						if(hasLocationsDestino(listadoDAOs.get(i))){
							numLocationsDest++;
						}
						// Añadimos un destino al map
						putDestinosEnResponseRecord(iRecordNumber, mapDestinosEnResponseRecord.get(iRecordNumber)+1);
					}
					
					// inicializamos las location de origen y destino
					putLocationsEnOrigen(origenCounter, numLocationsOrigen);
					putLocationsEnDestino(destinoCounter, numLocationsDest);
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
		for(String headerValue : (TYPE_13_HEADERS_APR2_C1.keySet())){
			ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_C1.get(headerValue),spreadSheet);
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
	   		
	   		for(String headerValue : (TYPE_13_HEADERS_APR2_A.keySet())){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_A.get(headerValue),spreadSheet);
			}
	   		
	   		for(String headerValue : (TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.keySet())){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.get(headerValue),spreadSheet);
			}
	   	}else{
	   		// Para cada origen
			for(int i = 0; i < max_count_Origenes; i++){
				// Escribimos el hueco de al menos una location
				mapLocationsEnOrigen.put(i,mapLocationsEnOrigen.get(i) == 0 ? 1 : mapLocationsEnOrigen.get(i));
				// Escribimos la cabecera común para cada Origen
			   	for(String headerValue : (TYPE_13_HEADERS_APR2_A.keySet())){
					ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_A.get(headerValue)+" "+(i+1),spreadSheet);
				}
			   	// Si solo hay una location o ninguna no hace falta la nomenclatura 1.1, 1.2, etc
				if(mapLocationsEnOrigen.get(i)<=1){
					
			   		// Escribimos la cabecera para cada location/s que vengan dentro de un origen
			   		for(String headerValue : (TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.keySet())){
						ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.get(headerValue)+" "+(i+1),spreadSheet);
					}
				   	
				}else if (mapLocationsEnOrigen.get(i)>1){
					for(int j = 0;j < mapLocationsEnOrigen.get(i); j++){
						// Escribimos la cabecera para cada location/s que vengan dentro de un origen
				   		for(String headerValue : (TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.keySet())){
							ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.get(headerValue)+" "+(i+1)+"."+(j+1),spreadSheet);
						}
				   	}
				}
			   	
			}
	   	}
	 // Si no tenemos destinos dejamos los huecos
	   	if(max_count_Destinos==0){
	   		
	   		for(String headerValue : (TYPE_13_HEADERS_APR2_B.keySet())){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_B.get(headerValue),spreadSheet);
			}
	   		
	   		for(String headerValue : (TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.keySet())){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.get(headerValue),spreadSheet);
			}
	   	}else{
			for(int i = 0; i < max_count_Destinos; i++){
				// Escribimos el hueco de al menos una location
				mapLocationsEnDestino.put(i,mapLocationsEnDestino.get(i) == 0 ? 1 : mapLocationsEnDestino.get(i));
				// Escribimos la cabecera común para cada Destino
			   	for(String headerValue : (TYPE_13_HEADERS_APR2_B.keySet())){
					ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_B.get(headerValue)+" "+(i+1),spreadSheet);
				}
			 	// Si solo hay una location o ninguna no hace falta la nomenclatura 1.1, 1.2, etc
				if(mapLocationsEnDestino.get(i)<=1){
					
			   		// Escribimos la cabecera para cada location/s que vengan dentro de un destino
			   		for(String headerValue : (TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.keySet())){
						ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.get(headerValue)+" "+(i+1),spreadSheet);
					}
				   	
				}else if (mapLocationsEnDestino.get(i)>1){
					for(int j = 0;j < mapLocationsEnDestino.get(i); j++){
						// Escribimos la cabecera para cada location/s que vengan dentro de un destino
				   		for(String headerValue : (TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.keySet())){
							ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.get(headerValue)+" "+(i+1)+"."+(j+1),spreadSheet);
						}
				   	}
				}
			   	
			}
	   	}
	   	// Escribimos las cabeceras correspondientes a la información común final
	   	for(String headerValue : (TYPE_13_HEADERS_APR2_C2.keySet())){
			ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_C2.get(headerValue),spreadSheet);
		}
		
	}
	
	/**
	 * Función para escribir la tabla
	 * Es necesario haber inicializado las variables de clase mediante countMultiplicity
	 * @throws RdhiDAOException 
	 */
	private void writeTable(List<Tipo13TraficoBtsDAO> listadoDAOs) throws RdhiDAOException{
		if(listadoDAOs.size()>0){
			numOrigenes = 0;
			numDestinos = 0;
			int i=0;
			
			// Escribimos la información inicial común al primer record
			writeCommonInitialInformationResponseRecord(listadoDAOs.get(i));
			// Si es origen escirbimos la infomación común al origen
			if(isOrigen(listadoDAOs.get(i)))
				writeCommonInformationOrigen(listadoDAOs.get(i));
			
			// Si es destino escribimos la infomación común al destino
			if(isDestino(listadoDAOs.get(i)))
				writeCommonInformationDestino(listadoDAOs.get(i));
			
			// Recorreremos los daos desde 0 hsata n-1 porque haremos comparaciones de i con i+1
			// para poder saber en que momento cambiamos de registro
			for(i = 0 ; i < listadoDAOs.size()-1; i++) {
				//if(listadoDAOs.get(i).getRECORD_NUMBER() != null){
				if(listadoDAOs.get(i).getRECORD_NUMBER() != 0){
					// No vamos a cambiar de ResponseRecord
					//if(listadoDAOs.get(i).getRECORD_NUMBER().equals(listadoDAOs.get(i+1).getRECORD_NUMBER())){
					if(listadoDAOs.get(i).getRECORD_NUMBER() == (listadoDAOs.get(i+1).getRECORD_NUMBER())){
						// Actual origen
						if(isOrigen(listadoDAOs.get(i))){
							// Escribo la info de location origen
							writeLocationsOrigen(listadoDAOs.get(i));
							// Siguiente origen
							if(isOrigen(listadoDAOs.get(i+1))){
								// Distinto origen, cambiamos de origen
								if(!areEqualsOrigen(listadoDAOs.get(i), listadoDAOs.get(i+1))){
									// Escribo la info común al origen siguiente
									writeCommonInformationOrigen(listadoDAOs.get(i+1));
								}
							}
							// Siguiente destino
							if(isDestino(listadoDAOs.get(i+1))){
								// Escribo la info común al destino siguiente
								writeCommonInformationDestino(listadoDAOs.get(i+1));
							}
						}
						//Actual destino
						if(isDestino(listadoDAOs.get(i))){
							// Escribo la info de location destino actual
							writeLocationsDestinos(listadoDAOs.get(i));
							// Distinto destino
							if(!areEqualsDestino(listadoDAOs.get(i), listadoDAOs.get(i+1))){
								// Escribo la info común al destino siguiente
								writeCommonInformationDestino(listadoDAOs.get(i+1));
							}
						}
					// Vamos a cambiar de Response Record
					}else{
						// Actual Origen 
						if(isOrigen(listadoDAOs.get(i))){
							// Escribo la info de location origen
							writeLocationsOrigen(listadoDAOs.get(i));
						}
						// Actual destino
						if(isDestino(listadoDAOs.get(i))){
							// Escribo la info de location destino
							writeLocationsDestinos(listadoDAOs.get(i));
						}
						// Escribo la información comun final
						writeCommonEndInformationResponseRecord(listadoDAOs.get(i));
						// Escribo  la información común inical del siguiete registro
						writeCommonInitialInformationResponseRecord(listadoDAOs.get(i+1));
						// Si es origen escirbimos la infomación común al origen
						if(isOrigen(listadoDAOs.get(i+1)))
							writeCommonInformationOrigen(listadoDAOs.get(i+1));
						
						// Si es destino escribimos la infomación común al destino
						if(isDestino(listadoDAOs.get(i+1)))
							writeCommonInformationDestino(listadoDAOs.get(i+1));
					}
				}
			}
			
			// Como el bulce va de 0 a n-1 tendrémos que escribir los datos del registro n
			// Actual Origen 
			if(isOrigen(listadoDAOs.get(i))){
				// Escribo la info de location origen
				writeLocationsOrigen(listadoDAOs.get(i));
			}
			// Actual destino
			if(isDestino(listadoDAOs.get(i))){
				// Escribo la info de location destino
				writeLocationsDestinos(listadoDAOs.get(i));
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
	 * Función para añadir datos al mapLocationsEnOrigen.
	 * Insertará el valor en caso de que no tenga esa clave o, si ya 
	 * la tiene, solo lo insertará en caso de ser mayor al almacenado previamente
	 * @param key
	 * @param value
	 */
	private void putLocationsEnOrigen(int key, int value){
		if(mapLocationsEnOrigen.containsKey(key)){
			if(mapLocationsEnOrigen.get(key)<value) mapLocationsEnOrigen.put(key, value);
		}else{
			mapLocationsEnOrigen.put(key, value);
		}
	}
	
	/**
	 * Función para añadir datos al mapLocationsEnDestino.
	 * Insertará el valor en caso de que no tenga esa clave o, si ya 
	 * la tiene, solo lo insertará en caso de ser mayor al almacenado previamente
	 * @param key
	 * @param value
	 */
	private void putLocationsEnDestino(int key, int value){
		if(mapLocationsEnDestino.containsKey(key)){
			if(mapLocationsEnDestino.get(key)<value) mapLocationsEnDestino.put(key, value);
		}else{
			mapLocationsEnDestino.put(key, value);
		}
	}
	
	/**
	 * Funcion para saber si un DAO es de tipo origen para el aproach 1
	 * @param customTipo13TraficoBtsDAO
	 * @return
	 */
	private boolean isOrigen(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO){
		
		if(!"".equals(customTipo13TraficoBtsDAO.getSENTIDO_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getNUMERO_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getCGI_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLATITUD_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLONGITUD_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getDIRECCION_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getPROVINCIA_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLOCALIDAD_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getIMSI_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getIMEI_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getNOMBRE_CLIENTE_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getAPELLIDO_CLIENTE_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getDIRECCION_CLIENTE_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getTIPO_DOCUMENTO_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getDOCUMENTO_ORIGEN() )){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO es de tipo destino para el aproach 1
	 * @param customTipo13TraficoBtsDAO
	 * @return
	 */
	private boolean isDestino(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO){
		
		if(!"".equals(customTipo13TraficoBtsDAO.getSENTIDO_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getNUMERO_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getCGI_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLATITUD_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLONGITUD_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getDIRECCION_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getPROVINCIA_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLOCALIDAD_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getIMSI_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getIMEI_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getNOMBRE_CLIENTE_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getAPELLIDO_CLIENTE_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getDIRECCION_CLIENTE_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getTIPO_DOCUMENTO_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getDOCUMENTO_DESTINO() )){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO tiene localizacion de origen
	 * @param customTipo13TraficoBtsDAO
	 * @return
	 */
	private boolean hasLocationsOrigen(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO){
		
		if(!"".equals(customTipo13TraficoBtsDAO.getCGI_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLATITUD_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLONGITUD_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getDIRECCION_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getPROVINCIA_CELDA_ORIGEN() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLOCALIDAD_CELDA_ORIGEN() )){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO tiene localizacion de destino
	 * @param customTipo13TraficoBtsDAO
	 * @return
	 */
	private boolean hasLocationsDestino(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO){
		
		if(!"".equals(customTipo13TraficoBtsDAO.getCGI_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLATITUD_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLONGITUD_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getDIRECCION_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getPROVINCIA_CELDA_DESTINO() )
				|| !"".equals(customTipo13TraficoBtsDAO.getLOCALIDAD_CELDA_DESTINO() )){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO tiene el mismo origen que otro DAO
	 * @param customTipo13TraficoBtsDAO
	 * @return
	 */
	private boolean areEqualsOrigen(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO1,Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO2){
		
		if(customTipo13TraficoBtsDAO1.getSENTIDO_ORIGEN().equals(customTipo13TraficoBtsDAO2.getSENTIDO_ORIGEN())
				&& customTipo13TraficoBtsDAO1.getNUMERO_ORIGEN().equals(customTipo13TraficoBtsDAO2.getNUMERO_ORIGEN())
				&& customTipo13TraficoBtsDAO1.getIMSI_ORIGEN().equals(customTipo13TraficoBtsDAO2.getIMSI_ORIGEN())
				&& customTipo13TraficoBtsDAO1.getIMEI_ORIGEN().equals(customTipo13TraficoBtsDAO2.getIMEI_ORIGEN())
				&& !customTipo13TraficoBtsDAO1.getNOMBRE_CLIENTE_ORIGEN().equals(customTipo13TraficoBtsDAO2.getNOMBRE_CLIENTE_ORIGEN())
				&& !customTipo13TraficoBtsDAO1.getAPELLIDO_CLIENTE_ORIGEN().equals(customTipo13TraficoBtsDAO2.getAPELLIDO_CLIENTE_ORIGEN())
				&& !customTipo13TraficoBtsDAO1.getDIRECCION_CLIENTE_ORIGEN().equals(customTipo13TraficoBtsDAO2.getDIRECCION_CLIENTE_ORIGEN())
				&& !customTipo13TraficoBtsDAO1.getTIPO_DOCUMENTO_ORIGEN().equals(customTipo13TraficoBtsDAO2.getTIPO_DOCUMENTO_ORIGEN())
				&& !customTipo13TraficoBtsDAO1.getDOCUMENTO_ORIGEN().equals(customTipo13TraficoBtsDAO2.getDOCUMENTO_ORIGEN())){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO tiene el mismo destino que otro DAO
	 * @param customTipo13TraficoBtsDAO
	 * @return
	 */
	private boolean areEqualsDestino(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO1,Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO2){
		if(customTipo13TraficoBtsDAO1.getSENTIDO_DESTINO().equals(customTipo13TraficoBtsDAO2.getSENTIDO_DESTINO())
				&& customTipo13TraficoBtsDAO1.getNUMERO_DESTINO().equals(customTipo13TraficoBtsDAO2.getNUMERO_DESTINO())
				&& customTipo13TraficoBtsDAO1.getIMSI_DESTINO().equals(customTipo13TraficoBtsDAO2.getIMSI_DESTINO())
 				&& customTipo13TraficoBtsDAO1.getIMEI_DESTINO().equals(customTipo13TraficoBtsDAO2.getIMEI_DESTINO())
				&& !customTipo13TraficoBtsDAO1.getNOMBRE_CLIENTE_DESTINO().equals(customTipo13TraficoBtsDAO2.getNOMBRE_CLIENTE_DESTINO())
				&& !customTipo13TraficoBtsDAO1.getAPELLIDO_CLIENTE_DESTINO().equals(customTipo13TraficoBtsDAO2.getAPELLIDO_CLIENTE_DESTINO())
				&& !customTipo13TraficoBtsDAO1.getDIRECCION_CLIENTE_DESTINO().equals(customTipo13TraficoBtsDAO2.getDIRECCION_CLIENTE_DESTINO())
				&& !customTipo13TraficoBtsDAO1.getTIPO_DOCUMENTO_DESTINO().equals(customTipo13TraficoBtsDAO2.getTIPO_DOCUMENTO_DESTINO())
				&& !customTipo13TraficoBtsDAO1.getDOCUMENTO_DESTINO().equals(customTipo13TraficoBtsDAO2.getDOCUMENTO_DESTINO())){
			return true;
		}
		return false;
	}
	
	/**
	 * Función que escrirá los datos de Locations de destino en la fila que 
	 * corresponda segun en currentCol y la filaNueva que tengamos en ese momento
	 * @param customTipo13TraficoBtsDAO contiene los datos a escribir
	 * @throws RdhiDAOException 
	 */
	private void writeLocationsOrigen(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO) throws RdhiDAOException{
		// Solo escribo Location si tiene datos
		if(!"".equals(customTipo13TraficoBtsDAO.getCGI_ORIGEN())
				|| !"".equals(customTipo13TraficoBtsDAO.getLATITUD_CELDA_ORIGEN())
				|| !"".equals(customTipo13TraficoBtsDAO.getLONGITUD_CELDA_ORIGEN())
				|| !"".equals(customTipo13TraficoBtsDAO.getDIRECCION_CELDA_ORIGEN())
				|| !"".equals(customTipo13TraficoBtsDAO.getPROVINCIA_CELDA_ORIGEN()) 
				|| !"".equals(customTipo13TraficoBtsDAO.getLOCALIDAD_CELDA_ORIGEN()) ){
			// Escribo los datos de localización
			if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.CGI_ORIGEN)) 				filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getCGI_ORIGEN());
			if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LATITUD_CELDA_ORIGEN)) 		filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getLATITUD_CELDA_ORIGEN());
			if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LONGITUD_CELDA_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getLONGITUD_CELDA_ORIGEN());
			if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.DIRECCION_CELDA_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getDIRECCION_CELDA_ORIGEN());
			if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.PROVINCIA_CELDA_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(custProvincesDAO.getProvinceName(customTipo13TraficoBtsDAO.getPROVINCIA_CELDA_ORIGEN()));
			if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LOCALIDAD_CELDA_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(custTownsDAO.getTownName(customTipo13TraficoBtsDAO.getLOCALIDAD_CELDA_ORIGEN()));
			// aumento el contador de las Locations escritas de destino
        	numLocationsOrigen++;
		}
	}

	/**
	 * Función que escrirá los datos de Locations de destino en la fila que 
	 * corresponda segun en currentCol y la filaNueva que tengamos en ese momento
	 * @param customTipo13TraficoBtsDAO contiene los datos a escribir
	 * @throws RdhiDAOException 
	 */
	private void writeLocationsDestinos(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO) throws RdhiDAOException{
		// Solo escribo Location si tiene datos
		if(!"".equals(customTipo13TraficoBtsDAO.getCGI_DESTINO())
				|| !"".equals(customTipo13TraficoBtsDAO.getLATITUD_CELDA_DESTINO())
				|| !"".equals(customTipo13TraficoBtsDAO.getLONGITUD_CELDA_DESTINO())
				|| !"".equals(customTipo13TraficoBtsDAO.getDIRECCION_CELDA_DESTINO())
				|| !"".equals(customTipo13TraficoBtsDAO.getPROVINCIA_CELDA_DESTINO())
				|| !"".equals(customTipo13TraficoBtsDAO.getLOCALIDAD_CELDA_DESTINO())){
			// Escribo los datos de localización
			
			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.CGI_DESTINO))				filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getCGI_DESTINO());
			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LATITUD_CELDA_DESTINO))	filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getLATITUD_CELDA_DESTINO());
			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LONGITUD_CELDA_DESTINO))	filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getLONGITUD_CELDA_DESTINO());
			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.DIRECCION_CELDA_DESTINO))	filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getDIRECCION_CELDA_DESTINO());
			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.PROVINCIA_CELDA_DESTINO))	filaNueva.createCell(currentCol++).setCellValue(custProvincesDAO.getProvinceName(customTipo13TraficoBtsDAO.getPROVINCIA_CELDA_DESTINO()));
			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LOCALIDAD_CELDA_DESTINO))	filaNueva.createCell(currentCol++).setCellValue(custTownsDAO.getTownName(customTipo13TraficoBtsDAO.getLOCALIDAD_CELDA_DESTINO()));
			// aumento el contador de las Locations escritas de destino
        	numLocationsDest++;
		}
	}
	
	/**
	 * Función que escrirá los datos comunes de un Origen en la fila que 
	 * corresponda moviendo el currentCol saltando las location origen que se deban dejar en blanco
	 * a través de mapLocationsEnOrigen y la filaNueva que tengamos en ese momento.
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeCommonInformationOrigen(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO){
		// Dejo los huecos de los orígenes anteriores
		if(numOrigenes > 0){
			currentCol+=((mapLocationsEnOrigen.get(numOrigenes-1)-numLocationsOrigen)*TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.size());
		}
		numOrigenes++;
		//Escribo la información común de Origen
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.SENTIDO_ORIGEN)) 				filaNueva.createCell(currentCol++).setCellValue(nombresSentido.get(customTipo13TraficoBtsDAO.getSENTIDO_ORIGEN()));
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.NUMERO_ORIGEN)) 				filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getNUMERO_ORIGEN());
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.IMSI_ORIGEN))					filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getIMSI_ORIGEN());
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.IMEI_ORIGEN))					filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getIMEI_ORIGEN());
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.NOMBRE_CLIENTE_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getNOMBRE_CLIENTE_ORIGEN());
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.APELLIDO_CLIENTE_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getAPELLIDO_CLIENTE_ORIGEN());
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.DIRECCION_CLIENTE_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getDIRECCION_CLIENTE_ORIGEN());
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.TIPO_DOCUMENTO_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getTIPO_DOCUMENTO_ORIGEN());
		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.DOCUMENTO_ORIGEN))				filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getDOCUMENTO_ORIGEN());
    	
    	// Reseteo el numero de numLocationsOrigen
    	numLocationsOrigen = 0;
	}
	
	/**
	 * Función que escrirá los datos comunes de un Destino en la fila que 
	 * corresponda moviendo el currentCol saltando las location origen que se deban dejar en blanco
	 * a través de mapLocationsEnOrigen, o las location destino que se deban dejar en blanco
	 * a través de mapLocationsEnDestino, si ya se ha escrito algún destino,  y la filaNueva que tengamos en ese momento.
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeCommonInformationDestino(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO){
		
		if(numDestinos == 0){
			// Si nos hemos quedado a mitar de un origen
			if(numOrigenes>0)
				// pasamos las columnas de los locations que falten
				currentCol+=((mapLocationsEnOrigen.get(numOrigenes-1)-numLocationsOrigen)*TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.size());
			// Nos saltamos los bloques correspondientes a cada origen restante
			for(int i = numOrigenes; i< max_count_Origenes;i++ ){
				currentCol+=(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.size()*mapLocationsEnOrigen.get(i))+TYPE_13_HEADERS_APR2_A.size();
			}
			// Si no hay ningún origen saltamos 1
			if(max_count_Origenes == 0){
				currentCol+=TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.size()+TYPE_13_HEADERS_APR2_A.size();
			}
				
			
		}else{
			// Dejo los huecos del anterior destino
			currentCol+=((mapLocationsEnDestino.get(numDestinos-1)-numLocationsDest)*TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.size());
		}
		numDestinos++;
		//Escribo la información común de destino
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.SENTIDO_DESTINO)) 			filaNueva.createCell(currentCol++).setCellValue(nombresSentido.get(customTipo13TraficoBtsDAO.getSENTIDO_DESTINO()));
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.NUMERO_DESTINO)) 			filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getNUMERO_DESTINO());
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.IMSI_DESTINO)) 			filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getIMSI_DESTINO());
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.IMEI_DESTINO)) 			filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getIMEI_DESTINO());
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.NOMBRE_CLIENTE_DESTINO)) 	filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getNOMBRE_CLIENTE_DESTINO());
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.APELLIDO_CLIENTE_DESTINO)) filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getAPELLIDO_CLIENTE_DESTINO());
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.DIRECCION_CLIENTE_DESTINO)) filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getDIRECCION_CLIENTE_DESTINO());
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.TIPO_DOCUMENTO_DESTINO)) 	filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getTIPO_DOCUMENTO_DESTINO());
		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.DOCUMENTO_DESTINO)) 		filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getDOCUMENTO_DESTINO());    	
    	
    	// Reseteo el numero de numLocationsDest
    	numLocationsDest = 0;
	}
	
	/**
	 * Función que creará una nueva fila y la escribirña en filaNueva, reseteando 
	 * los contadores de currentCol y numOrigenes y  numDestinos.
	 * Además esribirá la información común del responseRecord
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeCommonInitialInformationResponseRecord(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO){
		// Creo una nueva fila
		filaNueva = spreadSheet.createRow(++ruferCounter);
		
		// Reseteo el numero de columna 
		currentCol = 0;
		//Escribo la informacion común al record
		if(TYPE_13_HEADERS_APR2_C1.containsKey(ExcelConstants.RECORD_NUMBER)) 				filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getRECORD_NUMBER());
		if(TYPE_13_HEADERS_APR2_C1.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO)) 	filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getADDITIONAL_CONTACT_INFO());
		if(TYPE_13_HEADERS_APR2_C1.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))		filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getADDITIONAL_OTHER_INFO());
		
		// Reseteo el número de orígenes y destinos
		numOrigenes=0;
		numDestinos=0;
	}
	
	/**
	 * Que escribira la información común del record que va al final del registro
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeCommonEndInformationResponseRecord(Tipo13TraficoBtsDAO customTipo13TraficoBtsDAO){
		// Si aun no se ha escrito ningun origne nos tenemos que saltar los campos correspondientes a los origenes
		if(numDestinos == 0){
			// Si nos hemos quedado a mitar de un origen
			if(numOrigenes > 0)
				// pasamos las columnas de los locations que falten
				currentCol+=((mapLocationsEnOrigen.get(numOrigenes-1)-numLocationsOrigen)*TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.size());
			// Nos saltamos los bloques correspondientes a cada origen restante
			for(int i = numOrigenes; i< max_count_Origenes;i++ ){
				currentCol+=(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.size()*(mapLocationsEnOrigen.get(i)))+TYPE_13_HEADERS_APR2_A.size();
			}
			// Si no hay ningún origen saltamos 1
			if(max_count_Origenes == 0){
				currentCol+=TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.size()+TYPE_13_HEADERS_APR2_A.size();
			}
		}
		// Si nos hemos quedados a mitad de un destino
		if(numDestinos > 0)
			// pasamos las columnas de los locations que falten
			currentCol+=((mapLocationsEnDestino.get(numDestinos-1)-numLocationsDest)*TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.size());
		// Nos saltamos los bloques correspondientes a cada destino restante
		for(int i = numDestinos; i< max_count_Destinos;i++ ){
			currentCol+=(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.size()*(mapLocationsEnDestino.get(i)))+TYPE_13_HEADERS_APR2_B.size();
		}
		// Si no hay ningún destino saltamos 1
		if(max_count_Destinos == 0){
			currentCol+=TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.size()+TYPE_13_HEADERS_APR2_B.size();
		}
		
			
		// Escribimos la información final común al record
		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.FECHA_HORA_INICIO)) 		filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo13TraficoBtsDAO.getFECHA_INICIO()));
		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.FECHA_HORA_FIN)) 			filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo13TraficoBtsDAO.getFECHA_FIN()));
		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.DURACION)) 				filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getDURACION());
		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.TIPO_EVENTO_1)) 			filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getTIPO_COMUNICACION_EVENTO());
		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.TIPO_EVENTO_2)) 			filaNueva.createCell(currentCol++).setCellValue(customTipo13TraficoBtsDAO.getTIPO_SERVICIO_EVENTO());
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
			List<LinkedHashMap<String, String>> cabecera = new ExcelGeneratorHeaderMgr().construirCabecerasTipo13();
			
			this.TYPE_13_HEADERS_APR2_C1 = cabecera.get(0);
			this.TYPE_13_HEADERS_APR2_A  = cabecera.get(1);
			this.TYPE_13_HEADERS_APR2_B  = cabecera.get(2);
			this.TYPE_13_HEADERS_APR2_C2 = cabecera.get(3);
			this.TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN = cabecera.get(4);
			this.TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION = cabecera.get(5);
		}catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 13 definidas por el usuario.");
		}
	}
}