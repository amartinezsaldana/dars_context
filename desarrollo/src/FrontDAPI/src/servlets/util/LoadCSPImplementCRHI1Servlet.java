package servlets.util;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.PreAlta.CspsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadCSPImplementCRHI1Servlet
 */
public class LoadCSPImplementCRHI1Servlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		try{

			infoLog("-- Comprobamos si hay peticiones del catalogo que implementan con el servicio y el dato aportado dado.");
			boolean cspImpCatalog = false;
			//CatalogueRequestsMgr catalogMgr = new CatalogueRequestsMgr();
			CspsMgr cspMgr = new CspsMgr();
			cspImpCatalog = cspMgr.checkIfCspsImplementsHi1CatalogReq(req);
			
			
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
