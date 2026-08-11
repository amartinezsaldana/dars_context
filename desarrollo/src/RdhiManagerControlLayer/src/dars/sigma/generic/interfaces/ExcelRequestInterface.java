package dars.sigma.generic.interfaces;

import java.io.InputStream;

import org.apache.poi.ss.usermodel.Workbook;

import core.Pa002ExcelFileBean;

public interface ExcelRequestInterface {

	/**
	 * Funcion encargada de validar los excels a procesar
	 * 
	 * @param oficioId
	 * @throws Exception
	 */
	public boolean validateExcel(Workbook excelWorkbook) throws Exception;
	
	
	
	/**
	 * 
	 * @throws Exception
	 */
	public void processExcel(int inputTypeId, Pa002ExcelFileBean excelData, int crId) throws Exception;
}
