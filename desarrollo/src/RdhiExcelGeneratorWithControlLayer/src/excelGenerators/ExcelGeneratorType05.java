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
import hibernateRspWithControlDaos.Tipo05MsisdnDAO;
import responseToBean.MapToCustomTipo05DAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 5.
 * @author DARS
 *
 */
public class ExcelGeneratorType05 extends AbstractMgr{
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
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo05MsisdnDAO> listadoDAOs) throws RdhiDAOException, RdhiManagerException {
		try {
			
			ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
		
			// Creamos columnas con los valores a devolver en cada record
		   	HSSFRow row0 = spreadSheet.createRow(2);
		   	LinkedHashMap<String, String> mapaCabecera = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_05),ExcelConstants.TYPE_05_HEADERS);

		   	//Construccion de la cabecera.
	  		Iterator<Map.Entry<String, String>> entries = mapaCabecera.entrySet().iterator();
	  		while (entries.hasNext()) {
	  		  Map.Entry<String, String> entry = entries.next();
	  		  ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue(),spreadSheet);
	  		}
		    //Contador máximo de columnas repetidas.
			int max_headerRepetition = 0;
			for(int i = 0 ; i < listadoDAOs.size(); i++) {
				HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
		    	int numCelda = -1;
				if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))  			filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getRECORD_NUMBER());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))  	filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getADDITIONAL_CONTACT_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO)) 	 	filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getADDITIONAL_OTHER_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_EVENTO))			filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_EVENTO()));
		    	if(mapaCabecera.containsKey(ExcelConstants.MSISDN))						filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getMSISDN());
	
		    	//Utilizado para crear columnas dinámicas.
	        	int n_repetitions = 0;
	        	/*Bucle que nos permite añadir nuevas columnas con una nueva línea.
	        	/*Nos meteremos siempre que: no sea el último registro, el siguiente registro y el actual tengan el mismo record number, tengamos una línea en el siguiente registro.*/
	            while(mapaCabecera.containsKey(ExcelConstants.MSISDN) && i != listadoDAOs.size()-1 && ( listadoDAOs.get(i).getRECORD_NUMBER() == listadoDAOs.get(i+1).getRECORD_NUMBER() )&& listadoDAOs.get(i+1).getMSISDN() != null) {
	            	i++;
	            	n_repetitions++;
	            	//Solo se crearan nuevas columnas cuando no se hayan creado anteriormente en otro Registro.
	            	if(n_repetitions>max_headerRepetition) {
	            		
            	   		ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,mapaCabecera.get(ExcelConstants.MSISDN)+" "+(n_repetitions+1),spreadSheet);
		            	max_headerRepetition = n_repetitions;
	            	}
	            	filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getMSISDN());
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
		
		//Mapeo de Record a DAO.
		List<Tipo05MsisdnDAO> listadoDAOs = new MapToCustomTipo05DAO().mapDAOFromResponse(responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs);
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, ruferCounter);
		return wb;
	}
}