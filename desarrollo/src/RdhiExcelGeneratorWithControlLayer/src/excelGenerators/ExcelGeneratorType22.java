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
import hibernateRspWithControlDaos.Tipo22TitularEmailDAO;
import responseToBean.MapToCustomTipo22DAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 22.
 * @author DARS
 *
 */
public class ExcelGeneratorType22 extends AbstractMgr{

	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	private int ruferCounter = 2;
	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS.
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws RdhiManagerException 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo22TitularEmailDAO> listadoDAOs) throws RdhiDAOException, RdhiManagerException {
		try {
			ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
	
		 // Creamos columnas con los valores a devolver en cada record
		   	HSSFRow row0 = spreadSheet.createRow(2);
		   	LinkedHashMap<String, String> mapaCabecera = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_22),ExcelConstants.TYPE_22_HEADERS);

		   	//Construccion de la cabecera.
	  		Iterator<Map.Entry<String, String>> entries = mapaCabecera.entrySet().iterator();
	  		while (entries.hasNext()) {
	  		  Map.Entry<String, String> entry = entries.next();
	  		  ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue(),spreadSheet);
	  		}
	
			for(Tipo22TitularEmailDAO unDAO : listadoDAOs) {
				//Nueva fila
		    	int numCelda = -1;
		    	
				HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
				if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))				filaNueva.createCell(++numCelda).setCellValue(unDAO.getRECORD_NUMBER());
				if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))	filaNueva.createCell(++numCelda).setCellValue(unDAO.getADDITIONAL_CONTACT_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))		filaNueva.createCell(++numCelda).setCellValue(unDAO.getADDITIONAL_OTHER_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_ALTA))					filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(unDAO.getFECHA_ALTA()));
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_BAJA))					filaNueva.createCell(++numCelda).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(unDAO.getFECHA_BAJA()));
		    	if(mapaCabecera.containsKey(ExcelConstants.APELLIDO_CLIENTE))			filaNueva.createCell(++numCelda).setCellValue(unDAO.getAPELLIDO_CLIENTE());
		    	if(mapaCabecera.containsKey(ExcelConstants.NOMBRE_CLIENTE))				filaNueva.createCell(++numCelda).setCellValue(unDAO.getNOMBRE_CLIENTE());
		    	if(mapaCabecera.containsKey(ExcelConstants.DIRECCION_CLIENTE))			filaNueva.createCell(++numCelda).setCellValue(unDAO.getDIRECCION_CLIENTE());
		    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_DOCUMENTO))				filaNueva.createCell(++numCelda).setCellValue(unDAO.getTIPO_DOCUMENTO());
		    	if(mapaCabecera.containsKey(ExcelConstants.DOCUMENTO))					filaNueva.createCell(++numCelda).setCellValue(unDAO.getDOCUMENTO());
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
		List<Tipo22TitularEmailDAO> listadoDAOs = new MapToCustomTipo22DAO().mapDAOFromResponse(responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs);
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, ruferCounter);
		return wb;
	}
}
