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

import customDaos.WithControl.CustomProvincesDAO;
import customDaos.WithControl.CustomTownsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo15LocalizacionDAO;
import responseToBean.MapToCustomTipo15DAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 15.
 * @author DARS
 *
 */
public class ExcelGeneratorType15 extends AbstractMgr{
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	//Contador para el numero de recordNumber.
	private int ruferCounter = 2;
	private CustomProvincesDAO custProvincesDAO;
	private CustomTownsDAO custTownsDAO;
	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS.
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws RdhiManagerException 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo15LocalizacionDAO> listadoDAOs) throws RdhiManagerException {
		try {
			ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
			custProvincesDAO = new CustomProvincesDAO();
			custTownsDAO = new CustomTownsDAO();
			
			// Creamos columnas con los valores a devolver en cada record
		   	HSSFRow row0 = spreadSheet.createRow(2);
		   	LinkedHashMap<String, String> mapaCabecera = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_15),ExcelConstants.TYPE_15_HEADERS);
			LinkedHashMap<String, String> mapaRepeticion = new LinkedHashMap<String, String>();


		   	//Construccion de la cabecera.
	  		Iterator<Map.Entry<String, String>> entries = mapaCabecera.entrySet().iterator();
	  		while (entries.hasNext()) {
	  		  Map.Entry<String, String> entry = entries.next();
	  		  ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue(),spreadSheet);
	  	   		
	  	   		//Reutilizamos el mapaCabecera para poder quedarnos con la cabecera utilizada en las multiplicidades.
	  	   		if(ExcelConstants.TYPE_15_MULTIPLICITY.contains(entry.getKey())) {
	  	   			mapaRepeticion.put(entry.getKey(), entry.getValue());
	  	   		}
	  		}
		    //Contador máximo de columnas repetidas.
			int max_headerRepetition = 0;
		    //Recorremos todos los records que vengan en la respuesta y vamos anadiendo una columna por cada uno
		    for(int i = 0 ; i < listadoDAOs.size(); i++) {
		    	//Nueva fila
		    	int numCelda = -1;
	
		    	HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
				if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))  			filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getRECORD_NUMBER());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))  	filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getADDITIONAL_CONTACT_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))  	filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getADDITIONAL_OTHER_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_INICIO))			filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_INICIO()));
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_FIN))				filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_FIN()));
		    	if(mapaCabecera.containsKey(ExcelConstants.DURACION))					filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getDURACION());
		    	
		    	if(mapaCabecera.containsKey(ExcelConstants.CGI))						filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getCGI());
		    	if(mapaCabecera.containsKey(ExcelConstants.LATITUD_CELDA))				filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getLATITUD_CELDA());
		    	if(mapaCabecera.containsKey(ExcelConstants.LONGITUD_CELDA))				filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getLONGITUD_CELDA());
		    	if(mapaCabecera.containsKey(ExcelConstants.DIRECCION_CELDA))			filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getDIRECCION_CELDA());
		    	if(mapaCabecera.containsKey(ExcelConstants.PROVINCIA_CELDA))			filaNueva.createCell(++numCelda).setCellValue(custProvincesDAO.getProvinceName(listadoDAOs.get(i).getPROVINCIA_CELDA()));
		    	if(mapaCabecera.containsKey(ExcelConstants.LOCALIDAD_CELDA))			filaNueva.createCell(++numCelda).setCellValue(custTownsDAO.getTownName(listadoDAOs.get(i).getLOCALIDAD_CELDA()));
		    	
		    	boolean multiplicity =  mapaCabecera.containsKey(ExcelConstants.CGI) || mapaCabecera.containsKey(ExcelConstants.LATITUD_CELDA) || mapaCabecera.containsKey(ExcelConstants.LONGITUD_CELDA) || mapaCabecera.containsKey(ExcelConstants.DIRECCION_CELDA) || mapaCabecera.containsKey(ExcelConstants.PROVINCIA_CELDA) || mapaCabecera.containsKey(ExcelConstants.LOCALIDAD_CELDA);
	            //Utilizado para crear columnas dinámicas.
	        	int n_repetitions = 0;
	        	/*Bucle que nos permite añadir nuevas columnas con una nueva línea.
	        	/*Nos meteremos siempre que: no sea el último registro, el siguiente registro y el actual tengan el mismo record number, tengamos una línea en el siguiente registro.*/
	            while(multiplicity && i != listadoDAOs.size()-1 && ( listadoDAOs.get(i).getRECORD_NUMBER() == listadoDAOs.get(i+1).getRECORD_NUMBER() )&& listadoDAOs.get(i+1).getCGI() != null) {
	            	i++;
	            	n_repetitions++;
	            	//Solo se crearan nuevas columnas cuando no se hayan creado anteriormente en otro Registro.
	            	if(n_repetitions > max_headerRepetition) {
	            		for(Map.Entry<String, String> entry : mapaRepeticion.entrySet() ) {
	            	   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue()+" "+(n_repetitions+1),spreadSheet);
	            	   	}
		            	max_headerRepetition = n_repetitions;
	            	}
	            	if(mapaCabecera.containsKey(ExcelConstants.CGI))				filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getCGI());
			    	if(mapaCabecera.containsKey(ExcelConstants.LATITUD_CELDA))		filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getLATITUD_CELDA());
			    	if(mapaCabecera.containsKey(ExcelConstants.LONGITUD_CELDA))		filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getLONGITUD_CELDA());
			    	if(mapaCabecera.containsKey(ExcelConstants.DIRECCION_CELDA))	filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getDIRECCION_CELDA());
			    	if(mapaCabecera.containsKey(ExcelConstants.PROVINCIA_CELDA))	filaNueva.createCell(++numCelda).setCellValue(custProvincesDAO.getProvinceName(listadoDAOs.get(i).getPROVINCIA_CELDA()));
			    	if(mapaCabecera.containsKey(ExcelConstants.LOCALIDAD_CELDA))	filaNueva.createCell(++numCelda).setCellValue(custTownsDAO.getTownName(listadoDAOs.get(i).getLOCALIDAD_CELDA()));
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
		
		List<Tipo15LocalizacionDAO> listadoDAOs = new MapToCustomTipo15DAO().mapDAOFromResponse(responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs);
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, ruferCounter);
		return wb;
	}
}