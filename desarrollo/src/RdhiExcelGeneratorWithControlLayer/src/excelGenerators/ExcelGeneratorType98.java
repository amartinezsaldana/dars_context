package excelGenerators;

import generatedClasses.ResponseMessage;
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
public class ExcelGeneratorType98 extends AbstractMgr{

	public HSSFWorkbook fillExcelInformation(HSSFSheet spreadSheet,	ResponseMessage responseMessage, HSSFWorkbook wb) {
		
		HSSFRow row2 = spreadSheet.createRow(2);

		HSSFCell cell2_0 = row2.createCell(0);
		spreadSheet.setColumnWidth(0, (256 * 25));
		cell2_0.setCellValue("Rechazo Administrativo recibido");
		
		//Informacion del error. Localizacion dentro de ResponseStatus.
		HSSFRow row = null;
		try{
			String information = responseMessage.getResponseStatus().getResponseFailed().getInformation();
			if(information != null) {
				row = spreadSheet.createRow(3);
				row.createCell(0).setCellValue("Información del motivo del rechazo");
				row.createCell(1).setCellValue(information);
			}
		}catch(Exception e) {
			//Este caso solo se da cuando tenemos un responseFailed sin information.
		}
		//Informacion del error. Localizacion dentro del NationalResponsePayload.
		try{
			String otherInformation = responseMessage.getNationalResponsePayload().getAdditionalInformation().getOtherInformation();
			if(otherInformation != null) {
				int numFila = 4;
				//Si no tenemos la informacion del motivo del rechazo se escribira la informacion adicional en su fila.
				if(row == null) {
					numFila = 3;
				}
				row = spreadSheet.createRow(numFila);
				row.createCell(0).setCellValue("Información adicional del motivo del rechazo");
				row.createCell(1).setCellValue(otherInformation);
			}
		}catch(Exception e) {
			//Este campo es opcional por lo que es susceptible a no ser utilizado.
		}
	    return wb;
	}
}