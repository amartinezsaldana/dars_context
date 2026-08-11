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
import hibernateRspWithControlDaos.Tipo10TraficoYLocDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;

public class ExcelGeneratorType10_APPROACH1 {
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
	LinkedHashMap<String,String> TYPE_10_HEADERS_APR2_A,TYPE_10_HEADERS_APR2_B,TYPE_10_HEADERS_APR2_C1,TYPE_10_HEADERS_APR2_C2,TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_10_MULTIPLICITY_APPROACH2_DESTINO;
	private LinkedHashMap<String,String> nombresSentido;
	private CustomProvincesDAO custProvincesDAO;
	private CustomTownsDAO custTownsDAO;
	
	LinkedHashMap<Integer,Integer> mapOrigenesEnResponseRecord = new LinkedHashMap<Integer,Integer>();
	LinkedHashMap<Integer,Integer> mapDestinosEnResponseRecord = new LinkedHashMap<Integer,Integer>();
	LinkedHashMap<Integer,Integer> mapLocationsEnOrigen = new LinkedHashMap<Integer,Integer>();
	LinkedHashMap<Integer,Integer> mapLocationsEnDestino = new LinkedHashMap<Integer,Integer>();
	
	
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
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo10TraficoYLocDAO> listadoDAOs,HSSFWorkbook workbook,HSSFSheet sheet) throws Exception{
		this.spreadSheet = sheet;
		this.wb = workbook;
		nombresSentido = ExcelGeneratorUtilitiesMgr.mapeoColumnasOrigenDestino();
		custProvincesDAO = new CustomProvincesDAO();
		custTownsDAO = new CustomTownsDAO();
		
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
	private void countMultiplicity(List<Tipo10TraficoYLocDAO> listadoDAOs){


		//Contadores para saber en que origen y destino nos encontramos
		int origenCounter= 0;
		int destinoCounter= 0;

		// Como en el bucle comprobaremos con el elemento anterior, la primera iteracion se insertará siempre sin comparación.
		// Se saca fuera del bucle para que no se comprueba siempre si i==0
		if(listadoDAOs.size() > 0){
			// Si tiene origen
			//if(listadoDAOs.get(0).getRECORD_NUMBER() != null && isOrigen(listadoDAOs.get(0))){
			if(listadoDAOs.get(0).getRECORD_NUMBER() != 0 && isOrigen(listadoDAOs.get(0))){
				//putDestinosEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 0);
				putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putLocationsEnDestino(destinoCounter, numDestinos);
				// Si tienen Localizaciones en origen , deberán tener tambien los campos comunes a origen
				if(hasLocationsOrigen(listadoDAOs.get(0))){
					//putOrigenesEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 1);
					putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					numOrigenes=1;
					putLocationsEnOrigen(origenCounter, numOrigenes);
				// Si no tienen localizaciones
				}else{
					//putOrigenesEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 1);
					putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					putLocationsEnOrigen(origenCounter, numOrigenes);
				}
			// Si no, si tiene destino
			//}else if (listadoDAOs.get(0).getRECORD_NUMBER() != null && isDestino(listadoDAOs.get(0))){
			}else if (listadoDAOs.get(0).getRECORD_NUMBER() != 0 && isDestino(listadoDAOs.get(0))){
				//putOrigenesEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 0);
				putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putLocationsEnOrigen(origenCounter, numOrigenes);
				// Si tienen Localizaciones en destino , deberán tener tambien los campos comunes a destino
				if(hasLocationsDestino(listadoDAOs.get(0))){
					//putDestinosEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 1);
					putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					numDestinos=1;
					putLocationsEnDestino(destinoCounter, numDestinos);
				// Si no tienen localizaciones
				}else{
					//putDestinosEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 1);
					putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 1);
					putLocationsEnDestino(destinoCounter, numDestinos);
				}
			
			}
			//else if(listadoDAOs.get(0).getRECORD_NUMBER() != null){
			else if(listadoDAOs.get(0).getRECORD_NUMBER() != 0){
				// Si no tiene ni origen ni destino lo iniciamos todo a 0
				//putOrigenesEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 0);
				putOrigenesEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putLocationsEnOrigen(origenCounter, numOrigenes);
				//putDestinosEnResponseRecord(Integer.parseInt(listadoDAOs.get(0).getRECORD_NUMBER()), 0);
				putDestinosEnResponseRecord(listadoDAOs.get(0).getRECORD_NUMBER(), 0);
				putLocationsEnDestino(destinoCounter, numDestinos);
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
				//if(listadoDAOs.get(i).getRECORD_NUMBER().equals(listadoDAOs.get(i-1).getRECORD_NUMBER())){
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
		for(String headerValue : TYPE_10_HEADERS_APR2_C1.keySet()){
			ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_HEADERS_APR2_C1.get(headerValue),spreadSheet);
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
	   		
	   		for(String headerValue : TYPE_10_HEADERS_APR2_A.keySet()){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_HEADERS_APR2_A.get(headerValue),spreadSheet);
			}
	   		
	   		for(String headerValue : TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.keySet()){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.get(headerValue),spreadSheet);
			}
	   	}else{
	   		// Para cada origen
			for(int i = 0; i < max_count_Origenes; i++){
				// Escribimos el hueco de al menos una location
				mapLocationsEnOrigen.put(i,mapLocationsEnOrigen.get(i) == 0 ? 1 : mapLocationsEnOrigen.get(i));
				// Escribimos la cabecera común para cada Origen
			   	for(String headerValue : TYPE_10_HEADERS_APR2_A.keySet()){
					ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_HEADERS_APR2_A.get(headerValue)+" "+(i+1),spreadSheet);
				}
			   	// Si solo hay una location o ninguna no hace falta la nomenclatura 1.1, 1.2, etc
				if(mapLocationsEnOrigen.get(i)<=1){
					
			   		// Escribimos la cabecera para cada location/s que vengan dentro de un origen
			   		for(String headerValue : TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.keySet()){
						ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.get(headerValue)+" "+(i+1),spreadSheet);
					}
				   	
				}else if (mapLocationsEnOrigen.get(i)>1){
					for(int j = 0;j < mapLocationsEnOrigen.get(i); j++){
						// Escribimos la cabecera para cada location/s que vengan dentro de un origen
				   		for(String headerValue : TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.keySet()){
							ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.get(headerValue)+" "+(i+1)+"."+(j+1),spreadSheet);
						}
				   	}
				}
			   	
			}
	   	}
	 // Si no tenemos destinos dejamos los huecos
	   	if(max_count_Destinos==0){
	   		
	   		for(String headerValue : TYPE_10_HEADERS_APR2_B.keySet()){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_HEADERS_APR2_B.get(headerValue),spreadSheet);
			}
	   		
	   		for(String headerValue : TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.keySet()){
				ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.get(headerValue),spreadSheet);
			}
	   	}else{
			for(int i = 0; i < max_count_Destinos; i++){
				// Escribimos el hueco de al menos una location
				mapLocationsEnDestino.put(i,mapLocationsEnDestino.get(i) == 0 ? 1 : mapLocationsEnDestino.get(i));
				// Escribimos la cabecera común para cada Destino
			   	for(String headerValue : TYPE_10_HEADERS_APR2_B.keySet()){
					ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_HEADERS_APR2_B.get(headerValue)+" "+(i+1),spreadSheet);
				}
			 	// Si solo hay una location o ninguna no hace falta la nomenclatura 1.1, 1.2, etc
				if(mapLocationsEnDestino.get(i)<=1){
					
			   		// Escribimos la cabecera para cada location/s que vengan dentro de un destino
			   		for(String headerValue : TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.keySet()){
						ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.get(headerValue)+" "+(i+1),spreadSheet);
					}
				   	
				}else if (mapLocationsEnDestino.get(i)>1){
					for(int j = 0;j < mapLocationsEnDestino.get(i); j++){
						// Escribimos la cabecera para cada location/s que vengan dentro de un destino
				   		for(String headerValue : TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.keySet()){
							ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.get(headerValue)+" "+(i+1)+"."+(j+1),spreadSheet);
						}
				   	}
				}
			   	
			}
	   	}
	   	// Escribimos las cabeceras correspondientes a la información común final
	   	for(String headerValue : TYPE_10_HEADERS_APR2_C2.keySet()){
			ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_10_HEADERS_APR2_C2.get(headerValue),spreadSheet);
		}
		
	}
	
	/**
	 * Función para escribir la tabla
	 * Es necesario haber inicializado las variables de clase mediante countMultiplicity
	 * @throws RdhiDAOException 
	 */
	private void writeTable(List<Tipo10TraficoYLocDAO> listadoDAOs) throws RdhiDAOException{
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
	 * @param customTipo10TraficoYLocDAO
	 * @return
	 */
	private boolean isOrigen(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO){
		
		if(!"".equals(customTipo10TraficoYLocDAO.getSENTIDO_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getNUMERO_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getCGI_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getLATITUD_CELDA_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getLONGITUD_CELDA_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getDIRECCION_CELDA_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getPROVINCIA_CELDA_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getIMSI_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getIMEI_ORIGEN())){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO es de tipo destino para el aproach 1
	 * @param customTipo10TraficoYLocDAO
	 * @return
	 */
	private boolean isDestino(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO){
		
		if(!"".equals(customTipo10TraficoYLocDAO.getSENTIDO_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getNUMERO_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getCGI_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getLATITUD_CELDA_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getLONGITUD_CELDA_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getDIRECCION_CELDA_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getPROVINCIA_CELDA_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getIMSI_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getIMEI_DESTINO())){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO tiene localizacion de origen
	 * @param customTipo10TraficoYLocDAO
	 * @return
	 */
	private boolean hasLocationsOrigen(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO){
		
		if(!"".equals(customTipo10TraficoYLocDAO.getCGI_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getLATITUD_CELDA_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getLONGITUD_CELDA_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getDIRECCION_CELDA_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getPROVINCIA_CELDA_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_ORIGEN())){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO tiene localizacion de destino
	 * @param customTipo10TraficoYLocDAO
	 * @return
	 */
	private boolean hasLocationsDestino(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO){
		
		if(!"".equals(customTipo10TraficoYLocDAO.getCGI_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getLATITUD_CELDA_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getLONGITUD_CELDA_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getDIRECCION_CELDA_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getPROVINCIA_CELDA_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_DESTINO())){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO tiene el mismo origen que otro DAO
	 * @param customTipo10TraficoYLocDAO
	 * @return
	 */
	private boolean areEqualsOrigen(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO1,Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO2){
		
		if(customTipo10TraficoYLocDAO1.getSENTIDO_ORIGEN().equals(customTipo10TraficoYLocDAO2.getSENTIDO_ORIGEN())
				&& customTipo10TraficoYLocDAO1.getNUMERO_ORIGEN().equals(customTipo10TraficoYLocDAO2.getNUMERO_ORIGEN())
				&& customTipo10TraficoYLocDAO1.getIMSI_ORIGEN().equals(customTipo10TraficoYLocDAO2.getIMSI_ORIGEN()) 
				&& customTipo10TraficoYLocDAO1.getIMEI_ORIGEN().equals(customTipo10TraficoYLocDAO2.getIMEI_ORIGEN())){
			return true;
		}
		return false;
	}
	
	/**
	 * Funcion para saber si un DAO tiene el mismo destino que otro DAO
	 * @param customTipo10TraficoYLocDAO
	 * @return
	 */
	private boolean areEqualsDestino(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO1,Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO2){
		if(customTipo10TraficoYLocDAO1.getSENTIDO_DESTINO().equals(customTipo10TraficoYLocDAO2.getSENTIDO_DESTINO()) 
				&& customTipo10TraficoYLocDAO1.getNUMERO_DESTINO().equals(customTipo10TraficoYLocDAO2.getNUMERO_DESTINO()) 
				&& customTipo10TraficoYLocDAO1.getIMSI_DESTINO().equals(customTipo10TraficoYLocDAO2.getIMSI_DESTINO()) 
				&& customTipo10TraficoYLocDAO1.getIMEI_DESTINO().equals(customTipo10TraficoYLocDAO2.getIMEI_DESTINO())){
			return true;
		}
		return false;
	}
	
	/**
	 * Función que escrirá los datos de Locations de destino en la fila que 
	 * corresponda segun en currentCol y la filaNueva que tengamos en ese momento
	 * @param customTipo10TraficoYLocDAO contiene los datos a escribir
	 * @throws RdhiDAOException 
	 */
	private void writeLocationsOrigen(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO) throws RdhiDAOException{
		// Solo escribo Location si tiene datos
		if(!"".equals(customTipo10TraficoYLocDAO.getCGI_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getLATITUD_CELDA_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getLONGITUD_CELDA_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getDIRECCION_CELDA_ORIGEN())
				|| !"".equals(customTipo10TraficoYLocDAO.getPROVINCIA_CELDA_ORIGEN()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_ORIGEN())){
			// Escribo los datos de localización
			if(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.CGI_ORIGEN))				filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getCGI_ORIGEN());
			if(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LATITUD_CELDA_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getLATITUD_CELDA_ORIGEN());
			if(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LONGITUD_CELDA_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getLONGITUD_CELDA_ORIGEN());
			if(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.DIRECCION_CELDA_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getDIRECCION_CELDA_ORIGEN());
			if(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.PROVINCIA_CELDA_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(custProvincesDAO.getProvinceName(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_ORIGEN()));
			if(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LOCALIDAD_CELDA_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(custTownsDAO.getTownName(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_ORIGEN()));
			// aumento el contador de las Locations escritas de destino
        	numLocationsOrigen++;
		}
	}

	/**
	 * Función que escrirá los datos de Locations de destino en la fila que 
	 * corresponda segun en currentCol y la filaNueva que tengamos en ese momento
	 * @param customTipo10TraficoYLocDAO contiene los datos a escribir
	 * @throws RdhiDAOException 
	 */
	private void writeLocationsDestinos(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO) throws RdhiDAOException{
		// Solo escribo Location si tiene datos
		if(!"".equals(customTipo10TraficoYLocDAO.getCGI_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getLATITUD_CELDA_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getLONGITUD_CELDA_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getDIRECCION_CELDA_DESTINO()) 
				|| !"".equals(customTipo10TraficoYLocDAO.getPROVINCIA_CELDA_DESTINO())
				|| !"".equals(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_DESTINO())){
			// Escribo los datos de localización
			if(TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.containsKey(ExcelConstants.CGI_DESTINO))					filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getCGI_DESTINO());
			if(TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.containsKey(ExcelConstants.LATITUD_CELDA_DESTINO))		filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getLATITUD_CELDA_DESTINO());
			if(TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.containsKey(ExcelConstants.LONGITUD_CELDA_DESTINO))		filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getLONGITUD_CELDA_DESTINO());
			if(TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.containsKey(ExcelConstants.DIRECCION_CELDA_DESTINO))		filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getDIRECCION_CELDA_DESTINO());
			if(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.PROVINCIA_CELDA_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(custProvincesDAO.getProvinceName(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_DESTINO()));
			if(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LOCALIDAD_CELDA_ORIGEN))	filaNueva.createCell(currentCol++).setCellValue(custTownsDAO.getTownName(customTipo10TraficoYLocDAO.getLOCALIDAD_CELDA_DESTINO()));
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
	private void writeCommonInformationOrigen(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO){
		// Dejo los huecos de los orígenes anteriores
		if(numOrigenes > 0){
			currentCol+=((mapLocationsEnOrigen.get(numOrigenes-1)-numLocationsOrigen)*TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.size());
		}
		numOrigenes++;
		//Escribo la información común de Origen
		if(TYPE_10_HEADERS_APR2_A.containsKey(ExcelConstants.SENTIDO_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(nombresSentido.get(customTipo10TraficoYLocDAO.getSENTIDO_ORIGEN()));
		if(TYPE_10_HEADERS_APR2_A.containsKey(ExcelConstants.NUMERO_ORIGEN))		filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getNUMERO_ORIGEN());
		if(TYPE_10_HEADERS_APR2_A.containsKey(ExcelConstants.IMSI_ORIGEN))			filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getIMSI_ORIGEN());
		if(TYPE_10_HEADERS_APR2_A.containsKey(ExcelConstants.IMEI_ORIGEN))			filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getIMEI_ORIGEN());
    	
    	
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
	private void writeCommonInformationDestino(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO){
		
		if(numDestinos == 0){
			// Si nos hemos quedado a mitar de un origen
			if(numOrigenes>0)
				// pasamos las columnas de los locations que falten
				currentCol+=((mapLocationsEnOrigen.get(numOrigenes-1)-numLocationsOrigen)*TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.size());
			// Nos saltamos los bloques correspondientes a cada origen restante
			for(int i = numOrigenes; i< max_count_Origenes;i++ ){
				currentCol+=(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.size()*mapLocationsEnOrigen.get(i))+TYPE_10_HEADERS_APR2_A.size();
			}
			// Si no hay ningún origen saltamos 1
			if(max_count_Origenes == 0){
				currentCol+=TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.size()+TYPE_10_HEADERS_APR2_A.size();
			}
				
			
		}else{
			// Dejo los huecos del anterior destino
			currentCol+=((mapLocationsEnDestino.get(numDestinos-1)-numLocationsDest)*TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.size());
		}
		numDestinos++;
		//Escribo la información común de destino
		if(TYPE_10_HEADERS_APR2_B.containsKey(ExcelConstants.SENTIDO_DESTINO))filaNueva.createCell(currentCol++).setCellValue(nombresSentido.get(customTipo10TraficoYLocDAO.getSENTIDO_DESTINO()));
		if(TYPE_10_HEADERS_APR2_B.containsKey(ExcelConstants.NUMERO_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getNUMERO_DESTINO());
		if(TYPE_10_HEADERS_APR2_B.containsKey(ExcelConstants.IMSI_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getIMSI_DESTINO());
		if(TYPE_10_HEADERS_APR2_B.containsKey(ExcelConstants.IMEI_DESTINO))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getIMEI_DESTINO());
    	
    	
    	// Reseteo el numero de numLocationsDest
    	numLocationsDest = 0;
	}
	
	/**
	 * Función que creará una nueva fila y la escribirña en filaNueva, reseteando 
	 * los contadores de currentCol y numOrigenes y  numDestinos.
	 * Además esribirá la información común del responseRecord
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeCommonInitialInformationResponseRecord(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO){
		// Creo una nueva fila
		filaNueva = spreadSheet.createRow(++ruferCounter);
		
		// Reseteo el numero de columna 
		currentCol = 0;
		//Escribo la informacion común al record
		if(TYPE_10_HEADERS_APR2_C1.containsKey(ExcelConstants.RECORD_NUMBER))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getRECORD_NUMBER());
		if(TYPE_10_HEADERS_APR2_C1.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getADDITIONAL_CONTACT_INFO());
		if(TYPE_10_HEADERS_APR2_C1.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getADDITIONAL_OTHER_INFO());
		
		// Reseteo el número de orígenes y destinos
		numOrigenes=0;
		numDestinos=0;
	}
	
	/**
	 * Que escribira la información común del record que va al final del registro
	 * @param customTipo17InfoIpYPuertosDAO contiene los datos a escribir
	 */
	private void writeCommonEndInformationResponseRecord(Tipo10TraficoYLocDAO customTipo10TraficoYLocDAO){
		// Si aun no se ha escrito ningun origne nos tenemos que saltar los campos correspondientes a los origenes
		if(numDestinos == 0){
			// Si nos hemos quedado a mitar de un origen
			if(numOrigenes > 0)
				// pasamos las columnas de los locations que falten
				currentCol+=((mapLocationsEnOrigen.get(numOrigenes-1)-numLocationsOrigen)*TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.size());
			// Nos saltamos los bloques correspondientes a cada origen restante
			for(int i = numOrigenes; i< max_count_Origenes;i++ ){
				currentCol+=(TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.size()*(mapLocationsEnOrigen.get(i)))+TYPE_10_HEADERS_APR2_A.size();
			}
			// Si no hay ningún origen saltamos 1
			if(max_count_Origenes == 0){
				currentCol+=TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.size()+TYPE_10_HEADERS_APR2_A.size();
			}
		}
		// Si nos hemos quedados a mitad de un destino
		if(numDestinos > 0)
			// pasamos las columnas de los locations que falten
			currentCol+=((mapLocationsEnDestino.get(numDestinos-1)-numLocationsDest)*TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.size());
		// Nos saltamos los bloques correspondientes a cada destino restante
		for(int i = numDestinos; i< max_count_Destinos;i++ ){
			currentCol+=(TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.size()*(mapLocationsEnDestino.get(i)))+TYPE_10_HEADERS_APR2_B.size();
		}
		// Si no hay ningún destino saltamos 1
		if(max_count_Destinos == 0){
			currentCol+=TYPE_10_MULTIPLICITY_APPROACH2_DESTINO.size()+TYPE_10_HEADERS_APR2_B.size();
		}
		
			
		// Escribimos la información final común al record
		if(TYPE_10_HEADERS_APR2_C2.containsKey(ExcelConstants.FECHA_HORA_INICIO))filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo10TraficoYLocDAO.getFECHA_INICIO()));
		if(TYPE_10_HEADERS_APR2_C2.containsKey(ExcelConstants.FECHA_HORA_FIN))filaNueva.createCell(currentCol++).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(customTipo10TraficoYLocDAO.getFECHA_FIN()));
		if(TYPE_10_HEADERS_APR2_C2.containsKey(ExcelConstants.DURACION))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getDURACION());
		if(TYPE_10_HEADERS_APR2_C2.containsKey(ExcelConstants.TIPO_EVENTO_1))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getTIPO_COMUNICACION_EVENTO());
		if(TYPE_10_HEADERS_APR2_C2.containsKey(ExcelConstants.TIPO_EVENTO_2))filaNueva.createCell(currentCol++).setCellValue(customTipo10TraficoYLocDAO.getTIPO_SERVICIO_EVENTO());
		
		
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
			List<LinkedHashMap<String, String>> cabecera = new ExcelGeneratorHeaderMgr().construirCabecerasTipo10();

			this.TYPE_10_HEADERS_APR2_C1 = cabecera.get(0);
			this.TYPE_10_HEADERS_APR2_A  = cabecera.get(1);
			this.TYPE_10_HEADERS_APR2_B  = cabecera.get(2);
			this.TYPE_10_HEADERS_APR2_C2 = cabecera.get(3);
			this.TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN = cabecera.get(4);
			this.TYPE_10_MULTIPLICITY_APPROACH2_DESTINO = cabecera.get(5);
		}catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 10 definidas por el usuario.");
		}
	}
}
