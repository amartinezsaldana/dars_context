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
import hibernateRspWithControlDaos.Tipo18EmailDAO;
import responseToBean.MapToCustomTipo18DAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 18.
 * @author DARS
 *
 */
public class ExcelGeneratorType18 extends AbstractMgr{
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
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo18EmailDAO> listaDAOs) throws RdhiDAOException, RdhiManagerException {
		try {
			ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
	
		    //Creamos columnas con los valores a devolver en cada record
		   	HSSFRow row0 = spreadSheet.createRow(2);
		   	LinkedHashMap<String, String> mapaCabecera = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_18),ExcelConstants.TYPE_18_HEADERS);

		   	//Construccion de la cabecera.
	  		Iterator<Map.Entry<String, String>> entries = mapaCabecera.entrySet().iterator();
	  		while (entries.hasNext()) {
	  		  Map.Entry<String, String> entry = entries.next();
	  		  ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue(),spreadSheet);
	  		}

			for(Tipo18EmailDAO unDAO : listaDAOs) {
				//Nueva fila
		    	int numCelda = -1;
		    	
				HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
				if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))  			filaNueva.createCell(++numCelda).setCellValue(unDAO.getRECORD_NUMBER());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))  	filaNueva.createCell(++numCelda).setCellValue(unDAO.getADDITIONAL_CONTACT_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))  	filaNueva.createCell(++numCelda).setCellValue(unDAO.getADDITIONAL_OTHER_INFO());
				if(mapaCabecera.containsKey(ExcelConstants.FECHA_ALTA))					filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(unDAO.getFECHA_ALTA()));
				if(mapaCabecera.containsKey(ExcelConstants.FECHA_BAJA))					filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(unDAO.getFECHA_BAJA()));
				if(mapaCabecera.containsKey(ExcelConstants.EMAIL))						filaNueva.createCell(++numCelda).setCellValue(unDAO.getEMAIL());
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
		List<Tipo18EmailDAO> listadoDAOs = new MapToCustomTipo18DAO().mapDAOFromResponse(responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs);
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, ruferCounter);
		return wb;
	}
}