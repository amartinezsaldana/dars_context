package utiles.operations;

import java.util.ArrayList;
import java.util.HashMap;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JasperRunManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

public class JasperGeneratorMgr {

	/**
	 * Método que a partir de la lista de beans y la plantilla (en la ruta definida), generará el documento PDF en bytes 
	 * para usarlo para escribir el fichero 
	 * @param reportListaItems
	 * @param fileReportPath
	 * @return
	 * @throws Exception
	 */
	public byte[] generatePdfOmv(Object reportBean, String fileReportPath) throws Exception{
		
		byte[] pdfBytes = null;
		try{
		
		//Es necesario pasar una lista de beans como dataSource a jasper.
		ArrayList<Object> reportListaItems = new ArrayList<Object>();
		reportListaItems.add(reportBean);
			
		JRDataSource dataSource = new JRBeanCollectionDataSource(reportListaItems, false);

		JasperReport reportSesion = (JasperReport) JRLoader.loadObjectFromFile(fileReportPath);
		// Pasamos los parametros
		HashMap<String, Object> params = new HashMap<String, Object>();
		
		//Generamos el pdf en bytes.
		pdfBytes = JasperRunManager.runReportToPdf(reportSesion, params, dataSource);
		
		}catch(Exception ex){
			throw new Exception(ex.getMessage() , ex);
		}
		
		return pdfBytes;
	}
	
	
	/**
	 * Metodo que genera un fichero PDF pasandole como parametro un bean, un hashMap y la ruta donde se encuentra la plantilla
	 * 
	 * @param reportBean
	 * @param params
	 * @param fileReportPath
	 * @return
	 * @throws Exception
	 */
	public byte[] generatePdfWithHash(Object reportBean, HashMap<String, Object> params, String fileReportPath) throws Exception{
		
		byte[] pdfBytes = null;
		try{		
			/* Es necesario pasar una lista de beans como dataSource a Jasper */
			ArrayList<Object> reportListaItems = new ArrayList<Object>();
			reportListaItems.add(reportBean);
				
			JRDataSource dataSource = new JRBeanCollectionDataSource(reportListaItems, false);
	
			JasperReport reportSesion = (JasperReport) JRLoader.loadObjectFromFile(fileReportPath);
			
			/* Generamos el pdf en bytes */
			pdfBytes = JasperRunManager.runReportToPdf(reportSesion, params, dataSource);
			
			return pdfBytes;
		}catch(Exception e){
			throw e;
		}
	}
}
