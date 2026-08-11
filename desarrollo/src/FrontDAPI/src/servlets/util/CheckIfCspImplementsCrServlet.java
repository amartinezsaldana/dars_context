package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PreAlta.CspsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckIfCspImplementsCrServlet
 */
public class CheckIfCspImplementsCrServlet extends AbstractServlet {
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		try{

			infoLog("-- Comprobamos si hay peticiones del catalogo que implementan con el servicio y el dato aportado dado.");
			boolean cspImpCatalog = false;
			//CatalogueRequestsMgr catalogMgr = new CatalogueRequestsMgr();
			CspsMgr cspMgr = new CspsMgr();
			cspImpCatalog = cspMgr.checkIfCspsImplementsCatalogReq(req);
			
			
			//Parametro param = new Parametro()
			Parametro cspImpCatalogParam = new Parametro ("csp_imp_catalog" ,cspImpCatalog);
			ret.addParametro(cspImpCatalogParam);
			ret.setSuccess(true);
			
		}catch(Exception er){
			errorLog("Error en clase "+getServletName()+" al comprobar las peticiones implementadas por la operadora -- "+ er.getMessage(), er);
			ret.setSuccess(true);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}	

}
