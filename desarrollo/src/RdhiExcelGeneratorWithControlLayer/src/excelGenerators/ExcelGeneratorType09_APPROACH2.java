package excelGenerators;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import exceptions.RdhiManagerException;
import hibernateRspWithControlDaos.Tipo09TraficoDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;

/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 9.
 * @author DARS
 *
 */
public class ExcelGeneratorType09_APPROACH2 extends AbstractMgr{
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	private	int ruferCounter = 2;
	
	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS.
	 * Approach 2
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws Exception 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws RdhiManagerException 
	 * @throws FileNotFoundException 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo09TraficoDAO> listadoDAOs,HSSFWorkbook workbook,HSSFSheet sheet) throws FileNotFoundException, RdhiManagerException, IOException, URISyntaxException, Exception {
	    wb = workbook;
	    spreadSheet=sheet;
		ExcelGeneratorUtilitiesMgr.setCellStyle(wb);
		LinkedHashMap<String , String> nombresSentido = ExcelGeneratorUtilitiesMgr.mapeoColumnasOrigenDestino();
		
	    // Creamos columnas con los valores a devolver en cada record
	   	HSSFRow row0 = spreadSheet.createRow(2);
	   	
	   	// Creamos columnas con los valores a devolver en cada record
	   	LinkedHashMap<String, String> mapaCabecera  = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_09),ExcelConstants.TYPE_09_HEADERS);
		
	   	//Construccion de la cabecera.
	   	for(String headerValue : mapaCabecera.keySet()){
			ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,mapaCabecera.get(headerValue),spreadSheet);
		}
	   	///////////////////////////////////////////////////////////////////////////////////////////////////////
	   	//INSERCION DE VALORES EN LAS CELDAS DEL XLS.
	    //Recorremos todos los records que vengan en la respuesta y vamos anadiendo una columna por cada uno
	    for(int i = 0 ; i < listadoDAOs.size(); i++) {
    	    //Utilizado para crear columnas dinámicas.
        	int counterCellLine = -1;
	    	//Nueva fila.
	    	HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
	    	//Cabecera de Origen.
	    	if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getRECORD_NUMBER());
	    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getADDITIONAL_CONTACT_INFO());
	    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getADDITIONAL_OTHER_INFO());
	    	if(mapaCabecera.containsKey(ExcelConstants.SENTIDO_ORIGEN))filaNueva.createCell(++counterCellLine).setCellValue(nombresSentido.get(listadoDAOs.get(i).getSENTIDO_ORIGEN()));
	    	if(mapaCabecera.containsKey(ExcelConstants.NUMERO_ORIGEN))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNUMERO_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.IMSI_ORIGEN))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMSI_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.IMEI_ORIGEN))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMEI_ORIGEN());
	    	//Cabecera de Destino
	    	if(mapaCabecera.containsKey(ExcelConstants.SENTIDO_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(nombresSentido.get(listadoDAOs.get(i).getSENTIDO_DESTINO()));
	    	if(mapaCabecera.containsKey(ExcelConstants.NUMERO_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNUMERO_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.IMSI_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMSI_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.IMEI_DESTINO))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMEI_DESTINO());
	    	//Cabecera de datos genericos.
	    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_INICIO))filaNueva.createCell(++counterCellLine).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_INICIO()));
	    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_FIN))filaNueva.createCell(++counterCellLine).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_FIN()));
	    	if(mapaCabecera.containsKey(ExcelConstants.DURACION))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDURACION());
	    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_EVENTO_1))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_COMUNICACION_EVENTO());
	    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_EVENTO_2))filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_SERVICIO_EVENTO());
    	}
	  return wb;
	}
}