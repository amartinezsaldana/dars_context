

import hibernateBeans.CatalogueRequestsBean;
import hibernateBeans.CspsBean;
import hibernateDaos.CatalogueRequestsDAO;
import hibernateDaos.CspImplementsCrDAO;
import hibernateDaos.CspsDAO;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Vector;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class InsertCspImplementsCrInitialDataServlet
 * PARA LLAMAR A ESTE SERVLET, LLAMAR A LA URL (introduciendo este proyecto en el deployment assembly)
 * https://192.168.254.XX:8443/RdhiControlModule/InsertCspImplementsCrInitialData
 */
@WebServlet("/InsertCspImplementsCrInitialData")
public class InsertCspImplementsCrInitialDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		

		FileWriter fichero = null;
        PrintWriter pw = null;
        
        /*Método para generar un script para insertar los registros necesarios en la tabla CSP_IMPLEMENTS_CR a partir de 
         * las operadoras existentes en la tabla de CSP*/
        
		try{
			Vector beansCsps = new Vector();
			Vector beansCr = new Vector();
			
			CspsDAO csDao = new CspsDAO();
			//Query para recuperar las operadoras que no son las inicales.
			//String queryCsps = "SELECT * FROM CSPS WHERE CSP_ID > 34";
			//Query para recuperar todos los registros nuevos insertados.
			String queryCsps = "SELECT * FROM CSPS";
			//Lista de ids de la tabla CSP a insertar 
			beansCsps = csDao.getVectorBeans(queryCsps, 0);
			
			//Cargamos los datos de la tabla de peticiones del catalogo.
			String queryCr = "SELECT * FROM CATALOGUE_REQUESTS ORDER BY CR_ID ASC";
			CatalogueRequestsDAO catalogReqDao = new CatalogueRequestsDAO();
			beansCr = catalogReqDao.getVectorBeans(queryCr, 0);			
	        
	        fichero = new FileWriter("c:/Insert_csp_imp_cr.sql", true);
            pw = new PrintWriter(fichero);
            
			CspImplementsCrDAO cspImpCrDaoReg = new CspImplementsCrDAO();
			int numReg = cspImpCrDaoReg.getNumRegistros(0);			
			
			for (Object csBean : beansCsps){
				CspsBean cspsB= (CspsBean) csBean;				
				
				for(Object crBean : beansCr){
					CatalogueRequestsBean crB =(CatalogueRequestsBean) crBean;
					CspImplementsCrDAO cspImpCrDao = new CspImplementsCrDAO();
					
					numReg++; 
					cspImpCrDao.setCSP_IMPLEMENTS_CR_ID(numReg);
					cspImpCrDao.setCSP_ID(cspsB.getCSP_ID());
					cspImpCrDao.setCR_ID(crB.getCR_ID());
					cspImpCrDao.setCR_IMPLEMENTED(1);

					pw.println(cspImpCrDao.getInsert()+";");
				}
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
