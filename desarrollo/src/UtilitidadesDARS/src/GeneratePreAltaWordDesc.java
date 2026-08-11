import static org.junit.Assert.*;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Vector;

import hibernateBeans.CatalogueRequestsBean;
import hibernateBeans.CspsBean;
import hibernateDaos.CatalogueRequestsDAO;
import hibernateDaos.CspImplementsCrDAO;
import hibernateDaos.CspsDAO;
import hibernateDaos.PrealtaDoctextDescDAO;

import org.junit.Test;


public class GeneratePreAltaWordDesc {

	@Test
	public void generatePreAltaSQL(){
		
		FileWriter fichero = null;
        PrintWriter pw = null;
        System.out.println("inicio del proceso terminado");
		try{
		//PrealtaDoctextDescDAO 
		CatalogueRequestsDAO catalogueRequestsDAO = new CatalogueRequestsDAO();
		Vector beansCr = new Vector();
		
		String queryCr = "SELECT * FROM CATALOGUE_REQUESTS ORDER BY CR_ID ASC";
		//beansCr = catalogReqDao.getVectorBeans(queryCr, 0);
		
		//Cargamos los datos de la tabla de peticiones del catalogo.
		//CatalogueRequestsDAO catalogReqDao = new CatalogueRequestsDAO();
		beansCr = catalogueRequestsDAO.getVectorBeans(queryCr, 0);			
        
        fichero = new FileWriter("c:/Test-prealta/Insert_preAltaDocDesc.sql", true);
        pw = new PrintWriter(fichero);
        
		CatalogueRequestsDAO catReqCount = new CatalogueRequestsDAO();
		int numReg = catReqCount.getNumRegistros(0);			
		
		for(Object crBean : beansCr){
			CatalogueRequestsBean crB =(CatalogueRequestsBean) crBean;
			//CspImplementsCrDAO cspImpCrDao = new CspImplementsCrDAO();
			PrealtaDoctextDescDAO preAltaDocDao = new PrealtaDoctextDescDAO();
			
			numReg++; 
			preAltaDocDao.setPREALTA_TEXT_ID(crB.getCR_ID());
			preAltaDocDao.setCR_ID(crB.getCR_ID());
			preAltaDocDao.setDOC_TEXT("- "+crB.getCR_PREALTA() +" entre las #DOC_START_HOUR# del día #DOC_START_DATE# hasta las #DOC_END_HOUR# del día #DOC_END_DATE#");

			pw.println(preAltaDocDao.getInsert()+";");
		}

		System.out.println("proceso terminado");
		
		}catch (Exception e) {
			e.printStackTrace();
		}finally{
			try{
			if (null != fichero)
	              fichero.close();
	           } catch (Exception e2) {
	              e2.printStackTrace();
	           }
			
		}
	}
}
