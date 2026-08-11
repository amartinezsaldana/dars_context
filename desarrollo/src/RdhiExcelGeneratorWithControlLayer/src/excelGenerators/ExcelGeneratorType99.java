package excelGenerators;

import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseRecord;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import utilities.manager.AbstractMgr;
/**
 * Generacion de un XLS de una Peticion no estructurada (9Z01).
 * @author DARS
 *
 */
public class ExcelGeneratorType99 extends AbstractMgr{

	public HSSFWorkbook fillExcelInformation(HSSFSheet spreadSheet,	List<ResponseRecord> responseRecordList, HSSFWorkbook wb,AdditionalInformation additionalInformation) {
		
		//Cabecera
		HSSFRow row0 = spreadSheet.createRow(2);
		row0.createCell(0).setCellValue("Tipo de peticion");
        HSSFRow rowi = spreadSheet.createRow(3);
        //Introduciremos este mensaje en la segunda fila.
        rowi.createCell(0).setCellValue("Peticion no estructurada. Descargar datos adjuntos a la respuesta");
        ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, 3);
        return wb;
	}
}