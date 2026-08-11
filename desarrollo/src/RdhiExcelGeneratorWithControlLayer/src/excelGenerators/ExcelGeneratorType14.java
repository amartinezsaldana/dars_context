package excelGenerators;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import generatedClasses.AdditionalInformation;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataHeader;
import hibernateRspWithControlDaos.Tipo14TraficoAbonadosDAO;
import responseToBean.MapToCustomTipo14DAO;
import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
/**
 * Clase que se encarga de generar los Excels para las peticiones de Resultado ETSI 14.
 * @author DARS
 *
 */
public class ExcelGeneratorType14 extends AbstractMgr{
	private HSSFSheet spreadSheet;
	private HSSFWorkbook wb;
	/**
	 * Metodo que recibe una lista de Beans y lo transforma en la informacion del XLS. 
	 * @param spreadSheet
	 * @param listaBeans
	 * @param wb
	 * @return
	 * @throws Exception 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public HSSFWorkbook generateExcelFromListDaos(List<Tipo14TraficoAbonadosDAO> listadoDAOs,String CSPID) throws FileNotFoundException, IOException, URISyntaxException, Exception{
		if(CSPID != null) {
			//Según el CSP_ID haremos un tratamiento diferente a los datos que recibamos en la lista de DAOs, esto es debido a que según el tipo de Approach,
			//podremos tener dos teléfonos o más ( también puede darse el caso de no tener ninguno o tener sólo uno).
			//En un caso normal en el APPROACH 1 recibiremos todos los elementos de una misma comunicacion ( llamada), en un mismo Record y en diferentes TelephonyPartyInformation.
			//En un caso normal en el APPROACH 2 recibiremos  todos los elementos de una misma comunicacion (llamada)  en varios Records y  cada Record 
			//contendrá dos TelephonyPartyInformation (Origen y Destino).
			if(ExcelConstants.CSP_VOD.equals(CSPID)) {
				return new ExcelGeneratorType14_APPROACH1().generateExcelFromListDaos(listadoDAOs,wb,spreadSheet);
			}else {
				return new ExcelGeneratorType14_APPROACH2().generateExcelFromListDaos(listadoDAOs,wb,spreadSheet);
			}
		}
		return null;
	}
	

	/**
	 * Metodo que se encarga de la generación de los Excel. 
	 * En un primer momento llamará a un MapToCustom que transformará la List<Record> en List<DAO>
	 * Finalmente se escribirá la información de la List<DAO> en un HSSFWorkbook.
	 * @throws Exception 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public HSSFWorkbook fillExcelInformation(RetainedDataHeader xmlHeader,HSSFSheet spreadSheet,List<ResponseRecord> responseRecord, HSSFWorkbook wb,AdditionalInformation additionalInformation) throws FileNotFoundException, IOException, URISyntaxException, Exception {
		//Mapeo de Record a Bean.
		List<Tipo14TraficoAbonadosDAO> listadoDAOs = new MapToCustomTipo14DAO().mapDAOFromResponse(xmlHeader,responseRecord);
		this.spreadSheet = spreadSheet;
		this.wb = wb;
		wb = generateExcelFromListDaos(listadoDAOs,xmlHeader.getCSPID());
		ExcelGeneratorUtilitiesMgr.checkCompletionsXLS(spreadSheet, additionalInformation, wb.getSheetAt(0).getLastRowNum());
		return wb;
	}
}