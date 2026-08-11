package excelGenerators;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import customDaos.WithControl.CustomProvincesDAO;
import customDaos.WithControl.CustomTownsDAO;
import exceptions.RdhiManagerException;
import hibernateRspWithControlDaos.Tipo13TraficoBtsDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;

/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 13.
 * @author DARS
 *
 */
public class ExcelGeneratorType13_APPROACH2 extends AbstractMgr{
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	private int ruferCounter = 2;
	private LinkedHashMap<String,String> TYPE_13_HEADERS_APR2_C1,TYPE_13_HEADERS_APR2_A,TYPE_13_HEADERS_APR2_B, TYPE_13_HEADERS_APR2_C2,TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION;
   	private LinkedHashMap<String , String> nombresSentido;
   	private CustomProvincesDAO custProvincesDAO;
	private CustomTownsDAO custTownsDAO;
	
	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS.
	 * Approach 2
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws Exception 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo13TraficoBtsDAO> listadoDAOs,HSSFWorkbook workbook,HSSFSheet sheet) throws Exception{
		
		// **********************************************************************************
		// Creacion de mapas para ser utilizados como referencia de los nombres de los campos
		// **********************************************************************************
		buildHeaderConstants();
		
		this.spreadSheet = sheet;
		this.wb = workbook;
		custProvincesDAO = new CustomProvincesDAO();
		custTownsDAO = new CustomTownsDAO();
		nombresSentido = ExcelGeneratorUtilitiesMgr.mapeoColumnasOrigenDestino();

	    ExcelGeneratorUtilitiesMgr.setCellStyle(wb);

	    // Creamos columnas con los valores a devolver en cada record
	   	HSSFRow row0 = spreadSheet.createRow(2);
	   	
	   	///////////////////////////////////////////////////////////////////////////////////////////////////////
	   	//OBTENCION DEL MAXIMO NUMERO DE LOCALIZACIONES POR RECORD.
	   	//Se crea dos Maps que serán rellenados con la cantidad de Localizaciones por Record Number (una para origen y otro para destino), siendo este último la clave.
	   	Map<Integer,Integer> mapLocalizacionEnOrigen  = new LinkedHashMap<Integer, Integer>();
	   	Map<Integer,Integer> mapLocalizacionEnDestino = new LinkedHashMap<Integer, Integer>();
	   	for(int i = 0 ; i< listadoDAOs.size() ; i++) {
	   		if(i == 0 ) {
	   			mapLocalizacionEnOrigen.put(listadoDAOs.get(i).getRECORD_NUMBER(), 1);
	   			mapLocalizacionEnDestino.put(listadoDAOs.get(i).getRECORD_NUMBER(), 1);
	   			continue;
	   		}
	   		//Comprobamos que haya una localizacion de Origen en el CustomTipo13DAO.
	   		if(listadoDAOs.get(i).getRECORD_NUMBER() == (listadoDAOs.get(i-1).getRECORD_NUMBER())) {
	   			if(listadoDAOs.get(i).getSENTIDO_ORIGEN().equals(listadoDAOs.get(i-1).getSENTIDO_ORIGEN()) && listadoDAOs.get(i).getNUMERO_ORIGEN().equals(listadoDAOs.get(i-1).getNUMERO_ORIGEN())) {
		   			//Si existe en el Map se le suma uno al valor actual.
		   			if (mapLocalizacionEnOrigen.containsKey(listadoDAOs.get(i).getRECORD_NUMBER())) {
		   				int oldValue = mapLocalizacionEnOrigen.get(listadoDAOs.get(i).getRECORD_NUMBER());
		   				mapLocalizacionEnOrigen.put(listadoDAOs.get(i).getRECORD_NUMBER(), oldValue + 1);
		   			//Si no existe se le inserta en el Map con valor a 1.
		   			} else {
		   				mapLocalizacionEnOrigen.put(listadoDAOs.get(i).getRECORD_NUMBER(), 1);
		   			}
		   		}
		   		//Comprobamos que haya una localizacion de Destino en el CustomTipo13DAO.
		   		if(listadoDAOs.get(i).getRECORD_NUMBER() != 0 && (listadoDAOs.get(i).getSENTIDO_DESTINO().equals(listadoDAOs.get(i-1).getNUMERO_DESTINO()) && listadoDAOs.get(i).getNUMERO_DESTINO().equals(listadoDAOs.get(i-1).getNUMERO_DESTINO()))) {
		   			if (mapLocalizacionEnDestino.containsKey(listadoDAOs.get(i).getRECORD_NUMBER())) {
		   				int oldValue = mapLocalizacionEnDestino.get(listadoDAOs.get(i).getRECORD_NUMBER());
		   				mapLocalizacionEnDestino.put(listadoDAOs.get(i).getRECORD_NUMBER(), oldValue + 1);
		   			}
		   		}
	   		}else {
	   			mapLocalizacionEnDestino.put(listadoDAOs.get(i).getRECORD_NUMBER(), 1);
	   			mapLocalizacionEnOrigen.put(listadoDAOs.get(i).getRECORD_NUMBER(), 1);
	   		}
	   		
	   	}
	   	///////////////////////////////////////////////////////////////////////////////////////////////////////
	   	//CREACION DE LA CABECERA
	   	//Recogemos el valor máximo de Origenes y Destinos. 
	   	//Cada uno de estos representa el numero de bloques de Origen como bloques de Destino que van a existir en el sistema.
	   	int max_count_destino = 0 , max_count_origen = 0;
	   	if(mapLocalizacionEnOrigen.values().size() > 0) {
	   		max_count_origen = Collections.max(mapLocalizacionEnOrigen.values());
	   	}
		if(mapLocalizacionEnDestino.values().size() > 0) {
			max_count_destino = Collections.max(mapLocalizacionEnDestino.values());
		}
		//Creamos diferentes Maps con la posicion del elemento y su nombre modificado del fichero de configuracion de Excel.
		
		//Campos iniciales con multiplicidad 1
	   	for(String headerValue : (TYPE_13_HEADERS_APR2_C1.keySet())){
	   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_C1.get(headerValue),spreadSheet);
	   	}
   		//Generacion de la Cabecera de todo el Origen.
	   	for(String headerValue : (TYPE_13_HEADERS_APR2_A.keySet())){
	   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_A.get(headerValue),spreadSheet);
	   	}
	   	//N localizaciones de origen, siendo N max_count_origen.
	   	for(int i = 1 ; i <= max_count_origen; i++) {
		   	for(String headerValue : (TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.keySet())){
		   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.get(headerValue)+" "+i,spreadSheet);
		   	}
	   	}
	   	//Cabecera con multiplicidad 1 del Destino.
	   	for(String headerValue : (TYPE_13_HEADERS_APR2_B.keySet())){
	   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_B.get(headerValue),spreadSheet);
	   	}
	   	//N localizaciones de destino, siendo N max_count_destino.
	   	for(int i = 1 ; i <= max_count_destino ; i++) {
	   		for(String headerValue : (TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.keySet())){
		   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.get(headerValue)+" "+i,spreadSheet);
		   	}
	   	}
	   	//Campos restantes con multiplicidad 1
	   	for(String headerValue : (TYPE_13_HEADERS_APR2_C2.keySet())){
	   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,TYPE_13_HEADERS_APR2_C2.get(headerValue),spreadSheet);
	   	}
	   	///////////////////////////////////////////////////////////////////////////////////////////////////////
	   	//INSERCION DE VALORES EN LAS CELDAS DEL XLS.
	    //Recorremos todos los records que vengan en la respuesta y vamos anadiendo una columna por cada uno
	    for(int i = 0 ; i < listadoDAOs.size(); i++) {
    	    //Utilizado para crear columnas dinámicas.
        	int counterCellLine = -1;
        	//Nos servirá para mantener la correspondencia cuando lleguemos a modificar los Destinos.
        	int iter_value = i;
	    	//Nueva fila.
	    	HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
	    	//Cabecera de Origen.
	    	if(TYPE_13_HEADERS_APR2_C1.containsKey(ExcelConstants.RECORD_NUMBER)) 				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getRECORD_NUMBER());
	    	if(TYPE_13_HEADERS_APR2_C1.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO)) 	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getADDITIONAL_CONTACT_INFO());
	    	if(TYPE_13_HEADERS_APR2_C1.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO)) 		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getADDITIONAL_OTHER_INFO());
	    	if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.SENTIDO_ORIGEN))  				filaNueva.createCell(++counterCellLine).setCellValue(nombresSentido.get(listadoDAOs.get(i).getSENTIDO_ORIGEN()));
			if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.NUMERO_ORIGEN))  				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNUMERO_ORIGEN());
			if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.IMSI_ORIGEN)) 					filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMSI_ORIGEN());
			if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.IMEI_ORIGEN)) 					filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMEI_ORIGEN());
	    	
			if(max_count_origen > 0){
	    		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.NOMBRE_CLIENTE_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNOMBRE_CLIENTE_ORIGEN());
	    		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.APELLIDO_CLIENTE_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getAPELLIDO_CLIENTE_ORIGEN());
	    		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.DIRECCION_CLIENTE_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDIRECCION_CLIENTE_ORIGEN());
	    		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.TIPO_DOCUMENTO_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_DOCUMENTO_ORIGEN());
	    		if(TYPE_13_HEADERS_APR2_A.containsKey(ExcelConstants.DOCUMENTO_ORIGEN))			filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDOCUMENTO_ORIGEN());
		    	//Primeras celdas con el primer origen.
		    	if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.CGI_ORIGEN)) 				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getCGI_ORIGEN());
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LATITUD_CELDA_ORIGEN)) 		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLATITUD_CELDA_ORIGEN());
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LONGITUD_CELDA_ORIGEN)) 	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLONGITUD_CELDA_ORIGEN());
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.DIRECCION_CELDA_ORIGEN)) 	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDIRECCION_CELDA_ORIGEN());
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.PROVINCIA_CELDA_ORIGEN)) 	filaNueva.createCell(++counterCellLine).setCellValue(custProvincesDAO.getProvinceName(listadoDAOs.get(i).getPROVINCIA_CELDA_ORIGEN()));
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LOCALIDAD_CELDA_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(custTownsDAO.getTownName(listadoDAOs.get(i).getLOCALIDAD_CELDA_ORIGEN()));
	    	}
	    	
	    	//Numero de Origenes insertados. De esta forma controlamos cuantos destinos hemos insertado ( para que no superen el máximo o se líe).
	    	int n_repetitions_origin = 1;
	    	//Relleno de los diferentes origenes.
            while(n_repetitions_origin < max_count_origen && i != listadoDAOs.size()-1 && 
            		//(listadoDAOs.get(i).getRECORD_NUMBER() != null && listadoDAOs.get(i+1).getRECORD_NUMBER() != null && listadoDAOs.get(i).getRECORD_NUMBER().equals(listadoDAOs.get(i+1).getRECORD_NUMBER())) && 
            		(listadoDAOs.get(i).getRECORD_NUMBER() != 0 && listadoDAOs.get(i+1).getRECORD_NUMBER() != 0 && (listadoDAOs.get(i).getRECORD_NUMBER() == (listadoDAOs.get(i+1).getRECORD_NUMBER())) )&&
            		(listadoDAOs.get(i).getNUMERO_ORIGEN() != null && listadoDAOs.get(i+1).getNUMERO_ORIGEN() != null && listadoDAOs.get(i).getNUMERO_ORIGEN().equals(listadoDAOs.get(i+1).getNUMERO_ORIGEN()))){
            	i++;
            	n_repetitions_origin++;
            	if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.CGI_ORIGEN)) 				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getCGI_ORIGEN());
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LATITUD_CELDA_ORIGEN)) 		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLATITUD_CELDA_ORIGEN());
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LONGITUD_CELDA_ORIGEN)) 	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLONGITUD_CELDA_ORIGEN());
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.DIRECCION_CELDA_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDIRECCION_CELDA_ORIGEN());
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.PROVINCIA_CELDA_ORIGEN)) 	filaNueva.createCell(++counterCellLine).setCellValue(custProvincesDAO.getProvinceName(listadoDAOs.get(i).getPROVINCIA_CELDA_ORIGEN()));
				if(TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.containsKey(ExcelConstants.LOCALIDAD_CELDA_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(custTownsDAO.getTownName(listadoDAOs.get(i).getLOCALIDAD_CELDA_ORIGEN()));
        	}
            //Se le suma 6 para dejar huecos en el caso de que tenga menos Origenes que el máximo
    		while(n_repetitions_origin < max_count_origen) {
    			counterCellLine += TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.size();
    			n_repetitions_origin++;
    		}
    		//Volvemos al iterador original, modificado previamente.
    		int maxIteracionOrigenes = i;
    		i = iter_value;
	    	//Cabecera de Destino
    			if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.SENTIDO_DESTINO)) 	filaNueva.createCell(++counterCellLine).setCellValue(nombresSentido.get(listadoDAOs.get(i).getSENTIDO_DESTINO()));
    			if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.NUMERO_DESTINO)) 	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNUMERO_DESTINO());
    			if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.IMSI_DESTINO)) 	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMSI_DESTINO());
    			if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.IMEI_DESTINO)) 	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMEI_DESTINO());
	    	
    			if(max_count_destino > 0){
		    		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.NOMBRE_CLIENTE_DESTINO)) filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNOMBRE_CLIENTE_DESTINO());
		    		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.APELLIDO_CLIENTE_DESTINO)) filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getAPELLIDO_CLIENTE_DESTINO());
		    		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.DIRECCION_CLIENTE_DESTINO)) filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDIRECCION_CLIENTE_DESTINO());
		    		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.TIPO_DOCUMENTO_DESTINO)) filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_DOCUMENTO_DESTINO());
		    		if(TYPE_13_HEADERS_APR2_B.containsKey(ExcelConstants.DOCUMENTO_DESTINO)) filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDOCUMENTO_DESTINO());    
			    	
			    	//Columnas referentes a la primera localización que pueda tener el Destino.
			    	if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.CGI_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getCGI_DESTINO());
	    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LATITUD_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLATITUD_CELDA_DESTINO());
	    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LONGITUD_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLONGITUD_CELDA_DESTINO());
	    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.DIRECCION_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDIRECCION_CELDA_DESTINO());
	    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.PROVINCIA_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(custProvincesDAO.getProvinceName(listadoDAOs.get(i).getPROVINCIA_CELDA_DESTINO()));
	    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LOCALIDAD_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(custTownsDAO.getTownName(listadoDAOs.get(i).getLOCALIDAD_CELDA_DESTINO()));
    			}
	    	//Numero de Destinos insertados. De esta forma controlamos cuantos destinos hemos insertado ( para que no superen el máximo o se líe).
	    	int n_repetitions_destino = 1;
        	/*Bucle que nos permite añadir nuevas columnas con una nueva línea.
        	/*Nos meteremos siempre que: no sea el último registro, el siguiente registro y el actual tengan el mismo record number, tengamos una línea en el siguiente registro.*/
            while(n_repetitions_destino < max_count_destino && i != listadoDAOs.size()-1 && 
            		//(listadoDAOs.get(i).getRECORD_NUMBER() != null && listadoDAOs.get(i+1).getRECORD_NUMBER() != null && listadoDAOs.get(i).getRECORD_NUMBER().equals(listadoDAOs.get(i+1).getRECORD_NUMBER())) &&
            		(listadoDAOs.get(i).getRECORD_NUMBER() != 0 && listadoDAOs.get(i+1).getRECORD_NUMBER() != 0 && ( listadoDAOs.get(i).getRECORD_NUMBER() == (listadoDAOs.get(i+1).getRECORD_NUMBER())) )&&
            		(listadoDAOs.get(i).getNUMERO_DESTINO() != null && listadoDAOs.get(i+1).getNUMERO_DESTINO() != null && listadoDAOs.get(i).getNUMERO_DESTINO().equals(listadoDAOs.get(i+1).getNUMERO_DESTINO()))){
            	i++;
            	n_repetitions_destino++;
            	if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.CGI_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getCGI_DESTINO());
    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LATITUD_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLATITUD_CELDA_DESTINO());
    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LONGITUD_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLONGITUD_CELDA_DESTINO());
    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.DIRECCION_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDIRECCION_CELDA_DESTINO());
    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.PROVINCIA_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(custProvincesDAO.getProvinceName(listadoDAOs.get(i).getPROVINCIA_CELDA_DESTINO()));
    			if(TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.containsKey(ExcelConstants.LOCALIDAD_CELDA_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(custTownsDAO.getTownName(listadoDAOs.get(i).getLOCALIDAD_CELDA_DESTINO()));
        	}
            //Se le suma 6 porque es el numero de columnas que un bloque Destino tiene. Si sucede que tenemos un listDao con un menor numero de Destinos que el máximo
            //deberemos de omitirlas, esto se consigue aumentando el contador de counterCellLine hasta el punto de escritura final.
    		while(n_repetitions_destino < max_count_destino) {
	    		counterCellLine += TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.size();
	    		n_repetitions_destino++;
    		}
    		//Volvemos al iterador original, modificado previamente.
    		int maxIteracionDestino = i;
    		i = iter_value;
    		//Columnas finales, con multiplicidad 1.
    		
    		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.FECHA_HORA_INICIO)) filaNueva.createCell(++counterCellLine).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_INICIO()));
    		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.FECHA_HORA_FIN)) filaNueva.createCell(++counterCellLine).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_FIN()));
    		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.DURACION)) filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDURACION());
    		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.TIPO_EVENTO_1)) filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_COMUNICACION_EVENTO());
    		if(TYPE_13_HEADERS_APR2_C2.containsKey(ExcelConstants.TIPO_EVENTO_2)) filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_SERVICIO_EVENTO());
    		
	    	//Correccion final tras los múltiples Origenes y Destinos.
	    	i = (maxIteracionOrigenes > maxIteracionDestino ? maxIteracionOrigenes : maxIteracionDestino);
    	}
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