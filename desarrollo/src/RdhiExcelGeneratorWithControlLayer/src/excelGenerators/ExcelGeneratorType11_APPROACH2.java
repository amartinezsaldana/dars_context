package excelGenerators;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import exceptions.RdhiManagerException;
import hibernateRspWithControlDaos.Tipo11TraficoDatosDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;

/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 11.
 * @author DARS
 *
 */
public class ExcelGeneratorType11_APPROACH2 extends AbstractMgr{
	private int ruferCounter = 2;


	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS.
	 * Approach 2
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws RdhiManagerException 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo11TraficoDatosDAO> listadoDAOs,HSSFWorkbook workbook,HSSFSheet sheet) throws RdhiManagerException {
		ExcelGeneratorUtilitiesMgr.setCellStyle(workbook);
		try {
		    // Creamos columnas con los valores a devolver en cada record
		   	HSSFRow row0 = sheet.createRow(2);
		   	LinkedHashMap<String, String> mapaCabecera  = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_11),ExcelConstants.TYPE_11_HEADERS);
		   	LinkedHashMap<String , String> nombresSentido = ExcelGeneratorUtilitiesMgr.mapeoColumnasOrigenDestino();


		   	//Construccion de la cabecera.
	  		Iterator<Map.Entry<String, String>> entries = mapaCabecera.entrySet().iterator();
	  		while (entries.hasNext()) {
	  		  Map.Entry<String, String> entry = entries.next();
	  		  ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue(),sheet);
	  		}
		   	///////////////////////////////////////////////////////////////////////////////////////////////////////
		   	//INSERCION DE VALORES EN LAS CELDAS DEL XLS.
		    //Recorremos todos los records que vengan en la respuesta y vamos anadiendo una columna por cada uno
		    for(int i = 0 ; i < listadoDAOs.size(); i++) {
	    	    //Utilizado para crear columnas dinámicas.
	        	int counterCellLine = -1;
		    	//Nueva fila.
		    	HSSFRow filaNueva = sheet.createRow(++ruferCounter);
		    	//Cabecera de Origen.
		    	if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getRECORD_NUMBER());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getADDITIONAL_CONTACT_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getADDITIONAL_OTHER_INFO());
		    	if(mapaCabecera.containsKey(ExcelConstants.SENTIDO_ORIGEN))				filaNueva.createCell(++counterCellLine).setCellValue(nombresSentido.get(listadoDAOs.get(i).getSENTIDO_ORIGEN()));
		    	if(mapaCabecera.containsKey(ExcelConstants.LINEA_ORIGEN))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLINEA_ORIGEN());
		    	if(mapaCabecera.containsKey(ExcelConstants.IMSI_ORIGEN))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMSI_ORIGEN());
		    	if(mapaCabecera.containsKey(ExcelConstants.IMEI_ORIGEN))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMEI_ORIGEN());
		    	//Cabecera de Destino
		    	if(mapaCabecera.containsKey(ExcelConstants.SENTIDO_DESTINO))			filaNueva.createCell(++counterCellLine).setCellValue(nombresSentido.get(listadoDAOs.get(i).getSENTIDO_DESTINO()));
		    	if(mapaCabecera.containsKey(ExcelConstants.LINEA_DESTINO))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getLINEA_DESTINO());
		    	if(mapaCabecera.containsKey(ExcelConstants.IMSI_DESTINO))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMSI_DESTINO());
		    	if(mapaCabecera.containsKey(ExcelConstants.IMEI_DESTINO))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMEI_DESTINO());
		    	//Cabecera de datos genericos.
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_INICIO))			filaNueva.createCell(++counterCellLine).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_INICIO()));
		    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_FIN))				filaNueva.createCell(++counterCellLine).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_FIN()));
		    	if(mapaCabecera.containsKey(ExcelConstants.DURACION))					filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDURACION());
	    	}
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage(),e);
		}
	  return workbook;
	}
}