package excelGenerators;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo01TitularTelefoniaDAO;
import responseToBean.MapToCustomTipo01DAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 1.
 * @author DARS
 *
 */
public class ExcelGeneratorType01 extends AbstractMgr{
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	//Contador para el numero de recordNumber.
	private int ruferCounter = 2;
	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS.
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws RdhiManagerException 
	 */
	//public HSSFWorkbook generateExcelFromListDaos(List<CustomTipo01TitularTelefoniaDAO> listadoDAOs) throws RdhiManagerException {
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo01TitularTelefoniaDAO> listadoDAOs) throws RdhiManagerException {
		try {

			ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
	
		    // Creamos columnas con los valores a devolver en cada record
		   	HSSFRow row0 = spreadSheet.createRow(2);
		   	LinkedHashMap<String, String> mapaCabecera = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_01),ExcelConstants.TYPE_01_HEADERS);
			LinkedHashMap<String, String> mapaRepeticion = new LinkedHashMap<String, String>();

			//Construccion de la cabecera.
			Iterator<Map.Entry<String, String>> entries = mapaCabecera.entrySet().iterator();
			while (entries.hasNext()) {
			  Map.Entry<String, String> entry = entries.next();
			  ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue(),spreadSheet);
		   		//Reutilizamos el mapaCabecera para poder quedarnos con la cabecera utilizada en las multiplicidades.
		   		if(ExcelConstants.TYPE_01_MULTIPLICITY.contains(entry.getKey())) {
		   			mapaRepeticion.put(entry.getKey(), entry.getValue());
		   		}
			}
			
		    //Contador máximo de columnas repetidas.
			int max_headerRepetition = 0;
			boolean multiplicidad;
		    //Recorremos todos los records que vengan en la respuesta y vamos anadiendo una columna por cada uno
		    for(int i = 0 ; i < listadoDAOs.size(); i++) {
		    	//Nueva fila
		    	HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
		    	int numCelda = -1;
		    	if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))  		  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getRECORD_NUMBER());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getADDITIONAL_CONTACT_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))    filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getADDITIONAL_OTHER_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.APELLIDO_CLIENTE))  		  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getAPELLIDO_CLIENTE());
		    	if(mapaCabecera.containsKey(ExcelConstants.NOMBRE_CLIENTE))  		  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getNOMBRE_CLIENTE());
		    	if(mapaCabecera.containsKey(ExcelConstants.DOMICILIO))  			  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getDOMICILIO());
		    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_DOCUMENTO))  	      filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getTIPO_DOCUMENTO());
		    	if(mapaCabecera.containsKey(ExcelConstants.DOCUMENTO))  			  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getDOCUMENTO());
		    	if(mapaCabecera.containsKey(ExcelConstants.LINEA))  				  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getLINEA());
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_ALTA))  			  filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_ALTA()));
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_BAJA)) 			  filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_BAJA()));
		    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_CONTRATO)) 			  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getTIPO_CONTRATO());
		    	
				multiplicidad = mapaCabecera.containsKey(ExcelConstants.LINEA) || mapaCabecera.containsKey(ExcelConstants.FECHA_ALTA) || mapaCabecera.containsKey(ExcelConstants.FECHA_BAJA) || mapaCabecera.containsKey(ExcelConstants.TIPO_CONTRATO);
				
	            //Utilizado para crear columnas dinámicas.
	        	int n_repetitions = 0;
	        	/*Bucle que nos permite añadir nuevas columnas con una nueva línea.
	        	/*Nos meteremos siempre que: no sea el último registro, el siguiente registro y el actual tengan el mismo record number, tengamos una línea en el siguiente registro.*/
	            //while(multiplicidad && i != listadoDAOs.size()-1 && listadoDAOs.get(i).getRECORD_NUMBER().equals(listadoDAOs.get(i+1).getRECORD_NUMBER()) && listadoDAOs.get(i+1).getLINEA() != null) {
	        	while(multiplicidad && i != listadoDAOs.size()-1 && (listadoDAOs.get(i).getRECORD_NUMBER() == (listadoDAOs.get(i+1).getRECORD_NUMBER() ) ) && listadoDAOs.get(i+1).getLINEA() != null) {
	            	i++;
	            	n_repetitions++;
	            	//Solo se crearan nuevas columnas cuando no se hayan creado anteriormente en otro Registro.
	            	if(n_repetitions > max_headerRepetition) {
	            		for(Map.Entry<String, String> entry : mapaRepeticion.entrySet() ) {
	            	   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue()+" "+(n_repetitions+1),spreadSheet);
	            	   	}
		            	max_headerRepetition = n_repetitions;
	            	}
	            	if(mapaCabecera.containsKey(ExcelConstants.LINEA))         filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getLINEA());
	            	if(mapaCabecera.containsKey(ExcelConstants.FECHA_ALTA))    filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_ALTA()));
			    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_BAJA))    filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_BAJA()));
			    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_CONTRATO)) filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getTIPO_CONTRATO());
	        	}
	    	}
		} catch (FileNotFoundException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage(),e);
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage(),e);
		} catch (URISyntaxException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage(),e);
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage(),e);
		}
	  return wb;
	}
	/**
	 * Metodo que se encarga de la generación de los Excel. 
	 * En un primer momento llamará a un MapToCustom que transformará la List<Record> en List<DAO>
	 * Finalmente se escribirá la información de la List<DAO> en un HSSFWorkbook.
	 * @throws RdhiManagerException 
	 */
	public HSSFWorkbook fillExcelInformation(HSSFSheet spreadSheet,	List<ResponseRecord> responseRecord, HSSFWorkbook wb,AdditionalInformation additionalInformation) throws RdhiDAOException, RdhiManagerException {
		
		//Mapeo de Record a Bean.
		//List<CustomTipo01TitularTelefoniaDAO> listadoDAOs = new MapToCustomTipo01DAO().mapDAOFromResponse(responseRecord);
		List<Tipo01TitularTelefoniaDAO> listadoDAOs = new MapToCustomTipo01DAO().mapDAOFromResponse(responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs);
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, ruferCounter);
		return wb;
	}
}