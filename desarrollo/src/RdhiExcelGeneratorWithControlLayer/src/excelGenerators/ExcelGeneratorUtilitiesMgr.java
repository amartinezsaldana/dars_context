package excelGenerators;

import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseRecord;
import generatedClasses.TelephonyPartyInformation;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.util.CellRangeAddress;

import utilities.Utiles;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que recoge un conjunto de metodos para la generación de excels.
 * @author DARS
 *
 */
public class ExcelGeneratorUtilitiesMgr extends AbstractMgr{
	/**
	 * Metodo que nos permite dar un estilo al Workbook
	 * @param cellStyle
	 */
	public static void setCellStyle(HSSFWorkbook wb){
		HSSFCellStyle cellStyle = wb.createCellStyle();
        cellStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
        cellStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
        cellStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
        cellStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	}
	/**
	 * Metodo que nos permite crear una nueva celda. 
	 */
	public static void createNewHeaderCell(HSSFRow row,String headerName,HSSFSheet spreadSheet){
		int value = row.getLastCellNum();
		if(row.getLastCellNum() == -1)
			value = 0;
		HSSFCell newCell = row.createCell(value);
	    spreadSheet.setColumnWidth(row.getLastCellNum(), (256 * 25));
	    newCell.setCellValue(headerName);
	}
	/**
	 * Metodo que :
	 * Nos rellena el AdditionalInformation GLOBAL y que no compruebas.
	 * Comprueba que no esté vacío, si es así, se informa con una constante
	 */
	public static void checkCompletionsXLS(HSSFSheet spreadSheet,AdditionalInformation globalInformation, int ruferCounter) {
		//Comprobacion de que el Excel venga vacío. En la primera linea tendremos el dato aportado, en el segundo una linea vacia y en el tercero la cabecera
		if(spreadSheet.getLastRowNum() == 2) {
			//Si viene vacía pintamos el mensaje de información.
			HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
		    filaNueva.createCell(0).setCellValue(ExcelConstants.EXCEL_CONSTANT_EMPTY_WORKBOOK);
		}
		//Añadir informacion Global.
		if(globalInformation != null) {
			//Fila vacía.
			spreadSheet.createRow(++ruferCounter);
			//Fila con la información global.
		    HSSFRow filaNueva = spreadSheet.createRow(++ruferCounter);
		    filaNueva.createCell(0).setCellValue(ExcelConstants.GLOBAL_INFORMATION_RECORD_NUMBER);
		    
		    //Validacion de la informacion adicional.
	    	if(globalInformation.getContactInformation() != null) {
		    		filaNueva.createCell(1).setCellValue(globalInformation.getContactInformation());
	    	}
	    	if(globalInformation.getOtherInformation() != null) { 
	    			filaNueva.createCell(2).setCellValue(globalInformation.getOtherInformation());
	    	}
		}
	}
	
