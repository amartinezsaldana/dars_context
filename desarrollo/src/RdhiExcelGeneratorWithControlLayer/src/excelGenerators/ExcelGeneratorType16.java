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
import hibernateRspWithControlDaos.Tipo16TitularInternetDAO;
import responseToBean.MapToCustomTipo16DAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase encargada de generar los Excels para las peticiones de Resultado ETSI 16.
 * @author DARS
 *
 */
public class ExcelGeneratorType16 extends AbstractMgr{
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
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo16TitularInternetDAO> listadoDAOs) throws RdhiManagerException {
		try {
			ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
	
			// Creamos columnas con los valores a devolver en cada record
		   	HSSFRow row0 = spreadSheet.createRow(2);
		   	LinkedHashMap<String, String> mapaCabecera = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_16),ExcelConstants.TYPE_16_HEADERS);

		   	//Construccion de la cabecera.
	  		Iterator<Map.Entry<String, String>> entries = mapaCabecera.entrySet().iterator();
	  		while (entries.hasNext()) {
	  		  Map.Entry<String, String> entry = entries.next();
	  		  ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue(),spreadSheet);
	  		}
	  		
		   	//Contador para el numero de recordNumber.
		    //Recorremos todos los records que vengan en la respuesta y vamos anadiendo una columna por cada uno
		    for(int i = 0 ; i < listadoDAOs.size(); i++) {
		    	//Nueva fila
		    	int numCelda = -1;
		    	
		    	HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
				if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getRECORD_NUMBER());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getADDITIONAL_CONTACT_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))  filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getADDITIONAL_OTHER_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.APELLIDO_CLIENTE))filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getAPELLIDO_CLIENTE());
		    	if(mapaCabecera.containsKey(ExcelConstants.NOMBRE_CLIENTE))filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getNOMBRE_CLIENTE());
		    	if(mapaCabecera.containsKey(ExcelConstants.DIRECCION_CLIENTE))filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getDIRECCION_CLIENTE());
		    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_DOCUMENTO))filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getTIPO_DOCUMENTO());
		    	if(mapaCabecera.containsKey(ExcelConstants.DOCUMENTO))filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getDOCUMENTO());
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_INICIO))filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_INICIO()));
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_FIN))filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_FIN()));
		    	if(mapaCabecera.containsKey(ExcelConstants.DURACION))filaNueva.createCell(++numCelda).setCellValue(listadoDAOs.get(i).getDURACION());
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
		List<Tipo16TitularInternetDAO> listadoDAOs = new MapToCustomTipo16DAO().mapDAOFromResponse(responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs);
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, ruferCounter);
		return wb;
	}
}