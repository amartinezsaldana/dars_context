package excelGenerators;

import generatedClasses.ResponseRecord;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import utilities.manager.AbstractMgr;
/**
 * Generacion de un XLS con el mensaje de error especificado para el caso en el que recibamos un ResponseUnavailable.
 * @author DARS
 *
 */
public class ExcelGeneratorType97 extends AbstractMgr{

	public HSSFWorkbook fillExcelInformation(HSSFSheet spreadSheet,	List<ResponseRecord> responseRecordList, HSSFWorkbook wb) {
		
		HSSFRow row0 = spreadSheet.createRow(2);
	
		HSSFCell cell0_0 = row0.createCell(0);
		spreadSheet.setColumnWidth(0, (256 * 25));
		cell0_0.setCellValue("ResponseUnavailable recibido");
	            	 
	    return wb;
	}
}