	/**
	 * Metodo que nos permite dar un estilo a la fila de la cabecera. 
	 */
	public static CellStyle getHeaderCellStyle(HSSFWorkbook wb){
		HSSFCellStyle cellStyle = wb.createCellStyle();
		cellStyle.setFillPattern(HSSFCellStyle.FINE_DOTS );
		
		cellStyle.setBorderBottom(CellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(new HSSFColor.AQUA().getIndex());
		cellStyle.setBorderLeft(CellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(new HSSFColor.AQUA().getIndex());
		cellStyle.setBorderRight(CellStyle.BORDER_THIN);
	    cellStyle.setRightBorderColor(new HSSFColor.AQUA().getIndex());
	    cellStyle.setBorderTop(CellStyle.BORDER_THIN);
	    cellStyle.setTopBorderColor(new HSSFColor.AQUA().getIndex());
       
       cellStyle.setFillForegroundColor(new HSSFColor.BLUE().getIndex());
       cellStyle.setFillBackgroundColor(new HSSFColor.BLUE().getIndex());
       
       HSSFFont font = wb.createFont();
       font.setColor(HSSFColor.WHITE.index);
       font.setBold(true);
       cellStyle.setFont(font);
       
       //creating a custom palette for the workbook
       HSSFPalette palette = wb.getCustomPalette();

       //replacing the standard red with freebsd.org red
       palette.setColorAtIndex(HSSFColor.BLUE.index,
               (byte) 91,  //RGB red (0-255)
               (byte) 155, //RGB green (0-255)
               (byte) 213  //RGB blue (0-255)
       );
       
       
     //replacing the standard red with freebsd.org red
       palette.setColorAtIndex(HSSFColor.AQUA.index,
               (byte) 155,  //RGB red (0-255)
               (byte) 194, //RGB green (0-255)
               (byte) 230  //RGB blue (0-255)
       );
       
       return cellStyle;
       
	}
	
	/**
	 * Metodo que nos permite dar un estilo a la fila de una tabla 
	 * dependiendo de si la linea es par o impar. 
	 */
	public static CellStyle getTableRowStyle(HSSFWorkbook wb,int rowNumber){
		HSSFCellStyle cellStyle = wb.createCellStyle();
		cellStyle.setFillPattern(HSSFCellStyle.FINE_DOTS );
		
		cellStyle.setBorderBottom(CellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(new HSSFColor.AQUA().getIndex());
		cellStyle.setBorderLeft(CellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(new HSSFColor.AQUA().getIndex());
		cellStyle.setBorderRight(CellStyle.BORDER_THIN);
	    cellStyle.setRightBorderColor(new HSSFColor.AQUA().getIndex());
	    cellStyle.setBorderTop(CellStyle.BORDER_THIN);
	    cellStyle.setTopBorderColor(new HSSFColor.AQUA().getIndex());
       
		if(rowNumber%2==0){
	        cellStyle.setFillForegroundColor(new HSSFColor.DARK_BLUE().getIndex());
	        cellStyle.setFillBackgroundColor(new HSSFColor.DARK_BLUE().getIndex());
	        
	        //creating a custom palette for the workbook
	        HSSFPalette palette = wb.getCustomPalette();
	
	        //replacing the standard red with freebsd.org red
	        palette.setColorAtIndex(HSSFColor.DARK_BLUE.index,
	                (byte) 221,  //RGB red (0-255)
	                (byte) 235, //RGB green (0-255)
	                (byte) 247  //RGB blue (0-255)
	        );
		}
		else
		{
	        cellStyle.setFillForegroundColor(new HSSFColor.WHITE().getIndex());
	        cellStyle.setFillBackgroundColor(new HSSFColor.WHITE().getIndex());
	    }
       return cellStyle;
	}
	
	/**
	 * Metodo que nos permite dar un estilo a la fila de una tabla 
	 * dependiendo de si la linea es par o impar. 
	 */
	public static void setCellValueAndStyle(HSSFCell cell, String value, CellStyle cellStyle){
		cell.setCellValue(value);
		cell.setCellStyle(cellStyle);
	}
	
	/**
	 * Función que dará formato a la tabla contenida dentro de una hoja de un workbook.
	 * 
	 * @param wb Workbook que contendrá la hoja a formatear
	 * @param sheetIndex Indice de la hoja a la que daremos formato
	 * @param headerStyle Metodo de cabecera "CellStyle headerStyle(HSSFWorkbook wb)" que devolverá el estilo de las celdas de la cabecera
	 * @param tableStyle Metodo de cabecera "CellStyle tableStyle(HSSFWorkbook wb,int rowNumber)" que devolverá el estilo de las celdas de la tabla. Necesario el numero de linea por si se queiren diferenciar lineas pares de impares
	 * @param autoFilter Boolean que indicará si quieremos añadir filtro automatico a la tabla o no.
	 * @param freezeHeader Boolean que indicará si queremos fijar la fila superior o no.
	 * @throws Exception
	 */
	public static void setSheetFormat(HSSFWorkbook wb, int sheetIndex, Method headerStyle, Method tableStyle, Boolean autoFilter, Boolean freezeHeader) throws Exception{
		try{
			// Obtenemos la hoja de calculo a la que queremos dar formato
			HSSFSheet spreadSheet = wb.getSheetAt(sheetIndex);
			
			// Encontramos las dimensiones del Sheet
			int lastRow = spreadSheet.getPhysicalNumberOfRows();
			int lastCol = 0;
			
			// Calculo del numero de columnas de cabecera.
			for(int i = 2; i < lastRow; i++){
				lastCol = lastCol < spreadSheet.getRow(i).getPhysicalNumberOfCells() ? spreadSheet.getRow(i).getPhysicalNumberOfCells() : lastCol;
			}
			
			if(headerStyle != null){
				// Obtenemos el estilo del header
				ExcelGeneratorUtilitiesMgr excelGntrmgr = new ExcelGeneratorUtilitiesMgr();
				Object[] parameters = new Object[1];
		        parameters[0] = wb;
		        CellStyle headerCellStyle = (CellStyle)headerStyle.invoke(excelGntrmgr,parameters);
		        
		        // Aplicamos el estilo al header ignorando la cabecera con el dato aportado.
		        HSSFRow row0 = spreadSheet.getRow(2);
		        for(int i = 0; i < lastCol; i++){
		        	if(row0.getCell(i) != null){
	        			row0.getCell(i).setCellStyle(headerCellStyle);
	        		}else{
	        			row0.createCell(i).setCellStyle(headerCellStyle);
	        		}
				}
			}
			// Inicializamos el estilo de fila par e impar
			ExcelGeneratorUtilitiesMgr excelGntrmgr = new ExcelGeneratorUtilitiesMgr();
        	Object[] parameters = new Object[2];
	        parameters[0] = wb;
	        parameters[1] = 0;
	        CellStyle pairRowCellStyle = (CellStyle)tableStyle.invoke(excelGntrmgr,parameters);
			
        	parameters = new Object[2];
	        parameters[0] = wb;
	        parameters[1] = 1;
	        CellStyle oddRowCellStyle = (CellStyle)tableStyle.invoke(excelGntrmgr,parameters);
	        
			if(tableStyle != null){
		        // Recorremos la tabla entera para dar estilo a las filas que no son cabecera.
		        for(int i = 3; i < lastRow; i++){
		        	// Obtenemos la fila
		        	HSSFRow row = spreadSheet.getRow(i);
		        	
		        	// Obtenemos el estilo de la fila
			        CellStyle rowCellStyle = ((i%2) == 0) ? pairRowCellStyle : oddRowCellStyle;
			        
			        // Aplicamos el estilo a cada celda
		        	for(int j = 0; j < lastCol; j++){
		        		if(row.getCell(j) != null){
		        			row.getCell(j).setCellStyle(rowCellStyle);
		        		}else{
		        			row.createCell(j).setCellStyle(rowCellStyle);
		        		}
					}
				}
			}
	        // Ponemos filtro en caso de que sea necesario
	        if(autoFilter && (lastRow >= 1 && lastCol >= 1)){
	    	    CellRangeAddress cellRangeAddress = new CellRangeAddress(2,lastRow - 1, 0, lastCol - 1);
	    	    spreadSheet.setAutoFilter(cellRangeAddress);
	        }
	        // Congelamos la cabecera
	        if(freezeHeader){
	        	spreadSheet.createFreezePane(0,3);
	        }
		}catch(NullPointerException ex) {
			throw new NullPointerException();
		}catch(Exception e){
			throw new Exception(e.getMessage());		
		}
	}
	
	/**
	 * Funcion que recibirá un workbook y le aplicará estilo a la tabla de la hoja 1
	 * @param wb el workbook a pintar
	 * @return el HSSFWorkbook recibido con estilo aplicado
	 * @throws Exception
	 */
	public static HSSFWorkbook paintXLS(HSSFWorkbook wb) throws Exception {
		if(wb != null){
			// Preparación de los metodos necesarios para darle estilo a la tabla
			Class[] parameterTypes = new Class[1];
			parameterTypes[0] = HSSFWorkbook.class;
			Method headerStyle = ExcelGeneratorUtilitiesMgr.class.getMethod("getHeaderCellStyle", parameterTypes);
			        
			parameterTypes = new Class[2];
			parameterTypes[0] = HSSFWorkbook.class;
			parameterTypes[1] = int.class;
			Method tableStyle = ExcelGeneratorUtilitiesMgr.class.getMethod("getTableRowStyle", parameterTypes);
			  
			// Damos estilo a la tabla creada
			ExcelGeneratorUtilitiesMgr.setSheetFormat(wb, 0, headerStyle, tableStyle, true, true);
			
			//Obtenemos el numero de columnas
			int numColumns = wb.getSheetAt(0).getRow(2).getPhysicalNumberOfCells();
			
			//Ajustamos el tamano de cada columna al contenido
			for (int i = 0; i < numColumns; ++i)
				wb.getSheetAt(0).autoSizeColumn(i);
		}
		return wb;
	}
	/**
	 * Metodo que se encarga de definir el Origen y el Destino 
	 * @param responseRecord
	 * @return
	 */
	public static List<TelephonyPartyInformation> defineOrigenAndDestino(ResponseRecord responseRecord){
		List<TelephonyPartyInformation> listaTelefonos = new ArrayList<TelephonyPartyInformation>();
		//Recogemos los dos telephony.
		TelephonyPartyInformation telephonyPartyInformation1 = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(0);
		TelephonyPartyInformation telephonyPartyInformation2 = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(1);
		if(telephonyPartyInformation1.getPartyRole() != null && Arrays.asList(ExcelConstants.PARTYROLE_DESTINATION).contains(telephonyPartyInformation1.getPartyRole().value())) {
			//TelephonyPartyInformation 1 será el Destino. Se verifica que el TelephonyPartyInformation 2 no sea Origen también ( no puede darse ese caso).
			listaTelefonos.add(telephonyPartyInformation2);
			listaTelefonos.add(telephonyPartyInformation1);
		}else{
			if(telephonyPartyInformation2.getPartyRole() != null && Arrays.asList(ExcelConstants.PARTYROLE_ORIGIN).contains(telephonyPartyInformation2.getPartyRole().value())) {
				//Si es Destino el TelephonyPartyInformation 2 el Origen será el TelephonyPartyInformation 1.
				//CASO: T1 sea Roaming y T2 Destino.
				listaTelefonos.add(telephonyPartyInformation2);
				listaTelefonos.add(telephonyPartyInformation1);
			}else {
				//CASO Roaming : Si no T2 Destino ni T1 Origen, el T1 será Destino y el T2 Origen.
				listaTelefonos.add(telephonyPartyInformation1);
				listaTelefonos.add(telephonyPartyInformation2);
			}
		}
		return listaTelefonos;
	}
	
	/**
	 * Metodo que se encarga de definir el indice del Origen en
	 * caso de tener n TelephonyPartyInformation en un responseRecord.
	 * Esta función priorizará originating-Party, cualquiera de los demás origenes.
	 * @param responseRecord
	 * @return indice de los TelephonyPartyInformation. Retornará -1 en caso de no encontrar origen
	 */
	public static int defineIndiceOrigen(ResponseRecord responseRecord){
		int indiceOtherOrigin = -1;
		int indiceRoaming = -1;
		// Para todos los telephony party
		for(int i = 0;i<responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().size();i++){
			TelephonyPartyInformation telephonyPartyInformation = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation().get(i);
			if(telephonyPartyInformation.getPartyRole() != null){
				// Si res originating lo devolvemos directamente
				if((ExcelConstants.PARTYROLE_ORIGIN[0]).equals(telephonyPartyInformation.getPartyRole().value())){
					return i;
				// Si es de tipo origen lo almacenamos si no lo hemos almacenado previamente
				}else if (Arrays.asList(ExcelConstants.PARTYROLE_ORIGIN).contains(telephonyPartyInformation.getPartyRole().value())){
					indiceOtherOrigin = indiceOtherOrigin == -1 ? i : indiceOtherOrigin;
				// Si es de tipo roaming lo almacenamos si no lo hemos almacenado previamente
				}else if (Arrays.asList(ExcelConstants.PARTYROLE_ROAMING).contains(telephonyPartyInformation.getPartyRole().value())){
					indiceRoaming = indiceRoaming == -1 ? i : indiceRoaming;
				}
			}
		}
		// Si tenemos un tipo origen devolvemos el tipo origen sino el roaming dado 
		// que si no hay roaming devolverá -1 y se interpretaría como que no hay ningún 
		// registro para el origen. 
		indiceOtherOrigin = indiceOtherOrigin == -1 ? indiceRoaming : indiceOtherOrigin;
		return indiceOtherOrigin;
	}
	
	/**
	 * Metodo utilizado en el Approach 1 para poder ordenar los telephonyPartyInformation.
	 * @param responseRecord
	 * @return
	 */
	public static List<TelephonyPartyInformation> defineOnlyOrigenAndDestino(ResponseRecord responseRecord){
		TelephonyPartyInformation telephonyOrigen = null, telephonyDestino = null;
		List<TelephonyPartyInformation> orderedTelephonyList = new ArrayList<TelephonyPartyInformation>();
		try {
			List<TelephonyPartyInformation> rawTelephonyList = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyServiceUsage().getPartyInformation().getTelephonyPartyInformation();
				for(TelephonyPartyInformation telephony : rawTelephonyList) {
					if(telephonyOrigen == null && telephony.getPartyRole() != null && Arrays.asList(ExcelConstants.PARTYROLE_ORIGIN).contains(telephony.getPartyRole().value())) {
						telephonyOrigen = telephony;
						//Lo eliminamos de la lista de elementos.
						rawTelephonyList.remove(telephony);
						break;
					}
				}
				for(TelephonyPartyInformation telephony : rawTelephonyList) {
					if(telephonyDestino == null && telephony.getPartyRole() != null && Arrays.asList(ExcelConstants.PARTYROLE_DESTINATION).contains(telephony.getPartyRole().value())) {
						telephonyDestino = telephony;
						//Lo eliminamos de la lista de elementos.
						rawTelephonyList.remove(telephony);
						break;
					}
				}
			//Introducimos el elemento inicial si existe.
			if(telephonyOrigen != null) {
				orderedTelephonyList.add(telephonyOrigen);
			}
			//Introducimos elementos intermedios de la transmision
			for(TelephonyPartyInformation telephony : rawTelephonyList) {
				orderedTelephonyList.add(telephony);
			}
			//Introducimos el elemento final si existe.
			if(telephonyDestino != null) {
				orderedTelephonyList.add(telephonyDestino);
			}
		}catch(Exception ex) {
			//Puede petar por no encontrar la lista de TelephonyPartyInformation.
		}
		return orderedTelephonyList;
	}
	/**
	 * Creacion del Map con los nombres de los campos de Sentido definidos en el ExcelConfiguration.properties.
	 * <Nombre original,Nombre modificado>
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws URISyntaxException
	 * @throws Exception
	 */
	public static LinkedHashMap<String, String> mapeoColumnasOrigenDestino() throws Exception{
		
		LinkedHashMap<String, String> mapeo = new LinkedHashMap<String, String>();
		//Consulta  al fichero de configuracion de los excels
		String origen = Utiles.readExcelConfig(ExcelConstants.ORIGINATING_PARTY);
		//Si no conseguimos acceder a la propiedad porque el usuario la ha omitido o la ha eliminado la escribiremos con el nombre por defecto.
        if(origen == null || "".equals(origen)) {
        	origen = ExcelConstants.ORIGINATING_PARTY;
        	//Se indica que no se ha obtenido la propiedad.
        	Utiles.log.infoErrorLog(ExcelConstants.ORIGINATING_PARTY + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        //Insercion en el Map
        mapeo.put(ExcelConstants.ORIGINATING_PARTY,origen);
        //Repetimos el proceso para cada tipo de Sentido.
        String smsOrigen = Utiles.readExcelConfig(ExcelConstants.SMS_ORIGINATOR);
        if(smsOrigen == null || "".equals(smsOrigen)) {
        	smsOrigen = ExcelConstants.SMS_ORIGINATOR;
        	Utiles.log.infoErrorLog(ExcelConstants.SMS_ORIGINATOR + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        mapeo.put(ExcelConstants.SMS_ORIGINATOR,smsOrigen);
        
        String mmsOrigen = Utiles.readExcelConfig(ExcelConstants.MMS_ORIGINATOR);
        if(mmsOrigen == null || "".equals(mmsOrigen)) {
        	mmsOrigen = ExcelConstants.MMS_ORIGINATOR;
        	Utiles.log.infoErrorLog(ExcelConstants.MMS_ORIGINATOR + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        mapeo.put(ExcelConstants.MMS_ORIGINATOR,mmsOrigen);
        
        String redirecting = Utiles.readExcelConfig(ExcelConstants.REDIRECTING);
        if(redirecting == null || "".equals(redirecting)) {
        	redirecting = ExcelConstants.REDIRECTING;
        	Utiles.log.infoErrorLog(ExcelConstants.REDIRECTING + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        mapeo.put(ExcelConstants.REDIRECTING,redirecting);
        
        String roaming = Utiles.readExcelConfig(ExcelConstants.ROAMING);
        if(roaming == null || "".equals(roaming)) {
        	roaming = ExcelConstants.ROAMING;        	
        	Utiles.log.infoErrorLog(ExcelConstants.ROAMING + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        mapeo.put(ExcelConstants.ROAMING,roaming);
        
        String terminatingParty = Utiles.readExcelConfig(ExcelConstants.TERMINATING_PARTY);
        if(terminatingParty == null || "".equals(terminatingParty)) {
        	terminatingParty = ExcelConstants.TERMINATING_PARTY;
        	Utiles.log.infoErrorLog(ExcelConstants.TERMINATING_PARTY + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        mapeo.put(ExcelConstants.TERMINATING_PARTY,terminatingParty);
        
        String smsRecipient = Utiles.readExcelConfig(ExcelConstants.SMSRECIPIENT);
        if(smsRecipient == null || "".equals(smsRecipient)) {
        	smsRecipient = ExcelConstants.SMSRECIPIENT;
        	Utiles.log.infoErrorLog(ExcelConstants.SMSRECIPIENT + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        mapeo.put(ExcelConstants.SMSRECIPIENT,smsRecipient);
        
        String mmsRecipient = Utiles.readExcelConfig(ExcelConstants.MMSRECIPIENT);
        if(mmsRecipient == null || "".equals(mmsRecipient)) {
        	mmsRecipient = ExcelConstants.MMSRECIPIENT;
        	Utiles.log.infoErrorLog(ExcelConstants.MMSRECIPIENT + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        mapeo.put(ExcelConstants.MMSRECIPIENT,mmsRecipient);
        
        String forwardedToParty = Utiles.readExcelConfig(ExcelConstants.FORWARDED_TO_PARTY);
        if(forwardedToParty == null || "".equals(forwardedToParty)) {
        	forwardedToParty = ExcelConstants.FORWARDED_TO_PARTY;
        	Utiles.log.infoErrorLog(ExcelConstants.FORWARDED_TO_PARTY + " no encontrado en el fichero de configuración ExcelConfiguration");
        }
        mapeo.put(ExcelConstants.FORWARDED_TO_PARTY,forwardedToParty);
		return mapeo;
	}
}