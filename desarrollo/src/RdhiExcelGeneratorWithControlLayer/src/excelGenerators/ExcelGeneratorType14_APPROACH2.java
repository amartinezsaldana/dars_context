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

import hibernateRspWithControlDaos.Tipo14TraficoAbonadosDAO;
import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;

/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 14.
 * @author DARS
 *
 */
public class ExcelGeneratorType14_APPROACH2 extends AbstractMgr{
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	private int ruferCounter = 2;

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
	 * @throws FileNotFoundException 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo14TraficoAbonadosDAO> listadoDAOs,HSSFWorkbook workbook,HSSFSheet sheet) throws FileNotFoundException, IOException, URISyntaxException, Exception{
		this.spreadSheet = sheet;
		this.wb = workbook;
	   	LinkedHashMap<String , String> nombresSentido = ExcelGeneratorUtilitiesMgr.mapeoColumnasOrigenDestino();

		ExcelGeneratorUtilitiesMgr.setCellStyle(wb);

	    // Creamos columnas con los valores a devolver en cada record
	   	HSSFRow row0 = spreadSheet.createRow(2);
	   	
	   	///////////////////////////////////////////////////////////////////////////////////////////////////////
	   	//CREACION DE LA CABECERA
	   	LinkedHashMap<String, String> mapaCabecera = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_14),ExcelConstants.TYPE_14_HEADERS);
	   
	   	//Construccion de la cabecera.
  		Iterator<Map.Entry<String, String>> entries = mapaCabecera.entrySet().iterator();
  		while (entries.hasNext()) {
  		  Map.Entry<String, String> entry = entries.next();
  		  ExcelGeneratorUtilitiesMgr.createNewHeaderCell(row0,entry.getValue(),spreadSheet);
  		}
	   	///////////////////////////////////////////////////////////////////////////////////////////////////////
	   	//INSERCION DE VALORES EN LAS CELDAS DEL XLS.
	   	//Contador para el numero de recordNumber.
	    //Recorremos todos los records que vengan en la respuesta y vamos anadiendo una columna por cada uno
	    for(int i = 0 ; i < listadoDAOs.size(); i++) {
    	    //Utilizado para crear columnas dinámicas.
        	int counterCellLine = -1;
	    	//Nueva fila.
	    	HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
	    	//Cabecera común.
	    	if(mapaCabecera.containsKey(ExcelConstants.RECORD_NUMBER))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getRECORD_NUMBER());
	    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_CONTACT_INFO))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getADDITIONAL_CONTACT_INFO());
	    	if(mapaCabecera.containsKey(ExcelConstants.ADDITIONAL_OTHER_INFO))		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getADDITIONAL_OTHER_INFO());
	    	//Cabecera de Origen.
	    	if(mapaCabecera.containsKey(ExcelConstants.SENTIDO_ORIGEN))				filaNueva.createCell(++counterCellLine).setCellValue(nombresSentido.get(listadoDAOs.get(i).getSENTIDO_ORIGEN()));
	    	if(mapaCabecera.containsKey(ExcelConstants.NUMERO_ORIGEN))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNUMERO_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.IMSI_ORIGEN))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMSI_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.IMEI_ORIGEN))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMEI_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.NOMBRE_CLIENTE_ORIGEN))		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNOMBRE_CLIENTE_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.APELLIDO_CLIENTE_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getAPELLIDO_CLIENTE_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.DIRECCION_CLIENTE_ORIGEN))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDIRECCION_CLIENTE_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_DOCUMENTO_ORIGEN))		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_DOCUMENTO_ORIGEN());
	    	if(mapaCabecera.containsKey(ExcelConstants.DOCUMENTO_ORIGEN))			filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDOCUMENTO_ORIGEN());
	    	//Cabecera de Destino
	    	if(mapaCabecera.containsKey(ExcelConstants.SENTIDO_DESTINO))			filaNueva.createCell(++counterCellLine).setCellValue(nombresSentido.get(listadoDAOs.get(i).getSENTIDO_DESTINO()));
	    	if(mapaCabecera.containsKey(ExcelConstants.NUMERO_DESTINO))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNUMERO_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.IMSI_IMSI_DESTINO))			filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMSI_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.IMEI_IMEI_DESTINO))			filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getIMEI_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.NOMBRE_CLIENTE_DESTINO))		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getNOMBRE_CLIENTE_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.APELLIDO_CLIENTE_DESTINO))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getAPELLIDO_CLIENTE_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.DIRECCION_CLIENTE_DESTINO))	filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDIRECCION_CLIENTE_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_DOCUMENTO_DESTINO))		filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_DOCUMENTO_DESTINO());
	    	if(mapaCabecera.containsKey(ExcelConstants.DOCUMENTO_DESTINO))			filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDOCUMENTO_DESTINO());
	    	//Información común.
	    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_INICIO))			filaNueva.createCell(++counterCellLine).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_INICIO()));
	    	if(mapaCabecera.containsKey(ExcelConstants.FECHA_HORA_FIN))				filaNueva.createCell(++counterCellLine).setCellValue(Utiles.formatGeneralizedTimeRDHItoString(listadoDAOs.get(i).getFECHA_FIN()));
	    	if(mapaCabecera.containsKey(ExcelConstants.DURACION))					filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getDURACION());
	    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_EVENTO_1))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_COMUNICACION_EVENTO());
	    	if(mapaCabecera.containsKey(ExcelConstants.TIPO_EVENTO_2))				filaNueva.createCell(++counterCellLine).setCellValue(listadoDAOs.get(i).getTIPO_SERVICIO_EVENTO());
    	}
	  return wb;
	}
	
}