package excelGenerators;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataHeader;
import hibernateRspWithControlDaos.Tipo12TrafDatosYLocDAO;
import responseToBean.MapToCustomTipo12DAO;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 12.
 * @author DARS
 *
 */
public class ExcelGeneratorType12 extends AbstractMgr{
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	
	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS. 
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws Exception 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo12TrafDatosYLocDAO> listadoDAOs,String CSPID) throws Exception{
		if(CSPID != null) {
			//Según el CSP_ID haremos un tratamiento diferente a los datos que recibamos en la lista de DAOs, esto es debido a que según el tipo de Approach,
			//podremos tener dos teléfonos o más ( también puede darse el caso de no tener ninguno o tener sólo uno).
			//En un caso normal en el APPROACH 1 recibiremos todos los elementos de una misma comunicacion ( llamada), en un mismo Record y en diferentes TelephonyPartyInformation.
			//En un caso normal en el APPROACH 2 recibiremos  todos los elementos de una misma comunicacion (llamada)  en varios Records y  cada Record 
			//contendrá dos TelephonyPartyInformation (Origen y Destino).
			if(ExcelConstants.CSP_VOD.equals(CSPID)) {
				return new ExcelGeneratorType12_APPROACH1().generateExcelFromListDaos(listadoDAOs,wb,spreadSheet);
			}else {
				return new ExcelGeneratorType12_APPROACH2().generateExcelFromListDaos(listadoDAOs,wb,spreadSheet);
			}
		}
		return null;
	}
	
	
	/**
	 * Metodo que se encarga de la generación de los Excel. 
	 * En un primer momento llamará a un MapToCustom que transformará la List<Record> en List<DAO>
	 * Finalmente se escribirá la información de la List<DAO> en un HSSFWorkbook.
	 * @throws Exception 
	 */
	public HSSFWorkbook fillExcelInformation(RetainedDataHeader xmlHeader,HSSFSheet spreadSheet,List<ResponseRecord> responseRecord, HSSFWorkbook wb,AdditionalInformation additionalInformation) throws Exception {
		//Mapeo de Record a Bean.
		List<Tipo12TrafDatosYLocDAO> listadoDAOs = new MapToCustomTipo12DAO().mapDAOFromResponse(xmlHeader,responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs,xmlHeader.getCSPID());
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, wb.getSheetAt(0).getLastRowNum());
		return wb;
	}
}