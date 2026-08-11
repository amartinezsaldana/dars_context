package excelGenerators;

import exceptions.RdhiDAOException;
import exceptions.RdhiGenerateExcelException;
import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseMessage.ResponsePayload;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataMessage;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class ExcelGeneratorMgr extends AbstractMgr {

	public HSSFWorkbook generateExcelfromRetainedDataMessage(
			RetainedDataMessage retainedDataMessage, int outputType, String excelName, String datoAportado)
			throws RdhiGenerateExcelException,RdhiDAOException {
		try {
			ResponsePayload responsePayload = retainedDataMessage.getRetainedDataPayload().getResponseMessage().getResponsePayload();
			AdditionalInformation informacionAdicionalGlobal = null;
			try{
				informacionAdicionalGlobal = retainedDataMessage.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload().getAdditionalInformation();
			}catch(Exception e){
				
			}
			List<ResponseRecord> responseRecordList = null;
			HSSFWorkbook wb = new HSSFWorkbook();

			if(outputType <90){
				responseRecordList = responsePayload.getResponseRecord();
			}
			
			//Comprobacion de constante de ExcelConfiguration
			boolean escribirExcelVacio = Utiles.getBooleanExcelVacios();
			
			//En el caso de que no tengamos registros, no tenemos informacion adicional global y no queremos pintarlos, no se pintará el excel.
			if(!escribirExcelVacio && (responseRecordList == null || responseRecordList.size() == 0) && informacionAdicionalGlobal == null) {
				return wb;
			}
			
			// Creamos un WorkBook y una spreadSheet con el nombre del fichero
			HSSFSheet spreadSheet = wb.createSheet(excelName);
			
			HSSFRow filaDatoAportado = spreadSheet.createRow(0);
			filaDatoAportado.createCell(0).setCellValue(datoAportado);

			HSSFRow filaEnBlanco = spreadSheet.createRow(1);
			filaEnBlanco.createCell(0).setCellValue("");
	    	
			switch (outputType) {
				// Definimos los valores para el tipo de salida 1
				case 1: {
					wb = new ExcelGeneratorType01().fillExcelInformation(
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 2: {
					wb = new ExcelGeneratorType02().fillExcelInformation(
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 3: {
					wb = new ExcelGeneratorType03().fillExcelInformation(
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 4: {
					wb = new ExcelGeneratorType04().fillExcelInformation(
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 5: {
					wb = new ExcelGeneratorType05().fillExcelInformation(
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 6: {
					wb = new ExcelGeneratorType06().fillExcelInformation(
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 7: {
					wb = new ExcelGeneratorType07().fillExcelInformation(
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 8: {
					wb = new ExcelGeneratorType08().fillExcelInformation(
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 9: {
					wb = new ExcelGeneratorType09().fillExcelInformation(retainedDataMessage.getRetainedDataHeader(),
							spreadSheet, responseRecordList, wb,informacionAdicionalGlobal);
					break;
				}
				case 10: {
					wb = new ExcelGeneratorType10().fillExcelInformation(retainedDataMessage.getRetainedDataHeader(),
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 11: {
					wb = new ExcelGeneratorType11().fillExcelInformation(retainedDataMessage.getRetainedDataHeader(),
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 12: {
					wb = new ExcelGeneratorType12().fillExcelInformation(retainedDataMessage.getRetainedDataHeader(),
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 13: {
					wb = new ExcelGeneratorType13().fillExcelInformation(retainedDataMessage.getRetainedDataHeader(),
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 14: {
					wb = new ExcelGeneratorType14().fillExcelInformation(retainedDataMessage.getRetainedDataHeader(),
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 15: {
					wb = new ExcelGeneratorType15().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 16: {
					wb = new ExcelGeneratorType16().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 17: {
					wb = new ExcelGeneratorType17().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 18: {
					wb = new ExcelGeneratorType18().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 19: {
					wb = new ExcelGeneratorType19().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 20: {
					wb = new ExcelGeneratorType20().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 21: {
					wb = new ExcelGeneratorType21().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 22: {
					wb = new ExcelGeneratorType22().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 23: {
					wb = new ExcelGeneratorType23().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				case 24: {
					wb = new ExcelGeneratorType24().fillExcelInformation(
							spreadSheet, responseRecordList, wb, informacionAdicionalGlobal);
					break;
				}
				//Generacion de excel para los casos en los que tengamos UNAVAILABLE.
				case 97: {
					wb = new ExcelGeneratorType97().fillExcelInformation(
							spreadSheet,responseRecordList, wb);
					break;
				}
				//Generacion de excel para los casos en los que tengamos FAIL.
				case 98: {
					wb = new ExcelGeneratorType98().fillExcelInformation(
							spreadSheet, retainedDataMessage.getRetainedDataPayload().getResponseMessage(), wb);
					break;
				}
				//Generacion de xls para las peticiones 9Z01.
				case 99: {
					ResponseRecord nationalResponsePayloadRecord = new ResponseRecord();
					AdditionalInformation add = retainedDataMessage.getRetainedDataPayload().getResponseMessage().getNationalResponsePayload().getAdditionalInformation();
					nationalResponsePayloadRecord.setAdditionalInformation(add);
					List<ResponseRecord> responseRecordList9Z01 = new ArrayList<ResponseRecord>();
					responseRecordList9Z01.add(nationalResponsePayloadRecord);
					
					wb = new ExcelGeneratorType99().fillExcelInformation(
							spreadSheet, responseRecordList9Z01, wb,informacionAdicionalGlobal);
					break;
				}
			}
			//Tras pintar las celdas devolveremos el XLS completo.
			return ExcelGeneratorUtilitiesMgr.paintXLS(wb);
		  
		} catch (NullPointerException e) {
			// No hacemos nada en esta excepcion pq accedemos a los campos sin
			// comprobar si son nulos
			// System.out.println("IOException " + e.getMessage());
		} catch (Exception e) {
			// System.out.println("IOException " + e.getMessage());
			errorLog(e.getMessage(), e);
			// Lanzamos esta excepcion para mover el xml al directorio "error"
			//PFN: Lanzamos esta excepcion para deshacer el cambio de estado
			throw new RdhiGenerateExcelException(e.getMessage());
		}
		return null;
	}
	
}
